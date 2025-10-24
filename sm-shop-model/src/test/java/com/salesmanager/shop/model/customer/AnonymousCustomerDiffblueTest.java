package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AnonymousCustomerDiffblueTest {
  /**
   * Test new {@link AnonymousCustomer} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link AnonymousCustomer}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AnonymousCustomer.<init>()"})
  public void testNewAnonymousCustomer() {
    // Arrange and Act
    AnonymousCustomer actualAnonymousCustomer = new AnonymousCustomer();

    // Assert
    assertNull(actualAnonymousCustomer.getBilling());
    assertNull(actualAnonymousCustomer.getDelivery());
    assertNull(actualAnonymousCustomer.getEmailAddress());
    assertNull(actualAnonymousCustomer.getFirstName());
    assertNull(actualAnonymousCustomer.getGender());
    assertNull(actualAnonymousCustomer.getLanguage());
    assertNull(actualAnonymousCustomer.getLastName());
    assertNull(actualAnonymousCustomer.getProvider());
    assertNull(actualAnonymousCustomer.getStoreCode());
    assertNull(actualAnonymousCustomer.getUserName());
    assertNull(actualAnonymousCustomer.getPassword());
    assertNull(actualAnonymousCustomer.getRepeatPassword());
    assertNull(actualAnonymousCustomer.getAttributes());
    assertNull(actualAnonymousCustomer.getGroups());
    assertEquals(0, actualAnonymousCustomer.getRatingCount());
    assertEquals(0.0d, actualAnonymousCustomer.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualAnonymousCustomer.getId().longValue());
  }
}
