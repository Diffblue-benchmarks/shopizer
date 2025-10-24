package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerReviewEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerReviewEntity}
   *   <li>{@link CustomerReviewEntity#setCustomerId(Long)}
   *   <li>{@link CustomerReviewEntity#setDate(String)}
   *   <li>{@link CustomerReviewEntity#setDescription(String)}
   *   <li>{@link CustomerReviewEntity#setRating(Double)}
   *   <li>{@link CustomerReviewEntity#getCustomerId()}
   *   <li>{@link CustomerReviewEntity#getDate()}
   *   <li>{@link CustomerReviewEntity#getDescription()}
   *   <li>{@link CustomerReviewEntity#getRating()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerReviewEntity.<init>()",
    "Long CustomerReviewEntity.getCustomerId()",
    "String CustomerReviewEntity.getDate()",
    "String CustomerReviewEntity.getDescription()",
    "Double CustomerReviewEntity.getRating()",
    "void CustomerReviewEntity.setCustomerId(Long)",
    "void CustomerReviewEntity.setDate(String)",
    "void CustomerReviewEntity.setDescription(String)",
    "void CustomerReviewEntity.setRating(Double)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerReviewEntity actualCustomerReviewEntity = new CustomerReviewEntity();
    actualCustomerReviewEntity.setCustomerId(1L);
    actualCustomerReviewEntity.setDate("2020-03-01");
    actualCustomerReviewEntity.setDescription("The characteristics of someone or something");
    actualCustomerReviewEntity.setRating(10.0d);
    Long actualCustomerId = actualCustomerReviewEntity.getCustomerId();
    String actualDate = actualCustomerReviewEntity.getDate();
    String actualDescription = actualCustomerReviewEntity.getDescription();
    Double actualRating = actualCustomerReviewEntity.getRating();

    // Assert
    assertEquals("2020-03-01", actualDate);
    assertEquals("The characteristics of someone or something", actualDescription);
    assertNull(actualCustomerReviewEntity.getLanguage());
    assertEquals(0L, actualCustomerReviewEntity.getId().longValue());
    assertEquals(10.0d, actualRating.doubleValue(), 0.0);
    assertEquals(1L, actualCustomerId.longValue());
  }
}
