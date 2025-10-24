package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptionValueDiffblueTest {
  /**
   * Test new {@link CustomerOptionValue} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link CustomerOptionValue}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerOptionValue.<init>()"})
  public void testNewCustomerOptionValue() {
    // Arrange, Act and Assert
    assertEquals(0L, new CustomerOptionValue().getId().longValue());
  }
}
