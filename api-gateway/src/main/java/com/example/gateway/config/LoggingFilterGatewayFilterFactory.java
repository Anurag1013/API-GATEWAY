package com.example.gateway.config;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class LoggingFilterGatewayFilterFactory extends AbstractGatewayFilterFactory<LoggingFilterGatewayFilterFactory.Config> {

    public LoggingFilterGatewayFilterFactory() {
        super(Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            System.out.println("Incoming Request: " + exchange.getRequest().getURI());

            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                System.out.println("Outgoing Response: " + exchange.getResponse().getStatusCode());
            }));
        };
    }

    // Configuration class if you want to pass custom properties later
    public static class Config {
        // Add any config properties here if needed
    }
}
