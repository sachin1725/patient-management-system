package com.pm.billing_service.grpc;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import billing.BillingResponse;
import billing.BillingServiceGrpc.BillingServiceImplBase;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class BillingGrpcService extends BillingServiceImplBase {
    
    private static final  Logger log = LoggerFactory.getLogger(BillingGrpcService.class);
    public void createBillingAccount(billing.BillingRequest billingRequest, StreamObserver<BillingResponse> responseObserver){

        log.info(" createBillingAccount request received {}", billingRequest.toString());

        BillingResponse response = BillingResponse.newBuilder()
                                    .setAccountId("1234").setStatus("Active").build();
   
   
            responseObserver.onNext(response);
            responseObserver.onCompleted();
        } 
}
