package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class DeliveryEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link DeliveryEntity}
   *   <li>{@link DeliveryEntity#setCountryName(String)}
   *   <li>{@link DeliveryEntity#setProvinceName(String)}
   *   <li>{@link DeliveryEntity#getCountryName()}
   *   <li>{@link DeliveryEntity#getProvinceName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void DeliveryEntity.<init>()",
    "String DeliveryEntity.getCountryName()",
    "String DeliveryEntity.getProvinceName()",
    "void DeliveryEntity.setCountryName(String)",
    "void DeliveryEntity.setProvinceName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    DeliveryEntity actualDeliveryEntity = new DeliveryEntity();
    actualDeliveryEntity.setCountryName("GB");
    actualDeliveryEntity.setProvinceName("Province Name");
    String actualCountryName = actualDeliveryEntity.getCountryName();

    // Assert
    assertEquals("GB", actualCountryName);
    assertEquals("Province Name", actualDeliveryEntity.getProvinceName());
    assertNull(actualDeliveryEntity.getAddress());
    assertNull(actualDeliveryEntity.getBilstateOther());
    assertNull(actualDeliveryEntity.getCity());
    assertNull(actualDeliveryEntity.getCompany());
    assertNull(actualDeliveryEntity.getCountry());
    assertNull(actualDeliveryEntity.getFirstName());
    assertNull(actualDeliveryEntity.getLastName());
    assertNull(actualDeliveryEntity.getLatitude());
    assertNull(actualDeliveryEntity.getLongitude());
    assertNull(actualDeliveryEntity.getPhone());
    assertNull(actualDeliveryEntity.getStateProvince());
    assertNull(actualDeliveryEntity.getZone());
    assertNull(actualDeliveryEntity.getCountryCode());
    assertNull(actualDeliveryEntity.getPostalCode());
    assertFalse(actualDeliveryEntity.isBillingAddress());
  }
}
