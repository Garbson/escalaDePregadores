package br.com.escala;
import java.util.Scanner;
import java.util.ArrayList;
import br.com.escala.modelo.Pregador;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String nome = "";
        String telefone = "";
        String igreja = "";
        String opcao = "";
        int opcaoRemove;
        ArrayList<Pregador> pregadores = new ArrayList<>();
        if (new File("pregadores.txt").exists()) {
            try {
                File arquivoLer = new File("pregadores.txt");
                Scanner leitor = new Scanner(arquivoLer);
                while (leitor.hasNext()) {
                String linha  = leitor.nextLine();
                String[] linhas = linha.split(";");
                pregadores.add(new Pregador(linhas[0], linhas[1], linhas[2]));
                }
            } catch (Exception e) {
                System.out.println("Erro ao ler arquivo: " + e.getMessage());
            }

        }

        while (!opcao.equals("3")){
            System.out.println("1 - Cadastrar Pregador");
            System.out.println("2 - Listar Pregadores");
            System.out.println("3 - Sair");
            System.out.println("4 - Deletar Pregador");
            opcao = teclado.nextLine();
            switch (opcao) {
                case "1":
                    while (!nome.equals("FIM")) {
                        System.out.println("Digite o nome do pregador, (ou digite FIM para sair): ");
                        nome = teclado.nextLine();
                        if (nome.equals("FIM")) {
                            nome = "";
                            break;
                        }
                        System.out.println("Digite o telefone do pregador: ");
                        telefone = teclado.nextLine();
                        System.out.println("Digite a igreja do pregador: ");
                        igreja = teclado.nextLine();
                        pregadores.add(new Pregador(nome, telefone, igreja));
                        System.out.println("Pregador cadastrado: " + nome);

                    };
                    break;
                case "2":
                    System.out.println("Lista de pregadores cadastrados:" + pregadores);
                    break;
                case "3":
                    try {
                        FileWriter arquivo = new FileWriter("pregadores.txt");
                        PrintWriter gravar = new PrintWriter(arquivo);
                        for (int i = 0; i < pregadores.size(); i++) {
                            gravar.println(pregadores.get(i).getNome() + ";" + pregadores.get(i).getTelefone() + ";" + pregadores.get(i).getIgreja());
                        }
                        gravar.close();
                    }
                    catch (Exception e) {
                        System.out.println("Erro ao criar/atualizar arquivo: " + e.getMessage());
                    }
                    System.out.println("Ate logo...:");
                    break;
                case "4":
                    if (!pregadores.isEmpty()) {
                        System.out.println("Opção 4");
                        for (int i = 0; i < pregadores.size(); i++) {
                            System.out.println("Pregador " + (i + 1) + ": " + pregadores.get(i).toString());
                        }
                        System.out.println("Digite o numero do pregador que deseja remover: ");
                        opcaoRemove = Integer.parseInt(teclado.nextLine());
                        if  (opcaoRemove > pregadores.size() || opcaoRemove < 1) {
                            System.out.println("Opção invalida, digite um valor valido");
                            break;
                        }
                        opcaoRemove = opcaoRemove - 1;
                        pregadores.remove(opcaoRemove);
                        System.out.println("Pregador removido com sucesso.");
                        break;
                    }
                    else {
                        System.out.println("Não há pregadores cadastrados para remover.");
                        break;
                    }
                default:
                    System.out.println("Opção invalida, digite um valor valido");
                    break;
            }
        };
    }
}