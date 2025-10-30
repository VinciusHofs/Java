package aula1poo;

public class objeto {
    public static void main(String[] args) {
        Caneta c1 = new Caneta(); //cria objeto
        //dá caracteísticas ao objeto
        c1.cor = "Azul";
        c1.ponta = 0.5f;
        c1.tampar();
        c1.rabiscar();
        //mostra estado do objeto
        c1.status();
        
        System.out.println(System.lineSeparator());

        Caneta c2 = new Caneta();
        c2.cor = "Preto";
        c1.ponta = 0.5f;
        c1.destampar();
        c1.rabiscar();
        c1.status();
    }
}
