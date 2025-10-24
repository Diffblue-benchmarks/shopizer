package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableTaxRateDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableTaxRate}
   *   <li>{@link ReadableTaxRate#setCountry(String)}
   *   <li>{@link ReadableTaxRate#setDescription(ReadableTaxRateDescription)}
   *   <li>{@link ReadableTaxRate#setRate(String)}
   *   <li>{@link ReadableTaxRate#setStore(String)}
   *   <li>{@link ReadableTaxRate#setTaxClass(ReadableTaxClass)}
   *   <li>{@link ReadableTaxRate#setZone(String)}
   *   <li>{@link ReadableTaxRate#getCountry()}
   *   <li>{@link ReadableTaxRate#getDescription()}
   *   <li>{@link ReadableTaxRate#getRate()}
   *   <li>{@link ReadableTaxRate#getStore()}
   *   <li>{@link ReadableTaxRate#getTaxClass()}
   *   <li>{@link ReadableTaxRate#getZone()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableTaxRate.<init>()",
    "String ReadableTaxRate.getCountry()",
    "ReadableTaxRateDescription ReadableTaxRate.getDescription()",
    "String ReadableTaxRate.getRate()",
    "String ReadableTaxRate.getStore()",
    "ReadableTaxClass ReadableTaxRate.getTaxClass()",
    "String ReadableTaxRate.getZone()",
    "void ReadableTaxRate.setCountry(String)",
    "void ReadableTaxRate.setDescription(ReadableTaxRateDescription)",
    "void ReadableTaxRate.setRate(String)",
    "void ReadableTaxRate.setStore(String)",
    "void ReadableTaxRate.setTaxClass(ReadableTaxClass)",
    "void ReadableTaxRate.setZone(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableTaxRate actualReadableTaxRate = new ReadableTaxRate();
    actualReadableTaxRate.setCountry("GB");
    ReadableTaxRateDescription description = new ReadableTaxRateDescription();
    actualReadableTaxRate.setDescription(description);
    actualReadableTaxRate.setRate("Rate");
    actualReadableTaxRate.setStore("Store");
    ReadableTaxClass taxClass = new ReadableTaxClass();
    actualReadableTaxRate.setTaxClass(taxClass);
    actualReadableTaxRate.setZone("Zone");
    String actualCountry = actualReadableTaxRate.getCountry();
    ReadableTaxRateDescription actualDescription = actualReadableTaxRate.getDescription();
    String actualRate = actualReadableTaxRate.getRate();
    String actualStore = actualReadableTaxRate.getStore();
    ReadableTaxClass actualTaxClass = actualReadableTaxRate.getTaxClass();

    // Assert
    assertEquals("GB", actualCountry);
    assertEquals("Rate", actualRate);
    assertEquals("Store", actualStore);
    assertEquals("Zone", actualReadableTaxRate.getZone());
    assertNull(actualReadableTaxRate.getCode());
    assertEquals(0, actualReadableTaxRate.getPriority());
    assertEquals(0L, actualReadableTaxRate.getId().longValue());
    assertSame(taxClass, actualTaxClass);
    assertSame(description, actualDescription);
  }
}
