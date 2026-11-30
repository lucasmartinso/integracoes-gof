import org.bridge.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CargoFactoryTest {
    @Test
    void deveRetornarGeneralista() {
        assertTrue(CargoFactory.obterCargo("Generalista", "Graduacao", 5000.0f) instanceof Generalista);
    }

    @Test
    void deveRetornarSalarioGeneralistaComGraduacao() {
        Cargo cargo = CargoFactory.obterCargo("Generalista", "Graduacao", 5000.0f);
        assertEquals(7000.0f, cargo.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioEspecialistaComResidencia() {
        Cargo cargo = CargoFactory.obterCargo("Especialista", "Residencia", 10000.0f);
        assertEquals(21000.0f, cargo.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioEspecialistaComEnsinoMedio() {
        Cargo cargo = CargoFactory.obterCargo("Especialista", "EnsinoMedio", 10000.0f);
        assertEquals(10000.0f, cargo.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioAcademico() {
        Cargo cargo = CargoFactory.obterCargo("Academico", "Residencia", 1000.0f);
        assertEquals(0.0f, cargo.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarExcecaoParaCargoInexistente() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CargoFactory.obterCargo("Enfermeiro", "Graduacao", 5000.0f));
        assertEquals("Cargo Inexistente", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaCargoComEspecializacaoInexistente() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> CargoFactory.obterCargo("Generalista", "Doutorado", 5000.0f));
        assertEquals("Especializacao Inexistente", e.getMessage());
    }
}