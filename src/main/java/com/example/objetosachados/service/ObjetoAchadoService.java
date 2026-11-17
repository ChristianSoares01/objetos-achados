package com.example.objetosachados.service;

import com.example.objetosachados.record.ObjetoAchadoRequest;
import com.example.objetosachados.record.ObjetoAchadoResponse;
import com.example.objetosachados.exception.ObjetoNaoEncontradoException;
import com.example.objetosachados.model.ObjetoAchado;
import com.example.objetosachados.repository.ObjetoAchadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ObjetoAchadoService {

    private final ObjetoAchadoRepository repository;

    public ObjetoAchadoService(ObjetoAchadoRepository repository) {
        this.repository = repository;
    }

    public ObjetoAchadoResponse cadastrar(ObjetoAchadoRequest request) {
        ObjetoAchado objeto = new ObjetoAchado();
        preencher(objeto, request);
        return toResponse(repository.save(objeto));
    }

    public List<ObjetoAchadoResponse> listarTodos() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public ObjetoAchadoResponse buscarPorId(Long id) {
        return toResponse(buscarEntidade(id));
    }

    public ObjetoAchadoResponse atualizar(Long id, ObjetoAchadoRequest request) {
        ObjetoAchado objeto = buscarEntidade(id);
        preencher(objeto, request);
        return toResponse(repository.save(objeto));
    }

    public void excluir(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private ObjetoAchado buscarEntidade(Long id) {
        return repository.findById(id).orElseThrow(() -> new ObjetoNaoEncontradoException(id));
    }

    private void preencher(ObjetoAchado objeto, ObjetoAchadoRequest request) {
        objeto.setDescricao(request.descricao());
        objeto.setLocal(request.local());
        objeto.setDataEncontrado(request.dataEncontrado());
        objeto.setSituacao(request.situacao());
    }

    private ObjetoAchadoResponse toResponse(ObjetoAchado objeto) {
        return new ObjetoAchadoResponse(
                objeto.getId(),
                objeto.getDescricao(),
                objeto.getLocal(),
                objeto.getDataEncontrado(),
                objeto.getSituacao()
        );
    }
}