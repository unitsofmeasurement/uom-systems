/*
 * Units of Measurement Systems
 * Copyright (c) 2005-2026, Jean-Marie Dautelle, Werner Keil and others.
 *
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice,
 *    this list of conditions and the following disclaimer.
 *
 * 2. Redistributions in binary form must reproduce the above copyright notice, this list of conditions
 *    and the following disclaimer in the documentation and/or other materials provided with the distribution.
 *
 * 3. Neither the name of JSR-385, Units of Measurement nor the names of their contributors may be used to
 *    endorse or promote products derived from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED
 * AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE,
 * EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package systems.uom.ucum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static systems.uom.ucum.UCUM.*;

import javax.measure.Quantity;
import javax.measure.quantity.Temperature;

import org.junit.jupiter.api.Test;

import si.uom.SI;
import tech.units.indriya.function.RationalNumber;
import tech.units.indriya.quantity.Quantities;

public class ConverterTest {

  @Test
  public void testKelvinToFahrenheit() {
    Quantity<Temperature> sut = Quantities.getQuantity(273.15d, KELVIN).to(FAHRENHEIT);
    assertNotNull(sut);
    assertEquals(FAHRENHEIT, sut.getUnit());
    assertEquals(32, sut.getValue());
  }
  
  @Test
  public void testKelvinToCelsius() {
    Quantity<Temperature> sut = Quantities.getQuantity(273.15d, KELVIN).to(CELSIUS);
    assertNotNull(sut);
    assertEquals(CELSIUS, sut.getUnit());
    assertEquals(0, sut.getValue());
  }
  
  @Test
  public void testKelvinToReaumur() {
    Quantity<Temperature> sut = Quantities.getQuantity(1d, KELVIN).to(REAUMUR);
    assertNotNull(sut);
    assertEquals(REAUMUR, sut.getUnit());
    assertEquals(RationalNumber.of(-217.72d), sut.getValue());
  }

  /** Definition values as in tables 5 to 17 of the UCUM specification. */
  @Test
  public void testDefinitionValues() {
    assertEquals(100d, KAYSER.getConverterTo(SI.RECIPROCAL_METRE).convert(1d), 1e-9);
    assertEquals(1e4, PHOT.getConverterTo(LUX).convert(1d), 1e-6);
    assertEquals(0.01, RAD.getConverterTo(GRAY).convert(1d), 1e-12);
    assertEquals(0.01, REM.getConverterTo(SIEVERT).convert(1d), 1e-12);
    assertEquals(1d, RAMDEN_LINK_US_SURVEY.getConverterTo(FOOT_US_SURVEY).convert(1d), 1e-12);
    assertEquals(745.69987, HORSEPOWER.getConverterTo(WATT).convert(1d), 1e-5);
  }
}
