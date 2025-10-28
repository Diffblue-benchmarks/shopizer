package com.salesmanager.shop.mapper.catalog;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.product.attribute.ProductOptionService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.attribute.PersistableProductAttribute;
import com.salesmanager.shop.model.catalog.product.attribute.ProductPropertyOption;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class PersistableProductAttributeMapperDiffblueTest {
  @InjectMocks private PersistableProductAttributeMapper persistableProductAttributeMapper;

  @Mock private ProductOptionService productOptionService;

  /**
   * Test {@link PersistableProductAttributeMapper#convert(PersistableProductAttribute,
   * MerchantStore, Language)} with {@code PersistableProductAttribute}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductAttributeMapper#convert(PersistableProductAttribute, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.catalog.product.attribute.ProductAttribute PersistableProductAttributeMapper.convert(PersistableProductAttribute, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductAttributeMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productOptionService.getById(Mockito.<Long>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ProductPropertyOption productPropertyOption = new ProductPropertyOption();
    productPropertyOption.setId(1L);
    productPropertyOption.setReadOnly(true);
    productPropertyOption.setType("Type");
    productPropertyOption.setCode(" ");

    PersistableProductAttribute source = mock(PersistableProductAttribute.class);
    when(source.getOption()).thenReturn(productPropertyOption);

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductAttributeMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productOptionService).getById(1L);
    verify(source, atLeast(1)).getOption();
  }

  /**
   * Test {@link PersistableProductAttributeMapper#convert(PersistableProductAttribute,
   * MerchantStore, Language)} with {@code PersistableProductAttribute}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductAttributeMapper#convert(PersistableProductAttribute, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.catalog.product.attribute.ProductAttribute PersistableProductAttributeMapper.convert(PersistableProductAttribute, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductAttributeMerchantStoreLanguage2() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productOptionService.getByCode(Mockito.<MerchantStore>any(), Mockito.<String>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ProductPropertyOption productPropertyOption = new ProductPropertyOption();
    productPropertyOption.setId(1L);
    productPropertyOption.setReadOnly(true);
    productPropertyOption.setType("Type");
    productPropertyOption.setCode("0");

    PersistableProductAttribute source = mock(PersistableProductAttribute.class);
    when(source.getOption()).thenReturn(productPropertyOption);

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductAttributeMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productOptionService).getByCode(isA(MerchantStore.class), eq("0"));
    verify(source, atLeast(1)).getOption();
  }

  /**
   * Test {@link PersistableProductAttributeMapper#convert(PersistableProductAttribute,
   * MerchantStore, Language)} with {@code PersistableProductAttribute}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductAttributeMapper#convert(PersistableProductAttribute, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.catalog.product.attribute.ProductAttribute PersistableProductAttributeMapper.convert(PersistableProductAttribute, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductAttributeMerchantStoreLanguage3() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productOptionService.getById(Mockito.<Long>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ProductPropertyOption productPropertyOption = new ProductPropertyOption();
    productPropertyOption.setId(1L);
    productPropertyOption.setReadOnly(true);
    productPropertyOption.setType("Type");
    productPropertyOption.setCode("");

    PersistableProductAttribute source = mock(PersistableProductAttribute.class);
    when(source.getOption()).thenReturn(productPropertyOption);

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductAttributeMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productOptionService).getById(1L);
    verify(source, atLeast(1)).getOption();
  }

  /**
   * Test {@link PersistableProductAttributeMapper#convert(PersistableProductAttribute,
   * MerchantStore, Language)} with {@code PersistableProductAttribute}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductAttributeMapper#convert(PersistableProductAttribute, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.catalog.product.attribute.ProductAttribute PersistableProductAttributeMapper.convert(PersistableProductAttribute, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductAttributeMerchantStoreLanguage4() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productOptionService.getById(Mockito.<Long>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    ProductPropertyOption productPropertyOption = new ProductPropertyOption();
    productPropertyOption.setId(1L);
    productPropertyOption.setReadOnly(true);
    productPropertyOption.setType("Type");
    productPropertyOption.setCode(null);

    PersistableProductAttribute source = mock(PersistableProductAttribute.class);
    when(source.getOption()).thenReturn(productPropertyOption);

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductAttributeMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(productOptionService).getById(1L);
    verify(source, atLeast(1)).getOption();
  }
}
