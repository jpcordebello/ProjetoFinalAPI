package br.com.serratec.trabalhofinalapi.dto;

public class AvaliacaoResponseDTO {

    private Long id;
    private Integer nota;
    private String comentario;

    public AvaliacaoResponseDTO() {
    }

    public AvaliacaoResponseDTO(Long id, Integer nota, String comentario) {
        this.id = id;
        this.nota = nota;
        this.comentario = comentario;
    }

    public Long getId() {
        return id;
    }

    public Integer getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNota(Integer nota) {
        this.nota = nota;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}