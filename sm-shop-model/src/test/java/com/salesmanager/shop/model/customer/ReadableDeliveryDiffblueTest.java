package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableDeliveryDiffblueTest {
  /**
   * Test new {@link ReadableDelivery} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableDelivery}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableDelivery.<init>()"})
  public void testNewReadableDelivery() {
    // Arrange and Act
    ReadableDelivery actualReadableDelivery = new ReadableDelivery();

    // Assert
    assertNull(actualReadableDelivery.getCountryName());
    assertNull(actualReadableDelivery.getProvinceName());
    assertNull(actualReadableDelivery.getAddress());
    assertNull(actualReadableDelivery.getBilstateOther());
    assertNull(actualReadableDelivery.getCity());
    assertNull(actualReadableDelivery.getCompany());
    assertNull(actualReadableDelivery.getCountry());
    assertNull(actualReadableDelivery.getFirstName());
    assertNull(actualReadableDelivery.getLastName());
    assertNull(actualReadableDelivery.getLatitude());
    assertNull(actualReadableDelivery.getLongitude());
    assertNull(actualReadableDelivery.getPhone());
    assertNull(actualReadableDelivery.getStateProvince());
    assertNull(actualReadableDelivery.getZone());
    assertNull(actualReadableDelivery.getCountryCode());
    assertNull(actualReadableDelivery.getPostalCode());
    assertFalse(actualReadableDelivery.isBillingAddress());
  }
}
