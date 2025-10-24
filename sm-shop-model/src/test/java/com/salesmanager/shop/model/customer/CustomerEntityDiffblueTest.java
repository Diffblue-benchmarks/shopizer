package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.address.Address;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerEntity}
   *   <li>{@link CustomerEntity#setBilling(Address)}
   *   <li>{@link CustomerEntity#setDelivery(Address)}
   *   <li>{@link CustomerEntity#setEmailAddress(String)}
   *   <li>{@link CustomerEntity#setFirstName(String)}
   *   <li>{@link CustomerEntity#setGender(String)}
   *   <li>{@link CustomerEntity#setLanguage(String)}
   *   <li>{@link CustomerEntity#setLastName(String)}
   *   <li>{@link CustomerEntity#setProvider(String)}
   *   <li>{@link CustomerEntity#setRating(Double)}
   *   <li>{@link CustomerEntity#setRatingCount(int)}
   *   <li>{@link CustomerEntity#setStoreCode(String)}
   *   <li>{@link CustomerEntity#setUserName(String)}
   *   <li>{@link CustomerEntity#getBilling()}
   *   <li>{@link CustomerEntity#getDelivery()}
   *   <li>{@link CustomerEntity#getEmailAddress()}
   *   <li>{@link CustomerEntity#getFirstName()}
   *   <li>{@link CustomerEntity#getGender()}
   *   <li>{@link CustomerEntity#getLanguage()}
   *   <li>{@link CustomerEntity#getLastName()}
   *   <li>{@link CustomerEntity#getProvider()}
   *   <li>{@link CustomerEntity#getRating()}
   *   <li>{@link CustomerEntity#getRatingCount()}
   *   <li>{@link CustomerEntity#getStoreCode()}
   *   <li>{@link CustomerEntity#getUserName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerEntity.<init>()",
    "Address CustomerEntity.getBilling()",
    "Address CustomerEntity.getDelivery()",
    "String CustomerEntity.getEmailAddress()",
    "String CustomerEntity.getFirstName()",
    "String CustomerEntity.getGender()",
    "String CustomerEntity.getLanguage()",
    "String CustomerEntity.getLastName()",
    "String CustomerEntity.getProvider()",
    "Double CustomerEntity.getRating()",
    "int CustomerEntity.getRatingCount()",
    "String CustomerEntity.getStoreCode()",
    "String CustomerEntity.getUserName()",
    "void CustomerEntity.setBilling(Address)",
    "void CustomerEntity.setDelivery(Address)",
    "void CustomerEntity.setEmailAddress(String)",
    "void CustomerEntity.setFirstName(String)",
    "void CustomerEntity.setGender(String)",
    "void CustomerEntity.setLanguage(String)",
    "void CustomerEntity.setLastName(String)",
    "void CustomerEntity.setProvider(String)",
    "void CustomerEntity.setRating(Double)",
    "void CustomerEntity.setRatingCount(int)",
    "void CustomerEntity.setStoreCode(String)",
    "void CustomerEntity.setUserName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerEntity actualCustomerEntity = new CustomerEntity();
    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");
    actualCustomerEntity.setBilling(billing);
    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");
    actualCustomerEntity.setDelivery(delivery);
    actualCustomerEntity.setEmailAddress("42 Main St");
    actualCustomerEntity.setFirstName("Jane");
    actualCustomerEntity.setGender("Gender");
    actualCustomerEntity.setLanguage("en");
    actualCustomerEntity.setLastName("Doe");
    actualCustomerEntity.setProvider("Provider");
    actualCustomerEntity.setRating(10.0d);
    actualCustomerEntity.setRatingCount(3);
    actualCustomerEntity.setStoreCode("Store Code");
    actualCustomerEntity.setUserName("janedoe");
    Address actualBilling = actualCustomerEntity.getBilling();
    Address actualDelivery = actualCustomerEntity.getDelivery();
    String actualEmailAddress = actualCustomerEntity.getEmailAddress();
    String actualFirstName = actualCustomerEntity.getFirstName();
    String actualGender = actualCustomerEntity.getGender();
    String actualLanguage = actualCustomerEntity.getLanguage();
    String actualLastName = actualCustomerEntity.getLastName();
    String actualProvider = actualCustomerEntity.getProvider();
    Double actualRating = actualCustomerEntity.getRating();
    int actualRatingCount = actualCustomerEntity.getRatingCount();
    String actualStoreCode = actualCustomerEntity.getStoreCode();

    // Assert
    assertEquals("42 Main St", actualEmailAddress);
    assertEquals("Doe", actualLastName);
    assertEquals("Gender", actualGender);
    assertEquals("Jane", actualFirstName);
    assertEquals("Provider", actualProvider);
    assertEquals("Store Code", actualStoreCode);
    assertEquals("en", actualLanguage);
    assertEquals("janedoe", actualCustomerEntity.getUserName());
    assertEquals(0L, actualCustomerEntity.getId().longValue());
    assertEquals(10.0d, actualRating.doubleValue(), 0.0);
    assertEquals(3, actualRatingCount);
    assertSame(billing, actualBilling);
    assertSame(delivery, actualDelivery);
  }
}
