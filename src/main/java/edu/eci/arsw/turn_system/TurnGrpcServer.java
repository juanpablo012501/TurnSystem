package edu.eci.arsw.turn_system;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class TurnGrpcServer {

    //methods
    public static void main(String[] args) {
        Server server = ServerBuilder.forPort(50051)
                .addService(new TurnServiceImp())
                .build();

        try {
            server.start();
            System.out.println("turn service listening through port 50051");
            server.awaitTermination();
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

    }
}
