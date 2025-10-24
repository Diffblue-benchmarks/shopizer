package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class TaxRateEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link TaxRateEntity}
   *   <li>{@link TaxRateEntity#setCode(String)}
   *   <li>{@link TaxRateEntity#setPriority(int)}
   *   <li>{@link TaxRateEntity#getCode()}
   *   <li>{@link TaxRateEntity#getPriority()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void TaxRateEntity.<init>()",
    "String TaxRateEntity.getCode()",
    "int TaxRateEntity.getPriority()",
    "void TaxRateEntity.setCode(String)",
    "void TaxRateEntity.setPriority(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    TaxRateEntity actualTaxRateEntity = new TaxRateEntity();
    actualTaxRateEntity.setCode("Code");
    actualTaxRateEntity.setPriority(1);
    String actualCode = actualTaxRateEntity.getCode();
    int actualPriority = actualTaxRateEntity.getPriority();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(0L, actualTaxRateEntity.getId().longValue());
    assertEquals(1, actualPriority);
  }
}
