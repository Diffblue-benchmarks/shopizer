package com.salesmanager.shop.model.tax;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class TaxClassEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link TaxClassEntity}
   *   <li>{@link TaxClassEntity#setCode(String)}
   *   <li>{@link TaxClassEntity#setName(String)}
   *   <li>{@link TaxClassEntity#setStore(String)}
   *   <li>{@link TaxClassEntity#getCode()}
   *   <li>{@link TaxClassEntity#getName()}
   *   <li>{@link TaxClassEntity#getStore()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void TaxClassEntity.<init>()",
    "String TaxClassEntity.getCode()",
    "String TaxClassEntity.getName()",
    "String TaxClassEntity.getStore()",
    "void TaxClassEntity.setCode(String)",
    "void TaxClassEntity.setName(String)",
    "void TaxClassEntity.setStore(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    TaxClassEntity actualTaxClassEntity = new TaxClassEntity();
    actualTaxClassEntity.setCode("Code");
    actualTaxClassEntity.setName("Name");
    actualTaxClassEntity.setStore("Store");
    String actualCode = actualTaxClassEntity.getCode();
    String actualName = actualTaxClassEntity.getName();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Name", actualName);
    assertEquals("Store", actualTaxClassEntity.getStore());
    assertEquals(0L, actualTaxClassEntity.getId().longValue());
  }
}
