public class Pessoa {
            // Atributos

    private String nome;
    private int idade;
    private String sexo;

        // Metodos especificos

    public void fazerAniversario(){
        setIdade(getIdade() + 1);
        System.out.println("Idade atual: " + getIdade() +" do "+ getNome());
    }

    public Pessoa(String nome,  int idade, String sexo) {
        this.setNome(nome);
        this.setIdade(idade);
        this.setSexo(sexo);
    }

    // Metodos Especiais

    public String getNome() {
        return nome;
    }

    public void setNome(String n) {
        this.nome = n;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int id) {
        this.idade = id;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sx) {
        this.sexo = sx;

        if (getSexo().equals("M")) {

        }else if (getSexo().equals("F")) {

        }
    }
}