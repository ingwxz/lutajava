public class lutador {

    // Atributos
    private String nome;
    private String modalidade;
    private double peso;
    private int idade;

    public lutador() {
    }

    public lutador(String nome, String modalidade, double peso, int idade) {
        this.nome = nome;
        this.modalidade = modalidade;
        this.peso = peso;
        this.idade = idade;
    }

    public void treinar() {
        System.out.println(nome + " esta treinando " + modalidade + ".");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getModalidade() {
        return modalidade;
    }

    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    // toString
    @Override
    public String toString() {
        return "Nome: " + nome +
               "\nModalidade: " + modalidade +
               "\nPeso: " + peso +
               "\nIdade: " + idade;
    }
}