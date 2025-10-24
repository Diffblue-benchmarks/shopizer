package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductOptionValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductOptionValue}
   *   <li>{@link ProductOptionValue#setCode(String)}
   *   <li>{@link ProductOptionValue#setDefaultValue(boolean)}
   *   <li>{@link ProductOptionValue#setImage(String)}
   *   <li>{@link ProductOptionValue#setName(String)}
   *   <li>{@link ProductOptionValue#setSortOrder(int)}
   *   <li>{@link ProductOptionValue#getCode()}
   *   <li>{@link ProductOptionValue#getImage()}
   *   <li>{@link ProductOptionValue#getName()}
   *   <li>{@link ProductOptionValue#getSortOrder()}
   *   <li>{@link ProductOptionValue#isDefaultValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductOptionValue.<init>()",
    "String ProductOptionValue.getCode()",
    "String ProductOptionValue.getImage()",
    "String ProductOptionValue.getName()",
    "int ProductOptionValue.getSortOrder()",
    "boolean ProductOptionValue.isDefaultValue()",
    "void ProductOptionValue.setCode(String)",
    "void ProductOptionValue.setDefaultValue(boolean)",
    "void ProductOptionValue.setImage(String)",
    "void ProductOptionValue.setName(String)",
    "void ProductOptionValue.setSortOrder(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductOptionValue actualProductOptionValue = new ProductOptionValue();
    actualProductOptionValue.setCode("Code");
    actualProductOptionValue.setDefaultValue(true);
    actualProductOptionValue.setImage("Image");
    actualProductOptionValue.setName("Name");
    actualProductOptionValue.setSortOrder(1);
    String actualCode = actualProductOptionValue.getCode();
    String actualImage = actualProductOptionValue.getImage();
    String actualName = actualProductOptionValue.getName();
    int actualSortOrder = actualProductOptionValue.getSortOrder();
    boolean actualIsDefaultValueResult = actualProductOptionValue.isDefaultValue();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Image", actualImage);
    assertEquals("Name", actualName);
    assertEquals(0L, actualProductOptionValue.getId().longValue());
    assertEquals(1, actualSortOrder);
    assertTrue(actualIsDefaultValueResult);
  }
}
