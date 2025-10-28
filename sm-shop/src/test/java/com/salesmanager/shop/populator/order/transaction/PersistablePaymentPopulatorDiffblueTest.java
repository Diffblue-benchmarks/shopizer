package com.salesmanager.shop.populator.order.transaction;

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
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.payments.Payment;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.order.transaction.PersistablePayment;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistablePaymentPopulatorDiffblueTest {
  /**
   * Test {@link PersistablePaymentPopulator#populate(PersistablePayment, Payment, MerchantStore,
   * Language)} with {@code PersistablePayment}, {@code Payment}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link PersistablePaymentPopulator#populate(PersistablePayment, Payment,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Payment PersistablePaymentPopulator.populate(PersistablePayment, Payment, MerchantStore, Language)"
  })
  public void testPopulateWithPersistablePaymentPaymentMerchantStoreLanguage()
      throws ConversionException {
    // Arrange
    PersistablePaymentPopulator persistablePaymentPopulator = new PersistablePaymentPopulator();
    persistablePaymentPopulator.setPricingService(new PricingServiceImpl());

    PersistablePayment source = mock(PersistablePayment.class);
    when(source.getAmount()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        ConversionException.class,
        () ->
            persistablePaymentPopulator.populate(
                source, mock(Payment.class), mock(MerchantStore.class), mock(Language.class)));
    verify(source).getAmount();
  }

  /**
   * Test {@link PersistablePaymentPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistablePaymentPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Payment PersistablePaymentPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistablePaymentPopulator().createTarget());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistablePaymentPopulator}
   *   <li>{@link PersistablePaymentPopulator#setPricingService(PricingService)}
   *   <li>{@link PersistablePaymentPopulator#getPricingService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistablePaymentPopulator.<init>()",
    "PricingService PersistablePaymentPopulator.getPricingService()",
    "void PersistablePaymentPopulator.setPricingService(PricingService)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistablePaymentPopulator actualPersistablePaymentPopulator =
        new PersistablePaymentPopulator();
    PricingServiceImpl pricingService = new PricingServiceImpl();
    actualPersistablePaymentPopulator.setPricingService(pricingService);
    PricingService actualPricingService = actualPersistablePaymentPopulator.getPricingService();

    // Assert
    assertTrue(actualPricingService instanceof PricingServiceImpl);
    assertNull(actualPersistablePaymentPopulator.getLocale());
    assertSame(pricingService, actualPricingService);
  }
}
