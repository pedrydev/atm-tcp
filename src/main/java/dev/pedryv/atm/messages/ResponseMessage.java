package dev.pedryv.atm.messages;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public final class ResponseMessage extends Message {
    private boolean success;

    @Override
    public MessageType messageType() {
        return MessageType.ResponseMessage;
    }
}
