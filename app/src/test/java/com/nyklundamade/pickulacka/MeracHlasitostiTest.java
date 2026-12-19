package com.nyklundamade.pickulacka;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MeracHlasitostiTest {

    @Test
    public void ticho_jeNula() {
        assertEquals(0.0, MeracHlasitosti.naDecibely(0), 0.0);
        assertEquals(0.0, MeracHlasitosti.rms(new short[0], 0), 0.0);
    }

    @Test
    public void plnaUroven_odpovidaKalibraci() {
        // RMS na plné škále = 0 dBFS -> hodnota kalibrace
        assertEquals(MeracHlasitosti.KALIBRACE_DB, MeracHlasitosti.naDecibely(32768), 0.001);
        // o 20 dB níž = desetinová amplituda
        assertEquals(MeracHlasitosti.KALIBRACE_DB - 20, MeracHlasitosti.naDecibely(3276.8), 0.001);
    }

    @Test
    public void rms_konstantnihoSignalu() {
        short[] vzorky = {1000, -1000, 1000, -1000};
        assertEquals(1000.0, MeracHlasitosti.rms(vzorky, vzorky.length), 0.001);
    }
}
