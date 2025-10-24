package com.salesmanager.core.business.services.reference.country;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.reference.country.CountryRepository;
import com.salesmanager.core.business.utils.CacheUtils;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.country.CountryDescription;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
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

@ContextConfiguration(classes = {CountryServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CountryServiceImplDiffblueTest {
  @MockBean(name = "cache")
  private CacheUtils cacheUtils;

  @MockBean private CountryRepository countryRepository;

  @Autowired private CountryServiceImpl countryServiceImpl;

  /**
   * Test {@link CountryServiceImpl#getByCode(String)}.
   *
   * <p>Method under test: {@link CountryServiceImpl#getByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Country CountryServiceImpl.getByCode(String)"})
  public void testGetByCode() throws ServiceException {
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
    when(countryRepository.findByIsoCode(Mockito.<String>any())).thenReturn(country);

    // Act
    Country actualByCode = countryServiceImpl.getByCode("Code");

    // Assert
    verify(countryRepository).findByIsoCode("Code");
    assertSame(country, actualByCode);
  }

  /**
   * Test {@link CountryServiceImpl#addCountryDescription(Country, CountryDescription)}.
   *
   * <p>Method under test: {@link CountryServiceImpl#addCountryDescription(Country,
   * CountryDescription)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CountryServiceImpl.addCountryDescription(Country, CountryDescription)"})
  public void testAddCountryDescription() throws ServiceException {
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
    when(countryRepository.saveAndFlush(Mockito.<Country>any())).thenReturn(country);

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

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    CountryDescription description = new CountryDescription();
    description.setAuditSection(auditSection);
    description.setCountry(country3);
    description.setDescription("The characteristics of someone or something");
    description.setId(1L);
    description.setLanguage(language);
    description.setName("Name");
    description.setTitle("Dr");

    // Act
    countryServiceImpl.addCountryDescription(country2, description);

    // Assert
    verify(countryRepository).saveAndFlush(isA(Country.class));
  }

  /**
   * Test {@link CountryServiceImpl#getCountriesMap(Language)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountriesMap(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map CountryServiceImpl.getCountriesMap(Language)"})
  public void testGetCountriesMap_thenReturnEmpty() throws Exception {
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
    Map<String, Country> actualCountriesMap = countryServiceImpl.getCountriesMap(language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountriesMap.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(List, Language)} with {@code isoCodes}, {@code
   * language}.
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(List, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(List, Language)"})
  public void testGetCountriesWithIsoCodesLanguage() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenThrow(new Exception());
    ArrayList<String> isoCodes = new ArrayList<>();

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
    List<Country> actualCountries = countryServiceImpl.getCountries(isoCodes, language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(List, Language)} with {@code isoCodes}, {@code
   * language}.
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(List, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(List, Language)"})
  public void testGetCountriesWithIsoCodesLanguage2() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn("From Cache");
    ArrayList<String> isoCodes = new ArrayList<>();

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
    List<Country> actualCountries = countryServiceImpl.getCountries(isoCodes, language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(List, Language)} with {@code isoCodes}, {@code
   * language}.
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(List, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(List, Language)"})
  public void testGetCountriesWithIsoCodesLanguage3() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(new ArrayList<>());
    ArrayList<String> isoCodes = new ArrayList<>();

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
    List<Country> actualCountries = countryServiceImpl.getCountries(isoCodes, language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(List, Language)} with {@code isoCodes}, {@code
   * language}.
   *
   * <ul>
   *   <li>Given {@code foo}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code foo}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(List, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(List, Language)"})
  public void testGetCountriesWithIsoCodesLanguage_givenFoo_whenArrayListAddFoo() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenThrow(new Exception());

    ArrayList<String> isoCodes = new ArrayList<>();
    isoCodes.add("foo");
    isoCodes.add("getCountries()");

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
    List<Country> actualCountries = countryServiceImpl.getCountries(isoCodes, language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(List, Language)} with {@code isoCodes}, {@code
   * language}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   *   <li>When {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(List, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(List, Language)"})
  public void testGetCountriesWithIsoCodesLanguage_givenGeoZoneCodeIsCode_whenArrayList()
      throws Exception {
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
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(countryList);
    ArrayList<String> isoCodes = new ArrayList<>();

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
    List<Country> actualCountries = countryServiceImpl.getCountries(isoCodes, language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(List, Language)} with {@code isoCodes}, {@code
   * language}.
   *
   * <ul>
   *   <li>Given {@code getCountries()}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(List, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(List, Language)"})
  public void testGetCountriesWithIsoCodesLanguage_givenGetCountries() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenThrow(new Exception());

    ArrayList<String> isoCodes = new ArrayList<>();
    isoCodes.add("getCountries()");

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
    List<Country> actualCountries = countryServiceImpl.getCountries(isoCodes, language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(List, Language)} with {@code isoCodes}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then calls {@link CountryRepository#listByLanguage(Integer)}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(List, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(List, Language)"})
  public void testGetCountriesWithIsoCodesLanguage_thenCallsListByLanguage() throws Exception {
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

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country);
    when(countryRepository.listByLanguage(Mockito.<Integer>any())).thenReturn(countryList);
    ArrayList<String> isoCodes = new ArrayList<>();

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
    List<Country> actualCountries = countryServiceImpl.getCountries(isoCodes, language);

    // Assert
    verify(countryRepository).listByLanguage(1);
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(List, Language)} with {@code isoCodes}, {@code
   * language}.
   *
   * <ul>
   *   <li>Then calls {@link CacheUtils#putInCache(Object, String)}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(List, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(List, Language)"})
  public void testGetCountriesWithIsoCodesLanguage_thenCallsPutInCache() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(countryRepository.listByLanguage(Mockito.<Integer>any())).thenReturn(new ArrayList<>());
    ArrayList<String> isoCodes = new ArrayList<>();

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
    List<Country> actualCountries = countryServiceImpl.getCountries(isoCodes, language);

    // Assert
    verify(countryRepository).listByLanguage(1);
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    verify(cacheUtils).putInCache(isA(Object.class), eq("COUNTRIES_Code"));
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(Language)} with {@code language}.
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(Language)"})
  public void testGetCountriesWithLanguage() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    when(countryRepository.listByLanguage(Mockito.<Integer>any()))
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
    List<Country> actualCountries = countryServiceImpl.getCountries(language);

    // Assert
    verify(countryRepository).listByLanguage(1);
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertNull(actualCountries);
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@link
   *       ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(Language)"})
  public void testGetCountriesWithLanguage_givenBeanNameCacheGetFromCacheReturnArrayList()
      throws Exception {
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
    List<Country> actualCountries = countryServiceImpl.getCountries(language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@code From Cache}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(Language)"})
  public void testGetCountriesWithLanguage_givenBeanNameCacheGetFromCacheReturnFromCache()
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
    List<Country> actualCountries = countryServiceImpl.getCountries(language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertNull(actualCountries);
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} throw {@link
   *       Exception#Exception()}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(Language)"})
  public void testGetCountriesWithLanguage_givenBeanNameCacheGetFromCacheThrowException()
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
    List<Country> actualCountries = countryServiceImpl.getCountries(language);

    // Assert
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertNull(actualCountries);
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   *   <li>Then return {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(Language)"})
  public void testGetCountriesWithLanguage_givenGeoZoneCodeIsCode_thenReturnArrayList()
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

    ArrayList<Country> countryList = new ArrayList<>();
    countryList.add(country);
    when(countryRepository.listByLanguage(Mockito.<Integer>any())).thenReturn(countryList);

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
    List<Country> actualCountries = countryServiceImpl.getCountries(language);

    // Assert
    verify(countryRepository).listByLanguage(1);
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    assertSame(countryList, actualCountries);
  }

  /**
   * Test {@link CountryServiceImpl#getCountries(Language)} with {@code language}.
   *
   * <ul>
   *   <li>Then calls {@link CacheUtils#putInCache(Object, String)}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#getCountries(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.getCountries(Language)"})
  public void testGetCountriesWithLanguage_thenCallsPutInCache() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(countryRepository.listByLanguage(Mockito.<Integer>any())).thenReturn(new ArrayList<>());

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
    List<Country> actualCountries = countryServiceImpl.getCountries(language);

    // Assert
    verify(countryRepository).listByLanguage(1);
    verify(cacheUtils).getFromCache("COUNTRIES_Code");
    verify(cacheUtils).putInCache(isA(Object.class), eq("COUNTRIES_Code"));
    assertTrue(actualCountries.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#listCountryZones(Language)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#listCountryZones(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.listCountryZones(Language)"})
  public void testListCountryZones_thenReturnEmpty() throws ServiceException {
    // Arrange
    when(countryRepository.listCountryZonesByLanguage(Mockito.<Integer>any()))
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
    List<Country> actualListCountryZonesResult = countryServiceImpl.listCountryZones(language);

    // Assert
    verify(countryRepository).listCountryZonesByLanguage(1);
    assertTrue(actualListCountryZonesResult.isEmpty());
  }

  /**
   * Test {@link CountryServiceImpl#listCountryZones(Language)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link CountryServiceImpl#listCountryZones(Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CountryServiceImpl.listCountryZones(Language)"})
  public void testListCountryZones_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(countryRepository.listCountryZonesByLanguage(Mockito.<Integer>any()))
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

    // Act and Assert
    assertThrows(ServiceException.class, () -> countryServiceImpl.listCountryZones(language));
    verify(countryRepository).listCountryZonesByLanguage(1);
  }
}
