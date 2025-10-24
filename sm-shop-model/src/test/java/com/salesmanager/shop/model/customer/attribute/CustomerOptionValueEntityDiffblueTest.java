package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptionValueEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerOptionValueEntity}
   *   <li>{@link CustomerOptionValueEntity#setCode(String)}
   *   <li>{@link CustomerOptionValueEntity#setOrder(int)}
   *   <li>{@link CustomerOptionValueEntity#getCode()}
   *   <li>{@link CustomerOptionValueEntity#getOrder()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerOptionValueEntity.<init>()",
    "String CustomerOptionValueEntity.getCode()",
    "int CustomerOptionValueEntity.getOrder()",
    "void CustomerOptionValueEntity.setCode(String)",
    "void CustomerOptionValueEntity.setOrder(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerOptionValueEntity actualCustomerOptionValueEntity = new CustomerOptionValueEntity();
    actualCustomerOptionValueEntity.setCode("Code");
    actualCustomerOptionValueEntity.setOrder(1);
    String actualCode = actualCustomerOptionValueEntity.getCode();
    int actualOrder = actualCustomerOptionValueEntity.getOrder();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals(0L, actualCustomerOptionValueEntity.getId().longValue());
    assertEquals(1, actualOrder);
  }
}
