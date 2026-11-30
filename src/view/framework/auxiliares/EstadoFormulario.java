package view.framework.auxiliares;

public enum EstadoFormulario {

    VISUALIZACAO(1),
    EM_EDICAO(2);

    private final int numero;

    EstadoFormulario(int numero){
        if(numero <= 0 || numero > 2){
            throw new IllegalArgumentException("Tipo de operação deve ser 1 (crédito) ou 2 (débito).");
        }
        this.numero = numero;
    }

    public int getNumero() {
        return this.numero;
    }

    public static EstadoFormulario intParaEnum(int numero) {
        EstadoFormulario[] estadosEnum = values();
        for (EstadoFormulario estadoEnum : estadosEnum) {
            if (numero == estadoEnum.getNumero()) {
                return estadoEnum;
            }
        }
        throw new IllegalArgumentException("Estado do formulário inexistente: " + numero);
    }

}
