package com.salesmanager.shop.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.ReadableCustomer;
import com.salesmanager.shop.model.customer.address.Address;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductReviewDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductReview}
   *   <li>{@link ReadableProductReview#setCustomer(ReadableCustomer)}
   *   <li>{@link ReadableProductReview#getCustomer()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductReview.<init>()",
    "ReadableCustomer ReadableProductReview.getCustomer()",
    "void ReadableProductReview.setCustomer(ReadableCustomer)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductReview actualReadableProductReview = new ReadableProductReview();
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
    ReadableCustomer customer = new ReadableCustomer();
    customer.setAttributes(new ArrayList<>());
    customer.setBilling(billing);
    customer.setDelivery(delivery);
    customer.setEmailAddress("42 Main St");
    customer.setFirstName("Jane");
    customer.setGender("Gender");
    customer.setGroups(new ArrayList<>());
    customer.setId(1L);
    customer.setLanguage("en");
    customer.setLastName("Doe");
    customer.setProvider("Provider");
    customer.setRating(10.0d);
    customer.setRatingCount(3);
    customer.setStoreCode("Store Code");
    customer.setUserName("janedoe");
    actualReadableProductReview.setCustomer(customer);
    ReadableCustomer actualCustomer = actualReadableProductReview.getCustomer();

    // Assert
    assertNull(actualReadableProductReview.getRating());
    assertNull(actualReadableProductReview.getProductId());
    assertNull(actualReadableProductReview.getDate());
    assertNull(actualReadableProductReview.getDescription());
    assertNull(actualReadableProductReview.getLanguage());
    assertEquals(0L, actualReadableProductReview.getId().longValue());
    assertSame(customer, actualCustomer);
  }
}
