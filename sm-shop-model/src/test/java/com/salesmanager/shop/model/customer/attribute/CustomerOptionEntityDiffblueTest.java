package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptionEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerOptionEntity}
   *   <li>{@link CustomerOptionEntity#setCode(String)}
   *   <li>{@link CustomerOptionEntity#setOrder(int)}
   *   <li>{@link CustomerOptionEntity#setType(String)}
   *   <li>{@link CustomerOptionEntity#getCode()}
   *   <li>{@link CustomerOptionEntity#getOrder()}
   *   <li>{@link CustomerOptionEntity#getType()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerOptionEntity.<init>()",
    "String CustomerOptionEntity.getCode()",
    "int CustomerOptionEntity.getOrder()",
    "String CustomerOptionEntity.getType()",
    "void CustomerOptionEntity.setCode(String)",
    "void CustomerOptionEntity.setOrder(int)",
    "void CustomerOptionEntity.setType(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerOptionEntity actualCustomerOptionEntity = new CustomerOptionEntity();
    actualCustomerOptionEntity.setCode("Code");
    actualCustomerOptionEntity.setOrder(1);
    actualCustomerOptionEntity.setType("Type");
    String actualCode = actualCustomerOptionEntity.getCode();
    int actualOrder = actualCustomerOptionEntity.getOrder();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Type", actualCustomerOptionEntity.getType());
    assertEquals(0L, actualCustomerOptionEntity.getId().longValue());
    assertEquals(1, actualOrder);
  }
}
