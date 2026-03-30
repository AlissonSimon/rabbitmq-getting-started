package org.springframework.amqp.tutorials.rabbitmq_amqp_tutorials.tutorials.tut6;

import org.springframework.amqp.rabbit.annotation.RabbitListener;

public class Tut6Server {
    @RabbitListener(queues = "rpc_queue")
    public int fibonacci(int n) {
        System.out.println(" [X] Received request for "  + n);
        int result = fib(n);
        System.out.println(" [x] Returned " + result);
        return result;
    }

    public int fib(int n) {
        return n == 0 ? 0 : n == 1 ? 1 : (fib(n - 1) + fib(n-2));
    }
}
