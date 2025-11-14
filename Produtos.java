import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Produtos {
    private static String nome;
    private static double valor;

    static Scanner recebedorResposta = new Scanner(System.in);

    static List<Produtos> listaDeProdutos = new ArrayList<Produtos>();

    public Produtos(String nome1, double valor2) {
    }


    public static String getNome() {
        return nome;
    }

    public static void setNome(String nome) {
        Produtos.nome = nome;
    }

    public static double getValor() {
        return valor;
    }

    public static void setValor(double valor) {
        Produtos.valor = valor;
    }

    public void Produto (String nome, double valor) {
        Produtos.nome = nome;
        Produtos.valor = valor;
    }


    public static void preencherLista() {
        String resposta;

        System.out.println("***************************************");
        System.out.println("Você gostaria de comprar um produto?");
        resposta = recebedorResposta.nextLine();

        if (resposta.equalsIgnoreCase("sim")) {
            //System.out.println("Digite o nome do produto");
            //resposta = Produtos.recebedorResposta.nextLine();
            //System.out.println("O produto comprado foi: " + resposta);

            adicionarProduto();
        } else if (resposta.equalsIgnoreCase("não")) {
            System.out.println("Finalizando o programa");
        } else {
            System.out.println("Entrada Inválida. Por favor, digite uma resposta válida");
            preencherLista();
        }
    }

    public static void adicionarProduto() {
        System.out.println("Qual o nome do produto?");
        String nome1 = recebedorResposta.nextLine().trim();

        System.out.println("Qual o valor do produto?");
        double valor2 = recebedorResposta.nextDouble();

        Produtos p = new Produtos(nome1, valor2);
        Produtos.listaDeProdutos.add(p);
        System.out.println("Produto adicionado: "+p);

        System.out.println(listaDeProdutos);

        System.out.println("****************************************");
        preencherLista();


    }


}
