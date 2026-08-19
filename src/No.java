class No {
    char info;
    No esquerda;
    No direita;

    No(char info, No esquerda, No direita) {
        this.info = info;
        this.esquerda = esquerda;
        this.direita = direita;
    }
}