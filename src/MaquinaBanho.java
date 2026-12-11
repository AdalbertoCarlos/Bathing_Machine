public class MaquinaBanho {

    private int nivelAgua = 30;
    private int nivelShampoo = 10;
    private boolean temPet = false;
    private boolean petLimpo = false;
    private boolean maquinaLimpa = false;


    public void colocarPet(){

        if(maquinaLimpa && !temPet){

            temPet =true;
            petLimpo = false;

            System.out.println("Permitido entrada de Pet");
        }else {
            if(temPet){

                System.out.println("Máquina ocupada ");

            } else {

                System.out.println("Necessário limpar a Maquina antes e colocar proximo Pet");
            }
        }
    }




    public void retirarPet() {

        if (temPet && petLimpo) {

            temPet = false;
            maquinaLimpa = true;

            System.out.println("Pet retirado com sucesso.");

        } else if (temPet && !petLimpo) {

            temPet = false;
            maquinaLimpa = false;

            System.out.println("Pet retirado sem tomar banho.");
            System.out.println("Necessário limpar a máquina.");

        } else {

            System.out.println("A máquina está vazia.");
        }
    }






    public void darBanho() {

        if (temPet && maquinaLimpa && !petLimpo) {

            if (nivelAgua >= 10 && nivelShampoo >= 2) {

                nivelShampoo -= 2;
                nivelAgua -= 10;
                petLimpo = true;

                System.out.println("Banho realizado com sucesso.");

            } else if (nivelShampoo < 2) {

                System.out.println("Nível de shampoo insuficiente.");

            } else {

                System.out.println("Nível de água insuficiente.");
            }

        } else if (!temPet) {

            System.out.println("Não há pet na máquina.");

        } else if (!maquinaLimpa) {

            System.out.println("Necessário limpar a máquina.");

        } else {

            System.out.println("O pet já está limpo.");
        }
    }



    public void abastecerShampoo() {

        if (nivelShampoo + 2 <= 10) {

            nivelShampoo += 2;

            System.out.println("Shampoo abastecido com sucesso.");
            System.out.println("Nível de shampoo: " + nivelShampoo + " litros");

        } else {

            System.out.println("Espaço insuficiente para abastecer 2 litros de shampoo.");

        }
    }
    public void abastecerAgua(){

        if (nivelAgua + 2 <= 30) {

            nivelAgua += 2;

            System.out.println("Água abastecida com sucesso.");
            System.out.println("Nível de Água: " + nivelAgua + " litros");

        } else {

            System.out.println("Espaço insuficiente para abastecer 2 litros de Água.");

        }

    }
    public void verificarNivelAgua(){

    }
    public void verificarNivelShampoo(){

    }
    public void verificarPet(){

    }



    public void limparMaquina() {

        if (!maquinaLimpa && !temPet && nivelShampoo >= 1 && nivelAgua >= 3) {

            System.out.println("Maquina se encontra suja , Efetuada a limpeza da Máquina");

            nivelShampoo -= 1;
            nivelAgua -= 3;
            maquinaLimpa = true;

            System.out.println("Nível de Água :" + nivelAgua);
            System.out.println("Nível de Shampoo :" + nivelShampoo);

        } else if (maquinaLimpa) {

            System.out.println("Máquina se encontra limpa");
        } else {

            if (temPet) {

                System.out.println("Ainda Existe Pet na Máquina de Banho");

            } else {

                if (nivelAgua < 3) {

                    System.out.println("Nível de Água a baixo " + nivelAgua);

                } else {

                    System.out.println("Nível do Shampoo baixo do Nível " + nivelShampoo);

                }
            }
        }
    }
}
