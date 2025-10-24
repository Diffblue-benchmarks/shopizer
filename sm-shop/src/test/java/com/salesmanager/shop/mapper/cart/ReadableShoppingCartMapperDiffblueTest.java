package com.salesmanager.shop.mapper.cart;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.shoppingcart.ShoppingCart;
import com.salesmanager.shop.model.shoppingcart.ReadableShoppingCart;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import java.sql.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class ReadableShoppingCartMapperDiffblueTest {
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
   * <ul>
   *   <li>Then calls {@link Date#toInstant()}.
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
  public void testConvertWithShoppingCartMerchantStoreLanguage_thenCallsToInstant() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ReadableShoppingCartMapper readableShoppingCartMapper = new ReadableShoppingCartMapper();
    Date date = mock(Date.class);
    when(date.toInstant()).thenThrow(new ConversionRuntimeException("An error occurred"));
    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded()).thenReturn(date);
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
    verify(date).toInstant();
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
    Date date = mock(Date.class);
    when(date.toInstant()).thenThrow(new ConversionRuntimeException("An error occurred"));
    ShoppingCart source = mock(ShoppingCart.class);
    when(source.getPromoAdded()).thenReturn(date);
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
    verify(date).toInstant();
  }
}
