package com.salesmanager.shop.mapper.catalog;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.attribute.ProductOptionSet;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.catalog.product.attribute.optionset.PersistableProductOptionSet;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class PersistableProductOptionSetMapperDiffblueTest {
  /**
   * Test {@link PersistableProductOptionSetMapper#merge(PersistableProductOptionSet,
   * ProductOptionSet, MerchantStore, Language)} with {@code PersistableProductOptionSet}, {@code
   * ProductOptionSet}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductOptionSetMapper#merge(PersistableProductOptionSet, ProductOptionSet,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductOptionSet PersistableProductOptionSetMapper.merge(PersistableProductOptionSet, ProductOptionSet, MerchantStore, Language)"
  })
  public void testMergeWithPersistableProductOptionSetProductOptionSetMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableProductOptionSetMapper persistableProductOptionSetMapper =
        new PersistableProductOptionSetMapper();
    PersistableProductOptionSet source = mock(PersistableProductOptionSet.class);
    when(source.getId()).thenReturn(1L);
    ProductOptionSet destination = mock(ProductOptionSet.class);
    doThrow(new ConversionRuntimeException("An error occurred"))
        .when(destination)
        .setId(Mockito.<Long>any());

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            persistableProductOptionSetMapper.merge(
                source, destination, mock(MerchantStore.class), mock(Language.class)));
    verify(destination).setId(1L);
    verify(source).getId();
  }
}
