# Exam # 1 / ARSW-2026-i
## Teacher: Rodrigo Gualteros
## Student: Juan Pablo Vélez Muñoz

---

### Design

For this context, I used the Grpc architecture for the communication between the clients and the Turns service system (TSS)
also I used a gateway that acts as a bridge between both client and the TSS.

![interaction_design](/images/img.png)

+ `Gateway.java` is in charge of handling the request that are asked to TurnGrpcServer, which will process and answer them. Then the answer of the server will be redirected correctly
to the client who asked for it.
+ `TurnGprcServer` will be the one that receives and process the request, then sending the answer. Built using Grcp architecture because automation, the simplicity, and
we don´t need the data to be persistent in this scenario.
+  `TurnClient` will be the client that will simulate that a group of people will ask for a ticket turn. To accomplish this it will create a threat for each new user.
+  `ActualTurnClient` will be the client that asks for the actual turn being processed in the clinic and 20 sec latter it will change to the next turn, simulating that the turn has finished.

---

# Execute the program
Open 4 terminals and execute the following commands

*Terminal 1:*
```
    mvn compile
    mvn exec:java "-Dexec.mainClass=edu.eci.arsw.turn_system.TurnGrpcServer"
```

*Terminal 2:*
```
    mvn exec:java "-Dexec.mainClass=edu.eci.arsw.turn_system.Gateway"
```

*Terminal 3:*
```
    mvn exec:java "-Dexec.mainClass=edu.eci.arsw.turn_system.TurnClient"
```

*Terminal 4:*
```
    mvn exec:java "-Dexec.mainClass=edu.eci.arsw.turn_system.ActualTurnClient"
```

### Problems

+ turn.proto is not recognized by the mvn project so the classes created automatically can´t be used, then at compilation the classes throw an error (__.java don´t exist)
+ I didn´t use React for the ActualTurnClient because of my lack of knowledge in this matter. That´s why I used an ActualTurnClient
+ The connection between the gateway and both client is not implemented because I´m not how can I do that.
