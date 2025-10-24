package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerReviewPopulatorDiffblueTest {
  /**
   * Test {@link ReadableCustomerReviewPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableCustomerReviewPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.customer.ReadableCustomerReview ReadableCustomerReviewPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableCustomerReviewPopulator().createTarget());
  }

  /**
   * Test new {@link ReadableCustomerReviewPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ReadableCustomerReviewPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableCustomerReviewPopulator.<init>()"})
  public void testNewReadableCustomerReviewPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadableCustomerReviewPopulator().getLocale());
  }
}
