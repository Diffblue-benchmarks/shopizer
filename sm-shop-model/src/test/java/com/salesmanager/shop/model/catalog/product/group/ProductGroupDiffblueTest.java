package com.salesmanager.shop.model.catalog.product.group;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductGroupDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductGroup}
   *   <li>{@link ProductGroup#setActive(boolean)}
   *   <li>{@link ProductGroup#setCode(String)}
   *   <li>{@link ProductGroup#setId(Long)}
   *   <li>{@link ProductGroup#getCode()}
   *   <li>{@link ProductGroup#getId()}
   *   <li>{@link ProductGroup#isActive()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductGroup.<init>()",
    "String ProductGroup.getCode()",
    "Long ProductGroup.getId()",
    "boolean ProductGroup.isActive()",
    "void ProductGroup.setActive(boolean)",
    "void ProductGroup.setCode(String)",
    "void ProductGroup.setId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductGroup actualProductGroup = new ProductGroup();
    actualProductGroup.setActive(true);
    actualProductGroup.setCode("Code");
    actualProductGroup.setId(1L);
    String actualCode = actualProductGroup.getCode();
    Long actualId = actualProductGroup.getId();
    boolean actualIsActiveResult = actualProductGroup.isActive();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(1L, actualId.longValue());
    assertTrue(actualIsActiveResult);
  }
}
