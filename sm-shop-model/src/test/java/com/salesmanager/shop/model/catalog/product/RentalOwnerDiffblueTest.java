package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.address.Address;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class RentalOwnerDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link RentalOwner}
   *   <li>{@link RentalOwner#setAddress(Address)}
   *   <li>{@link RentalOwner#setEmailAddress(String)}
   *   <li>{@link RentalOwner#setFirstName(String)}
   *   <li>{@link RentalOwner#setLastName(String)}
   *   <li>{@link RentalOwner#getAddress()}
   *   <li>{@link RentalOwner#getEmailAddress()}
   *   <li>{@link RentalOwner#getFirstName()}
   *   <li>{@link RentalOwner#getLastName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void RentalOwner.<init>()",
    "Address RentalOwner.getAddress()",
    "String RentalOwner.getEmailAddress()",
    "String RentalOwner.getFirstName()",
    "String RentalOwner.getLastName()",
    "void RentalOwner.setAddress(Address)",
    "void RentalOwner.setEmailAddress(String)",
    "void RentalOwner.setFirstName(String)",
    "void RentalOwner.setLastName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    RentalOwner actualRentalOwner = new RentalOwner();
    Address address = new Address();
    address.setAddress("42 Main St");
    address.setBillingAddress(true);
    address.setBilstateOther("Bilstate Other");
    address.setCity("Oxford");
    address.setCompany("Company");
    address.setCountry("GB");
    address.setCountryCode("GB");
    address.setFirstName("Jane");
    address.setLastName("Doe");
    address.setLatitude("Latitude");
    address.setLongitude("Longitude");
    address.setPhone("6625550144");
    address.setPostalCode("Postal Code");
    address.setStateProvince("MD");
    address.setZone("Zone");
    actualRentalOwner.setAddress(address);
    actualRentalOwner.setEmailAddress("42 Main St");
    actualRentalOwner.setFirstName("Jane");
    actualRentalOwner.setLastName("Doe");
    Address actualAddress = actualRentalOwner.getAddress();
    String actualEmailAddress = actualRentalOwner.getEmailAddress();
    String actualFirstName = actualRentalOwner.getFirstName();

    // Assert
    assertEquals("42 Main St", actualEmailAddress);
    assertEquals("Doe", actualRentalOwner.getLastName());
    assertEquals("Jane", actualFirstName);
    assertEquals(0L, actualRentalOwner.getId().longValue());
    assertSame(address, actualAddress);
  }
}
