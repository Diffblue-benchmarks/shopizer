package com.salesmanager.shop.populator.catalog;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ConversionException;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import com.salesmanager.core.model.catalog.product.price.FinalPrice;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.ReadableProductPrice;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableFinalPricePopulatorDiffblueTest {
  /**
   * Test {@link ReadableFinalPricePopulator#populate(FinalPrice, ReadableProductPrice,
   * MerchantStore, Language)} with {@code FinalPrice}, {@code ReadableProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableFinalPricePopulator#populate(FinalPrice,
   * ReadableProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductPrice ReadableFinalPricePopulator.populate(FinalPrice, ReadableProductPrice, MerchantStore, Language)"
  })
  public void testPopulateWithFinalPriceReadableProductPriceMerchantStoreLanguage()
      throws ConversionException {
    // Arrange
    ReadableFinalPricePopulator readableFinalPricePopulator = new ReadableFinalPricePopulator();
    readableFinalPricePopulator.setPricingService(new PricingServiceImpl());

    FinalPrice source = mock(FinalPrice.class);
    when(source.getOriginalPrice()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        ConversionException.class,
        () ->
            readableFinalPricePopulator.populate(
                source,
                mock(ReadableProductPrice.class),
                mock(MerchantStore.class),
                mock(Language.class)));
    verify(source).getOriginalPrice();
  }

  /**
   * Test {@link ReadableFinalPricePopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableFinalPricePopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableProductPrice ReadableFinalPricePopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableFinalPricePopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableFinalPricePopulator}
   *   <li>{@link ReadableFinalPricePopulator#setPricingService(PricingService)}
   *   <li>{@link ReadableFinalPricePopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableFinalPricePopulator.<init>()",
    "PricingService ReadableFinalPricePopulator.getPricingService()",
    "void ReadableFinalPricePopulator.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableFinalPricePopulator actualReadableFinalPricePopulator =
        new ReadableFinalPricePopulator();
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualReadableFinalPricePopulator.setPricingService(pricingService);
    PricingService actualPricingService = actualReadableFinalPricePopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertNull(actualReadableFinalPricePopulator.getLocale());
    assertSame(pricingService, actualPricingService);
  }
}
