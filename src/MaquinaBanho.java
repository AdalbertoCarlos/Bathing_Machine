public class MaquinaBanho {

    private static final int CAPACIDADE_AGUA = 30;
    private static final int CAPACIDADE_SHAMPOO = 10;
    private static final int CONSUMO_AGUA_BANHO = 10;
    private static final int CONSUMO_SHAMPOO_BANHO = 2;
    private static final int CONSUMO_AGUA_LIMPEZA = 3;
    private static final int CONSUMO_SHAMPOO_LIMPEZA = 1;
    private static final int QUANTIDADE_ABASTECIMENTO = 2;

    private int nivelAgua = CAPACIDADE_AGUA;
    private int nivelShampoo = CAPACIDADE_SHAMPOO;
    private boolean temPet = false;
    private boolean petLimpo = false;
    private boolean maquinaLimpa = true;

    public void colocarPet() {

        if (temPet) {
            System.out.println("A máquina está ocupada.");

        } else if (!maquinaLimpa) {
            System.out.println("Limpe a máquina antes de colocar outro pet.");

        } else {
            temPet = true;
            petLimpo = false;

            System.out.println("Pet colocado com sucesso.");
        }
    }

    public void retirarPet() {

        if (!temPet) {
            System.out.println("A máquina está vazia.");

        } else {

            maquinaLimpa = petLimpo;
            temPet = false;
            petLimpo = false;

            System.out.println("Pet retirado com sucesso.");

            if (!maquinaLimpa) {
                System.out.println("Necessário limpar a máquina.");
            }
        }
    }

    public void darBanho() {

        if (!temPet) {
            System.out.println("Não há pet na máquina.");

        } else if (!maquinaLimpa) {
            System.out.println("Necessário limpar a máquina.");

        } else if (petLimpo) {
            System.out.println("O pet já está limpo.");

        } else if (nivelAgua < CONSUMO_AGUA_BANHO) {
            System.out.println("Nível de água insuficiente.");

        } else if (nivelShampoo < CONSUMO_SHAMPOO_BANHO) {
            System.out.println("Nível de shampoo insuficiente.");

        } else {
            nivelAgua -= CONSUMO_AGUA_BANHO;
            nivelShampoo -= CONSUMO_SHAMPOO_BANHO;
            petLimpo = true;

            System.out.println("Banho realizado com sucesso.");
        }
    }

    public void abastecerAgua() {

        if (nivelAgua + QUANTIDADE_ABASTECIMENTO <= CAPACIDADE_AGUA) {

            nivelAgua += QUANTIDADE_ABASTECIMENTO;

            System.out.println("Água abastecida com sucesso.");
            verificarNivelAgua();

        } else {
            System.out.println("Espaço insuficiente no reservatório de água.");
        }
    }

    public void abastecerShampoo() {

        if (nivelShampoo + QUANTIDADE_ABASTECIMENTO <= CAPACIDADE_SHAMPOO) {

            nivelShampoo += QUANTIDADE_ABASTECIMENTO;

            System.out.println("Shampoo abastecido com sucesso.");
            verificarNivelShampoo();

        } else {
            System.out.println("Espaço insuficiente no reservatório de shampoo.");
        }
    }

    private void verificarNivel(int n) {

        switch (n) {

            case 1:
                System.out.printf("Nível de água: %d litros%n", nivelAgua);
                break;

            case 2:
                System.out.printf("Nível de shampoo: %d litros%n", nivelShampoo);
                break;

            default:
                System.out.println("Opção inválida.");
                break;
        }
    }

    public void verificarNivelAgua() {
        verificarNivel(1);
    }

    public void verificarNivelShampoo() {
        verificarNivel(2);
    }

    public void verificarPet() {

        if (temPet) {
            System.out.println("Existe um pet na máquina.");

        } else {
            System.out.println("A máquina está vazia.");
        }
    }

    public void limparMaquina() {

        if (temPet) {
            System.out.println("Retire o pet antes de limpar a máquina.");

        } else if (maquinaLimpa) {
            System.out.println("A máquina já está limpa.");

        } else if (nivelAgua < CONSUMO_AGUA_LIMPEZA) {
            System.out.println("Nível de água insuficiente.");

        } else if (nivelShampoo < CONSUMO_SHAMPOO_LIMPEZA) {
            System.out.println("Nível de shampoo insuficiente.");

        } else {

            nivelAgua -= CONSUMO_AGUA_LIMPEZA;
            nivelShampoo -= CONSUMO_SHAMPOO_LIMPEZA;
            maquinaLimpa = true;

            System.out.println("Limpeza realizada com sucesso.");

            verificarNivelAgua();
            verificarNivelShampoo();
        }
    }
}