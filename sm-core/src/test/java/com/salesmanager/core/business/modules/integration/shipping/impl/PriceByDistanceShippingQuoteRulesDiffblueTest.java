package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.modules.integration.IntegrationException;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PriceByDistanceShippingQuoteRulesDiffblueTest {
  /**
   * Test {@link PriceByDistanceShippingQuoteRules#getCustomModuleConfiguration(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link
   * PriceByDistanceShippingQuoteRules#getCustomModuleConfiguration(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.system.CustomIntegrationConfiguration PriceByDistanceShippingQuoteRules.getCustomModuleConfiguration(MerchantStore)"
  })
  public void testGetCustomModuleConfiguration_thenReturnNull() throws IntegrationException {
    // Arrange, Act and Assert
    assertNull(
        new PriceByDistanceShippingQuoteRules()
            .getCustomModuleConfiguration(mock(MerchantStore.class)));
  }
}
