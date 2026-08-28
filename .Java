package Disco;

import java.io.RandomAccessFile;
import java.io.IOException;
import java.util.Scanner;

public class Crud {
    static final int tamnome = 30; // 30 caracteres * 2 bytes = 60 bytes
    // Total do registro: 4 bytes (int cod) + 60 bytes (nome) + 8 bytes (double sal) = 72 bytes
    static final int tamregistro = 72;

    public static void main(String[] args) throws IOException {
        int op;
        RandomAccessFile arq = new RandomAccessFile("C:/Users/D26391/Downloads/Pasta.dat", "rw");
        Scanner tc = new Scanner(System.in);

        System.out.println("1 - Cadastrar");
        System.out.println("2 - Consultar");
        System.out.println("3 - Listar");
        System.out.println("4 - Sair");

        do {
            System.out.print("Escolha uma opção: ");
            op = tc.nextInt();

            switch (op) {
                case 1:
                    cadastrar(arq, tc);
                    break;
                case 2:
                    Consultar(arq, tc);
                    break;
                case 3:
                    Listar(arq, tc);
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (op != 4);

        arq.close();
        tc.close();
    }

    public static void cadastrar(RandomAccessFile arq, Scanner tc) throws IOException {
        System.out.print("Digite o codigo: ");
        int cod = tc.nextInt();
        tc.nextLine();

        System.out.print("Nome do Funcionário: ");
        String nome = tc.nextLine();

        System.out.print("Digite o salário: ");
        double sal = tc.nextDouble();

        long posicao = (long) (cod - 1) * tamregistro;
        arq.seek(posicao);
        arq.writeInt(cod);

        StringBuffer buffer = new StringBuffer(nome);
        buffer.setLength(tamnome); // Ajusta para o tamanho fixo
        arq.writeChars(buffer.toString());

        arq.writeDouble(sal);
        System.out.println("Registro salvo com sucesso!\n");
    }

    public static void Consultar(RandomAccessFile arq, Scanner tc) throws IOException {
        System.out.print("Digite o codigo para consulta: ");
        int codBusca = tc.nextInt();
        long posicao = (long) (codBusca - 1) * tamregistro;

        if (posicao < 0 || posicao >= arq.length()) {
            System.out.println("Registro não encontrado!\n");
            return;
        }

        arq.seek(posicao);
        int cod = arq.readInt();

        char[] nomeChars = new char[tamnome];
        for (int i = 0; i < tamnome; i++) {
            nomeChars[i] = arq.readChar();
        }
        String nome = new String(nomeChars).trim();

        double sal = arq.readDouble();

        if (cod != 0) {
            System.out.println("\n--- Funcionário Encontrado ---");
            System.out.println("Código: " + cod);
            System.out.println("Nome: " + nome);
            System.out.println("Salário: " + sal + "\n");
        } else {
            System.out.println("Registro vazio ou inexistente.\n");
        }
    }

    public static void Listar(RandomAccessFile arq, Scanner tc) throws IOException {
        arq.seek(0);
        System.out.println("\n--- Lista de Funcionários ---");

        while (arq.getFilePointer() < arq.length()) {
            int cod = arq.readInt();

            char[] nomeChars = new char[tamnome];
            for (int i = 0; i < tamnome; i++) {
                nomeChars[i] = arq.readChar();
            }
            String nome = new String(nomeChars).trim();

            double sal = arq.readDouble();

            if (cod > 0) {
                System.out.println("Código: " + cod  + nome + " | Salário: " + sal);
            }
        }
        System.out.println("-----------------------------\n");
    }
}
