package com.salesmanager.shop.model.catalog.product.variation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductVariationEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductVariationEntity}
   *   <li>{@link ProductVariationEntity#setCode(String)}
   *   <li>{@link ProductVariationEntity#setDate(String)}
   *   <li>{@link ProductVariationEntity#setDefaultValue(boolean)}
   *   <li>{@link ProductVariationEntity#setSortOrder(int)}
   *   <li>{@link ProductVariationEntity#getCode()}
   *   <li>{@link ProductVariationEntity#getDate()}
   *   <li>{@link ProductVariationEntity#getSortOrder()}
   *   <li>{@link ProductVariationEntity#isDefaultValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductVariationEntity.<init>()",
    "String ProductVariationEntity.getCode()",
    "String ProductVariationEntity.getDate()",
    "int ProductVariationEntity.getSortOrder()",
    "boolean ProductVariationEntity.isDefaultValue()",
    "void ProductVariationEntity.setCode(String)",
    "void ProductVariationEntity.setDate(String)",
    "void ProductVariationEntity.setDefaultValue(boolean)",
    "void ProductVariationEntity.setSortOrder(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductVariationEntity actualProductVariationEntity = new ProductVariationEntity();
    actualProductVariationEntity.setCode("Code");
    actualProductVariationEntity.setDate("2020-03-01");
    actualProductVariationEntity.setDefaultValue(true);
    actualProductVariationEntity.setSortOrder(1);
    String actualCode = actualProductVariationEntity.getCode();
    String actualDate = actualProductVariationEntity.getDate();
    int actualSortOrder = actualProductVariationEntity.getSortOrder();
    boolean actualIsDefaultValueResult = actualProductVariationEntity.isDefaultValue();

    // Assert
    assertEquals("2020-03-01", actualDate);
    assertEquals("Code", actualCode);
    assertEquals(0L, actualProductVariationEntity.getId().longValue());
    assertEquals(1, actualSortOrder);
    assertTrue(actualIsDefaultValueResult);
  }
}
