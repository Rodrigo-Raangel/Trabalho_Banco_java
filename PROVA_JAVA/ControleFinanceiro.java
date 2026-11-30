import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

public class ControleFinanceiro {
    private final ArrayList<Lancamento> lancamentos = new ArrayList<>();
    private int proximoId = 1;

    public Lancamento adicionarLancamento(String descricao, BigDecimal valor, LocalDate data,
                                          TipoLancamento tipo, Categoria categoria) {
        Lancamento lancamento = new Lancamento(
                proximoId++, descricao, valor, data, tipo, categoria);
        lancamentos.add(lancamento);
        return lancamento;
    }

    public Lancamento buscarPorId(int id) {
        for (Lancamento lancamento : lancamentos) {
            if (lancamento.getId() == id) {
                return lancamento;
            }
        }
        return null;
    }

    public ArrayList<Lancamento> listarLancamentos() {
        return new ArrayList<>(lancamentos);
    }

    public boolean alterarLancamento(int id, String descricao, BigDecimal valor,
                                     LocalDate data, TipoLancamento tipo,
                                     Categoria categoria) {
        Lancamento lancamento = buscarPorId(id);
        if (lancamento == null) {
            return false;
        }
        lancamento.atualizarDados(descricao, valor, data, tipo, categoria);
        return true;
    }

    public boolean excluirLancamento(int id) {
        Lancamento lancamento = buscarPorId(id);
        if (lancamento == null) {
            return false;
        }
        lancamentos.remove(lancamento);
        return true;
    }

    public ArrayList<Lancamento> filtrarPorTipo(TipoLancamento tipo) {
        ArrayList<Lancamento> resultado = new ArrayList<>();
        for (Lancamento lancamento : lancamentos) {
            if (lancamento.getTipo() == tipo) {
                resultado.add(lancamento);
            }
        }
        return resultado;
    }

    public ArrayList<Lancamento> consultarPorPeriodo(LocalDate inicio, LocalDate fim) {
        ArrayList<Lancamento> resultado = new ArrayList<>();
        for (Lancamento lancamento : lancamentos) {
            if (!lancamento.getData().isBefore(inicio)
                    && !lancamento.getData().isAfter(fim)) {
                resultado.add(lancamento);
            }
        }
        return resultado;
    }

    public BigDecimal calcularTotalReceitas() {
        return calcularTotalPorTipo(TipoLancamento.RECEITA);
    }

    public BigDecimal calcularTotalDespesas() {
        return calcularTotalPorTipo(TipoLancamento.DESPESA);
    }

    public BigDecimal calcularSaldo() {
        return calcularTotalReceitas().subtract(calcularTotalDespesas());
    }

    private BigDecimal calcularTotalPorTipo(TipoLancamento tipo) {
        BigDecimal total = BigDecimal.ZERO;
        for (Lancamento lancamento : lancamentos) {
            if (lancamento.getTipo() == tipo) {
                total = total.add(lancamento.getValor());
            }
        }
        return total;
    }
}
