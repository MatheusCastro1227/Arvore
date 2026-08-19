public class Main {
    public static void main(String[] args) {
        // Nível mais baixo (folhas)
        No d = Arvore.criaRaiz('d', null, null);
        No e = Arvore.criaRaiz('e', null, null);
        No c = Arvore.criaRaiz('c', null, null);

        // Nível intermediário
        No b = Arvore.criaRaiz('b', d, null);   // b tem d como filho esquerdo
        No f = Arvore.criaRaiz('f', e, null);   // f tem e como filho esquerdo

        // Nível de 'a'
        No a = Arvore.criaRaiz('a', b, c);      // a tem b (esq) e c (dir)

        // Raiz da árvore (genérica, representa apenas o topo)
        No root = Arvore.criaRaiz('-', a, f);   // root tem a (esq) e f (dir)

        System.out.println("Percurso pré-ordem:");
        preOrdem(root);
    }

    static void preOrdem(No n) {
        if (n == null) return;
        System.out.print(n.info + " ");
        preOrdem(n.esquerda);
        preOrdem(n.direita);
    }
}