package org.example.demohomework.soapClient;

import soapws.gen.GetOrdersRequest;
import soapws.gen.GetOrdersResponse;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

public class OrderClient extends WebServiceGatewaySupport {

    public GetOrdersResponse getOrders() {
        return (GetOrdersResponse) getWebServiceTemplate()
                .marshalSendAndReceive(
                        "http://localhost:8080/ws",
                        new GetOrdersRequest()
                );
    }

}
