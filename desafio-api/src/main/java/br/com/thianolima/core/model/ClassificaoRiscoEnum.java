package br.com.thianolima.core.model;

public enum ClassificaoRiscoEnum {
    BAIXO(0, 399),
    MEDIO(400, 699),
    ALTO(700, Integer.MAX_VALUE);

    private final int minimo;
    private final int maximo;

    ClassificaoRiscoEnum(int minimo, int maximo) {
        this.minimo = minimo;
        this.maximo = maximo;
    }

    public boolean pertence(Integer score) {
        return score >= minimo && score <= maximo;
    }
}
