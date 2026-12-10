import java.util.ArrayList;

public class Empresa {
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<PedidoAssistencia> pedidoAssistencias;

    public Empresa() {
        this.clientes = new ArrayList<Cliente>();
        this.funcionarios = new ArrayList<Funcionario>();
        this.pedidoAssistencias = new ArrayList<PedidoAssistencia>();
    }

    public void adicionarCliente(Cliente cliente){
        this.clientes.add(cliente);
    }

    public void adicionarFuncionario(Funcionario funcionario){
        this.funcionarios.add(funcionario);
    }

    public void adicionarPedido(PedidoAssistencia pedidoAssistencia){
        this.pedidoAssistencias.add(pedidoAssistencia);
    }

    public Cliente consultarCliente(int id) {
        for (int i = 0; i < clientes.size(); i++) {
            Cliente clienteAtual = clientes.get(i);
            if (clienteAtual.getId() == id) {
                return clienteAtual;
            }
        }
        return null;
    }

}
