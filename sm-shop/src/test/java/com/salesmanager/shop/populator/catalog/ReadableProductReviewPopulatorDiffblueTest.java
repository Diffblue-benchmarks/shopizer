package com.salesmanager.shop.populator.catalog;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ConversionException;
import com.salesmanager.core.model.catalog.product.review.ProductReview;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.ReadableProductReview;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductReviewPopulatorDiffblueTest {
  /**
   * Test {@link ReadableProductReviewPopulator#populate(ProductReview, ReadableProductReview,
   * MerchantStore, Language)} with {@code ProductReview}, {@code ReadableProductReview}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableProductReviewPopulator#populate(ProductReview,
   * ReadableProductReview, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductReview ReadableProductReviewPopulator.populate(ProductReview, ReadableProductReview, MerchantStore, Language)"
  })
  public void testPopulateWithProductReviewReadableProductReviewMerchantStoreLanguage()
      throws ConversionException {
    // Arrange
    ReadableProductReviewPopulator readableProductReviewPopulator =
        new ReadableProductReviewPopulator();

    ProductReview source = mock(ProductReview.class);
    when(source.getCustomer()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        ConversionException.class,
        () ->
            readableProductReviewPopulator.populate(
                source,
                mock(ReadableProductReview.class),
                mock(MerchantStore.class),
                mock(Language.class)));
    verify(source).getCustomer();
  }

  /**
   * Test {@link ReadableProductReviewPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableProductReviewPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableProductReview ReadableProductReviewPopulator.createTarget()"})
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
