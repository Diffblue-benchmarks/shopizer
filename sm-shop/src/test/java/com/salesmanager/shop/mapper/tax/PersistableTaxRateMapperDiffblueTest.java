package com.salesmanager.shop.mapper.tax;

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
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.business.services.reference.zone.ZoneService;
import com.salesmanager.core.business.services.tax.TaxClassService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.shop.model.tax.PersistableTaxRate;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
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
public class PersistableTaxRateMapperDiffblueTest {
  @Mock private CountryService countryService;

  @InjectMocks private PersistableTaxRateMapper persistableTaxRateMapper;

  @Mock private TaxClassService taxClassService;

  @Mock private ZoneService zoneService;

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
  public void testConvertWithPersistableTaxRateMerchantStoreLanguage2() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(countryService.getByCode(Mockito.<String>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    PersistableTaxRate source = mock(PersistableTaxRate.class);
    when(source.getPriority()).thenReturn(1);
    when(source.getId()).thenReturn(1L);
    when(source.getCountry()).thenReturn("GB");
    when(source.getCode()).thenReturn("Code");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () ->
            persistableTaxRateMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(countryService).getByCode("GB");
    verify(source).getId();
    verify(source).getCountry();
    verify(source).getCode();
    verify(source).getPriority();
  }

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
  public void testConvertWithPersistableTaxRateMerchantStoreLanguage3() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    when(zoneService.getByCode(Mockito.<String>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    PersistableTaxRate source = mock(PersistableTaxRate.class);
    when(source.getPriority()).thenReturn(1);
    when(source.getId()).thenReturn(1L);
    when(source.getCountry()).thenReturn("GB");
    when(source.getZone()).thenReturn("Zone");
    when(source.getCode()).thenReturn("Code");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () ->
            persistableTaxRateMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(countryService).getByCode("GB");
    verify(zoneService).getByCode("Zone");
    verify(source).getId();
    verify(source).getCountry();
    verify(source).getZone();
    verify(source).getCode();
    verify(source).getPriority();
  }

  /**
   * Test {@link PersistableTaxRateMapper#convert(PersistableTaxRate, MerchantStore, Language)} with
   * {@code PersistableTaxRate}, {@code MerchantStore}, {@code Language}.
   *
   * <ul>
   *   <li>Then calls {@link TaxClassService#getByCode(String, MerchantStore)}.
   * </ul>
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
  public void testConvertWithPersistableTaxRateMerchantStoreLanguage_thenCallsGetByCode()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    when(taxClassService.getByCode(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneService.getByCode(Mockito.<String>any())).thenReturn(zone);

    PersistableTaxRate source = mock(PersistableTaxRate.class);
    when(source.getPriority()).thenReturn(1);
    when(source.getId()).thenReturn(1L);
    when(source.getCountry()).thenReturn("GB");
    when(source.getTaxClass()).thenReturn("Tax Class");
    when(source.getZone()).thenReturn("Zone");
    when(source.getCode()).thenReturn("Code");

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () ->
            persistableTaxRateMapper.convert(
                source, mock(MerchantStore.class), mock(Language.class)));
    verify(countryService).getByCode("GB");
    verify(zoneService).getByCode("Zone");
    verify(taxClassService).getByCode(eq("Tax Class"), isA(MerchantStore.class));
    verify(source).getId();
    verify(source).getCountry();
    verify(source).getTaxClass();
    verify(source, atLeast(1)).getZone();
    verify(source).getCode();
    verify(source).getPriority();
  }
}
