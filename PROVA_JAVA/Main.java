import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ControleFinanceiro controle = new ControleFinanceiro();
    private static final NumberFormat formatoMoeda =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));;

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> cadastrarLancamento();
                case 2 -> listarLancamentos(controle.listarLancamentos());
                case 3 -> consultarLancamento();
                case 4 -> alterarLancamento();
                case 5 -> excluirLancamento();
                case 6 -> filtrarPorTipo();
                case 7 -> consultarPorPeriodo();
                case 8 -> exibirResumo();
                case 0 -> System.out.println("Programa encerrado.");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println();
        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("=== CONTROLE FINANCEIRO PESSOAL ===");
        System.out.println("1 - Cadastrar lançamento");
        System.out.println("2 - Listar lançamentos");
        System.out.println("3 - Consultar por identificador");
        System.out.println("4 - Alterar lançamento");
        System.out.println("5 - Excluir lançamento");
        System.out.println("6 - Filtrar por tipo");
        System.out.println("7 - Consultar por período");
        System.out.println("8 - Exibir resumo financeiro");
        System.out.println("0 - Sair");
    }

    private static void cadastrarLancamento() {
        System.out.println("--- Cadastro de lançamento ---");
        String descricao = lerDescricao();
        BigDecimal valor = lerValor();
        LocalDate data = lerData("Data (AAAA-MM-DD): ");
        TipoLancamento tipo = lerTipo();
        Categoria categoria = lerCategoria();

        Lancamento lancamento = controle.adicionarLancamento(
                descricao, valor, data, tipo, categoria);
        System.out.println("Lançamento cadastrado com o identificador "
                + lancamento.getId() + ".");
    }

    private static void consultarLancamento() {
        int id = lerInteiro("Identificador: ");
        Lancamento lancamento = controle.buscarPorId(id);
        if (lancamento == null) {
            System.out.println("Não existe lançamento com esse identificador.");
        } else {
            exibirLancamento(lancamento);
        }
    }

    private static void alterarLancamento() {
        int id = lerInteiro("Identificador do lançamento a alterar: ");
        Lancamento lancamento = controle.buscarPorId(id);
        if (lancamento == null) {
            System.out.println("Não existe lançamento com esse identificador.");
            return;
        }

        System.out.println("Informe os novos dados:");
        String descricao = lerDescricao();
        BigDecimal valor = lerValor();
        LocalDate data = lerData("Data (AAAA-MM-DD): ");
        TipoLancamento tipo = lerTipo();
        Categoria categoria = lerCategoria();

        controle.alterarLancamento(id, descricao, valor, data, tipo, categoria);
        System.out.println("Lançamento alterado com sucesso.");
    }

    private static void excluirLancamento() {
        int id = lerInteiro("Identificador do lançamento a excluir: ");
        if (controle.excluirLancamento(id)) {
            System.out.println("Lançamento excluído com sucesso.");
        } else {
            System.out.println("Não existe lançamento com esse identificador.");
        }
    }

    private static void filtrarPorTipo() {
        TipoLancamento tipo = lerTipo();
        listarLancamentos(controle.filtrarPorTipo(tipo));
    }

    private static void consultarPorPeriodo() {
        System.out.println("Informe as datas no formato AAAA-MM-DD.");
        LocalDate inicio = lerData("Data inicial: ");
        LocalDate fim = lerData("Data final: ");
        if (inicio.isAfter(fim)) {
            System.out.println("Período inválido: a data inicial não pode ser posterior à final.");
            return;
        }
        listarLancamentos(controle.consultarPorPeriodo(inicio, fim));
    }

    private static void exibirResumo() {
        System.out.println("--- Resumo financeiro ---");
        System.out.println("Total de receitas: "
                + formatoMoeda.format(controle.calcularTotalReceitas()));
        System.out.println("Total de despesas: "
                + formatoMoeda.format(controle.calcularTotalDespesas()));
        System.out.println("Saldo: " + formatoMoeda.format(controle.calcularSaldo()));
    }

    private static void listarLancamentos(ArrayList<Lancamento> lancamentos) {
        if (lancamentos.isEmpty()) {
            System.out.println("Nenhum lançamento encontrado.");
            return;
        }
        for (Lancamento lancamento : lancamentos) {
            exibirLancamento(lancamento);
        }
    }

    private static void exibirLancamento(Lancamento lancamento) {
        System.out.println("ID: " + lancamento.getId()
                + " | Descrição: " + lancamento.getDescricao()
                + " | Valor: " + formatoMoeda.format(lancamento.getValor())
                + " | Data: " + lancamento.getData()
                + " | Tipo: " + lancamento.getTipo()
                + " | Categoria: " + lancamento.getCategoria());
    }

    private static String lerDescricao() {
        while (true) {
            System.out.print("Descrição: ");
            String descricao = scanner.nextLine().trim();
            if (!descricao.isEmpty()) {
                return descricao;
            }
            System.out.println("A descrição não pode ficar vazia.");
        }
    }

    private static BigDecimal lerValor() {
        while (true) {
            System.out.print("Valor (maior que zero): ");
            String entrada = scanner.nextLine().trim().replace(',', '.');
            try {
                BigDecimal valor = new BigDecimal(entrada);
                if (valor.compareTo(BigDecimal.ZERO) > 0) {
                    return valor;
                }
                System.out.println("O valor deve ser maior que zero.");
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite um número, por exemplo 125.50.");
            }
        }
    }

    private static LocalDate lerData(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato AAAA-MM-DD.");
            }
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static TipoLancamento lerTipo() {
        while (true) {
            System.out.println("Tipo: 1 - Receita | 2 - Despesa");
            int opcao = lerInteiro("Escolha: ");
            if (opcao == 1) {
                return TipoLancamento.RECEITA;
            }
            if (opcao == 2) {
                return TipoLancamento.DESPESA;
            }
            System.out.println("Tipo inválido.");
        }
    }

    private static Categoria lerCategoria() {
        Categoria[] categorias = Categoria.values();
        while (true) {
            System.out.println("Categorias:");
            for (int i = 0; i < categorias.length; i++) {
                System.out.println((i + 1) + " - " + categorias[i]);
            }
            int opcao = lerInteiro("Escolha a categoria: ");
            if (opcao >= 1 && opcao <= categorias.length) {
                return categorias[opcao - 1];
            }
            System.out.println("Categoria inválida.");
        }
    }
}
