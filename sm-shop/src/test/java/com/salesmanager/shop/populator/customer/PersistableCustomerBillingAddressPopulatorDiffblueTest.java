package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerBillingAddressPopulatorDiffblueTest {
  /**
   * Test {@link PersistableCustomerBillingAddressPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableCustomerBillingAddressPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.customer.Customer PersistableCustomerBillingAddressPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableCustomerBillingAddressPopulator().createTarget());
  }

  /**
   * Test new {@link PersistableCustomerBillingAddressPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * PersistableCustomerBillingAddressPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableCustomerBillingAddressPopulator.<init>()"})
  public void testNewPersistableCustomerBillingAddressPopulator() {
    // Arrange, Act and Assert
    assertNull(new PersistableCustomerBillingAddressPopulator().getLocale());
  }
}
