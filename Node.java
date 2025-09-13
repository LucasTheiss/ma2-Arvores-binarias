public class Node {
    public Node direita;
    public Node esquerda;
    public int valor;

    public Node(Node dir, Node esq, int val){
        direita = dir;
        esquerda = esq;
        valor = val;
    }
    public Node(int val){
        valor = val;
    }
}
