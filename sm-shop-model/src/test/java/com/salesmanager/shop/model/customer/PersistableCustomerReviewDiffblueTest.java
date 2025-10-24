package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerReviewDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCustomerReview}
   *   <li>{@link PersistableCustomerReview#setReviewedCustomer(Long)}
   *   <li>{@link PersistableCustomerReview#getReviewedCustomer()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCustomerReview.<init>()",
    "Long PersistableCustomerReview.getReviewedCustomer()",
    "void PersistableCustomerReview.setReviewedCustomer(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCustomerReview actualPersistableCustomerReview = new PersistableCustomerReview();
    actualPersistableCustomerReview.setReviewedCustomer(1L);
    Long actualReviewedCustomer = actualPersistableCustomerReview.getReviewedCustomer();

    // Assert
    assertNull(actualPersistableCustomerReview.getRating());
    assertNull(actualPersistableCustomerReview.getCustomerId());
    assertNull(actualPersistableCustomerReview.getDate());
    assertNull(actualPersistableCustomerReview.getDescription());
    assertNull(actualPersistableCustomerReview.getLanguage());
    assertEquals(0L, actualPersistableCustomerReview.getId().longValue());
    assertEquals(1L, actualReviewedCustomer.longValue());
  }
}
