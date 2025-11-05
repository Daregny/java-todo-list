import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Aplicação console que implementa o menu do To-Do visto na aula.
 *
 * Funcionalidades:
 * 1) Cadastrar tarefa
 * 2) Listar tarefas pendentes
 * 3) Buscar tarefa por título (substring, case-insensitive)
 * 4) Marcar tarefa como concluída (por índice)
 * 5) Remover tarefa (por índice)
 * 0) Sair
 *
 * Observações:
 * - Entrada de usuário via Scanner (System.in). Veja uso do Scanner na transcrição. :contentReference[oaicite:5]{index=5}
 * - Entrada de data no formato ISO (YYYY-MM-DD) e conversão com LocalDate.parse. :contentReference[oaicite:6]{index=6}
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);                // entrada pelo console (Scanner)
        List<Tarefa> tarefas = new ArrayList<>();           // lista dinâmica de tarefas
        boolean executando = true;                          // controla o loop do menu

        while (executando) {
            mostrarMenu();
            System.out.print("Digite uma opção: ");
            // lemos um inteiro; consumimos a quebra de linha com nextLine() por causa do bug/behavior do Scanner
            int opcao;
            try {
                opcao = sc.nextInt();
            } catch (Exception e) {
                sc.nextLine(); // limpa buffer quando não-int
                System.out.println("Entrada inválida. Digite um número.");
                continue;
            }
            sc.nextLine(); // consome newline restante (bug conhecido do Scanner). :contentReference[oaicite:7]{index=7}

            switch (opcao) {
                case 1 -> { // Cadastrar tarefa
                    System.out.print("Digite o título: ");
                    String titulo = sc.nextLine().trim();

                    System.out.print("Digite a descrição (opcional): ");
                    String descricao = sc.nextLine().trim();

                    System.out.print("Digite a data de entrega (YYYY-MM-DD): ");
                    String dataStr = sc.nextLine().trim();
                    try {
                        LocalDate dataEntrega = LocalDate.parse(dataStr); // parse com formato ISO. :contentReference[oaicite:8]{index=8}
                        Tarefa nova = new Tarefa(titulo, descricao, dataEntrega);
                        tarefas.add(nova);
                        System.out.println("Tarefa cadastrada com sucesso.");
                        System.out.println(nova); // utiliza toString() da classe. :contentReference[oaicite:9]{index=9}
                    } catch (Exception e) {
                        System.out.println("Data inválida. Use formato YYYY-MM-DD.");
                    }
                }
                case 2 -> { // Listar tarefas pendentes
                    System.out.println("=== Tarefas pendentes ===");
                    boolean achou = false;
                    for (int i = 0; i < tarefas.size(); i++) {
                        Tarefa t = tarefas.get(i);
                        if (!t.isConcluida()) {
                            System.out.println(i + " - " + t);
                            achou = true;
                        }
                    }
                    if (!achou) {
                        System.out.println("Nenhuma tarefa pendente encontrada.");
                    }
                }
                case 3 -> { // Buscar por título (substring, ignore case)
                    System.out.print("Digite parte do título para buscar: ");
                    String termo = sc.nextLine().trim().toLowerCase();
                    boolean achou = false;
                    for (Tarefa t : tarefas) {
                        if (t.getTitulo().toLowerCase().contains(termo)) {
                            System.out.println(t);
                            achou = true;
                        }
                    }
                    if (!achou) System.out.println("Nenhuma tarefa encontrada com esse termo.");
                }
                case 4 -> { // Marcar como concluída (por índice)
                    System.out.print("Digite o índice da tarefa a marcar como concluída: ");
                    try {
                        int idx = sc.nextInt();
                        sc.nextLine();
                        if (idx >= 0 && idx < tarefas.size()) {
                            tarefas.get(idx).setConcluida(true);
                            System.out.println("Tarefa marcada como concluída.");
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    } catch (Exception e) {
                        sc.nextLine();
                        System.out.println("Entrada inválida. Informe um número inteiro.");
                    }
                }
                case 5 -> { // Remover tarefa (por índice)
                    System.out.print("Digite o índice da tarefa a remover: ");
                    try {
                        int idx = sc.nextInt();
                        sc.nextLine();
                        if (idx >= 0 && idx < tarefas.size()) {
                            tarefas.remove(idx);
                            System.out.println("Tarefa removida com sucesso.");
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    } catch (Exception e) {
                        sc.nextLine();
                        System.out.println("Entrada inválida. Informe um número inteiro.");
                    }
                }
                case 0 -> { // Sair
                    executando = false;
                    System.out.println("Saindo... Até mais!");
                }
                default -> {
                    System.out.println("Opção inválida. Tente novamente.");
                }
            }
            System.out.println(); // linha em branco antes de reexibir menu
        }

        sc.close(); // fechar scanner (boa prática). :contentReference[oaicite:10]{index=10}
    }

    /** Imprime o menu no console (mesma estrutura didática da aula). */
    private static void mostrarMenu() {
        System.out.println("============== MENU ==============");
        System.out.println("1 - Cadastrar tarefa");
        System.out.println("2 - Listar tarefas pendentes");
        System.out.println("3 - Buscar tarefa por título");
        System.out.println("4 - Marcar tarefa como concluída");
        System.out.println("5 - Remover tarefa");
        System.out.println("0 - Sair");
        System.out.println("==================================");
    }
}
