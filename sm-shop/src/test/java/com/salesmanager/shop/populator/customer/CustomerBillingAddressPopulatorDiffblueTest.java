package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.address.Address;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerBillingAddressPopulatorDiffblueTest {
  /**
   * Test {@link CustomerBillingAddressPopulator#createTarget()}.
   *
   * <p>Method under test: {@link CustomerBillingAddressPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Address CustomerBillingAddressPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange and Act
    Address actualCreateTargetResult = new CustomerBillingAddressPopulator().createTarget();

    // Assert
    assertNull(actualCreateTargetResult.getAddress());
    assertNull(actualCreateTargetResult.getBilstateOther());
    assertNull(actualCreateTargetResult.getCity());
    assertNull(actualCreateTargetResult.getCompany());
    assertNull(actualCreateTargetResult.getCountry());
    assertNull(actualCreateTargetResult.getFirstName());
    assertNull(actualCreateTargetResult.getLastName());
    assertNull(actualCreateTargetResult.getLatitude());
    assertNull(actualCreateTargetResult.getLongitude());
    assertNull(actualCreateTargetResult.getPhone());
    assertNull(actualCreateTargetResult.getStateProvince());
    assertNull(actualCreateTargetResult.getZone());
    assertNull(actualCreateTargetResult.getCountryCode());
    assertNull(actualCreateTargetResult.getPostalCode());
    assertFalse(actualCreateTargetResult.isBillingAddress());
  }

  /**
   * Test new {@link CustomerBillingAddressPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * CustomerBillingAddressPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerBillingAddressPopulator.<init>()"})
  public void testNewCustomerBillingAddressPopulator() {
    // Arrange, Act and Assert
    assertNull(new CustomerBillingAddressPopulator().getLocale());
  }
}
