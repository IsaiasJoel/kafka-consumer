package com.idsoftware.kafka_consumer.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DTOUsuarioBanco {
    private String idUsuario;
    private String accion;
    private String monto;
    private LocalDateTime timestamp;
}
