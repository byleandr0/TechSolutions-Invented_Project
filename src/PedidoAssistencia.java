public class PedidoAssistencia {
    private int id;
    private String descricao;
    private Cliente cliente;
    private Funcionario tecnico;
    private Prioridade prioridade;
    private EstadoPedido estadoPedido;
    private double custo;

    public PedidoAssistencia(int id, String descricao, Cliente cliente, Funcionario tecnico, Prioridade prioridade, EstadoPedido estadoPedido, double custo) {
        this.id = id;
        this.descricao = descricao;
        this.cliente = cliente;
        this.tecnico = tecnico;
        this.prioridade = prioridade;
        this.estadoPedido = estadoPedido;
        this.custo = custo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getTecnico() {
        return tecnico;
    }

    public void setTecnico(Funcionario tecnico) {
        this.tecnico = tecnico;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public EstadoPedido getEstadoPedido() {
        return estadoPedido;
    }

    public void setEstadoPedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public double getCusto() {
        return custo;
    }

    public void setCusto(double custo) {
        this.custo = custo;
    }
}
