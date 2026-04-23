package com.grizzlyess.transacao_api.bussiness.services;

import com.grizzlyess.transacao_api.controller.dto.TransacaoRequestDTO;
import com.grizzlyess.transacao_api.infrastructure.exception.UnprocessableEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TransacaoService {

    private final List<TransacaoRequestDTO> listaTransacoes = new ArrayList<>();
    //private static final Logger log= (Logger) LoggerFactory.getLogger(TransacaoService.class);

    public void adicionarTransacoes(TransacaoRequestDTO dto) {

        log.info("Iniciado o processo de adicionar transacoes ppelo peridodo de: " + dto);

        if (dto.dataHora().isAfter(OffsetDateTime.now())) {
            log.error("Data e hora maiores que a atual.");
            throw new UnprocessableEntity("Data e hora maiores que a data e hora atuais.");
        }

        if (dto.valor() < 0) {
            log.error("Valor não pode ser menor que 0.");
            throw new UnprocessableEntity("Valor não pode ser menor que 0.");
        }
        listaTransacoes.add(dto);
        log.info("Transacoes adicionadas com sucesso!");
    }

    public void limparTransacoes() {
        log.info("Iniciando o processo de deltar transacoes.");
        listaTransacoes.clear();
        log.info("Transacoes deletadas.");
    }

    public List<TransacaoRequestDTO> buscarTransacoes(Integer intervaloBusca) {
        log.info("Iniciada o processo de transacoes por periodo: "+intervaloBusca);
        OffsetDateTime dataHoraIntervalo = OffsetDateTime.now().minusSeconds(intervaloBusca);

        log.info("Retorno de transacoes.");
        return listaTransacoes.stream()
                .filter(transacao -> transacao.dataHora()
                        .isAfter(dataHoraIntervalo)).toList();


    }

}
