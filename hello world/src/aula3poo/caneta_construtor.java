package aula3poo;

public class caneta_construtor {
    public String modelo;
    private float ponta;
    private String cor;
    private boolean tampada;

    public caneta_construtor(String m, String c, float p) { // método construtor
        this.modelo = m;
        this.cor = c;
        this.ponta = p;
        this.tampar();
    }

    public String getModelo() {
        return this.modelo; // retorna valor na tela
    }

    public void setModelO(String m) {
        this.modelo = m;
    }

    public float getPonta() {
        return this.ponta; 
    }
    public void setPonta(float p) {
        this.ponta = p;
    }

    public void tampar() {
        this.tampada = true;
    }

    public void destamapar () {
        this.tampada = false;
    }

    public void status() {
        System.out.println("Sobre a caneta:");
        System.out.println("Modelo: " + this.getModelo());
        System.out.println("Ponta " + this.getPonta());
        System.out.println("Cor: " + this.cor);
        System.out.println("Tampada: " + this.tampada);
    }
}
