package aula2poo;

public class objeto_visibilidade {
    public static void main(String[] args) {
        caneta_visibilidade c1 = new caneta_visibilidade();
        c1.modelo = "BIC Cristal";
        c1.cor = "azul";
        //c1.ponta = 0.5f;
        c1.carga = 80; 
        //c1.tampada = true;
        c1.status();
        c1.rabiscar();
        c1.destampar(); //método público pode mudar valor privado
    }
}
