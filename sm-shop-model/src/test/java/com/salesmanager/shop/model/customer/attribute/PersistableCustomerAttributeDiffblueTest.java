package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCustomerAttribute}
   *   <li>{@link PersistableCustomerAttribute#setCustomerOption(CustomerOption)}
   *   <li>{@link PersistableCustomerAttribute#setCustomerOptionValue(CustomerOptionValue)}
   *   <li>{@link PersistableCustomerAttribute#getCustomerOption()}
   *   <li>{@link PersistableCustomerAttribute#getCustomerOptionValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCustomerAttribute.<init>()",
    "CustomerOption PersistableCustomerAttribute.getCustomerOption()",
    "CustomerOptionValue PersistableCustomerAttribute.getCustomerOptionValue()",
    "void PersistableCustomerAttribute.setCustomerOption(CustomerOption)",
    "void PersistableCustomerAttribute.setCustomerOptionValue(CustomerOptionValue)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCustomerAttribute actualPersistableCustomerAttribute =
        new PersistableCustomerAttribute();
    CustomerOption customerOption = new CustomerOption();
    actualPersistableCustomerAttribute.setCustomerOption(customerOption);
    CustomerOptionValue customerOptionValue = new CustomerOptionValue();
    actualPersistableCustomerAttribute.setCustomerOptionValue(customerOptionValue);
    CustomerOption actualCustomerOption = actualPersistableCustomerAttribute.getCustomerOption();
    CustomerOptionValue actualCustomerOptionValue =
        actualPersistableCustomerAttribute.getCustomerOptionValue();

    // Assert
    assertNull(actualPersistableCustomerAttribute.getTextValue());
    assertEquals(0L, actualPersistableCustomerAttribute.getId().longValue());
    assertEquals(0L, actualCustomerOption.getId().longValue());
    assertEquals(0L, actualCustomerOptionValue.getId().longValue());
    assertSame(customerOption, actualCustomerOption);
    assertSame(customerOptionValue, actualCustomerOptionValue);
  }
}
