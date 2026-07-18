public class PessoaTesteDrive {
    public static void main(String[] args) {

        Pessoa [] p = new Pessoa[3];
        Livro [] l = new Livro[3];

        p[0] = new Pessoa("Gabriel", 20, "M");



        p[1] = new Pessoa("Maria", 25, "F");



        p[2] = new Pessoa("Pedro", 35, "M");


        l[0] = new Livro("Machado de Assis" , "Os tres porquinhos" , 27, p[0]);
        l[0].abrir();
        l[0].avancarPag();
        l[0].detalhes();
        l[0].folhear(10);
        l[0].avancarPag();
        l[0].voltarPag();
        l[0].voltarPag();
        l[0].folhear(10);
        l[0].detalhes();




        l[1] = new Livro ("Guanabara", "Java Use a Cabeça", 700, p[1] );



        l[2] = new Livro("Pedro paulo", "Algoritimos", 500, p[2]);




    }
}
