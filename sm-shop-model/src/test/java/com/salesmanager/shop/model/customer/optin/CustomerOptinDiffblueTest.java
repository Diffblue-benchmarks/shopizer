package com.salesmanager.shop.model.customer.optin;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptinDiffblueTest {
  /**
   * Test new {@link CustomerOptin} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link CustomerOptin}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerOptin.<init>()"})
  public void testNewCustomerOptin() {
    // Arrange, Act and Assert
    assertEquals(0L, new CustomerOptin().getId().longValue());
  }
}
