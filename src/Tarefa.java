import java.time.LocalDate;

/**
 * Representa uma tarefa do To-Do.
 * Atributos: título, descrição (opcional), data de entrega e flag de concluída.
 *
 * Comentários e nomes em português para ficar igual ao estilo da aula.
 */
public class Tarefa {
    // atributos privados (encapsulamento)
    private String titulo;
    private String descricao;
    private LocalDate dataEntrega;
    private boolean concluida;

    /**
     * Construtor principal. Quando criamos uma nova tarefa, por padrão ela
     * começa como não concluída (false).
     *
     * @param titulo título da tarefa
     * @param descricao descrição (pode ser vazia)
     * @param dataEntrega data de entrega (LocalDate)
     */
    public Tarefa(String titulo, String descricao, LocalDate dataEntrega) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataEntrega = dataEntrega;
        this.concluida = false;
    }

    // Getters e Setters (visibilidade pública para permitir acesso controlado)
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    /**
     * toString para exibir a tarefa de forma legível no console.
     * O toString é útil para depuração e para imprimir o objeto direto.
     */
    @Override
    public String toString() {
        return "Tarefa{" +
                "titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", dataEntrega=" + dataEntrega +
                ", concluida=" + concluida +
                '}';
    }
}

