package com.senac.doacao.service;

import com.senac.doacao.clientFeing.DoadorFeignClient;
import com.senac.doacao.dto.DoacaoDtoRequest;
import com.senac.doacao.dto.DoadorDto;
import com.senac.doacao.entity.Doacao;
import com.senac.doacao.repository.DoacaoRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class DoacaoService {

    private final DoacaoRepository doacaoRepository;
    private final DoadorFeignClient doadorFeignClient;

    public DoacaoService(DoacaoRepository doacaoRepository, DoadorFeignClient doadorFeignClient) {
        this.doacaoRepository = doacaoRepository;
        this.doadorFeignClient = doadorFeignClient;
    }

    public Doacao criarDoacao(DoacaoDtoRequest request) {
        DoadorDto novoDoador = new DoadorDto();
        novoDoador.setNome(request.getNomeDoador());
        novoDoador.setEmail(request.getEmailDoador());

        DoadorDto doadorCadastrado = doadorFeignClient.cadastrarDoador(novoDoador);

        Doacao doacao = new Doacao();
        doacao.setData(new Date());
        doacao.setValor(request.getValor());
        doacao.setStatus(request.getStatus());
        doacao.setDoadorId(doadorCadastrado.getId());

        return doacaoRepository.save(doacao);
    }

    public List<Doacao> listarDoacoesPorDoador(int idDoador) {
        return doacaoRepository.findByDoadorId(idDoador);
    }
}
