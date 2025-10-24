package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.address.Address;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerReviewDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCustomerReview}
   *   <li>{@link ReadableCustomerReview#setReviewedCustomer(ReadableCustomer)}
   *   <li>{@link ReadableCustomerReview#getReviewedCustomer()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCustomerReview.<init>()",
    "ReadableCustomer ReadableCustomerReview.getReviewedCustomer()",
    "void ReadableCustomerReview.setReviewedCustomer(ReadableCustomer)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCustomerReview actualReadableCustomerReview = new ReadableCustomerReview();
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
    ReadableCustomer reviewedCustomer = new ReadableCustomer();
    reviewedCustomer.setAttributes(new ArrayList<>());
    reviewedCustomer.setBilling(billing);
    reviewedCustomer.setDelivery(delivery);
    reviewedCustomer.setEmailAddress("42 Main St");
    reviewedCustomer.setFirstName("Jane");
    reviewedCustomer.setGender("Gender");
    reviewedCustomer.setGroups(new ArrayList<>());
    reviewedCustomer.setId(1L);
    reviewedCustomer.setLanguage("en");
    reviewedCustomer.setLastName("Doe");
    reviewedCustomer.setProvider("Provider");
    reviewedCustomer.setRating(10.0d);
    reviewedCustomer.setRatingCount(3);
    reviewedCustomer.setStoreCode("Store Code");
    reviewedCustomer.setUserName("janedoe");
    actualReadableCustomerReview.setReviewedCustomer(reviewedCustomer);
    ReadableCustomer actualReviewedCustomer = actualReadableCustomerReview.getReviewedCustomer();

    // Assert
    assertNull(actualReadableCustomerReview.getRating());
    assertNull(actualReadableCustomerReview.getCustomerId());
    assertNull(actualReadableCustomerReview.getDate());
    assertNull(actualReadableCustomerReview.getDescription());
    assertNull(actualReadableCustomerReview.getLanguage());
    assertEquals(0L, actualReadableCustomerReview.getId().longValue());
    assertSame(reviewedCustomer, actualReviewedCustomer);
  }
}
