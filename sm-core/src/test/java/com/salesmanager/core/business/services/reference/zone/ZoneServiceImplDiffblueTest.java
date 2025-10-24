package com.salesmanager.core.business.services.reference.zone;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.reference.zone.ZoneRepository;
import com.salesmanager.core.business.utils.CacheUtils;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.reference.zone.ZoneDescription;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ZoneServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ZoneServiceImplDiffblueTest {
  @MockBean(name = "cache")
  private CacheUtils cacheUtils;

  @MockBean private ZoneRepository zoneRepository;

  @Autowired private ZoneServiceImpl zoneServiceImpl;

  /**
   * Test {@link ZoneServiceImpl#getByCode(String)}.
   *
   * <p>Method under test: {@link ZoneServiceImpl#getByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Zone ZoneServiceImpl.getByCode(String)"})
  public void testGetByCode() {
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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneRepository.findByCode(Mockito.<String>any())).thenReturn(zone);

    // Act
    Zone actualByCode = zoneServiceImpl.getByCode("Code");

    // Assert
    verify(zoneRepository).findByCode("Code");
    assertSame(zone, actualByCode);
  }

  /**
   * Test {@link ZoneServiceImpl#addDescription(Zone, ZoneDescription)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>Then calls {@link Zone#getDescriptions()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#addDescription(Zone, ZoneDescription)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ZoneServiceImpl.addDescription(Zone, ZoneDescription)"})
  public void testAddDescription_givenNull_thenCallsGetDescriptions() throws ServiceException {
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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneRepository.saveAndFlush(Mockito.<Zone>any())).thenReturn(zone);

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
    Zone zone2 = mock(Zone.class);
    when(zone2.getDescriptions()).thenReturn(null);
    doNothing().when(zone2).setCode(Mockito.<String>any());
    doNothing().when(zone2).setCountry(Mockito.<Country>any());
    doNothing().when(zone2).setDescriptons(Mockito.<List<ZoneDescription>>any());
    doNothing().when(zone2).setId(Mockito.<Long>any());
    doNothing().when(zone2).setName(Mockito.<String>any());
    zone2.setCode("Code");
    zone2.setCountry(country2);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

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
    language.setSortOrder(1);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country3);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    ZoneDescription description = new ZoneDescription();
    description.setAuditSection(auditSection);
    description.setDescription("The characteristics of someone or something");
    description.setId(1L);
    description.setLanguage(language);
    description.setName("Name");
    description.setTitle("Dr");
    description.setZone(zone3);

    // Act
    zoneServiceImpl.addDescription(zone2, description);

    // Assert that nothing has changed
    verify(zone2).getDescriptions();
    verify(zone2).setCode("Code");
    verify(zone2).setCountry(isA(Country.class));
    verify(zone2, atLeast(1)).setDescriptons(Mockito.<List<ZoneDescription>>any());
    verify(zone2).setId(1L);
    verify(zone2).setName("Name");
    verify(zoneRepository).saveAndFlush(isA(Zone.class));
    assertSame(auditSection, description.getAuditSection());
    assertSame(language, description.getLanguage());
    assertSame(zone3, description.getZone());
  }

  /**
   * Test {@link ZoneServiceImpl#addDescription(Zone, ZoneDescription)}.
   *
   * <ul>
   *   <li>When {@link Zone#Zone()} Code is {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#addDescription(Zone, ZoneDescription)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ZoneServiceImpl.addDescription(Zone, ZoneDescription)"})
  public void testAddDescription_whenZoneCodeIsCode() throws ServiceException {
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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");
    when(zoneRepository.saveAndFlush(Mockito.<Zone>any())).thenReturn(zone);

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

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country2);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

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
    language.setSortOrder(1);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country3);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    ZoneDescription description = new ZoneDescription();
    description.setAuditSection(auditSection);
    description.setDescription("The characteristics of someone or something");
    description.setId(1L);
    description.setLanguage(language);
    description.setName("Name");
    description.setTitle("Dr");
    description.setZone(zone3);

    // Act
    zoneServiceImpl.addDescription(zone2, description);

    // Assert
    verify(zoneRepository).saveAndFlush(isA(Zone.class));
    assertSame(auditSection, description.getAuditSection());
    assertSame(language, description.getLanguage());
    assertSame(zone3, description.getZone());
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(String, Language)} with {@code countryCode}, {@code
   * language}.
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(String, Language)"})
  public void testGetZonesWithCountryCodeLanguage() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn("From Cache");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones("GB", language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_GB_Code");
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(String, Language)} with {@code countryCode}, {@code
   * language}.
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(String, Language)"})
  public void testGetZonesWithCountryCodeLanguage2() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(new ArrayList<>());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones("GB", language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_GB_Code");
    assertTrue(actualZones.isEmpty());
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(String, Language)} with {@code countryCode}, {@code
   * language}.
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(String, Language)"})
  public void testGetZonesWithCountryCodeLanguage3() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    when(zoneRepository.listByLanguageAndCountry(Mockito.<String>any(), Mockito.<Integer>any()))
        .thenThrow(new RuntimeException());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones("GB", language);

    // Assert
    verify(zoneRepository).listByLanguageAndCountry("GB", 1);
    verify(cacheUtils).getFromCache("ZONES_GB_Code");
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(String, Language)} with {@code countryCode}, {@code
   * language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} throw {@link
   *       Exception#Exception()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(String, Language)"})
  public void testGetZonesWithCountryCodeLanguage_givenBeanNameCacheGetFromCacheThrowException()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenThrow(new Exception());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones("GB", language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_GB_Code");
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(String, Language)} with {@code countryCode}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then calls {@link Language#getCode()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(String, Language)"})
  public void testGetZonesWithCountryCodeLanguage_thenCallsGetCode() throws ServiceException {
    // Arrange
    ZoneServiceImpl zoneServiceImpl = new ZoneServiceImpl(mock(ZoneRepository.class));
    Language language = mock(Language.class);
    when(language.getCode()).thenThrow(new RuntimeException());

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones("GB", language);

    // Assert
    verify(language).getCode();
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(String, Language)} with {@code countryCode}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then calls {@link CacheUtils#putInCache(Object, String)}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(String, Language)"})
  public void testGetZonesWithCountryCodeLanguage_thenCallsPutInCache() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(zoneRepository.listByLanguageAndCountry(Mockito.<String>any(), Mockito.<Integer>any()))
        .thenReturn(new ArrayList<>());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones("GB", language);

    // Assert
    verify(zoneRepository).listByLanguageAndCountry("GB", 1);
    verify(cacheUtils).getFromCache("ZONES_GB_Code");
    verify(cacheUtils).putInCache(isA(Object.class), eq("ZONES_GB_Code"));
    assertTrue(actualZones.isEmpty());
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(String, Language)} with {@code countryCode}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then return {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(String, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(String, Language)"})
  public void testGetZonesWithCountryCodeLanguage_thenReturnArrayList() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("countryCode cannot be null");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("countryCode cannot be null");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("countryCode cannot be null");
    country.setName("countryCode cannot be null");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("countryCode cannot be null");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("countryCode cannot be null");

    ArrayList<Zone> zoneList = new ArrayList<>();
    zoneList.add(zone);
    when(zoneRepository.listByLanguageAndCountry(Mockito.<String>any(), Mockito.<Integer>any()))
        .thenReturn(zoneList);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones("GB", language);

    // Assert
    verify(zoneRepository).listByLanguageAndCountry("GB", 1);
    verify(cacheUtils).getFromCache("ZONES_GB_Code");
    assertSame(zoneList, actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Country, Language)} with {@code country}, {@code
   * language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@code From Cache}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Country, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(Country, Language)"})
  public void testGetZonesWithCountryLanguage_givenBeanNameCacheGetFromCacheReturnFromCache()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn("From Cache");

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

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones(country, language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_Iso Code_Code");
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Country, Language)} with {@code country}, {@code
   * language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} throw {@link
   *       Exception#Exception()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Country, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(Country, Language)"})
  public void testGetZonesWithCountryLanguage_givenBeanNameCacheGetFromCacheThrowException()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenThrow(new Exception());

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

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones(country, language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_Iso Code_Code");
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Country, Language)} with {@code country}, {@code
   * language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} throw {@link
   *       Exception#Exception()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Country, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(Country, Language)"})
  public void testGetZonesWithCountryLanguage_givenBeanNameCacheGetFromCacheThrowException2()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenThrow(new Exception());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones((Country) null, language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_CA_Code");
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Country, Language)} with {@code country}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then calls {@link Language#getCode()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Country, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(Country, Language)"})
  public void testGetZonesWithCountryLanguage_thenCallsGetCode() throws ServiceException {
    // Arrange
    ZoneServiceImpl zoneServiceImpl = new ZoneServiceImpl(mock(ZoneRepository.class));
    Language language = mock(Language.class);
    when(language.getCode()).thenThrow(new RuntimeException());

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones((Country) null, language);

    // Assert
    verify(language).getCode();
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Country, Language)} with {@code country}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then calls {@link Country#getIsoCode()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Country, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ZoneServiceImpl.getZones(Country, Language)"})
  public void testGetZonesWithCountryLanguage_thenCallsGetIsoCode() throws ServiceException {
    // Arrange
    Country country = mock(Country.class);
    when(country.getIsoCode()).thenThrow(new RuntimeException());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    List<Zone> actualZones = zoneServiceImpl.getZones(country, language);

    // Assert
    verify(country).getIsoCode();
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@code From Cache}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZoneServiceImpl.getZones(Language)"})
  public void testGetZonesWithLanguage_givenBeanNameCacheGetFromCacheReturnFromCache()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn("From Cache");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Map<String, Zone> actualZones = zoneServiceImpl.getZones(language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_Code");
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@link
   *       HashMap#HashMap()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZoneServiceImpl.getZones(Language)"})
  public void testGetZonesWithLanguage_givenBeanNameCacheGetFromCacheReturnHashMap()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(new HashMap<>());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Map<String, Zone> actualZones = zoneServiceImpl.getZones(language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_Code");
    assertTrue(actualZones.isEmpty());
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} throw {@link
   *       Exception#Exception()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZoneServiceImpl.getZones(Language)"})
  public void testGetZonesWithLanguage_givenBeanNameCacheGetFromCacheThrowException()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenThrow(new Exception());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Map<String, Zone> actualZones = zoneServiceImpl.getZones(language);

    // Assert
    verify(cacheUtils).getFromCache("ZONES_Code");
    assertNull(actualZones);
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   *   <li>Then calls {@link ZoneRepository#listByLanguage(Integer)}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZoneServiceImpl.getZones(Language)"})
  public void testGetZonesWithLanguage_givenGeoZoneCodeIsCode_thenCallsListByLanguage()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    ArrayList<Zone> zoneList = new ArrayList<>();
    zoneList.add(zone);
    when(zoneRepository.listByLanguage(Mockito.<Integer>any())).thenReturn(zoneList);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Map<String, Zone> actualZones = zoneServiceImpl.getZones(language);

    // Assert
    verify(zoneRepository).listByLanguage(1);
    verify(cacheUtils).getFromCache("ZONES_Code");
    assertTrue(actualZones.isEmpty());
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given {@link ZoneRepository} {@link ZoneRepository#listByLanguage(Integer)} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZoneServiceImpl.getZones(Language)"})
  public void testGetZonesWithLanguage_givenZoneRepositoryListByLanguageThrowRuntimeException()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    when(zoneRepository.listByLanguage(Mockito.<Integer>any())).thenThrow(new RuntimeException());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Map<String, Zone> actualZones = zoneServiceImpl.getZones(language);

    // Assert
    verify(zoneRepository).listByLanguage(1);
    verify(cacheUtils).getFromCache("ZONES_Code");
    assertTrue(actualZones.isEmpty());
  }

  /**
   * Test {@link ZoneServiceImpl#getZones(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Then calls {@link CacheUtils#putInCache(Object, String)}.
   * </ul>
   *
   * <p>Method under test: {@link ZoneServiceImpl#getZones(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map ZoneServiceImpl.getZones(Language)"})
  public void testGetZonesWithLanguage_thenCallsPutInCache() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(zoneRepository.listByLanguage(Mockito.<Integer>any())).thenReturn(new ArrayList<>());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Map<String, Zone> actualZones = zoneServiceImpl.getZones(language);

    // Assert
    verify(zoneRepository).listByLanguage(1);
    verify(cacheUtils).getFromCache("ZONES_Code");
    verify(cacheUtils).putInCache(isA(Object.class), eq("ZONES_Code"));
    assertTrue(actualZones.isEmpty());
  }
}
