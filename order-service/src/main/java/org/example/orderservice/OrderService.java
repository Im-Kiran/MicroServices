package org.example.orderservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service

public class OrderService {

        @Autowired
        private OrderRepository orderRepository;
        @Autowired
        private RestTemplate restTemplate ;

        public Order createOrder(Order order) {
            // This is the URL to the user-service endpoint.
            // We use "user-service" as the hostname because Docker will resolve it.
            // For local testing without Docker, use "localhost".
//            String userServiceUrl = "http://localhost:8081/users/" + order.getUserId();
            //with docker
            String userServiceUrl = "http://user-service:8081/users/" + order.getUserId();

            try {
                // Make an HTTP GET request to the user-service.
                // If the user doesn't exist, this will throw an exception.
                restTemplate.getForEntity(userServiceUrl, Object.class);

                // If the call succeeds, the user exists, so we save the order.
                return orderRepository.save(order);
            } catch (HttpClientErrorException.NotFound e) {
                // If the user is not found, we throw an exception.
                throw new RuntimeException("User not found with id: " + order.getUserId());
            }
}}


