public class Livro implements Publicacao {

    // Atributos

    private String autor;
    private String titulo;
    private int totalPaginas;
    private int paginaAtual;
    private boolean aberto;
    private Pessoa leitor;

    // Metodos Especificos

    public void detalhes(){
        System.out.println("Autor: " + getAutor());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Total de paginas: " + getTotalPaginas());
        System.out.println("Pagina de atual: " + getPaginaAtual());
        System.out.println("O Livro esta aberto? " + getAberto());
        System.out.println("Leitor: " + getLeitor().getNome());
        System.out.println("Idade: " + getLeitor().getIdade());
        System.out.println("Sexo: " + getLeitor().getSexo());


    }

    public Livro(String autor, String titulo, int totalPaginas, Pessoa leitor) {

        this.setAutor(autor);
        this.setTitulo(titulo);
        this.setTotalPaginas(totalPaginas);
        this.setLeitor(leitor);
        this.setPaginaAtual(0);
        this.setAberto(false);


    }
    // Metodos Especiais

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getTotalPaginas() {
        return totalPaginas;
    }

    public void setTotalPaginas(int totalPaginas) {
        this.totalPaginas = totalPaginas;
    }

    public int getPaginaAtual() {
        return paginaAtual;
    }

    public void setPaginaAtual(int paginaAtual) {
        this.paginaAtual = paginaAtual;
    }

    public boolean getAberto() {
        return aberto;
    }

    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    public Pessoa getLeitor() {
        return leitor;
    }

    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }

        // Subscrição

    @Override
    public void abrir() {
        this.setAberto(true);

    }

    @Override
    public void fechar() {
        this.setAberto(false);
    }

    @Override
    public void folhear( int pg) {
        if (pg > this.getTotalPaginas()) {
            this.setPaginaAtual(0);
        }else {
            this.setPaginaAtual(pg);
        }
    }

    @Override
    public void avancarPag() {
        this.setPaginaAtual(this.getPaginaAtual() + 1);
        if (this.getPaginaAtual() > this.getTotalPaginas()) {
            this.setPaginaAtual(0);


        }
    }

    @Override
    public void voltarPag() {
        this.setPaginaAtual(this.getPaginaAtual() - 1);

    }
}