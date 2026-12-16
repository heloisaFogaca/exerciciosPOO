import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ExerciciosTest {

    private static final double DELTA = 0.0001;

    @Test
    public void aguaFerveEm212Fahrenheit() {
        assertEquals(212, Temperatura.paraFahrenheit(100), DELTA);
    }

    @Test
    public void zeroCelsiusEm273Kelvin() {
        assertEquals(273.15, Temperatura.paraKelvin(0), DELTA);
    }

    @Test
    public void conversaoParaReaumur() {
        assertEquals(80, Temperatura.paraReaumur(100), DELTA);
    }

    @Test
    public void conversaoParaRankine() {
        assertEquals(671.67, Temperatura.paraRankine(100), DELTA);
    }

    @Test
    public void menos40EIgualEmCelsiusEFahrenheit() {
        assertEquals(-40, Temperatura.paraFahrenheit(-40), DELTA);
    }

    @Test
    public void volumeDeUmCilindro() {
        // raio 1 e altura 1 => π
        assertEquals(Math.PI, Volume.volumeCilindro(1, 1), DELTA);
        // raio 2 e altura 10 => 40π
        assertEquals(40 * Math.PI, Volume.volumeCilindro(2, 10), DELTA);
    }

    @Test
    public void mediaDeQuatroNotas() {
        assertEquals(7.5, MediaMat.media(6, 7, 8, 9), DELTA);
    }

    @Test
    public void mediaSemNotasEZero() {
        assertEquals(0, MediaMat.media(), DELTA);
    }
}
