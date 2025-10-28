package com.salesmanager.shop.populator.order;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.anyBoolean;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ConversionException;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.pricing.PricingServiceImpl;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.shipping.ShippingSummary;
import com.salesmanager.shop.model.order.shipping.ReadableShippingSummary;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableShippingSummaryPopulatorDiffblueTest {
  /**
   * Test {@link ReadableShippingSummaryPopulator#populate(ShippingSummary, ReadableShippingSummary,
   * MerchantStore, Language)} with {@code ShippingSummary}, {@code ReadableShippingSummary}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableShippingSummaryPopulator#populate(ShippingSummary,
   * ReadableShippingSummary, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShippingSummary ReadableShippingSummaryPopulator.populate(ShippingSummary, ReadableShippingSummary, MerchantStore, Language)"
  })
  public void testPopulateWithShippingSummaryReadableShippingSummaryMerchantStoreLanguage()
      throws ConversionException {
    // Arrange
    ReadableShippingSummaryPopulator readableShippingSummaryPopulator =
        new ReadableShippingSummaryPopulator();
    readableShippingSummaryPopulator.setPricingService(new PricingServiceImpl());

    ShippingSummary source = mock(ShippingSummary.class);
    when(source.isShippingQuote()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        ConversionException.class,
        () ->
            readableShippingSummaryPopulator.populate(
                source,
                mock(ReadableShippingSummary.class),
                mock(MerchantStore.class),
                mock(Language.class)));
    verify(source).isShippingQuote();
  }

  /**
   * Test {@link ReadableShippingSummaryPopulator#populate(ShippingSummary, ReadableShippingSummary,
   * MerchantStore, Language)} with {@code ShippingSummary}, {@code ReadableShippingSummary}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableShippingSummaryPopulator#populate(ShippingSummary,
   * ReadableShippingSummary, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShippingSummary ReadableShippingSummaryPopulator.populate(ShippingSummary, ReadableShippingSummary, MerchantStore, Language)"
  })
  public void testPopulateWithShippingSummaryReadableShippingSummaryMerchantStoreLanguage2()
      throws ConversionException {
    // Arrange
    ReadableShippingSummaryPopulator readableShippingSummaryPopulator =
        new ReadableShippingSummaryPopulator();
    readableShippingSummaryPopulator.setPricingService(new PricingServiceImpl());

    ShippingSummary source = mock(ShippingSummary.class);
    when(source.isShippingQuote()).thenReturn(true);

    ReadableShippingSummary target = mock(ReadableShippingSummary.class);
    doThrow(new RuntimeException()).when(target).setShippingQuote(anyBoolean());

    // Act and Assert
    assertThrows(
        ConversionException.class,
        () ->
            readableShippingSummaryPopulator.populate(
                source, target, mock(MerchantStore.class), mock(Language.class)));
    verify(source).isShippingQuote();
    verify(target).setShippingQuote(true);
  }

  /**
   * Test {@link ReadableShippingSummaryPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableShippingSummaryPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableShippingSummary ReadableShippingSummaryPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange and Act
    ReadableShippingSummary actualCreateTargetResult =
        new ReadableShippingSummaryPopulator().createTarget();

    // Assert
    assertNull(actualCreateTargetResult.getSelectedShippingOption());
    assertNull(actualCreateTargetResult.getDelivery());
    assertNull(actualCreateTargetResult.getHandlingText());
    assertNull(actualCreateTargetResult.getShippingModule());
    assertNull(actualCreateTargetResult.getShippingOption());
    assertNull(actualCreateTargetResult.getShippingText());
    assertNull(actualCreateTargetResult.getHandling());
    assertNull(actualCreateTargetResult.getShipping());
    assertNull(actualCreateTargetResult.getShippingOptions());
    assertFalse(actualCreateTargetResult.isFreeShipping());
    assertFalse(actualCreateTargetResult.isShippingQuote());
    assertFalse(actualCreateTargetResult.isTaxOnShipping());
    assertTrue(actualCreateTargetResult.getQuoteInformations().isEmpty());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableShippingSummaryPopulator}
   *   <li>{@link ReadableShippingSummaryPopulator#setPricingService(PricingService)}
   *   <li>{@link ReadableShippingSummaryPopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableShippingSummaryPopulator.<init>()",
    "PricingService ReadableShippingSummaryPopulator.getPricingService()",
    "void ReadableShippingSummaryPopulator.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableShippingSummaryPopulator actualReadableShippingSummaryPopulator =
        new ReadableShippingSummaryPopulator();
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualReadableShippingSummaryPopulator.setPricingService(pricingService);
    PricingService actualPricingService =
        actualReadableShippingSummaryPopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertNull(actualReadableShippingSummaryPopulator.getLocale());
    assertSame(pricingService, actualPricingService);
  }
}
