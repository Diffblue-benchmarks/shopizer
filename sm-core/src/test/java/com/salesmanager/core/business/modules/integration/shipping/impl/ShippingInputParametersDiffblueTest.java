package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShippingInputParametersDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ShippingInputParameters}
   *   <li>{@link ShippingInputParameters#setCountry(String)}
   *   <li>{@link ShippingInputParameters#setDistance(long)}
   *   <li>{@link ShippingInputParameters#setModuleName(String)}
   *   <li>{@link ShippingInputParameters#setPrice(int)}
   *   <li>{@link ShippingInputParameters#setPriceQuote(String)}
   *   <li>{@link ShippingInputParameters#setProvince(String)}
   *   <li>{@link ShippingInputParameters#setSize(long)}
   *   <li>{@link ShippingInputParameters#setVolume(long)}
   *   <li>{@link ShippingInputParameters#setWeight(long)}
   *   <li>{@link ShippingInputParameters#toString()}
   *   <li>{@link ShippingInputParameters#getCountry()}
   *   <li>{@link ShippingInputParameters#getDistance()}
   *   <li>{@link ShippingInputParameters#getModuleName()}
   *   <li>{@link ShippingInputParameters#getPrice()}
   *   <li>{@link ShippingInputParameters#getPriceQuote()}
   *   <li>{@link ShippingInputParameters#getProvince()}
   *   <li>{@link ShippingInputParameters#getSize()}
   *   <li>{@link ShippingInputParameters#getVolume()}
   *   <li>{@link ShippingInputParameters#getWeight()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ShippingInputParameters.<init>()",
    "String ShippingInputParameters.getCountry()",
    "long ShippingInputParameters.getDistance()",
    "String ShippingInputParameters.getModuleName()",
    "int ShippingInputParameters.getPrice()",
    "String ShippingInputParameters.getPriceQuote()",
    "String ShippingInputParameters.getProvince()",
    "long ShippingInputParameters.getSize()",
    "long ShippingInputParameters.getVolume()",
    "long ShippingInputParameters.getWeight()",
    "void ShippingInputParameters.setCountry(String)",
    "void ShippingInputParameters.setDistance(long)",
    "void ShippingInputParameters.setModuleName(String)",
    "void ShippingInputParameters.setPrice(int)",
    "void ShippingInputParameters.setPriceQuote(String)",
    "void ShippingInputParameters.setProvince(String)",
    "void ShippingInputParameters.setSize(long)",
    "void ShippingInputParameters.setVolume(long)",
    "void ShippingInputParameters.setWeight(long)",
    "String ShippingInputParameters.toString()"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ShippingInputParameters actualShippingInputParameters = new ShippingInputParameters();
    actualShippingInputParameters.setCountry("GB");
    actualShippingInputParameters.setDistance(1L);
    actualShippingInputParameters.setModuleName("Module Name");
    actualShippingInputParameters.setPrice(1);
    actualShippingInputParameters.setPriceQuote("Price Quote");
    actualShippingInputParameters.setProvince("Province");
    actualShippingInputParameters.setSize(3L);
    actualShippingInputParameters.setVolume(1L);
    actualShippingInputParameters.setWeight(1L);
    String actualToStringResult = actualShippingInputParameters.toString();
    String actualCountry = actualShippingInputParameters.getCountry();
    long actualDistance = actualShippingInputParameters.getDistance();
    String actualModuleName = actualShippingInputParameters.getModuleName();
    int actualPrice = actualShippingInputParameters.getPrice();
    String actualPriceQuote = actualShippingInputParameters.getPriceQuote();
    String actualProvince = actualShippingInputParameters.getProvince();
    long actualSize = actualShippingInputParameters.getSize();
    long actualVolume = actualShippingInputParameters.getVolume();

    // Assert
    assertEquals(
        " weight : 1 volume : 1 size : 3 distance : 1 province : Province price : 1 country : GB",
        actualToStringResult);
    assertEquals("GB", actualCountry);
    assertEquals("Module Name", actualModuleName);
    assertEquals("Price Quote", actualPriceQuote);
    assertEquals("Province", actualProvince);
    assertEquals(1, actualPrice);
    assertEquals(1L, actualDistance);
    assertEquals(1L, actualVolume);
    assertEquals(1L, actualShippingInputParameters.getWeight());
    assertEquals(3L, actualSize);
  }
}
