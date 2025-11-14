import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        //Lista pra ler os arquivos no for each e pegar os 500 trilhões de dados
        String[] arquivoscsv = {
                "aleatorio_100.csv",
                "aleatorio_1000.csv",
                "aleatorio_10000.csv",
                "crescente_100.csv",
                "crescente_1000.csv",
                "crescente_10000.csv",
                "decrescente_100.csv",
                "decrescente_1000.csv",
                "decrescente_10000.csv"
        };

        //Ler os arquivo aqui de cima
        for (String nomeArquivocsv : arquivoscsv) {
            System.out.println("-----");
            System.out.println("Lendo arquivo: " + nomeArquivocsv);
            System.out.println("-----");

            int[]  listaInicial = null;

            try {
                File arquivo = new File(nomeArquivocsv);

                //Aqui define o tamanho do limite da leitura
                Scanner contador = new Scanner(arquivo);
                int tamanho = 0;
                while (contador.hasNextLine()) {
                    contador.nextInt();
                    tamanho++;
                }

                //agora é pra ler os numero do arquivo até o tamanho
                listaInicial = new int[tamanho];
                Scanner leitor = new Scanner(arquivo);
                int i = 0;
                while (leitor.hasNextInt() && i < tamanho){
                    listaInicial[i] = leitor.nextInt();
                    i++;
                }
                leitor.close();

            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }

        
        }
    }
}
