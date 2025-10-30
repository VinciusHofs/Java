package aula1poo;

public class Caneta {
    String modelo; //caractere
    String cor;
    float ponta; //real -> verdadeiro ou falso
    int carga; //inteiro -> tem tinta
    boolean tampada; //logico -> sim ou não
    void status() {
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Uma caneta " + this.cor);
        System.out.println("Carga: " + this.carga);
        System.out.println("Ponta: " + this.ponta);
        System.out.println("Está tampada? " + this.tampada);
    }

    void rabiscar () {
        if (this.tampada == true) {
            System.out.println("ERRO! Não posso rabiscar");
        } else {
            System.out.println("Estou rabiscando");
        }
    }

    void tampar() {
        this.tampada = true;
    }

    void destampar () {
        this.tampada = false;
    }
}
