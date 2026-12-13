import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MaquinaBanho maquina = new MaquinaBanho();

        int opcao;

        do {

            System.out.println("\n========== PET SHOP ==========");
            System.out.println("1 - Colocar pet na máquina");
            System.out.println("2 - Retirar pet da máquina");
            System.out.println("3 - Dar banho no pet");
            System.out.println("4 - Abastecer água");
            System.out.println("5 - Abastecer shampoo");
            System.out.println("6 - Verificar nível de água");
            System.out.println("7 - Verificar nível de shampoo");
            System.out.println("8 - Verificar presença do pet");
            System.out.println("9 - Limpar máquina");
            System.out.println("0 - Sair");
            System.out.println("==============================");
            System.out.print("Escolha uma opção: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Digite uma opção numérica válida.");
                scanner.next();
                opcao = -1;
                continue;
            }

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    maquina.colocarPet();
                    break;

                case 2:
                    maquina.retirarPet();
                    break;

                case 3:
                    maquina.darBanho();
                    break;

                case 4:
                    maquina.abastecerAgua();
                    break;

                case 5:
                    maquina.abastecerShampoo();
                    break;

                case 6:
                    maquina.verificarNivelAgua();
                    break;

                case 7:
                    maquina.verificarNivelShampoo();
                    break;

                case 8:
                    maquina.verificarPet();
                    break;

                case 9:
                    maquina.limparMaquina();
                    break;

                case 0:
                    System.out.println("Sistema encerrado com sucesso.");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao != 0);

        scanner.close();
    }
}