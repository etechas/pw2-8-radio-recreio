package br.com.etechoracio.radiorecreio.service;

import br.com.etechoracio.radiorecreio.entity.MusicaRecreio;
import br.com.etechoracio.radiorecreio.repository.MusicaRecreioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MusicaRecreioService {

    private final MusicaRecreioRepository repository;

    public MusicaRecreioService(MusicaRecreioRepository repository) {
        this.repository = repository;
    }

    public List<MusicaRecreio> listarTodas() {
        return repository.findAll();
    }

    public MusicaRecreio buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Música não encontrada"));
    }

    public MusicaRecreio cadastrar(MusicaRecreio musica) {
        if (musica.getDuracaoSegundos() != null && musica.getDuracaoSegundos() > 300) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A música não pode exceder 300 segundos");
        }
        musica.setId(null);
        musica.setTotalVotos(0);
        musica.setStatus("EM_VOTACAO");
        return repository.save(musica);
    }

    public MusicaRecreio atualizar(Long id, MusicaRecreio dados) {
        MusicaRecreio atual = buscarPorId(id);
        if (!"EM_VOTACAO".equals(atual.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Só pode editar antes da aprovação");
        }
        if (dados.getTitulo() != null && !dados.getTitulo().isBlank()) {
            atual.setTitulo(dados.getTitulo());
        }
        if (dados.getLinkPlataforma() != null && !dados.getLinkPlataforma().isBlank()) {
            atual.setLinkPlataforma(dados.getLinkPlataforma());
        }
        return repository.save(atual);
    }

    public void excluir(Long id) {
        MusicaRecreio atual = buscarPorId(id);
        repository.delete(atual);
    }

    public MusicaRecreio votar(Long id) {
        MusicaRecreio musica = buscarPorId(id);
        if (!"EM_VOTACAO".equals(musica.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Apenas faixas em votação ativa podem receber votos");
        }

        int votos = (musica.getTotalVotos() == null ? 0 : musica.getTotalVotos()) + 1;
        musica.setTotalVotos(votos);

        if (votos >= 15) {
            musica.setStatus("APROVADA_TOCAR");
        }

        return repository.save(musica);
    }
}