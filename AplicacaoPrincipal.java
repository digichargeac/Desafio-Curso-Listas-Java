import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AplicacaoPrincipal {
    public static void main(String[] args) {
        Scanner meuScanner = new Scanner(System.in);
        List<Produtos> listaDeProdutos = new ArrayList<Produtos>();

        double limiteDoCartao = 0;


        System.out.println("****************************************");
        System.out.println("Insira a seguir o limite do cartão:");
        limiteDoCartao = meuScanner.nextDouble();
        System.out.println("O limite do cartão é: R$ "+limiteDoCartao);
        System.out.println("**************************************");

        Produtos.preencherLista();


    }





}