public class Main {
    public static void main(String[] args) {
        ListaDuplamenteEncadeada lista = new ListaDuplamenteEncadeada();

        lista.addElemento(10);
        lista.addElemento(20);
        lista.addElemento(30);
        lista.addElemento(40);
        System.out.println("Tamanho: " + lista.size() + "\n");

        lista.add(0, 5);
        lista.add(1, 15);
        lista.add(6, 50);
        System.out.println("Tamanho após adds: " + lista.size());

        System.out.println("\n--- Para frente ---");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("Posição " + i + ": " + lista.get(i).valor);
        }

        System.out.println("\n--- Para trás ---");
        Nodo atual = lista.get(lista.size() - 1); // último nodo
        while (atual != null) {
            System.out.println(atual.valor);
            atual = atual.anterior;
        }

        lista.remove(0); // remove o 5
        lista.remove(2); // remove o 20
        System.out.println("\nTamanho após removes: " + lista.size());
    }
}