package com.salesmanager.shop.mapper.catalog;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductOptionService;
import com.salesmanager.core.model.catalog.product.variation.ProductVariation;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.variation.PersistableProductVariation;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class PersistableProductVariationMapperDiffblueTest {
  @InjectMocks private PersistableProductVariationMapper persistableProductVariationMapper;

  @Mock private ProductOptionService productOptionService;

  /**
   * Test {@link PersistableProductVariationMapper#convert(PersistableProductVariation,
   * MerchantStore, Language)} with {@code PersistableProductVariation}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductVariationMapper#convert(PersistableProductVariation, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductVariation PersistableProductVariationMapper.convert(PersistableProductVariation, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductVariationMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productOptionService.getById(Mockito.<MerchantStore>any(), Mockito.<Long>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductVariation source = mock(PersistableProductVariation.class);
    when(source.getOption()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getCode()).thenReturn("Code");

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductVariationMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productOptionService).getById(isA(MerchantStore.class), eq(1L));
    verify(source).getOption();
    verify(source).getCode();
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductVariationMapper#merge(PersistableProductVariation,
   * ProductVariation, MerchantStore, Language)} with {@code PersistableProductVariation}, {@code
   * ProductVariation}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductVariationMapper#merge(PersistableProductVariation, ProductVariation,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductVariation PersistableProductVariationMapper.merge(PersistableProductVariation, ProductVariation, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductVariationProductVariationMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableProductVariation source = mock(PersistableProductVariation.class);
    when(source.getId()).thenReturn(1L);

    ProductVariation destination = mock(ProductVariation.class);
    doThrow(new ConversionRuntimeException("An error occurred"))
        .when(destination)
        .setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductVariationMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(destination).setId(1L);
    verify(source).getId();
  }

  /**
   * Test {@link PersistableProductVariationMapper#merge(PersistableProductVariation,
   * ProductVariation, MerchantStore, Language)} with {@code PersistableProductVariation}, {@code
   * ProductVariation}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductVariationMapper#merge(PersistableProductVariation, ProductVariation,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductVariation PersistableProductVariationMapper.merge(PersistableProductVariation, ProductVariation, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductVariationProductVariationMerchantStoreLanguage2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productOptionService.getById(Mockito.<MerchantStore>any(), Mockito.<Long>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    PersistableProductVariation source = mock(PersistableProductVariation.class);
    when(source.getOption()).thenReturn(1L);
    when(source.getId()).thenReturn(1L);
    when(source.getCode()).thenReturn("Code");

    ProductVariation destination = mock(ProductVariation.class);
    doNothing().when(destination).setCode(Mockito.<String>any());
    doNothing().when(destination).setId(Mockito.<Long>any());
    doNothing().when(destination).setMerchantStore(Mockito.<MerchantStore>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductVariationMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(productOptionService).getById(isA(MerchantStore.class), eq(1L));
    verify(destination).setCode("Code");
    verify(destination).setId(1L);
    verify(destination).setMerchantStore(isA(MerchantStore.class));
    verify(source).getOption();
    verify(source).getCode();
    verify(source).getId();
  }
}
