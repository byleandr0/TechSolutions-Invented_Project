public class TecnicoHardware extends Funcionario{

    private String especialidade;

    public TecnicoHardware(int id, String nome, String email, double salary, String especialidade) {
        super(id, nome, email, salary);
        this.especialidade = especialidade;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public void mostrarInformacao(){
        super.mostrarInformacao();
        System.out.println(this.especialidade);
    }
}
