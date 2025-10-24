package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerOptionValueDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCustomerOptionValue}
   *   <li>{@link ReadableCustomerOptionValue#setDescription(CustomerOptionValueDescription)}
   *   <li>{@link ReadableCustomerOptionValue#getDescription()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCustomerOptionValue.<init>()",
    "CustomerOptionValueDescription ReadableCustomerOptionValue.getDescription()",
    "void ReadableCustomerOptionValue.setDescription(CustomerOptionValueDescription)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCustomerOptionValue actualReadableCustomerOptionValue =
        new ReadableCustomerOptionValue();
    CustomerOptionValueDescription description = new CustomerOptionValueDescription();
    actualReadableCustomerOptionValue.setDescription(description);
    CustomerOptionValueDescription actualDescription =
        actualReadableCustomerOptionValue.getDescription();

    // Assert
    assertNull(actualReadableCustomerOptionValue.getCode());
    assertEquals(0, actualReadableCustomerOptionValue.getOrder());
    assertEquals(0L, actualReadableCustomerOptionValue.getId().longValue());
    assertSame(description, actualDescription);
  }
}
