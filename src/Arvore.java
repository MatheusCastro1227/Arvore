class Arvore {
    // Cria um nó raiz (de uma subárvore) e retorna seu endereço
    public static No criaRaiz(char info, No subEsquerda, No subDireita) {
        No raiz = new No(info, subEsquerda, subDireita);
        return raiz;
    }
}
