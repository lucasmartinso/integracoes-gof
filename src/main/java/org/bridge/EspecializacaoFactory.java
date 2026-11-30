package org.bridge;

public class EspecializacaoFactory {

    public static Especializacao obterEspecializacao(String tipo) {
        Class classe = null;
        Object objeto = null;

        try {
            classe = Class.forName("org.bridge." + tipo);
            objeto = classe.getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new IllegalArgumentException("Especializacao Inexistente");
        }

        if(!(objeto instanceof Especializacao)) {
            throw new IllegalArgumentException("Especializacao Invalida");
        }

        return (Especializacao) objeto;
    }
}