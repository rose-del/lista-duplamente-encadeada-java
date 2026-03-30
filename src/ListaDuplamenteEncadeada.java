public class ListaDuplamenteEncadeada {
    Nodo primeiro;
    int tamanho;

    public ListaDuplamenteEncadeada () {
        primeiro = null;
        tamanho = 0;
    }

    public int size() {
        return tamanho;
    }

    public void addElemento(int elemento) {
        Nodo novo = new Nodo(elemento);

        if (primeiro == null) {
            primeiro = novo;
        } else {
            Nodo atual = primeiro;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }

            novo.anterior = atual;
            atual.proximo = novo;
        }

        tamanho++;
    }

    public Nodo get(int index) {
        if (index < 0 || index >= tamanho) {
            return null;
        }

        Nodo atual = primeiro;
        for (int i = 0; i < index; i++) {
            atual = atual.proximo;
        }

        return atual;
    }

    public void add(int index, int elemento) {
        if ( index < 0 || index > tamanho) {
            return;
        }

        Nodo novo = new Nodo(elemento);

        if (index == 0) {
            novo.proximo = primeiro;
            if (primeiro != null) {
                primeiro.anterior = novo;
            }
            primeiro = novo;
        } else {
            Nodo anterior = get(index - 1);
            Nodo proximo = anterior.proximo;

            novo.anterior = anterior;
            novo.proximo = proximo;

            anterior.proximo = novo;

            if (proximo != null) {
                proximo.anterior = novo;
            }
        }
        tamanho++;
    }

    public void remove(int index) {
        if (index < 0 || index >= tamanho) {
            return;
        }

        if (index == 0) {
            primeiro = primeiro.proximo;
            if (primeiro != null) {
                primeiro.anterior = null;
            }
        } else {
            Nodo anterior = get(index - 1);
            Nodo proximo = anterior.proximo.proximo;

            anterior.proximo = proximo;

            if (proximo != null){
                proximo.anterior = anterior;
            }
        }
        tamanho--;
    }
}
