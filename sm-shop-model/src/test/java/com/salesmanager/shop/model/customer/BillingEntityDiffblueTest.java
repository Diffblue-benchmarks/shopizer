package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class BillingEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link BillingEntity}
   *   <li>{@link BillingEntity#setCountryName(String)}
   *   <li>{@link BillingEntity#setEmail(String)}
   *   <li>{@link BillingEntity#setProvinceName(String)}
   *   <li>{@link BillingEntity#getCountryName()}
   *   <li>{@link BillingEntity#getEmail()}
   *   <li>{@link BillingEntity#getProvinceName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void BillingEntity.<init>()",
    "String BillingEntity.getCountryName()",
    "String BillingEntity.getEmail()",
    "String BillingEntity.getProvinceName()",
    "void BillingEntity.setCountryName(String)",
    "void BillingEntity.setEmail(String)",
    "void BillingEntity.setProvinceName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    BillingEntity actualBillingEntity = new BillingEntity();
    actualBillingEntity.setCountryName("GB");
    actualBillingEntity.setEmail("jane.doe@example.org");
    actualBillingEntity.setProvinceName("Province Name");
    String actualCountryName = actualBillingEntity.getCountryName();
    String actualEmail = actualBillingEntity.getEmail();

    // Assert
    assertEquals("GB", actualCountryName);
    assertEquals("Province Name", actualBillingEntity.getProvinceName());
    assertEquals("jane.doe@example.org", actualEmail);
    assertNull(actualBillingEntity.getAddress());
    assertNull(actualBillingEntity.getBilstateOther());
    assertNull(actualBillingEntity.getCity());
    assertNull(actualBillingEntity.getCompany());
    assertNull(actualBillingEntity.getCountry());
    assertNull(actualBillingEntity.getFirstName());
    assertNull(actualBillingEntity.getLastName());
    assertNull(actualBillingEntity.getLatitude());
    assertNull(actualBillingEntity.getLongitude());
    assertNull(actualBillingEntity.getPhone());
    assertNull(actualBillingEntity.getStateProvince());
    assertNull(actualBillingEntity.getZone());
    assertNull(actualBillingEntity.getCountryCode());
    assertNull(actualBillingEntity.getPostalCode());
    assertFalse(actualBillingEntity.isBillingAddress());
  }
}
