package com.salesmanager.core.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AttributeCriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link AttributeCriteria}
   *   <li>{@link AttributeCriteria#setAttributeCode(String)}
   *   <li>{@link AttributeCriteria#setAttributeValue(String)}
   *   <li>{@link AttributeCriteria#getAttributeCode()}
   *   <li>{@link AttributeCriteria#getAttributeValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AttributeCriteria.<init>()",
    "String AttributeCriteria.getAttributeCode()",
    "String AttributeCriteria.getAttributeValue()",
    "void AttributeCriteria.setAttributeCode(String)",
    "void AttributeCriteria.setAttributeValue(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AttributeCriteria actualAttributeCriteria = new AttributeCriteria();
    actualAttributeCriteria.setAttributeCode("Attribute Code");
    actualAttributeCriteria.setAttributeValue("42");
    String actualAttributeCode = actualAttributeCriteria.getAttributeCode();

    // Assert
    assertEquals("42", actualAttributeCriteria.getAttributeValue());
    assertEquals("Attribute Code", actualAttributeCode);
  }
}
