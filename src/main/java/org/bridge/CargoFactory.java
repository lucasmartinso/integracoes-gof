package org.bridge;

public class CargoFactory {

    public static Cargo obterCargo(String tipoCargo, String tipoEspecializacao, float salarioBase) {
        Class classe = null;
        Object objeto = null;

        try {
            classe = Class.forName("org.bridge." + tipoCargo);
            objeto = classe.getDeclaredConstructor(float.class).newInstance(salarioBase);
        } catch (Exception e) {
            throw new IllegalArgumentException("Cargo Inexistente");
        }

        if(!(objeto instanceof Cargo)) {
            throw new IllegalArgumentException("Cargo Invalido");
        }

        Cargo cargo = (Cargo) objeto;
        cargo.setEspecializacao(EspecializacaoFactory.obterEspecializacao(tipoEspecializacao));
        return cargo;
    }
}