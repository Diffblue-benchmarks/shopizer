package com.salesmanager.shop.mapper.inventory;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.price.ProductPrice;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class PersistableProductPriceMapperDiffblueTest {
  /**
   * Test {@link PersistableProductPriceMapper#convert(PersistableProductPrice, MerchantStore,
   * Language)} with {@code PersistableProductPrice}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#convert(PersistableProductPrice,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.convert(PersistableProductPrice, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductPriceMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableProductPriceMapper persistableProductPriceMapper =
        new PersistableProductPriceMapper();
    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getId()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableProductPriceMapper persistableProductPriceMapper =
        new PersistableProductPriceMapper();
    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getId()).thenThrow(new ConversionRuntimeException("An error occurred"));
    when(source.getSku()).thenReturn("Sku");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, mock(ProductPrice.class), mock(MerchantStore.class), mock(Language.class)));
    verify(source).getSku();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductPriceMapper#merge(PersistableProductPrice, ProductPrice,
   * MerchantStore, Language)} with {@code PersistableProductPrice}, {@code ProductPrice}, {@code
   * MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableProductPriceMapper#merge(PersistableProductPrice,
   * ProductPrice, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductPrice PersistableProductPriceMapper.merge(PersistableProductPrice, ProductPrice, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductPriceProductPriceMerchantStoreLanguage2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableProductPriceMapper persistableProductPriceMapper =
        new PersistableProductPriceMapper();
    PersistableProductPrice source = mock(PersistableProductPrice.class);
    when(source.getId()).thenReturn(1L);
    when(source.getSku()).thenReturn("Sku");
    ProductPrice destination = mock(ProductPrice.class);
    doThrow(new ConversionRuntimeException("An error occurred"))
        .when(destination)
        .setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductPriceMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(destination).setId(1L);
    verify(source).getSku();
    verify(source).getId();
  }
}
