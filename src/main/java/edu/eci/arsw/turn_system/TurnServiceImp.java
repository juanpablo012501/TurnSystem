package edu.eci.arsw.turn_system;


import io.grpc.stub.StreamObserver;
import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Map;

import static jdk.internal.classfile.impl.DirectCodeBuilder.build;

public class TurnServiceImp extends edu.eci.arsw.turn_system.turn.TurnServiceGrpc.TurnServiceImplBase {

    //attributes
    private Map<BigInteger, edu.eci.arsw.turn_system.Turn> turns = new LinkedHashMap<>();
    private edu.eci.arsw.turn_system.Turn actualTurn;
    private long turnId = 1;

    //methods
    public TurnServiceImp() {}

    @Override
    public void requestTurn(edu.eci.arsw.turn_system.TurnRequest turn, StreamObserver<edu.eci.arsw.turn_system.TurnResponse> responseObserver) {
        edu.eci.arsw.turn_system.Turn newTurn = edu.eci.arsw.turn_system.Turn.newBuilder()
                .setId(String.valueOf(turnId))
                .setState(TicketState.CREATED)
                .setUserName(turn.getUserName())
                .build();
        if (turns.isEmpty()) actualTurn = newTurn;
        turns.put(BigInteger.valueOf(turnId), newTurn);

        responseObserver.onNext(edu.eci.arsw.turn_system.TurnResponse.newBuilder().setResponse("Turno Creado").setTicketId(turnId).build());
        turnId++;
        responseObserver.onCompleted();
    }

    @Override
    public void requestActualTurn(edu.eci.arsw.turn_system.ActualTurnRequest actualTurn, StreamObserver<edu.eci.arsw.turn_system.ActualTurn> responseObserver) {
        edu.eci.arsw.turn_system.ActualTurn actual = edu.eci.arsw.turn_system.ActualTurn.newBuilder().setTurn(actualTurn).build();
        responseObserver.onNext(actual);
        responseObserver.onCompleted();
    }

    @Override
    public void nextTurn (edu.eci.arsw.turn_system.NextRequest next, StreamObserver<edu.eci.arsw.turn_system.NextResponse> responseObserver) {
        BigInteger newAcKey = BigInteger.valueOf(Long.parseLong(String.valueOf(actualTurn.getId())) + 1);
        actualTurn = turns.get(newAcKey);
        responseObserver.(edu.eci.arsw.turn_system.NextResponse.newBuilder().setTurn(actualTurn).build());
        responseObserver.onCompleted();
    }

}
