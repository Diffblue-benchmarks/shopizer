package com.salesmanager.shop.store.controller.country.facade;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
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
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.country.CountryDescription;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.reference.zone.ZoneDescription;
import com.salesmanager.shop.model.references.ReadableCountry;
import com.salesmanager.shop.model.references.ReadableZone;
import com.salesmanager.shop.store.api.exception.ConversionRuntimeException;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class CountryFacadeImplDiffblueTest {
  @InjectMocks private CountryFacadeImpl countryFacadeImpl;

  @Mock private CountryService countryService;

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor) ModifiedBy is {@code Jan 1, 2020 9:00am
   *       GMT+0100}.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_givenAuditSectionModifiedByIsJan12020900amGmt0100()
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

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone2);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection2);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(3);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone3);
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

    ZoneDescription zoneDescription = new ZoneDescription();
    zoneDescription.setAuditSection(auditSection);
    zoneDescription.setDescription("The characteristics of someone or something");
    zoneDescription.setId(1L);
    zoneDescription.setLanguage(language);
    zoneDescription.setName("Name");
    zoneDescription.setTitle("Dr");
    zoneDescription.setZone(zone);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Language language2 = new Language();
    language2.setAuditSection(auditSection4);
    language2.setCode("42");
    language2.setId(2);
    language2.setSortOrder(1);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("42");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(2L);
    geoZone4.setName("42");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone4);
    country3.setId(2);
    country3.setIsoCode("42");
    country3.setName("42");
    country3.setSupported(false);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("42");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(2L);
    zone2.setName("42");

    ZoneDescription zoneDescription2 = new ZoneDescription();
    zoneDescription2.setAuditSection(auditSection3);
    zoneDescription2.setDescription("Description");
    zoneDescription2.setId(2L);
    zoneDescription2.setLanguage(language2);
    zoneDescription2.setName("42");
    zoneDescription2.setTitle("Mr");
    zoneDescription2.setZone(zone2);

    ArrayList<ZoneDescription> descriptions = new ArrayList<>();
    descriptions.add(zoneDescription2);
    descriptions.add(zoneDescription);

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country);
    zone3.setDescriptons(descriptions);
    zone3.setId(1L);
    zone3.setName("Name");

    HashSet<Zone> zones = new HashSet<>();
    zones.add(zone3);

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(zones);

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country4);
    when(countryService.listCountryZones(Mockito.<Language>any())).thenReturn(countryList);

    Language language3 = mock(Language.class);
    when(language3.getId()).thenReturn(1);

    // Act
    List<ReadableCountry> actualListCountryZones =
        countryFacadeImpl.getListCountryZones(language3, mock(MerchantStore.class));

    // Assert
    verify(countryService).listCountryZones(isA(Language.class));
    verify(language3, atLeast(1)).getId();
    assertEquals(1, actualListCountryZones.size());
    List<ReadableZone> zones2 = actualListCountryZones.get(0).getZones();
    assertEquals(1, zones2.size());
    ReadableZone getResult = zones2.get(0);
    assertEquals("Iso Code", getResult.getCountryCode());
    assertEquals("Name", getResult.getName());
    assertNull(getResult.getCode());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code 42}.
   *   <li>When {@link Language}.
   *   <li>Then return size is two.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_givenGeoZoneCodeIs42_whenLanguage_thenReturnSizeIsTwo()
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

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("42");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(2L);
    geoZone2.setName("42");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(2);
    country2.setIsoCode("42");
    country2.setName("42");
    country2.setSupported(false);
    country2.setZones(new HashSet<>());

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country2);
    countryList.add(country);
    when(countryService.listCountryZones(Mockito.<Language>any())).thenReturn(countryList);

    // Act
    List<ReadableCountry> actualListCountryZones =
        countryFacadeImpl.getListCountryZones(mock(Language.class), mock(MerchantStore.class));

    // Assert
    verify(countryService).listCountryZones(isA(Language.class));
    assertEquals(2, actualListCountryZones.size());
    ReadableCountry getResult = actualListCountryZones.get(0);
    assertEquals("42", getResult.getCode());
    ReadableCountry getResult2 = actualListCountryZones.get(1);
    assertEquals("Iso Code", getResult2.getCode());
    assertNull(getResult2.getName());
    assertEquals(1L, getResult2.getId().longValue());
    assertEquals(2L, getResult.getId().longValue());
    assertFalse(getResult.isSupported());
    assertTrue(getResult2.isSupported());
    assertTrue(getResult2.getZones().isEmpty());
  }

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   *   <li>Then return first Name is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_givenGeoZoneCodeIsCode_thenReturnFirstNameIsNull()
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

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country);
    when(countryService.listCountryZones(Mockito.<Language>any())).thenReturn(countryList);

    // Act
    List<ReadableCountry> actualListCountryZones =
        countryFacadeImpl.getListCountryZones(mock(Language.class), mock(MerchantStore.class));

    // Assert
    verify(countryService).listCountryZones(isA(Language.class));
    assertEquals(1, actualListCountryZones.size());
    ReadableCountry getResult = actualListCountryZones.get(0);
    assertEquals("Iso Code", getResult.getCode());
    assertNull(getResult.getName());
    assertEquals(1L, getResult.getId().longValue());
    assertTrue(getResult.isSupported());
    assertTrue(getResult.getZones().isEmpty());
  }

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then return first Zones first Name is {@code Name}.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_givenOne_thenReturnFirstZonesFirstNameIsName()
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

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone2);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection2);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(3);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone3);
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

    ZoneDescription zoneDescription = new ZoneDescription();
    zoneDescription.setAuditSection(auditSection);
    zoneDescription.setDescription("The characteristics of someone or something");
    zoneDescription.setId(1L);
    zoneDescription.setLanguage(language);
    zoneDescription.setName("Name");
    zoneDescription.setTitle("Dr");
    zoneDescription.setZone(zone);

    ArrayList<ZoneDescription> descriptions = new ArrayList<>();
    descriptions.add(zoneDescription);

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country);
    zone2.setDescriptons(descriptions);
    zone2.setId(1L);
    zone2.setName("Name");

    HashSet<Zone> zones = new HashSet<>();
    zones.add(zone2);

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(zones);

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country3);
    when(countryService.listCountryZones(Mockito.<Language>any())).thenReturn(countryList);

    Language language2 = mock(Language.class);
    when(language2.getId()).thenReturn(1);

    // Act
    List<ReadableCountry> actualListCountryZones =
        countryFacadeImpl.getListCountryZones(language2, mock(MerchantStore.class));

    // Assert
    verify(countryService).listCountryZones(isA(Language.class));
    verify(language2).getId();
    assertEquals(1, actualListCountryZones.size());
    List<ReadableZone> zones2 = actualListCountryZones.get(0).getZones();
    assertEquals(1, zones2.size());
    ReadableZone getResult = zones2.get(0);
    assertEquals("Iso Code", getResult.getCountryCode());
    assertEquals("Name", getResult.getName());
    assertNull(getResult.getCode());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link Zone#Zone()} Code is {@code Code}.
   *   <li>Then return first Zones first Name is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_givenZoneCodeIsCode_thenReturnFirstZonesFirstNameIsNull()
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

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone2);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    HashSet<Zone> zones = new HashSet<>();
    zones.add(zone);

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(zones);

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country2);
    when(countryService.listCountryZones(Mockito.<Language>any())).thenReturn(countryList);

    // Act
    List<ReadableCountry> actualListCountryZones =
        countryFacadeImpl.getListCountryZones(mock(Language.class), mock(MerchantStore.class));

    // Assert
    verify(countryService).listCountryZones(isA(Language.class));
    assertEquals(1, actualListCountryZones.size());
    List<ReadableZone> zones2 = actualListCountryZones.get(0).getZones();
    assertEquals(1, zones2.size());
    ReadableZone getResult = zones2.get(0);
    assertEquals("Iso Code", getResult.getCountryCode());
    assertNull(getResult.getName());
    assertNull(getResult.getCode());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Then return first Name is {@code Name}.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_thenReturnFirstNameIsName() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection2);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(3);

    CountryDescription countryDescription = new CountryDescription();
    countryDescription.setAuditSection(auditSection);
    countryDescription.setCountry(country);
    countryDescription.setDescription("The characteristics of someone or something");
    countryDescription.setId(1L);
    countryDescription.setLanguage(language);
    countryDescription.setName("Name");
    countryDescription.setTitle("Dr");

    HashSet<CountryDescription> descriptions = new HashSet<>();
    descriptions.add(countryDescription);

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(descriptions);
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country2);
    when(countryService.listCountryZones(Mockito.<Language>any())).thenReturn(countryList);

    // Act
    List<ReadableCountry> actualListCountryZones =
        countryFacadeImpl.getListCountryZones(mock(Language.class), mock(MerchantStore.class));

    // Assert
    verify(countryService).listCountryZones(isA(Language.class));
    assertEquals(1, actualListCountryZones.size());
    ReadableCountry getResult = actualListCountryZones.get(0);
    assertEquals("Iso Code", getResult.getCode());
    assertEquals("Name", getResult.getName());
    assertEquals(1L, getResult.getId().longValue());
    assertTrue(getResult.isSupported());
    assertTrue(getResult.getZones().isEmpty());
  }

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ConversionRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_thenThrowConversionRuntimeException()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(countryService.listCountryZones(Mockito.<Language>any()))
        .thenThrow(new ConversionRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ConversionRuntimeException.class,
        () ->
            countryFacadeImpl.getListCountryZones(mock(Language.class), mock(MerchantStore.class)));
    verify(countryService).listCountryZones(isA(Language.class));
  }

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_thenThrowServiceRuntimeException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(countryService.listCountryZones(Mockito.<Language>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () ->
            countryFacadeImpl.getListCountryZones(mock(Language.class), mock(MerchantStore.class)));
    verify(countryService).listCountryZones(isA(Language.class));
  }

  /**
   * Test {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>When {@link Language}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link CountryFacadeImpl#getListCountryZones(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryFacadeImpl.getListCountryZones(Language, MerchantStore)"})
  public void testGetListCountryZones_whenLanguage_thenReturnEmpty() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(countryService.listCountryZones(Mockito.<Language>any())).thenReturn(new ArrayList<>());

    // Act
    List<ReadableCountry> actualListCountryZones =
        countryFacadeImpl.getListCountryZones(mock(Language.class), mock(MerchantStore.class));

    // Assert
    verify(countryService).listCountryZones(isA(Language.class));
    assertTrue(actualListCountryZones.isEmpty());
  }
}
