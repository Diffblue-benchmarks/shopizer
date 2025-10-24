package com.salesmanager.shop.mapper.tax;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.model.tax.PersistableTaxRate;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableTaxRateMapperDiffblueTest {
  /**
   * Test {@link PersistableTaxRateMapper#convert(PersistableTaxRate, MerchantStore, Language)} with
   * {@code PersistableTaxRate}, {@code MerchantStore}, {@code Language}.
   *
   * <p>Method under test: {@link PersistableTaxRateMapper#convert(PersistableTaxRate,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.tax.taxrate.TaxRate PersistableTaxRateMapper.convert(PersistableTaxRate, MerchantStore, Language)"
  })
  public void testConvertWithPersistableTaxRateMerchantStoreLanguage() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    PersistableTaxRateMapper persistableTaxRateMapper = new PersistableTaxRateMapper();
    PersistableTaxRate source = mock(PersistableTaxRate.class);
    when(source.getId()).thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () ->
            persistableTaxRateMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(source).getId();
  }
}
