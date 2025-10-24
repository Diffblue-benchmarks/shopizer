package com.salesmanager.core.model.tax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class TaxConfigurationDiffblueTest {
  /**
   * Test {@link TaxConfiguration#toJSONString()}.
   *
   * <p>Method under test: {@link TaxConfiguration#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.lang.String TaxConfiguration.toJSONString()"})
  public void testToJSONString() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"taxBasisCalculation\":\"SHIPPINGADDRESS\"}", new TaxConfiguration().toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link TaxConfiguration#setCollectTaxIfDifferentCountryOfStoreCountry(boolean)}
   *   <li>{@link TaxConfiguration#setCollectTaxIfDifferentProvinceOfStoreCountry(boolean)}
   *   <li>{@link TaxConfiguration#setTaxBasisCalculation(TaxBasisCalculation)}
   *   <li>{@link TaxConfiguration#getTaxBasisCalculation()}
   *   <li>{@link TaxConfiguration#isCollectTaxIfDifferentCountryOfStoreCountry()}
   *   <li>{@link TaxConfiguration#isCollectTaxIfDifferentProvinceOfStoreCountry()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "TaxBasisCalculation TaxConfiguration.getTaxBasisCalculation()",
    "boolean TaxConfiguration.isCollectTaxIfDifferentCountryOfStoreCountry()",
    "boolean TaxConfiguration.isCollectTaxIfDifferentProvinceOfStoreCountry()",
    "void TaxConfiguration.setCollectTaxIfDifferentCountryOfStoreCountry(boolean)",
    "void TaxConfiguration.setCollectTaxIfDifferentProvinceOfStoreCountry(boolean)",
    "void TaxConfiguration.setTaxBasisCalculation(TaxBasisCalculation)"
  })
  public void testGettersAndSetters() {
    // Arrange
    TaxConfiguration taxConfiguration = new TaxConfiguration();

    // Act
    taxConfiguration.setCollectTaxIfDifferentCountryOfStoreCountry(true);
    taxConfiguration.setCollectTaxIfDifferentProvinceOfStoreCountry(true);
    taxConfiguration.setTaxBasisCalculation(TaxBasisCalculation.STOREADDRESS);
    TaxBasisCalculation actualTaxBasisCalculation = taxConfiguration.getTaxBasisCalculation();
    boolean actualIsCollectTaxIfDifferentCountryOfStoreCountryResult =
        taxConfiguration.isCollectTaxIfDifferentCountryOfStoreCountry();

    // Assert
    assertEquals(TaxBasisCalculation.STOREADDRESS, actualTaxBasisCalculation);
    assertTrue(actualIsCollectTaxIfDifferentCountryOfStoreCountryResult);
    assertTrue(taxConfiguration.isCollectTaxIfDifferentProvinceOfStoreCountry());
  }

  /**
   * Test new {@link TaxConfiguration} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link TaxConfiguration}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TaxConfiguration.<init>()"})
  public void testNewTaxConfiguration() {
    // Arrange and Act
    TaxConfiguration actualTaxConfiguration = new TaxConfiguration();

    // Assert
    assertEquals(
        TaxBasisCalculation.SHIPPINGADDRESS, actualTaxConfiguration.getTaxBasisCalculation());
    assertFalse(actualTaxConfiguration.isCollectTaxIfDifferentCountryOfStoreCountry());
    assertTrue(actualTaxConfiguration.isCollectTaxIfDifferentProvinceOfStoreCountry());
  }
}
