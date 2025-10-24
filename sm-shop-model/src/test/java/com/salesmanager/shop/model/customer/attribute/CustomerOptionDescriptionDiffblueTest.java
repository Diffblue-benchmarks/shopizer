package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptionDescriptionDiffblueTest {
  /**
   * Test new {@link CustomerOptionDescription} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link CustomerOptionDescription}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerOptionDescription.<init>()"})
  public void testNewCustomerOptionDescription() {
    // Arrange and Act
    CustomerOptionDescription actualCustomerOptionDescription = new CustomerOptionDescription();

    // Assert
    assertNull(actualCustomerOptionDescription.getDescription());
    assertNull(actualCustomerOptionDescription.getFriendlyUrl());
    assertNull(actualCustomerOptionDescription.getHighlights());
    assertNull(actualCustomerOptionDescription.getKeyWords());
    assertNull(actualCustomerOptionDescription.getMetaDescription());
    assertNull(actualCustomerOptionDescription.getName());
    assertNull(actualCustomerOptionDescription.getTitle());
    assertNull(actualCustomerOptionDescription.getLanguage());
    assertEquals(0L, actualCustomerOptionDescription.getId().longValue());
  }
}
