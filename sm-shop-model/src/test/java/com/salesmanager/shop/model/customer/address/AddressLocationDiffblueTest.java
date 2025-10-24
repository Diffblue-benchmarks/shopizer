package com.salesmanager.shop.model.customer.address;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AddressLocationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link AddressLocation}
   *   <li>{@link AddressLocation#setCountryCode(String)}
   *   <li>{@link AddressLocation#setPostalCode(String)}
   *   <li>{@link AddressLocation#getCountryCode()}
   *   <li>{@link AddressLocation#getPostalCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AddressLocation.<init>()",
    "String AddressLocation.getCountryCode()",
    "String AddressLocation.getPostalCode()",
    "void AddressLocation.setCountryCode(String)",
    "void AddressLocation.setPostalCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AddressLocation actualAddressLocation = new AddressLocation();
    actualAddressLocation.setCountryCode("GB");
    actualAddressLocation.setPostalCode("Postal Code");
    String actualCountryCode = actualAddressLocation.getCountryCode();

    // Assert
    assertEquals("GB", actualCountryCode);
    assertEquals("Postal Code", actualAddressLocation.getPostalCode());
  }
}
