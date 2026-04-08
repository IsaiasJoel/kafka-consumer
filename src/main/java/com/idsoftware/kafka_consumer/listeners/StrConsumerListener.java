package com.idsoftware.kafka_consumer.listeners;

import com.idsoftware.kafka_consumer.models.DTOUsuarioBanco;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class StrConsumerListener {

    @KafkaListener(topicPartitions = @TopicPartition(topic = "str-topic", partitions = {"0", "1", "2", "3", "4"}),
            groupId = "group-1", containerFactory = "strContainerFactory")
    public void listener(DTOUsuarioBanco usuario) {
        log.info("ID: {}, Acción: {}, Monto: {}, Timestamp: {}", usuario.getIdUsuario(), usuario.getAccion(), usuario.getMonto(), usuario.getTimestamp());
    }
}
