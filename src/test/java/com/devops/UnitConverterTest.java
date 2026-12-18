package com.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UnitConverterTest {

    @Test
    public void testMeterToKm() {
        assertEquals(1.0, UnitConverter.meterToKm(1000), 0.001);
    }

    @Test
    public void testKmToMeter() {
        assertEquals(1000.0, UnitConverter.kmToMeter(1), 0.001);
    }

    @Test
    public void testKgToGram() {
        assertEquals(1000.0, UnitConverter.kgToGram(1), 0.001);
    }

    @Test
    public void testGramToKg() {
        assertEquals(1.0, UnitConverter.gramToKg(1000), 0.001);
    }
}