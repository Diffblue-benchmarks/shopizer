package com.salesmanager.core.business.modules.integration.payment.impl;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.Order;
import com.salesmanager.core.model.payments.Transaction;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.core.modules.integration.IntegrationException;
import java.math.BigDecimal;
import java.util.HashMap;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class BraintreePaymentDiffblueTest {
  /**
   * Test {@link BraintreePayment#refund(boolean, MerchantStore, Transaction, Order, BigDecimal,
   * IntegrationConfiguration, IntegrationModule)}.
   *
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code private_key} is {@code private_key}.
   *   <li>Then throw {@link IntegrationException}.
   * </ul>
   *
   * <p>Method under test: {@link BraintreePayment#refund(boolean, MerchantStore, Transaction,
   * Order, BigDecimal, IntegrationConfiguration, IntegrationModule)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Transaction BraintreePayment.refund(boolean, MerchantStore, Transaction, Order, BigDecimal, IntegrationConfiguration, IntegrationModule)"
  })
  public void testRefund_givenHashMapPrivateKeyIsPrivateKey_thenThrowIntegrationException()
      throws IntegrationException {
    // Arrange
    BraintreePayment braintreePayment = new BraintreePayment();
    MerchantStore store = mock(MerchantStore.class);
    Transaction transaction = mock(Transaction.class);
    when(transaction.getTransactionDetails()).thenReturn(new HashMap<>());
    Order order = mock(Order.class);
    BigDecimal amount = new BigDecimal("2.3");

    HashMap<String, String> stringStringMap = new HashMap<>();
    stringStringMap.put("private_key", "private_key");
    stringStringMap.put("public_key", "public_key");
    stringStringMap.put("merchant_id", "merchant_id");
    IntegrationConfiguration configuration = mock(IntegrationConfiguration.class);
    when(configuration.getIntegrationKeys()).thenReturn(stringStringMap);

    // Act and Assert
    assertThrows(
        IntegrationException.class,
        () ->
            braintreePayment.refund(
                true,
                store,
                transaction,
                order,
                amount,
                configuration,
                mock(IntegrationModule.class)));
    verify(transaction).getTransactionDetails();
    verify(configuration, atLeast(1)).getIntegrationKeys();
  }
}
