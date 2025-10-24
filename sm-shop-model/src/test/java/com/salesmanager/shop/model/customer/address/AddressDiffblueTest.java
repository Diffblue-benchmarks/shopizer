package com.salesmanager.shop.model.customer.address;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AddressDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link Address}
   *   <li>{@link Address#setAddress(String)}
   *   <li>{@link Address#setBillingAddress(boolean)}
   *   <li>{@link Address#setBilstateOther(String)}
   *   <li>{@link Address#setCity(String)}
   *   <li>{@link Address#setCompany(String)}
   *   <li>{@link Address#setCountry(String)}
   *   <li>{@link Address#setFirstName(String)}
   *   <li>{@link Address#setLastName(String)}
   *   <li>{@link Address#setLatitude(String)}
   *   <li>{@link Address#setLongitude(String)}
   *   <li>{@link Address#setPhone(String)}
   *   <li>{@link Address#setStateProvince(String)}
   *   <li>{@link Address#setZone(String)}
   *   <li>{@link Address#getAddress()}
   *   <li>{@link Address#getBilstateOther()}
   *   <li>{@link Address#getCity()}
   *   <li>{@link Address#getCompany()}
   *   <li>{@link Address#getCountry()}
   *   <li>{@link Address#getFirstName()}
   *   <li>{@link Address#getLastName()}
   *   <li>{@link Address#getLatitude()}
   *   <li>{@link Address#getLongitude()}
   *   <li>{@link Address#getPhone()}
   *   <li>{@link Address#getStateProvince()}
   *   <li>{@link Address#getZone()}
   *   <li>{@link Address#isBillingAddress()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void Address.<init>()",
    "String Address.getAddress()",
    "String Address.getBilstateOther()",
    "String Address.getCity()",
    "String Address.getCompany()",
    "String Address.getCountry()",
    "String Address.getFirstName()",
    "String Address.getLastName()",
    "String Address.getLatitude()",
    "String Address.getLongitude()",
    "String Address.getPhone()",
    "String Address.getStateProvince()",
    "String Address.getZone()",
    "boolean Address.isBillingAddress()",
    "void Address.setAddress(String)",
    "void Address.setBillingAddress(boolean)",
    "void Address.setBilstateOther(String)",
    "void Address.setCity(String)",
    "void Address.setCompany(String)",
    "void Address.setCountry(String)",
    "void Address.setFirstName(String)",
    "void Address.setLastName(String)",
    "void Address.setLatitude(String)",
    "void Address.setLongitude(String)",
    "void Address.setPhone(String)",
    "void Address.setStateProvince(String)",
    "void Address.setZone(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    Address actualAddress = new Address();
    actualAddress.setAddress("42 Main St");
    actualAddress.setBillingAddress(true);
    actualAddress.setBilstateOther("Bilstate Other");
    actualAddress.setCity("Oxford");
    actualAddress.setCompany("Company");
    actualAddress.setCountry("GB");
    actualAddress.setFirstName("Jane");
    actualAddress.setLastName("Doe");
    actualAddress.setLatitude("Latitude");
    actualAddress.setLongitude("Longitude");
    actualAddress.setPhone("6625550144");
    actualAddress.setStateProvince("MD");
    actualAddress.setZone("Zone");
    String actualAddress2 = actualAddress.getAddress();
    String actualBilstateOther = actualAddress.getBilstateOther();
    String actualCity = actualAddress.getCity();
    String actualCompany = actualAddress.getCompany();
    String actualCountry = actualAddress.getCountry();
    String actualFirstName = actualAddress.getFirstName();
    String actualLastName = actualAddress.getLastName();
    String actualLatitude = actualAddress.getLatitude();
    String actualLongitude = actualAddress.getLongitude();
    String actualPhone = actualAddress.getPhone();
    String actualStateProvince = actualAddress.getStateProvince();
    String actualZone = actualAddress.getZone();
    boolean actualIsBillingAddressResult = actualAddress.isBillingAddress();

    // Assert
    assertEquals("42 Main St", actualAddress2);
    assertEquals("6625550144", actualPhone);
    assertEquals("Bilstate Other", actualBilstateOther);
    assertEquals("Company", actualCompany);
    assertEquals("Doe", actualLastName);
    assertEquals("GB", actualCountry);
    assertEquals("Jane", actualFirstName);
    assertEquals("Latitude", actualLatitude);
    assertEquals("Longitude", actualLongitude);
    assertEquals("MD", actualStateProvince);
    assertEquals("Oxford", actualCity);
    assertEquals("Zone", actualZone);
    assertNull(actualAddress.getCountryCode());
    assertNull(actualAddress.getPostalCode());
    assertTrue(actualIsBillingAddressResult);
  }
}
