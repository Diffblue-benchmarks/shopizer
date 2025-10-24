package com.salesmanager.shop.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptionDiffblueTest {
  /**
   * Test new {@link CustomerOption} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link CustomerOption}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerOption.<init>()"})
  public void testNewCustomerOption() {
    // Arrange, Act and Assert
    assertEquals(0L, new CustomerOption().getId().longValue());
  }
}
