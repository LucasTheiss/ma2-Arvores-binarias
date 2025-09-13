public class ArvoreBinaria {

    public static void main(String args[]){
        ArvoreBinaria arvore = new ArvoreBinaria();
        int[] lista = {14, 15, 4, 7, 18, 3, 16, 20, 17, 9, 5};
        Node raiz = null;
        for (int item: lista){
            if (raiz == null){
                raiz = arvore.inserirOrdenado(item, raiz);
                continue;
            }
            arvore.inserirOrdenado(item, raiz);
        }

//        arvore.emOrdem(raiz);
//        arvore.preOrdem(raiz);
//        arvore.posOrdem(raiz);
//        arvore.search(raiz, 30);
        arvore.emOrdem(raiz);
        arvore.remover(raiz, 20);
        arvore.emOrdem(raiz);
    }

    public void emOrdem(Node raiz){
        if (raiz != null){
            emOrdem(raiz.esquerda);
            System.out.println(raiz.valor);
            emOrdem(raiz.direita);
        }
    }

    public void preOrdem(Node raiz){
        if (raiz != null){
            System.out.println(raiz.valor);
            preOrdem(raiz.esquerda);
            preOrdem(raiz.direita);
        }
    }

    public void posOrdem(Node raiz){
        if (raiz != null){
            posOrdem(raiz.esquerda);
            posOrdem(raiz.direita);
            System.out.println(raiz.valor);
        }
    }

    public Node inserirOrdenado(int val, Node raiz){
        if (raiz != null) {
            if (val < raiz.valor) {
                raiz.esquerda = inserirOrdenado(val, raiz.esquerda);
            } else {
                raiz.direita = inserirOrdenado(val, raiz.direita);
            }
            return raiz;
        } else {
            return (new Node(val));
        }
    }

    public Node removerMaior(Node raiz){
        if (raiz != null){
            if (raiz.direita.direita == null) {
                System.out.println("removendo " + raiz.direita.valor);
                Node retorno = raiz.direita;
                raiz.direita = null;
                return retorno;
            }
            removerMaior(raiz.direita);
        }return null;
    }

    public Node removerMenor(Node raiz){
        if (raiz != null){
            if (raiz.esquerda.esquerda == null) {
                Node retorno = raiz.esquerda;
                System.out.println("removendo " + raiz.esquerda.valor);
                raiz.esquerda = null;
                return retorno;
            }
            removerMenor(raiz.esquerda);
        } return null;
    }

    public Node remover(Node raiz, int val){
        if (raiz == null) {
            return raiz;
        }

        if (val < raiz.valor) {
            raiz.esquerda = remover(raiz.esquerda, val);
        } else if (val > raiz.valor) {
            raiz.direita = remover(raiz.direita, val);
        }
        else {
            if (raiz.esquerda == null) {
                return raiz.direita;
            } else if (raiz.direita == null) {
                return raiz.esquerda;
            }

            Node sucessor = menorDireita(raiz.direita);

            raiz.valor = sucessor.valor;

            raiz.direita = remover(raiz.direita, sucessor.valor);
        }

        return raiz;
    }

    public Node menorDireita(Node no) {
        Node atual = no;
        while (atual != null && atual.esquerda != null) {
            atual = atual.esquerda;
        }
        return atual;
    }
}
