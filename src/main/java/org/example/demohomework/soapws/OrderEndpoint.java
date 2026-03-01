package org.example.demohomework.soapws;

import org.example.demohomework.dao.OrderDao;
import org.example.demohomework.model.OrderInfo;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import soapws.gen.GetOrdersRequest;
import soapws.gen.GetOrdersResponse;
import soapws.gen.Order;

@Endpoint
public class OrderEndpoint {

    private static final String NAMESPACE =
            "http://example.com/orders";

    private final OrderDao orderDao;

    public OrderEndpoint(OrderDao orderDao) {
        this.orderDao = orderDao;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "getOrdersRequest")
    @ResponsePayload
    public GetOrdersResponse getOrders(@RequestPayload GetOrdersRequest request) {

        GetOrdersResponse response = new GetOrdersResponse();

        for (OrderInfo info : orderDao.findAllOrders()) {

            Order order = new Order();
            order.setName(info.getClientName());
            order.setCarModel(info.getModel());
            order.setPrice(info.getPrice());

            response.getOrders().add(order);
        }

        return response;
    }

}