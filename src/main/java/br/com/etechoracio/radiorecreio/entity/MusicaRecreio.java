package br.com.etechoracio.radiorecreio.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "musica_recreio")
public class MusicaRecreio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Título é obrigatório")
    @Column(nullable = false)
    private String titulo;

    @NotBlank(message = "Artista é obrigatório")
    @Column(nullable = false)
    private String artista;

    @NotBlank(message = "Link é obrigatório")
    @Column(name = "link_plataforma", nullable = false)
    private String linkPlataforma;

    @NotNull(message = "Duração é obrigatória")
    @Min(value = 1, message = "Duração deve ser maior que 0")
    @Max(value = 300, message = "A música não pode exceder 300 segundos (5 minutos)")
    @Column(name = "duracao_segundos", nullable = false)
    private Integer duracaoSegundos;

    @Column(name = "total_votos", nullable = false)
    private Integer totalVotos;

    @Column(nullable = false)
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }

    public String getLinkPlataforma() { return linkPlataforma; }
    public void setLinkPlataforma(String linkPlataforma) { this.linkPlataforma = linkPlataforma; }

    public Integer getDuracaoSegundos() { return duracaoSegundos; }
    public void setDuracaoSegundos(Integer duracaoSegundos) { this.duracaoSegundos = duracaoSegundos; }

    public Integer getTotalVotos() { return totalVotos; }
    public void setTotalVotos(Integer totalVotos) { this.totalVotos = totalVotos; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}