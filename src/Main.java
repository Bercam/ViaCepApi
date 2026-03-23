import Funcoes.ConsultaCep;
import Funcoes.GeradorArquivo;
import Pasta.Endereco;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("digite um numero de cep para consulta");
        var cep = leitura.nextLine();
        ConsultaCep consultaCep = new ConsultaCep();
        try {
            Endereco novoEndereco = consultaCep.buscaEndereco(cep);
            System.out.println(novoEndereco);
            GeradorArquivo geradorArquivo = new GeradorArquivo();
            geradorArquivo.salvaJson(novoEndereco);
        }catch (RuntimeException | IOException e){
            System.out.println(e.getMessage());
            System.out.println("Finalizando a aplicaçao");
        }
    }
}
