package app;

import java.util.Scanner;

import com.sgp.modelos.Produto;
import com.sgp.util.Validacoes;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Produto produto = new Produto("Arroz", 10.0);
        int opcao;

        do {

            imprimirMenu();
            
            opcao = recebeOp(scanner);

            switch (opcao) {
                case 1:
                    System.out.println(produto.toString());
                    break;
                case 2:
                    alterarNome(produto, scanner);
                    break;
                case 3:
                    alterarPreco(produto, scanner);
                    break;
                case 4:
                    produto.exibirInfo();
                    break;
                case 0:
                    System.out.println("Programa finalizado!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    public static void imprimirMenu() {
        System.out.println("\n=== Menu do Produto ===");
        System.out.println("1. Mostrar dados do produto");
        System.out.println("2. Alterar nome do produto");
        System.out.println("3. Alterar preço do produto");
        System.out.println("4. Exibir informações do produto");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    public static int recebeOp(Scanner scanner){
        int opcao;
        try {
            opcao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Por favor, digite um número válido!");
            opcao = -1;
        }
        return opcao;
    }

    public static void alterarNome(Produto produto, Scanner scanner) {
        System.out.print("Digite o novo nome do produto: ");
        String novoNome = scanner.nextLine();
        if (Validacoes.nomeValido(novoNome)) {
            produto.setNome(novoNome);
            System.out.println("Nome alterado com sucesso!");
        } else {
            System.out.println(Validacoes.mensagemErroNome(novoNome));
        }
    }

    public static void alterarPreco(Produto produto, Scanner scanner) {
        System.out.print("Digite o novo preço do produto: ");
        try {
            double novoPreco = Double.parseDouble(scanner.nextLine());
            if (Validacoes.precoValido(novoPreco)) {
                produto.setPreco(novoPreco);
                System.out.println("Preço alterado com sucesso!");
            } else {
                System.out.println(Validacoes.mensagemErroPreco(novoPreco));
            }
        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite um número válido!");
        }
    }
}