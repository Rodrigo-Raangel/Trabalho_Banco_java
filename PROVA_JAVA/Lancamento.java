import java.math.BigDecimal;
import java.time.LocalDate;

public class Lancamento {
    private final int id;
    private String descricao;
    private BigDecimal valor;
    private LocalDate data;
    private TipoLancamento tipo;
    private Categoria categoria;

    public Lancamento(int id, String descricao, BigDecimal valor, LocalDate data,
                      TipoLancamento tipo, Categoria categoria) {
        this.id = id;
        atualizarDados(descricao, valor, data, tipo, categoria);
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public LocalDate getData() {
        return data;
    }

    public TipoLancamento getTipo() {
        return tipo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public final void atualizarDados(String descricao, BigDecimal valor, LocalDate data,
                                     TipoLancamento tipo, Categoria categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.tipo = tipo;
        this.categoria = categoria;
    }
}
