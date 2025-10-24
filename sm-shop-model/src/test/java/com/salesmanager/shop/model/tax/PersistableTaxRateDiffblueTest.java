package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableTaxRateDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableTaxRate}
   *   <li>{@link PersistableTaxRate#setCountry(String)}
   *   <li>{@link PersistableTaxRate#setDescriptions(List)}
   *   <li>{@link PersistableTaxRate#setRate(BigDecimal)}
   *   <li>{@link PersistableTaxRate#setStore(String)}
   *   <li>{@link PersistableTaxRate#setTaxClass(String)}
   *   <li>{@link PersistableTaxRate#setZone(String)}
   *   <li>{@link PersistableTaxRate#getCountry()}
   *   <li>{@link PersistableTaxRate#getDescriptions()}
   *   <li>{@link PersistableTaxRate#getRate()}
   *   <li>{@link PersistableTaxRate#getStore()}
   *   <li>{@link PersistableTaxRate#getTaxClass()}
   *   <li>{@link PersistableTaxRate#getZone()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableTaxRate.<init>()",
    "String PersistableTaxRate.getCountry()",
    "List PersistableTaxRate.getDescriptions()",
    "BigDecimal PersistableTaxRate.getRate()",
    "String PersistableTaxRate.getStore()",
    "String PersistableTaxRate.getTaxClass()",
    "String PersistableTaxRate.getZone()",
    "void PersistableTaxRate.setCountry(String)",
    "void PersistableTaxRate.setDescriptions(List)",
    "void PersistableTaxRate.setRate(BigDecimal)",
    "void PersistableTaxRate.setStore(String)",
    "void PersistableTaxRate.setTaxClass(String)",
    "void PersistableTaxRate.setZone(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableTaxRate actualPersistableTaxRate = new PersistableTaxRate();
    actualPersistableTaxRate.setCountry("GB");
    ArrayList<TaxRateDescription> descriptions = new ArrayList<>();
    actualPersistableTaxRate.setDescriptions(descriptions);
    BigDecimal rate = new BigDecimal("2.3");
    actualPersistableTaxRate.setRate(rate);
    actualPersistableTaxRate.setStore("Store");
    actualPersistableTaxRate.setTaxClass("Tax Class");
    actualPersistableTaxRate.setZone("Zone");
    String actualCountry = actualPersistableTaxRate.getCountry();
    List<TaxRateDescription> actualDescriptions = actualPersistableTaxRate.getDescriptions();
    BigDecimal actualRate = actualPersistableTaxRate.getRate();
    String actualStore = actualPersistableTaxRate.getStore();
    String actualTaxClass = actualPersistableTaxRate.getTaxClass();

    // Assert
    assertEquals("GB", actualCountry);
    assertEquals("Store", actualStore);
    assertEquals("Tax Class", actualTaxClass);
    assertEquals("Zone", actualPersistableTaxRate.getZone());
    assertNull(actualPersistableTaxRate.getCode());
    assertEquals(0, actualPersistableTaxRate.getPriority());
    assertEquals(0L, actualPersistableTaxRate.getId().longValue());
    assertTrue(actualDescriptions.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualRate);
    assertSame(rate, actualRate);
    assertSame(descriptions, actualDescriptions);
  }
}
