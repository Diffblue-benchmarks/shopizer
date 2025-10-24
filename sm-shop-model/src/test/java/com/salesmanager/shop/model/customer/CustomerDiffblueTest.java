package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerDiffblueTest {
  /**
   * Test new {@link Customer} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link Customer}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Customer.<init>()"})
  public void testNewCustomer() {
    // Arrange, Act and Assert
    assertEquals(0L, new Customer().getId().longValue());
  }
}
