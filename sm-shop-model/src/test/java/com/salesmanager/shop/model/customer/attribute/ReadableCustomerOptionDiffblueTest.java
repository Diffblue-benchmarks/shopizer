package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerOptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCustomerOption}
   *   <li>{@link ReadableCustomerOption#setDescription(CustomerOptionDescription)}
   *   <li>{@link ReadableCustomerOption#getDescription()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCustomerOption.<init>()",
    "CustomerOptionDescription ReadableCustomerOption.getDescription()",
    "void ReadableCustomerOption.setDescription(CustomerOptionDescription)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCustomerOption actualReadableCustomerOption = new ReadableCustomerOption();
    CustomerOptionDescription description = new CustomerOptionDescription();
    actualReadableCustomerOption.setDescription(description);
    CustomerOptionDescription actualDescription = actualReadableCustomerOption.getDescription();

    // Assert
    assertNull(actualReadableCustomerOption.getCode());
    assertNull(actualReadableCustomerOption.getType());
    assertEquals(0, actualReadableCustomerOption.getOrder());
    assertEquals(0L, actualReadableCustomerOption.getId().longValue());
    assertSame(description, actualDescription);
  }
}
