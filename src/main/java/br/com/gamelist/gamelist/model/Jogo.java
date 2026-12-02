
package br.com.gamelist.gamelist.model;

// Importa as anotações do JPA para mapear a classe com o banco de dados.
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// @Entity informa ao JPA que esta classe representa uma tabela no banco.
@Entity
public class Jogo {

    // @Id define o atributo como chave primária da tabela.
    // @GeneratedValue gera o identificador automaticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Armazena o título do jogo.
    private String titulo;

    // Armazena a plataforma em que o jogo pode ser executado.
    private String plataforma;

    // Armazena o gênero ou categoria do jogo.
    private String genero;

    // Armazena o ano de lançamento do jogo.
    private Integer anoLancamento;

    // Armazena a nota atribuída ao jogo.
    private Double nota;

    // Armazena a situação do jogo na biblioteca.
    private String status;

    // Armazena o endereço da imagem de capa do jogo.
    private String imagemUrl;

    // Retorna o identificador do jogo.
    public Long getId() {
        return id;
    }

    // Define o identificador do jogo.
    public void setId(Long id) {
        this.id = id;
    }

    // Retorna o título do jogo.
    public String getTitulo() {
        return titulo;
    }

    // Define o título do jogo.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Retorna a plataforma do jogo.
    public String getPlataforma() {
        return plataforma;
    }

    // Define a plataforma do jogo.
    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    // Retorna o gênero do jogo.
    public String getGenero() {
        return genero;
    }

    // Define o gênero do jogo.
    public void setGenero(String genero) {
        this.genero = genero;
    }

    // Retorna o ano de lançamento.
    public Integer getAnoLancamento() {
        return anoLancamento;
    }

    // Define o ano de lançamento.
    public void setAnoLancamento(Integer anoLancamento) {
        this.anoLancamento = anoLancamento;
    }

    // Retorna a nota do jogo.
    public Double getNota() {
        return nota;
    }

    // Define a nota do jogo.
    public void setNota(Double nota) {
        this.nota = nota;
    }

    // Retorna o status do jogo.
    public String getStatus() {
        return status;
    }

    // Define o status do jogo.
    public void setStatus(String status) {
        this.status = status;
    }

    // Retorna a URL da imagem de capa.
    public String getImagemUrl() {
        return imagemUrl;
    }

    // Define a URL da imagem de capa.
    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }
}
