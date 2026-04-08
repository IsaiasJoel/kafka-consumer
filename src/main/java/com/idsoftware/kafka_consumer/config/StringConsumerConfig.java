package com.idsoftware.kafka_consumer.config;

import com.idsoftware.kafka_consumer.models.DTOUsuarioBanco;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;

@Configuration
@RequiredArgsConstructor
public class StringConsumerConfig {

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, DTOUsuarioBanco> strContainerFactory(
            ConsumerFactory<String, DTOUsuarioBanco> consumerFactory
    ) {
        ConcurrentKafkaListenerContainerFactory<String, DTOUsuarioBanco> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        return factory;
    }
}
