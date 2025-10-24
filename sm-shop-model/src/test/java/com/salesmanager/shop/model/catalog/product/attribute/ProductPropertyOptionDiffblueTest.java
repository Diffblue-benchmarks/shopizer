package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductPropertyOptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductPropertyOption}
   *   <li>{@link ProductPropertyOption#setCode(String)}
   *   <li>{@link ProductPropertyOption#setReadOnly(boolean)}
   *   <li>{@link ProductPropertyOption#setType(String)}
   *   <li>{@link ProductPropertyOption#getCode()}
   *   <li>{@link ProductPropertyOption#getType()}
   *   <li>{@link ProductPropertyOption#isReadOnly()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPropertyOption.<init>()",
    "String ProductPropertyOption.getCode()",
    "String ProductPropertyOption.getType()",
    "boolean ProductPropertyOption.isReadOnly()",
    "void ProductPropertyOption.setCode(String)",
    "void ProductPropertyOption.setReadOnly(boolean)",
    "void ProductPropertyOption.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductPropertyOption actualProductPropertyOption = new ProductPropertyOption();
    actualProductPropertyOption.setCode("Code");
    actualProductPropertyOption.setReadOnly(true);
    actualProductPropertyOption.setType("Type");
    String actualCode = actualProductPropertyOption.getCode();
    String actualType = actualProductPropertyOption.getType();
    boolean actualIsReadOnlyResult = actualProductPropertyOption.isReadOnly();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Type", actualType);
    assertEquals(0L, actualProductPropertyOption.getId().longValue());
    assertTrue(actualIsReadOnlyResult);
  }
}
