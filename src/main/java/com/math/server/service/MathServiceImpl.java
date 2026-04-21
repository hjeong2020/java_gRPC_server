package com.math.server.service;

import com.grpc.math.MathServiceGrpc;
import com.grpc.math.PowerRequest;
import com.grpc.math.PowerResponse;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class MathServiceImpl extends MathServiceGrpc.MathServiceImplBase {

  @Override
  public void power(PowerRequest request, StreamObserver<PowerResponse> responseObserver) {
    int base = request.getNumber();
    int exponent = request.getPower();
    int result = (int) Math.pow(base, exponent);

    PowerResponse response = PowerResponse.newBuilder().setPowerResult(result).build();
    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }
}
