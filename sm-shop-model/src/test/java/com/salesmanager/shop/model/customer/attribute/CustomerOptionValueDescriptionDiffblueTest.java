package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptionValueDescriptionDiffblueTest {
  /**
   * Test new {@link CustomerOptionValueDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * CustomerOptionValueDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerOptionValueDescription.<init>()"})
  public void testNewCustomerOptionValueDescription() {
    // Arrange and Act
    CustomerOptionValueDescription actualCustomerOptionValueDescription =
        new CustomerOptionValueDescription();

    // Assert
    assertNull(actualCustomerOptionValueDescription.getDescription());
    assertNull(actualCustomerOptionValueDescription.getFriendlyUrl());
    assertNull(actualCustomerOptionValueDescription.getHighlights());
    assertNull(actualCustomerOptionValueDescription.getKeyWords());
    assertNull(actualCustomerOptionValueDescription.getMetaDescription());
    assertNull(actualCustomerOptionValueDescription.getName());
    assertNull(actualCustomerOptionValueDescription.getTitle());
    assertNull(actualCustomerOptionValueDescription.getLanguage());
    assertEquals(0L, actualCustomerOptionValueDescription.getId().longValue());
  }
}
