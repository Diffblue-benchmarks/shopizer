package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableBillingDiffblueTest {
  /**
   * Test new {@link ReadableBilling} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableBilling}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableBilling.<init>()"})
  public void testNewReadableBilling() {
    // Arrange and Act
    ReadableBilling actualReadableBilling = new ReadableBilling();

    // Assert
    assertNull(actualReadableBilling.getCountryName());
    assertNull(actualReadableBilling.getEmail());
    assertNull(actualReadableBilling.getProvinceName());
    assertNull(actualReadableBilling.getAddress());
    assertNull(actualReadableBilling.getBilstateOther());
    assertNull(actualReadableBilling.getCity());
    assertNull(actualReadableBilling.getCompany());
    assertNull(actualReadableBilling.getCountry());
    assertNull(actualReadableBilling.getFirstName());
    assertNull(actualReadableBilling.getLastName());
    assertNull(actualReadableBilling.getLatitude());
    assertNull(actualReadableBilling.getLongitude());
    assertNull(actualReadableBilling.getPhone());
    assertNull(actualReadableBilling.getStateProvince());
    assertNull(actualReadableBilling.getZone());
    assertNull(actualReadableBilling.getCountryCode());
    assertNull(actualReadableBilling.getPostalCode());
    assertFalse(actualReadableBilling.isBillingAddress());
  }
}
