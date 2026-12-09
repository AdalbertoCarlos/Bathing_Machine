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

    public void darBanho(){

    }
    public void abastecerShampoo(){


    }
    public void abastecerAgua(){

    }
    public void verificarNivelAgua(){

    }
    public void verificarNivelShampoo(){

    }
    public void verificarPet(){

    }

    public void limparMaquina(){

    }
























}
