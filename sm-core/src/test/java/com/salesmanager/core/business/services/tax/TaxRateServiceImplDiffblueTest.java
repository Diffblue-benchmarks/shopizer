package com.salesmanager.core.business.services.tax;

import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.tax.TaxRateRepository;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.tax.taxclass.TaxClass;
import com.salesmanager.core.model.tax.taxrate.TaxRate;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class TaxRateServiceImplDiffblueTest {
  /**
   * Test {@link TaxRateServiceImpl#listByStore(MerchantStore)} with {@code store}.
   *
   * <p>Method under test: {@link TaxRateServiceImpl#listByStore(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List TaxRateServiceImpl.listByStore(MerchantStore)"})
  public void testListByStoreWithStore() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TaxRateRepository taxRateRepository = mock(TaxRateRepository.class);
    when(taxRateRepository.findByStore(Mockito.<Integer>any())).thenReturn(new ArrayList<>());
    TaxRateServiceImpl taxRateServiceImpl = new TaxRateServiceImpl(taxRateRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);

    // Act
    List<TaxRate> actualListByStoreResult = taxRateServiceImpl.listByStore(store);

    // Assert
    verify(taxRateRepository).findByStore(1);
    verify(store).getId();
    assertTrue(actualListByStoreResult.isEmpty());
  }

  /**
   * Test {@link TaxRateServiceImpl#listByStore(MerchantStore, Language)} with {@code store}, {@code
   * language}.
   *
   * <p>Method under test: {@link TaxRateServiceImpl#listByStore(MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List TaxRateServiceImpl.listByStore(MerchantStore, Language)"})
  public void testListByStoreWithStoreLanguage() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TaxRateRepository taxRateRepository = mock(TaxRateRepository.class);
    when(taxRateRepository.findByStoreAndLanguage(Mockito.<Integer>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    TaxRateServiceImpl taxRateServiceImpl = new TaxRateServiceImpl(taxRateRepository);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);
    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<TaxRate> actualListByStoreResult = taxRateServiceImpl.listByStore(store, language);

    // Assert
    verify(taxRateRepository).findByStoreAndLanguage(1, 1);
    verify(store).getId();
    verify(language).getId();
    assertTrue(actualListByStoreResult.isEmpty());
  }

  /**
   * Test {@link TaxRateServiceImpl#listByCountryZoneAndTaxClass(Country, Zone, TaxClass,
   * MerchantStore, Language)}.
   *
   * <p>Method under test: {@link TaxRateServiceImpl#listByCountryZoneAndTaxClass(Country, Zone,
   * TaxClass, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List TaxRateServiceImpl.listByCountryZoneAndTaxClass(Country, Zone, TaxClass, MerchantStore, Language)"
  })
  public void testListByCountryZoneAndTaxClass() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TaxRateRepository taxRateRepository = mock(TaxRateRepository.class);
    when(taxRateRepository.findByMerchantAndZoneAndCountryAndLanguage(
            Mockito.<Integer>any(),
            Mockito.<Long>any(),
            Mockito.<Integer>any(),
            Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    TaxRateServiceImpl taxRateServiceImpl = new TaxRateServiceImpl(taxRateRepository);
    Country country = mock(Country.class);
    when(country.getId()).thenReturn(1);
    Zone zone = mock(Zone.class);
    when(zone.getId()).thenReturn(1L);
    TaxClass taxClass = mock(TaxClass.class);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);
    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<TaxRate> actualListByCountryZoneAndTaxClassResult =
        taxRateServiceImpl.listByCountryZoneAndTaxClass(country, zone, taxClass, store, language);

    // Assert
    verify(taxRateRepository).findByMerchantAndZoneAndCountryAndLanguage(1, 1L, 1, 1);
    verify(store).getId();
    verify(country).getId();
    verify(language).getId();
    verify(zone).getId();
    assertTrue(actualListByCountryZoneAndTaxClassResult.isEmpty());
  }

  /**
   * Test {@link TaxRateServiceImpl#listByCountryStateProvinceAndTaxClass(Country, String, TaxClass,
   * MerchantStore, Language)}.
   *
   * <p>Method under test: {@link TaxRateServiceImpl#listByCountryStateProvinceAndTaxClass(Country,
   * String, TaxClass, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List TaxRateServiceImpl.listByCountryStateProvinceAndTaxClass(Country, String, TaxClass, MerchantStore, Language)"
  })
  public void testListByCountryStateProvinceAndTaxClass() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TaxRateRepository taxRateRepository = mock(TaxRateRepository.class);
    when(taxRateRepository.findByMerchantAndProvinceAndCountryAndLanguage(
            Mockito.<Integer>any(),
            Mockito.<String>any(),
            Mockito.<Integer>any(),
            Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());
    TaxRateServiceImpl taxRateServiceImpl = new TaxRateServiceImpl(taxRateRepository);
    Country country = mock(Country.class);
    when(country.getId()).thenReturn(1);
    TaxClass taxClass = mock(TaxClass.class);
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenReturn(1);
    Language language = mock(Language.class);
    when(language.getId()).thenReturn(1);

    // Act
    List<TaxRate> actualListByCountryStateProvinceAndTaxClassResult =
        taxRateServiceImpl.listByCountryStateProvinceAndTaxClass(
            country, "MD", taxClass, store, language);

    // Assert
    verify(taxRateRepository).findByMerchantAndProvinceAndCountryAndLanguage(1, "MD", 1, 1);
    verify(store).getId();
    verify(country).getId();
    verify(language).getId();
    assertTrue(actualListByCountryStateProvinceAndTaxClassResult.isEmpty());
  }

  /**
   * Test {@link TaxRateServiceImpl#delete(TaxRate)} with {@code TaxRate}.
   *
   * <p>Method under test: {@link TaxRateServiceImpl#delete(TaxRate)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void TaxRateServiceImpl.delete(TaxRate)"})
  public void testDeleteWithTaxRate() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    TaxRateRepository taxRateRepository = mock(TaxRateRepository.class);
    doNothing().when(taxRateRepository).delete(Mockito.<TaxRate>any());

    // Act
    new TaxRateServiceImpl(taxRateRepository).delete(mock(TaxRate.class));

    // Assert
    verify(taxRateRepository).delete(isA(TaxRate.class));
  }
}
