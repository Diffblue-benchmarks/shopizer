package com.salesmanager.core.business.services.shoppingcart;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.order.OrderService;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.OrderTotalSummary;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.shoppingcart.ShoppingCart;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ShoppingCartCalculationServiceImplDiffblueTest {
  @Mock private OrderService orderService;

  @InjectMocks private ShoppingCartCalculationServiceImpl shoppingCartCalculationServiceImpl;

  @Mock private ShoppingCartService shoppingCartService;

  /**
   * Test {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart, Customer, MerchantStore,
   * Language)} with {@code cartModel}, {@code customer}, {@code store}, {@code language}.
   *
   * <p>Method under test: {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart,
   * Customer, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary ShoppingCartCalculationServiceImpl.calculate(ShoppingCart, Customer, MerchantStore, Language)"
  })
  public void testCalculateWithCartModelCustomerStoreLanguage() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(orderService.calculateShoppingCartTotal(
            Mockito.<ShoppingCart>any(),
            Mockito.<Customer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new ServiceException());

    ShoppingCart cartModel = mock(ShoppingCart.class);
    when(cartModel.getLineItems()).thenReturn(new HashSet<>());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            shoppingCartCalculationServiceImpl.calculate(
                cartModel, mock(Customer.class), mock(MerchantStore.class), mock(Language.class)));
    verify(orderService)
        .calculateShoppingCartTotal(
            isA(ShoppingCart.class),
            isA(Customer.class),
            isA(MerchantStore.class),
            isA(Language.class));
    verify(cartModel).getLineItems();
  }

  /**
   * Test {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart, Customer, MerchantStore,
   * Language)} with {@code cartModel}, {@code customer}, {@code store}, {@code language}.
   *
   * <p>Method under test: {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart,
   * Customer, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary ShoppingCartCalculationServiceImpl.calculate(ShoppingCart, Customer, MerchantStore, Language)"
  })
  public void testCalculateWithCartModelCustomerStoreLanguage2() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(orderService.calculateShoppingCartTotal(
            Mockito.<ShoppingCart>any(),
            Mockito.<Customer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);
    doThrow(new ServiceException())
        .when(shoppingCartService)
        .saveOrUpdate(Mockito.<ShoppingCart>any());

    ShoppingCart cartModel = mock(ShoppingCart.class);
    when(cartModel.getLineItems()).thenReturn(new HashSet<>());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            shoppingCartCalculationServiceImpl.calculate(
                cartModel, mock(Customer.class), mock(MerchantStore.class), mock(Language.class)));
    verify(orderService)
        .calculateShoppingCartTotal(
            isA(ShoppingCart.class),
            isA(Customer.class),
            isA(MerchantStore.class),
            isA(Language.class));
    verify(shoppingCartService).saveOrUpdate(isA(ShoppingCart.class));
    verify(cartModel).getLineItems();
  }

  /**
   * Test {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart, Customer, MerchantStore,
   * Language)} with {@code cartModel}, {@code customer}, {@code store}, {@code language}.
   *
   * <ul>
   *   <li>Then return {@link OrderTotalSummary} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart,
   * Customer, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary ShoppingCartCalculationServiceImpl.calculate(ShoppingCart, Customer, MerchantStore, Language)"
  })
  public void testCalculateWithCartModelCustomerStoreLanguage_thenReturnOrderTotalSummary()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(orderService.calculateShoppingCartTotal(
            Mockito.<ShoppingCart>any(),
            Mockito.<Customer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);
    doNothing().when(shoppingCartService).saveOrUpdate(Mockito.<ShoppingCart>any());

    ShoppingCart cartModel = mock(ShoppingCart.class);
    when(cartModel.getLineItems()).thenReturn(new HashSet<>());

    // Act
    OrderTotalSummary actualCalculateResult =
        shoppingCartCalculationServiceImpl.calculate(
            cartModel, mock(Customer.class), mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(orderService)
        .calculateShoppingCartTotal(
            isA(ShoppingCart.class),
            isA(Customer.class),
            isA(MerchantStore.class),
            isA(Language.class));
    verify(shoppingCartService).saveOrUpdate(isA(ShoppingCart.class));
    verify(cartModel).getLineItems();
    assertSame(orderTotalSummary, actualCalculateResult);
  }

  /**
   * Test {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart, MerchantStore,
   * Language)} with {@code cartModel}, {@code store}, {@code language}.
   *
   * <p>Method under test: {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary ShoppingCartCalculationServiceImpl.calculate(ShoppingCart, MerchantStore, Language)"
  })
  public void testCalculateWithCartModelStoreLanguage() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(orderService.calculateShoppingCartTotal(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ServiceException());

    ShoppingCart cartModel = mock(ShoppingCart.class);
    when(cartModel.getLineItems()).thenReturn(new HashSet<>());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            shoppingCartCalculationServiceImpl.calculate(
                cartModel, mock(MerchantStore.class), mock(Language.class)));
    verify(orderService)
        .calculateShoppingCartTotal(
            isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(cartModel).getLineItems();
  }

  /**
   * Test {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart, MerchantStore,
   * Language)} with {@code cartModel}, {@code store}, {@code language}.
   *
   * <p>Method under test: {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary ShoppingCartCalculationServiceImpl.calculate(ShoppingCart, MerchantStore, Language)"
  })
  public void testCalculateWithCartModelStoreLanguage2() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(orderService.calculateShoppingCartTotal(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);
    doThrow(new ServiceException())
        .when(shoppingCartService)
        .saveOrUpdate(Mockito.<ShoppingCart>any());

    ShoppingCart cartModel = mock(ShoppingCart.class);
    when(cartModel.getLineItems()).thenReturn(new HashSet<>());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            shoppingCartCalculationServiceImpl.calculate(
                cartModel, mock(MerchantStore.class), mock(Language.class)));
    verify(orderService)
        .calculateShoppingCartTotal(
            isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(shoppingCartService).saveOrUpdate(isA(ShoppingCart.class));
    verify(cartModel).getLineItems();
  }

  /**
   * Test {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart, MerchantStore,
   * Language)} with {@code cartModel}, {@code store}, {@code language}.
   *
   * <ul>
   *   <li>Then return {@link OrderTotalSummary} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartCalculationServiceImpl#calculate(ShoppingCart,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary ShoppingCartCalculationServiceImpl.calculate(ShoppingCart, MerchantStore, Language)"
  })
  public void testCalculateWithCartModelStoreLanguage_thenReturnOrderTotalSummary()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(orderService.calculateShoppingCartTotal(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);
    doNothing().when(shoppingCartService).saveOrUpdate(Mockito.<ShoppingCart>any());

    ShoppingCart cartModel = mock(ShoppingCart.class);
    when(cartModel.getLineItems()).thenReturn(new HashSet<>());

    // Act
    OrderTotalSummary actualCalculateResult =
        shoppingCartCalculationServiceImpl.calculate(
            cartModel, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(orderService)
        .calculateShoppingCartTotal(
            isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(shoppingCartService).saveOrUpdate(isA(ShoppingCart.class));
    verify(cartModel).getLineItems();
    assertSame(orderTotalSummary, actualCalculateResult);
  }

  /**
   * Test {@link ShoppingCartCalculationServiceImpl#getShoppingCartService()}.
   *
   * <p>Method under test: {@link ShoppingCartCalculationServiceImpl#getShoppingCartService()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ShoppingCartService ShoppingCartCalculationServiceImpl.getShoppingCartService()"
  })
  public void testGetShoppingCartService() {
    // Arrange, Act and Assert
    assertNull(new ShoppingCartCalculationServiceImpl().getShoppingCartService());
  }
}
