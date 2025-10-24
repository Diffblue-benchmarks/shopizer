package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerPopulatorDiffblueTest {
  /**
   * Test {@link ReadableCustomerPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableCustomerPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.customer.ReadableCustomer ReadableCustomerPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableCustomerPopulator().createTarget());
  }

  /**
   * Test new {@link ReadableCustomerPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableCustomerPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableCustomerPopulator.<init>()"})
  public void testNewReadableCustomerPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadableCustomerPopulator().getLocale());
  }
}
