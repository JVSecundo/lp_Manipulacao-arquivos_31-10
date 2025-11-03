import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
*Essa classe faz o gerenciamento de arquivo
 * @since 31/10/2025
 * @version 1.0
 * @author João Victor Secundo
 */

/**
 * Classe responsável pelo gerenciamento de arquivos, incluindo operações
 * de leitura, escrita, cópia e exclusão de arquivos.
 */

public class GerenciadorDeArquivo {

    private final String nomeArquivo;

    public GerenciadorDeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;

    }

    // retorna um objeto File com o nome do arquivo que foi passado
    private File getArquivo() {
        return new File(nomeArquivo);

    }

    // ---------CRIAR/SOBRESCREVER O ARQUIVO----------

    /**
     * Este metodo cria ou sobrescreve o conteudo em um arquivo
     * @param conteudo String com o conteudo a ser escrito no arquivo
     */

    void escreverConteudo(String conteudo) {

        File arquivo = getArquivo();

        try {

            if (arquivo.createNewFile()) {
                System.out.println("Arquivo criado com sucesso: " + arquivo.getName());
            }

            // cria um PrintWriter para escrever no arquivo, sobrescrevendo no caso de
            // ja existir
            try (PrintWriter writer = new PrintWriter(new FileWriter(arquivo, false))) {
                writer.print(conteudo);
                System.out.println("--> Conteudo escrito com sucesso no arquivo!");
            }

        } catch (IOException e) {
            System.out.println("Erro ao escrever arquivo: " + nomeArquivo);

        }

    }

    // ---------LER O CONTEUDO DO ARQUIVO----------


    /**
     * Este metodo le o conteudo de um arquivo
     * @return String com o conteudo completo do arquivo
     */

    public String lerConteudo() {

        File arquivo = getArquivo();
        StringBuilder conteudo = new StringBuilder();

        if (!arquivo.exists()) {

            return "ERRO: arquivo nao existe!";

        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {

                conteudo.append(linha).append(System.lineSeparator());

            }

        } catch (IOException e) {
            return "ERRO: Ocorreu um erro ao ler o arquivo.";
        }

        return conteudo.toString();

    }

    // ---------EXCLUIR O ARQUIVO------------

    /**
     * Exclui o arquivo
     */

    public void excluir() {

        File arquivo = getArquivo();

        // Converte o File para Path, com o intuito de utilizar java.nio.file.Files
        Path pathDoArquivo = Paths.get(arquivo.getAbsolutePath());

        try {

            boolean excluido = Files.deleteIfExists(pathDoArquivo);

            if (excluido) {

                System.out.println("--> Arquivo excluido com sucesso!");

            } else {

                System.out.println("--> Arquivo nao pode ser excluido");

            }

        } catch (IOException e) {
            System.out.println("Erro ao excluir o arquivo: " + e.getMessage());

        }

    }

    // Metodo que retorna se o arquivo existe

    /**
     * Verifica se o arquivo existe
     * @return boolean
     */

    public boolean existe() {
        return getArquivo().exists();
    }

}