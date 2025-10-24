package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerShippingAddressPopulatorDiffblueTest {
  /**
   * Test {@link PersistableCustomerShippingAddressPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableCustomerShippingAddressPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.customer.Customer PersistableCustomerShippingAddressPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableCustomerShippingAddressPopulator().createTarget());
  }

  /**
   * Test new {@link PersistableCustomerShippingAddressPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * PersistableCustomerShippingAddressPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableCustomerShippingAddressPopulator.<init>()"})
  public void testNewPersistableCustomerShippingAddressPopulator() {
    // Arrange, Act and Assert
    assertNull(new PersistableCustomerShippingAddressPopulator().getLocale());
  }
}
