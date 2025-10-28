package com.salesmanager.shop.mapper.cart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartCalculationService;
import com.salesmanager.core.model.common.Billing;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.Order;
import com.salesmanager.core.model.order.OrderChannel;
import com.salesmanager.core.model.order.OrderTotal;
import com.salesmanager.core.model.order.OrderTotalSummary;
import com.salesmanager.core.model.order.OrderTotalType;
import com.salesmanager.core.model.order.OrderType;
import com.salesmanager.core.model.order.OrderValueType;
import com.salesmanager.core.model.order.orderstatus.OrderStatus;
import com.salesmanager.core.model.order.payment.CreditCard;
import com.salesmanager.core.model.payments.CreditCardType;
import com.salesmanager.core.model.payments.PaymentType;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shoppingcart.ShoppingCart;
import com.salesmanager.shop.model.order.total.ReadableOrderTotal;
import com.salesmanager.shop.model.shoppingcart.ReadableShoppingCart;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ReadableShoppingCartMapperDiffblueTest {
  @Mock private PricingService pricingService;

  @InjectMocks private ReadableShoppingCartMapper readableShoppingCartMapper;

  @Mock private ShoppingCartCalculationService shoppingCartCalculationService;

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ReadableShoppingCartMapper readableShoppingCartMapper = new ReadableShoppingCartMapper();

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(source).getCustomerId();
    verify(source).getPromoAdded();
    verify(source).getPromoCode();
    verify(source).getShoppingCartCode();
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage2() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source, atLeast(1)).getLineItems();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage3() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(pricingService).getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source, atLeast(1)).getLineItems();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage4() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage5() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getPromoAdded()).thenReturn(null);
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act
    ReadableShoppingCart actualConvertResult =
        readableShoppingCartMapper.convert(source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    assertEquals("10", actualConvertResult.getDisplaySubTotal());
    assertEquals("10", actualConvertResult.getDisplayTotal());
    assertEquals("Promo Code", actualConvertResult.getPromoCode());
    assertEquals("Shopping Cart Code", actualConvertResult.getCode());
    assertNull(actualConvertResult.getVariant());
    assertNull(actualConvertResult.getLanguage());
    assertNull(actualConvertResult.getTotals());
    assertEquals(0, actualConvertResult.getQuantity());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(1L, actualConvertResult.getCustomer().longValue());
    assertEquals(1L, actualConvertResult.getOrder().longValue());
    assertTrue(actualConvertResult.getProducts().isEmpty());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getSubtotal());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getTotal());
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage6() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn(null);
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act
    ReadableShoppingCart actualConvertResult =
        readableShoppingCartMapper.convert(source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoCode();
    verify(source).getShoppingCartCode();
    assertEquals("10", actualConvertResult.getDisplaySubTotal());
    assertEquals("10", actualConvertResult.getDisplayTotal());
    assertEquals("Shopping Cart Code", actualConvertResult.getCode());
    assertNull(actualConvertResult.getVariant());
    assertNull(actualConvertResult.getLanguage());
    assertNull(actualConvertResult.getPromoCode());
    assertNull(actualConvertResult.getTotals());
    assertEquals(0, actualConvertResult.getQuantity());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(1L, actualConvertResult.getCustomer().longValue());
    assertEquals(1L, actualConvertResult.getOrder().longValue());
    assertTrue(actualConvertResult.getProducts().isEmpty());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getSubtotal());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getTotal());
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>Given {@link java.sql.Date#Date(long)} with date is one.
   * </ul>
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage_givenDateWithDateIsOne() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ReadableShoppingCartMapper readableShoppingCartMapper = new ReadableShoppingCartMapper();

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded()).thenReturn(new java.sql.Date(1L));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(source).getCustomerId();
    verify(source).getPromoAdded();
    verify(source).getPromoCode();
    verify(source).getShoppingCartCode();
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage_givenEmptyString()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act
    ReadableShoppingCart actualConvertResult =
        readableShoppingCartMapper.convert(source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoCode();
    verify(source).getShoppingCartCode();
    assertEquals("10", actualConvertResult.getDisplaySubTotal());
    assertEquals("10", actualConvertResult.getDisplayTotal());
    assertEquals("Shopping Cart Code", actualConvertResult.getCode());
    assertNull(actualConvertResult.getVariant());
    assertNull(actualConvertResult.getLanguage());
    assertNull(actualConvertResult.getPromoCode());
    assertNull(actualConvertResult.getTotals());
    assertEquals(0, actualConvertResult.getQuantity());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(1L, actualConvertResult.getCustomer().longValue());
    assertEquals(1L, actualConvertResult.getOrder().longValue());
    assertTrue(actualConvertResult.getProducts().isEmpty());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getSubtotal());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getTotal());
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>Then return Order is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage_thenReturnOrderIsNull()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(null);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act
    ReadableShoppingCart actualConvertResult =
        readableShoppingCartMapper.convert(source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source).getOrderId();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    assertEquals("10", actualConvertResult.getDisplaySubTotal());
    assertEquals("10", actualConvertResult.getDisplayTotal());
    assertEquals("Promo Code", actualConvertResult.getPromoCode());
    assertEquals("Shopping Cart Code", actualConvertResult.getCode());
    assertNull(actualConvertResult.getVariant());
    assertNull(actualConvertResult.getOrder());
    assertNull(actualConvertResult.getLanguage());
    assertNull(actualConvertResult.getTotals());
    assertEquals(0, actualConvertResult.getQuantity());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(1L, actualConvertResult.getCustomer().longValue());
    assertTrue(actualConvertResult.getProducts().isEmpty());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getSubtotal());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getTotal());
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>Then return {@code Promo Code}.
   * </ul>
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage_thenReturnPromoCode()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act
    ReadableShoppingCart actualConvertResult =
        readableShoppingCartMapper.convert(source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    assertEquals("10", actualConvertResult.getDisplaySubTotal());
    assertEquals("10", actualConvertResult.getDisplayTotal());
    assertEquals("Promo Code", actualConvertResult.getPromoCode());
    assertEquals("Shopping Cart Code", actualConvertResult.getCode());
    assertNull(actualConvertResult.getVariant());
    assertNull(actualConvertResult.getLanguage());
    assertNull(actualConvertResult.getTotals());
    assertEquals(0, actualConvertResult.getQuantity());
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertEquals(1L, actualConvertResult.getCustomer().longValue());
    assertEquals(1L, actualConvertResult.getOrder().longValue());
    assertTrue(actualConvertResult.getProducts().isEmpty());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getSubtotal());
    assertEquals(new BigDecimal("2.3"), actualConvertResult.getTotal());
  }

  /**
   * Test {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore, Language)} with
   * {@code ShoppingCart}, {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>Then return Totals size is one.
   * </ul>
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#convert(ShoppingCart, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.convert(ShoppingCart, MerchantStore, Language)"
  })
  public void testConvertWithShoppingCartMerchantStoreLanguage_thenReturnTotalsSizeIsOne()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("ShoppingCart cannot be null");
    country.setName("ShoppingCart cannot be null");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("ShoppingCart cannot be null");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("ShoppingCart cannot be null");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("ShoppingCart cannot be null");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("ShoppingCart cannot be null");
    billing.setLongitude("ShoppingCart cannot be null");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("ShoppingCart cannot be null");
    creditCard.setCcExpires("ShoppingCart cannot be null");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("ShoppingCart cannot be null");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("ShoppingCart cannot be null");
    currency.setSupported(true);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("ShoppingCart cannot be null");
    country2.setName("ShoppingCart cannot be null");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("ShoppingCart cannot be null");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("ShoppingCart cannot be null");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("ShoppingCart cannot be null");
    delivery.setCountry(country2);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("ShoppingCart cannot be null");
    delivery.setLongitude("ShoppingCart cannot be null");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("ShoppingCart cannot be null");
    country3.setName("ShoppingCart cannot be null");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("ShoppingCart cannot be null");
    currency2.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("ShoppingCart cannot be null");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("ShoppingCart cannot be null");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("ShoppingCart cannot be null");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Language cannot be null");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("ShoppingCart cannot be null");
    parent.setStoreTemplate("Language cannot be null");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("ShoppingCart cannot be null");
    parent.setStorename("ShoppingCart cannot be null");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("ShoppingCart cannot be null");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("ShoppingCart cannot be null");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("ShoppingCart cannot be null");

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit);
    merchant.setCode("ShoppingCart cannot be null");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("ShoppingCart cannot be null");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Language cannot be null");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("ShoppingCart cannot be null");
    merchant.setStoreTemplate("Language cannot be null");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("ShoppingCart cannot be null");
    merchant.setStorename("ShoppingCart cannot be null");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("ShoppingCart cannot be null");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(zone3);

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Locale.getDefault());
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("ShoppingCart cannot be null");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("ShoppingCart cannot be null");
    order.setShoppingCartCode("ShoppingCart cannot be null");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    OrderTotal orderTotal = new OrderTotal();
    orderTotal.setId(1L);
    orderTotal.setModule("ShoppingCart cannot be null");
    orderTotal.setOrder(order);
    orderTotal.setOrderTotalCode("ShoppingCart cannot be null");
    orderTotal.setOrderTotalType(OrderTotalType.SHIPPING);
    orderTotal.setOrderValueType(OrderValueType.ONE_TIME);
    orderTotal.setSortOrder(1);
    orderTotal.setText("ShoppingCart cannot be null");
    orderTotal.setTitle("Dr");
    orderTotal.setValue(new BigDecimal("2.3"));

    ArrayList<OrderTotal> totals = new ArrayList<>();
    totals.add(orderTotal);

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(totals);
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    // Act
    ReadableShoppingCart actualConvertResult =
        readableShoppingCartMapper.convert(source, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    List<ReadableOrderTotal> totals2 = actualConvertResult.getTotals();
    assertEquals(1, totals2.size());
    ReadableOrderTotal getResult = totals2.get(0);
    assertEquals("ShoppingCart cannot be null", getResult.getCode());
    assertEquals("ShoppingCart cannot be null", getResult.getText());
    assertNull(getResult.getModule());
    assertNull(getResult.getTitle());
    assertNull(getResult.getTotal());
    assertEquals(0, getResult.getOrder());
    assertEquals(0L, getResult.getId().longValue());
    assertFalse(getResult.isDiscounted());
    assertEquals(new BigDecimal("2.3"), getResult.getValue());
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ReadableShoppingCartMapper readableShoppingCartMapper = new ReadableShoppingCartMapper();

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doThrow(new ConversionRuntimeException("An error occurred"))
        .when(destination)
        .setCode(Mockito.<String>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(source).getShoppingCartCode();
    verify(destination).setCode("Shopping Cart Code");
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ReadableShoppingCartMapper readableShoppingCartMapper = new ReadableShoppingCartMapper();

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(source).getCustomerId();
    verify(source).getPromoAdded();
    verify(source).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ReadableShoppingCartMapper readableShoppingCartMapper = new ReadableShoppingCartMapper();

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded()).thenReturn(new java.sql.Date(1L));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(source).getCustomerId();
    verify(source).getPromoAdded();
    verify(source).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage4()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());
    doNothing().when(destination).setPromoCode(Mockito.<String>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source, atLeast(1)).getLineItems();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
    verify(destination).setPromoCode("Promo Code");
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage5()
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
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doThrow(new ConversionRuntimeException("An error occurred"))
        .when(destination)
        .setSubtotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());
    doNothing().when(destination).setPromoCode(Mockito.<String>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source, atLeast(1)).getLineItems();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
    verify(destination).setPromoCode("Promo Code");
    verify(destination).setSubtotal(isA(BigDecimal.class));
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage6()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setId(Mockito.<Long>any());
    doNothing().when(destination).setDisplaySubTotal(Mockito.<String>any());
    doNothing().when(destination).setDisplayTotal(Mockito.<String>any());
    doNothing().when(destination).setOrder(Mockito.<Long>any());
    doNothing().when(destination).setQuantity(anyInt());
    doNothing().when(destination).setSubtotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setTotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());
    doNothing().when(destination).setPromoCode(Mockito.<String>any());

    // Act
    ReadableShoppingCart actualMergeResult =
        readableShoppingCartMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setId(1L);
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
    verify(destination).setDisplaySubTotal("10");
    verify(destination).setDisplayTotal("10");
    verify(destination).setOrder(1L);
    verify(destination).setPromoCode("Promo Code");
    verify(destination).setQuantity(0);
    verify(destination).setSubtotal(isA(BigDecimal.class));
    verify(destination).setTotal(isA(BigDecimal.class));
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage7()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setSubtotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());
    doNothing().when(destination).setPromoCode(Mockito.<String>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            readableShoppingCartMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(pricingService).getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source, atLeast(1)).getLineItems();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
    verify(destination).setPromoCode("Promo Code");
    verify(destination).setSubtotal(isA(BigDecimal.class));
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage8()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(null);
    when(source.getPromoAdded())
        .thenReturn(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setId(Mockito.<Long>any());
    doNothing().when(destination).setDisplaySubTotal(Mockito.<String>any());
    doNothing().when(destination).setDisplayTotal(Mockito.<String>any());
    doNothing().when(destination).setQuantity(anyInt());
    doNothing().when(destination).setSubtotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setTotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());
    doNothing().when(destination).setPromoCode(Mockito.<String>any());

    // Act
    ReadableShoppingCart actualMergeResult =
        readableShoppingCartMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source).getOrderId();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setId(1L);
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
    verify(destination).setDisplaySubTotal("10");
    verify(destination).setDisplayTotal("10");
    verify(destination).setPromoCode("Promo Code");
    verify(destination).setQuantity(0);
    verify(destination).setSubtotal(isA(BigDecimal.class));
    verify(destination).setTotal(isA(BigDecimal.class));
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage9()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getPromoAdded()).thenReturn(null);
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("Promo Code");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setId(Mockito.<Long>any());
    doNothing().when(destination).setDisplaySubTotal(Mockito.<String>any());
    doNothing().when(destination).setDisplayTotal(Mockito.<String>any());
    doNothing().when(destination).setOrder(Mockito.<Long>any());
    doNothing().when(destination).setQuantity(anyInt());
    doNothing().when(destination).setSubtotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setTotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());
    doNothing().when(destination).setPromoCode(Mockito.<String>any());

    // Act
    ReadableShoppingCart actualMergeResult =
        readableShoppingCartMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoAdded();
    verify(source, atLeast(1)).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setId(1L);
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
    verify(destination).setDisplaySubTotal("10");
    verify(destination).setDisplayTotal("10");
    verify(destination).setOrder(1L);
    verify(destination).setPromoCode("Promo Code");
    verify(destination).setQuantity(0);
    verify(destination).setSubtotal(isA(BigDecimal.class));
    verify(destination).setTotal(isA(BigDecimal.class));
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage10()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn(null);
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setId(Mockito.<Long>any());
    doNothing().when(destination).setDisplaySubTotal(Mockito.<String>any());
    doNothing().when(destination).setDisplayTotal(Mockito.<String>any());
    doNothing().when(destination).setOrder(Mockito.<Long>any());
    doNothing().when(destination).setQuantity(anyInt());
    doNothing().when(destination).setSubtotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setTotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());

    // Act
    ReadableShoppingCart actualMergeResult =
        readableShoppingCartMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setId(1L);
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
    verify(destination).setDisplaySubTotal("10");
    verify(destination).setDisplayTotal("10");
    verify(destination).setOrder(1L);
    verify(destination).setQuantity(0);
    verify(destination).setSubtotal(isA(BigDecimal.class));
    verify(destination).setTotal(isA(BigDecimal.class));
    assertSame(destination, actualMergeResult);
  }

  /**
   * Test {@link ReadableShoppingCartMapper#merge(ShoppingCart, ReadableShoppingCart, MerchantStore,
   * Language)} with {@code ShoppingCart}, {@code ReadableShoppingCart}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link ReadableShoppingCartMapper#merge(ShoppingCart,
   * ReadableShoppingCart, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableShoppingCart ReadableShoppingCartMapper.merge(ShoppingCart, ReadableShoppingCart, MerchantStore, Language)"
  })
  public void testMergeWithShoppingCartReadableShoppingCartMerchantStoreLanguage11()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(shoppingCartCalculationService.calculate(
            Mockito.<ShoppingCart>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);

    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getId()).thenReturn(1L);
    when(source.getOrderId()).thenReturn(1L);
    when(source.getCustomerId()).thenReturn(1L);
    when(source.getPromoCode()).thenReturn("");
    when(source.getShoppingCartCode()).thenReturn("Shopping Cart Code");
    when(source.getLineItems()).thenReturn(new HashSet<>());

    ReadableShoppingCart destination = mock(ReadableShoppingCart.class);
    doNothing().when(destination).setId(Mockito.<Long>any());
    doNothing().when(destination).setDisplaySubTotal(Mockito.<String>any());
    doNothing().when(destination).setDisplayTotal(Mockito.<String>any());
    doNothing().when(destination).setOrder(Mockito.<Long>any());
    doNothing().when(destination).setQuantity(anyInt());
    doNothing().when(destination).setSubtotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setTotal(Mockito.<BigDecimal>any());
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setCustomer(Mockito.<Long>any());

    // Act
    ReadableShoppingCart actualMergeResult =
        readableShoppingCartMapper.merge(
            source, destination, mock(MerchantStore.class), mock(Language.class));

    // Assert
    verify(pricingService, atLeast(1))
        .getDisplayAmount(isA(BigDecimal.class), isA(MerchantStore.class));
    verify(shoppingCartCalculationService)
        .calculate(isA(ShoppingCart.class), isA(MerchantStore.class), isA(Language.class));
    verify(source).getCustomerId();
    verify(source).getId();
    verify(source, atLeast(1)).getLineItems();
    verify(source, atLeast(1)).getOrderId();
    verify(source).getPromoCode();
    verify(source).getShoppingCartCode();
    verify(destination).setId(1L);
    verify(destination).setCode("Shopping Cart Code");
    verify(destination).setCustomer(1L);
    verify(destination).setDisplaySubTotal("10");
    verify(destination).setDisplayTotal("10");
    verify(destination).setOrder(1L);
    verify(destination).setQuantity(0);
    verify(destination).setSubtotal(isA(BigDecimal.class));
    verify(destination).setTotal(isA(BigDecimal.class));
    assertSame(destination, actualMergeResult);
  }
}
