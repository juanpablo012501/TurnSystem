package edu.eci.arsw.turn_system;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class Gateway {

    //methods
    public static void main(String[] args) {
        ManagedChannel turnsChannel = ManagedChannelBuilder
                .forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        edu.eci.arsw.turn_system.turn.TurnServiceGrpc.TurnServiceBlockingStub =
                edu.eci.arsw.turn_system.turn.TurnServiceGrpc.newBlockingStub(turnsChannel);

        while() {

        }
    }
}
