package insper.edu.aps.dto;

// DTO para o relatório de top 10 músicas mais reproduzidas
public class MusicaTopDTO {
    private String titulo;
    private String nomeArtista;
    private int totalReproducoes;

    public MusicaTopDTO() {
    }

    public MusicaTopDTO(String titulo, String nomeArtista, int totalReproducoes) {
        this.titulo = titulo;
        this.nomeArtista = nomeArtista;
        this.totalReproducoes = totalReproducoes;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }

    public int getTotalReproducoes() {
        return totalReproducoes;
    }

    public void setTotalReproducoes(int totalReproducoes) {
        this.totalReproducoes = totalReproducoes;
    }
}


// Data Transfer Object