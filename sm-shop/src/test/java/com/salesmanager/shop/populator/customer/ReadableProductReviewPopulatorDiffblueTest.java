package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ConversionException;
import com.salesmanager.core.model.customer.review.CustomerReview;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.customer.ReadableCustomerReview;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductReviewPopulatorDiffblueTest {
  /**
   * Test {@link ReadableProductReviewPopulator#populate(CustomerReview, ReadableCustomerReview,
   * MerchantStore, Language)} with {@code CustomerReview}, {@code ReadableCustomerReview}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableProductReviewPopulator#populate(CustomerReview,
   * ReadableCustomerReview, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCustomerReview ReadableProductReviewPopulator.populate(CustomerReview, ReadableCustomerReview, MerchantStore, Language)"
  })
  public void testPopulateWithCustomerReviewReadableCustomerReviewMerchantStoreLanguage()
      throws ConversionException {
    // Arrange, Act and Assert
    assertNull(
        new ReadableProductReviewPopulator()
            .populate(
                mock(CustomerReview.class),
                mock(ReadableCustomerReview.class),
                mock(MerchantStore.class),
                mock(Language.class)));
  }

  /**
   * Test {@link ReadableProductReviewPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableProductReviewPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableCustomerReview ReadableProductReviewPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableProductReviewPopulator().createTarget());
  }

  /**
   * Test new {@link ReadableProductReviewPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * ReadableProductReviewPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableProductReviewPopulator.<init>()"})
  public void testNewReadableProductReviewPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadableProductReviewPopulator().getLocale());
  }
}
