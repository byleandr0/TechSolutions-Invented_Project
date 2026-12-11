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

    public Funcionario consultarFuncionario(int id){
        for (int i = 0; i < funcionarios.size(); i++) {
            Funcionario funcionarioAtual = funcionarios.get(i);
            if (funcionarioAtual.getId() == id) {
                return funcionarioAtual;
            }
        }
        return null;
    }

    public PedidoAssistencia consultarPedido(int id){
        for (int i = 0; i < pedidoAssistencias.size(); i++){
            PedidoAssistencia pedidoAtual = pedidoAssistencias.get(i);
            if (pedidoAtual.getId() == id){
                return pedidoAtual;
            }
        }
        return null;
    }

    public void removerCliente(int id){
        Cliente clienteEncontrado = consultarCliente(id);
        if (clienteEncontrado != null){
            clientes.remove(clienteEncontrado);
        }
    }

    public void removerFuncionario(int id){
        Funcionario funcionarioEncontrado = consultarFuncionario(id);
        if (funcionarioEncontrado != null){
            funcionarios.remove(funcionarioEncontrado);
        }
    }

    public void removerPedido(int id){
        PedidoAssistencia pedidoEncontrado = consultarPedido(id);
        if (pedidoEncontrado != null){
            pedidoAssistencias.remove(pedidoEncontrado);
        }
    }

    public void listarClientes(){
        for (int i = 0; i < clientes.size(); i++){
            Cliente clienteAtual = clientes.get(i);
            System.out.println(clienteAtual.getId());
            System.out.println(clienteAtual.getNome());
            System.out.println(clienteAtual.getEmail());
            System.out.println(clienteAtual.getTelefone());
            System.out.println(clienteAtual.getEmpresa());
        }
    }

    public void listarFuncionarios(){
        for (int i = 0; i < funcionarios.size(); i++){
            Funcionario funcionarioAtual = funcionarios.get(i);
            funcionarioAtual.mostrarInformacao();
        }
    }

    public void listarPedidos(){
        for (int i = 0; i < pedidoAssistencias.size(); i++){
            PedidoAssistencia pedidoAtual = pedidoAssistencias.get(i);
            System.out.println(pedidoAtual.getId());
            System.out.println(pedidoAtual.getCliente().getNome());
            System.out.println(pedidoAtual.getDescricao());
            System.out.println(pedidoAtual.getPrioridade());
            System.out.println(pedidoAtual.getTecnico().getNome());
            System.out.println(pedidoAtual.getCusto());
            System.out.println(pedidoAtual.getEstadoPedido());
        }
    }

    public void alterarEstadoPedido(int id, EstadoPedido novoEstado){
        PedidoAssistencia pedidoAssistencia = consultarPedido(id);
        if (pedidoAssistencia != null){
            pedidoAssistencia.setEstadoPedido(novoEstado);
        }
    }

    public void atribuirTecnico(int id, Funcionario tecnico){
        PedidoAssistencia pedidoAssistencia = consultarPedido(id);
        if (pedidoAssistencia != null){
            pedidoAssistencia.setTecnico(tecnico);
        }
    }


}
