import org.bridge.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EspecializacaoFactoryTest {
    @Test
    void deveRetornarEnsinoMedio() {
        assertTrue(EspecializacaoFactory.obterEspecializacao("EnsinoMedio") instanceof EnsinoMedio);
    }

    @Test
    void deveRetornarGraduacao() {
        assertTrue(EspecializacaoFactory.obterEspecializacao("Graduacao") instanceof Graduacao);
    }

    @Test
    void deveRetornarResidencia() {
        assertTrue(EspecializacaoFactory.obterEspecializacao("Residencia") instanceof Residencia);
    }

    @Test
    void deveRetornarExcecaoParaEspecializacaoInexistente() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> EspecializacaoFactory.obterEspecializacao("Doutorado"));
        assertEquals("Especializacao Inexistente", e.getMessage());
    }

    @Test
    void deveRetornarExcecaoParaEspecializacaoInvalida() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> EspecializacaoFactory.obterEspecializacao("EspecializacaoFactory"));
        assertEquals("Especializacao Invalida", e.getMessage());
    }
}