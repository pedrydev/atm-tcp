package dev.pedryv.atm.messages.io;

import dev.pedryv.atm.messages.Message;

import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Optional;
import java.util.logging.Logger;

public final class SignedStreamSerializer implements StreamSerializer {
    private final Logger logger = Logger.getLogger(SignedStreamSerializer.class.getSimpleName());
    private final String digestAlgorithm;
    private final StreamSerializer impl;

    public SignedStreamSerializer(StreamSerializer impl, String digestAlgorithm) {
        this.impl = impl;
        this.digestAlgorithm = digestAlgorithm;
        try {
            // Avoid throwing later
            MessageDigest.getInstance(digestAlgorithm);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Message> deserialize(final InputStream in) throws IOException {
        final var message = impl.deserialize(in);
        if (message.isEmpty())
            return message;

        final var inData = in instanceof DataInputStream dataInputStream
            ? dataInputStream
            : new DataInputStream(in);
        final var hashLength = inData.readInt();
        final var hash = inData.readNBytes(hashLength);
        try (final var byteArrayOutputStream = new ByteArrayOutputStream();
            final var objectOutputStream = new ObjectOutputStream(byteArrayOutputStream)) {
            objectOutputStream.writeObject(message.get());
            try {
                final var hashResult = hash(byteArrayOutputStream.toByteArray());
                if (hashLength != hashResult.digestLength()) {
                    logger.info("Hash length doesn't match");
                    return Optional.empty();
                }
                if (!Arrays.equals(hash, hashResult.data()))
                {
                    logger.info("Hash doesn't match");
                    return Optional.empty();
                }
            } catch (NoSuchAlgorithmException e) {
                // Ignored
            }
        }
        return message;
    }

    @Override
    public void serialize(final OutputStream out, final Message message) throws IOException {
        impl.serialize(out, message);
        final var outData = out instanceof DataOutputStream dataOutputStream
            ? dataOutputStream
            : new DataOutputStream(out);
        try (final var byteArrayOutputStream = new ByteArrayOutputStream();
             final var objectOutputStream = new ObjectOutputStream(byteArrayOutputStream)) {
            objectOutputStream.writeObject(message);;
            try {
                final var messageHash = hash(byteArrayOutputStream.toByteArray());
                outData.writeInt(messageHash.digestLength());
                outData.write(messageHash.data());
            } catch (NoSuchAlgorithmException e) {
                // Ignored
            }
        }
    }

    private HashResult hash(byte[] in) throws NoSuchAlgorithmException {
        final var messageDigest = MessageDigest.getInstance(this.digestAlgorithm);
        messageDigest.reset();
        messageDigest.update(in);
        return new HashResult(messageDigest.getDigestLength(), messageDigest.digest());
    }

    private record HashResult(int digestLength, byte[] data) {}
}
