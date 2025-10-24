package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerAttributeEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerAttributeEntity}
   *   <li>{@link CustomerAttributeEntity#setTextValue(String)}
   *   <li>{@link CustomerAttributeEntity#getTextValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerAttributeEntity.<init>()",
    "String CustomerAttributeEntity.getTextValue()",
    "void CustomerAttributeEntity.setTextValue(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerAttributeEntity actualCustomerAttributeEntity = new CustomerAttributeEntity();
    actualCustomerAttributeEntity.setTextValue("42");

    // Assert
    assertEquals("42", actualCustomerAttributeEntity.getTextValue());
    assertEquals(0L, actualCustomerAttributeEntity.getId().longValue());
  }
}
