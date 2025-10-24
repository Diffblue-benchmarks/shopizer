package com.salesmanager.shop.model.catalog.product.attribute.optionset;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductOptionSetEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductOptionSetEntity}
   *   <li>{@link ProductOptionSetEntity#setCode(String)}
   *   <li>{@link ProductOptionSetEntity#setId(Long)}
   *   <li>{@link ProductOptionSetEntity#setReadOnly(boolean)}
   *   <li>{@link ProductOptionSetEntity#getCode()}
   *   <li>{@link ProductOptionSetEntity#getId()}
   *   <li>{@link ProductOptionSetEntity#isReadOnly()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductOptionSetEntity.<init>()",
    "String ProductOptionSetEntity.getCode()",
    "Long ProductOptionSetEntity.getId()",
    "boolean ProductOptionSetEntity.isReadOnly()",
    "void ProductOptionSetEntity.setCode(String)",
    "void ProductOptionSetEntity.setId(Long)",
    "void ProductOptionSetEntity.setReadOnly(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductOptionSetEntity actualProductOptionSetEntity = new ProductOptionSetEntity();
    actualProductOptionSetEntity.setCode("Code");
    actualProductOptionSetEntity.setId(1L);
    actualProductOptionSetEntity.setReadOnly(true);
    String actualCode = actualProductOptionSetEntity.getCode();
    Long actualId = actualProductOptionSetEntity.getId();
    boolean actualIsReadOnlyResult = actualProductOptionSetEntity.isReadOnly();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(1L, actualId.longValue());
    assertTrue(actualIsReadOnlyResult);
  }
}
