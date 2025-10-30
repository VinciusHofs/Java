package aula4poo;

public class banco {
    public static void main(String[] args) {
        conta p1 = new conta();
        p1.setNumConta(111);
        p1.setDono("Vini");
        p1.abrirConta("CC");

        p1.depositar(100);
        p1.sacar(20);
        p1.fecharConta();

        p1.estadoAtual();

        System.out.println(System.lineSeparator());

        conta p2 = new conta();
        p2.setNumConta(222);
        p2.setDono("Vick");
        p2.abrirConta("CP");

        p2.depositar(500);
        p2.sacar(100);

        p2.estadoAtual();
    }
}
