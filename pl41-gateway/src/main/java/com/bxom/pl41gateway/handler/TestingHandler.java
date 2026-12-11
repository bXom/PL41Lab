package com.bxom.pl41gateway.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.HandlerFunction;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class TestingHandler implements HandlerFunction<ServerResponse> {
    private static final Logger log = LoggerFactory.getLogger(TestingHandler.class);

    /**
     * Handle the given request.
     *
     * @param request the request to handle
     * @return the response
     */
    @Override
    public Mono<ServerResponse> handle(ServerRequest request) {
        log.info("HELLO WORLD !!!");
        return ServerResponse.status(HttpStatus.OK).bodyValue("HELLO WORLD !!!");
    }
}
