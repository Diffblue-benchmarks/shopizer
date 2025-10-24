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

public class UPSShippingQuoteDiffblueTest {
  /**
   * Test {@link UPSShippingQuote#getCustomModuleConfiguration(MerchantStore)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link UPSShippingQuote#getCustomModuleConfiguration(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.system.CustomIntegrationConfiguration UPSShippingQuote.getCustomModuleConfiguration(MerchantStore)"
  })
  public void testGetCustomModuleConfiguration_thenReturnNull() throws IntegrationException {
    // Arrange, Act and Assert
    assertNull(new UPSShippingQuote().getCustomModuleConfiguration(mock(MerchantStore.class)));
  }
}
