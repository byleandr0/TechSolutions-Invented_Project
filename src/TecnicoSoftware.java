public class TecnicoSoftware extends Funcionario{

    private String linguagemProgramacao;

    public TecnicoSoftware(int id, String nome, String email, double salary, String linguagemProgramacao) {
        super(id, nome, email, salary);
        this.linguagemProgramacao = linguagemProgramacao;
    }

    public String getLinguagemProgramacao() {
        return linguagemProgramacao;
    }

    public void setLinguagemProgramacao(String linguagemProgramacao) {
        this.linguagemProgramacao = linguagemProgramacao;
    }
    @Override
    public void mostrarInformacao(){
        super.mostrarInformacao();
        System.out.println(this.linguagemProgramacao);
    }


}
