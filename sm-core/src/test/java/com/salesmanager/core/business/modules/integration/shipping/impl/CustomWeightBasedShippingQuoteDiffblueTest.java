package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.constants.Constants;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.shipping.PackageDetails;
import com.salesmanager.core.model.shipping.ShippingConfiguration;
import com.salesmanager.core.model.shipping.ShippingOption;
import com.salesmanager.core.model.shipping.ShippingOrigin;
import com.salesmanager.core.model.shipping.ShippingQuote;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.core.modules.integration.IntegrationException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomWeightBasedShippingQuoteDiffblueTest {
  /**
   * Test {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, Locale)}.
   *
   * <ul>
   *   <li>Given empty string.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote,
   * List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CustomWeightBasedShippingQuote.getShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, Locale)"
  })
  public void testGetShippingQuotes_givenEmptyString_thenReturnNull() throws IntegrationException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomWeightBasedShippingQuote customWeightBasedShippingQuote =
        new CustomWeightBasedShippingQuote();
    ShippingQuote shippingQuote = mock(ShippingQuote.class);
    ArrayList<PackageDetails> packages = new ArrayList<>();
    BigDecimal orderTotal = new BigDecimal("2.3");
    Delivery delivery = mock(Delivery.class);
    when(delivery.getPostalCode()).thenReturn("");

    // Act
    List<ShippingOption> actualShippingQuotes =
        customWeightBasedShippingQuote.getShippingQuotes(
            shippingQuote,
            packages,
            orderTotal,
            delivery,
            mock(ShippingOrigin.class),
            mock(MerchantStore.class),
            mock(IntegrationConfiguration.class),
            mock(IntegrationModule.class),
            mock(ShippingConfiguration.class),
            Constants.DEFAULT_LOCALE);

    // Assert
    verify(delivery).getPostalCode();
    assertNull(actualShippingQuotes);
  }
}
