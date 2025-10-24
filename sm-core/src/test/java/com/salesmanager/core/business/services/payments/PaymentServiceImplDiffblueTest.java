package com.salesmanager.core.business.services.payments;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.integration.payment.impl.BeanStreamPayment;
import com.salesmanager.core.business.services.system.MerchantConfigurationService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.modules.integration.payment.model.PaymentModule;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class PaymentServiceImplDiffblueTest {
  @Mock private Map<String, PaymentModule> map;

  @Mock private MerchantConfigurationService merchantConfigurationService;

  @InjectMocks private PaymentServiceImpl paymentServiceImpl;

  /**
   * Test {@link PaymentServiceImpl#getPaymentConfiguration(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentConfiguration(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.system.IntegrationConfiguration PaymentServiceImpl.getPaymentConfiguration(String, MerchantStore)"
  })
  public void testGetPaymentConfiguration_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException(1));

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            paymentServiceImpl.getPaymentConfiguration(
                "Module code must not be null", new MerchantStore()));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("PAYMENT"), isA(MerchantStore.class));
  }

  /**
   * Test {@link PaymentServiceImpl#getPaymentModule(String)}.
   *
   * <ul>
   *   <li>Then return {@link BeanStreamPayment}.
   * </ul>
   *
   * <p>Method under test: {@link PaymentServiceImpl#getPaymentModule(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaymentModule PaymentServiceImpl.getPaymentModule(String)"})
  public void testGetPaymentModule_thenReturnBeanStreamPayment() throws ServiceException {
    // Arrange
    BeanStreamPayment beanStreamPayment = new BeanStreamPayment();
    when(map.get(Mockito.<Object>any())).thenReturn(beanStreamPayment);

    // Act
    PaymentModule actualPaymentModule = paymentServiceImpl.getPaymentModule("Payment Module Code");

    // Assert
    verify(map).get(isA(Object.class));
    assertTrue(actualPaymentModule instanceof BeanStreamPayment);
    assertSame(beanStreamPayment, actualPaymentModule);
  }
}
