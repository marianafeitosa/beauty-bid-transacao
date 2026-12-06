package com.leilao;

import com.leilao.common.EventoDTO;
import com.leilao.transacao.dto.ResultadoProcessamentoDTO;

import org.springframework.aot.hint.annotation.RegisterReflectionForBinding;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RegisterReflectionForBinding({
        EventoDTO.class,
        ResultadoProcessamentoDTO.class
})
public class TransacaoServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                TransacaoServiceApplication.class,
                args
        );
    }
}