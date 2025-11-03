/**
 * Classe de execuçao para demonstrar o gerenciamento de arquivos
 */

import java.util.Scanner;

public class Aplicacao {

    public static final String NOME_ARQUIVO = "dados_do_projeto.txt";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do arquivo que deseja criar: ");
        String nomeArquivo = scanner.nextLine();

        System.out.print("Digite o conteúdo do arquivo: ");
        String conteudoOriginal = scanner.nextLine();

        GerenciadorDeArquivo gerenciador = new GerenciadorDeArquivo(nomeArquivo);

//--- CRIAR E ESCREVER O ARQUIVO ---
        gerenciador.escreverConteudo(conteudoOriginal);

//--- LER O ARQUIVO ---
        String conteudoLido = gerenciador.lerConteudo();
        System.out.println("Conteúdo do arquivo "+ nomeArquivo +":");
        System.out.println("------------------------------");
        System.out.println(conteudoLido);
        System.out.println("------------------------------");

        //EXCLUIR O ARQUIVO
        //System.out.println("Excluindo o arquivo...");
        //gerenciador.excluir();
        
        //VERIFICAR SE O ARQUIVO EXISTE
        if (gerenciador.existe()) {
            System.out.println("Arquivo existe!");
        } else {
            System.out.println("Arquivo nao existe.");
        }

        scanner.close();

    }
}



