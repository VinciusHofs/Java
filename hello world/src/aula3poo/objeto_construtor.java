package aula3poo;

public class objeto_construtor {
    public static void main(String[] args) {
        //caneta_construtor c1 = new caneta_construtor();
        //c1.setModelO("BIC"); // ou c1.modelo = "BIC"
        //c1.setPonta(0.5f); // não serve o c1.ponta = 0.5f pq o atributo é privado
        //System.out.println("Tenho uma caneta " + c1.getModelo() + " de ponta " + c1.getPonta());

        caneta_construtor c1 = new caneta_construtor("BIC", "Preto", 0.4f);
        c1.status();

        System.out.println(System.lineSeparator());

        caneta_construtor c2 = new caneta_construtor("KKK", "Laranja", 1.5f);
        c2.status();
    }
}
