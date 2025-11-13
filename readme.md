# Simple ATM console application with client-server architecture using a custom protocol over TCP

## Overview

I made this to learn how to do network programming in Java. The application consist of a
terminal UI with authentication and basic atm operations (deposit, withdraw and current 
balance), a server, and a mechanism to exchange messages over TCP. 

### Before you criticize the code

Last time I used Java was in 2018-2019 when i was in college, so i don't know many of the latest features

 ## What you can find here

- Example of using Sockets (this can be improved using NIO but at the time of writing, 
i don't know much about it)
- Design patters like Factory method and Decorator
- Proper usages of OOP practices like encapsulation and polymorphism
- SOLID principles, specially Open-Closed and Single Responsibility 
- High cohesion & low coupling

## What you will not find here
- Proper logging and monitoring. I used the built-in logger in some important (or not) places
- Testing. The code is easy to test, but I know nothing about testing in Java (for now)
- Security. I only included a basic way (SignedStreamSerializer) to add a signature to the message

## Package overview

- dev.pedryv.atm.client: UI stuff
- dev.pedryv.atm.messages: Message contracts
- dev.pedryv.atm.messages.io: Serialization of messages using streams
- dev.pedryv.atm.server: The server :) You can add the complexity of 
a database or a file, but for the purpose of this project, I used a
collection as a storage