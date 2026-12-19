package com.nyklundamade.pickulacka;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CislaTest {

    @Test
    public void parsuj_nepadaNaNeuplnemVstupu() {
        assertEquals(0.0, Cisla.parsuj(""), 0.0);
        assertEquals(0.0, Cisla.parsuj("."), 0.0);
        assertEquals(0.0, Cisla.parsuj(","), 0.0);
        assertEquals(1.5, Cisla.parsuj("1,5"), 0.0);
        assertEquals(2.0, Cisla.parsuj("2."), 0.0);
        assertEquals(0.5, Cisla.parsuj(".5"), 0.0);
    }

    @Test
    public void formatuj_bezVedeckeNotace() {
        assertEquals("10000000.0", Cisla.formatuj(1.0E7));
        assertEquals(false, Cisla.formatuj(1.0E13 / 0.0254).contains("E"));
        assertEquals("0.0", Cisla.formatuj(0.0001));
        assertEquals("1.234568", Cisla.formatuj(1.2345678));
        assertEquals("3.0", Cisla.formatuj(3));
    }
}
