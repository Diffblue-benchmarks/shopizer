package com.salesmanager.core.business.services.reference.language;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.constants.Constants;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.reference.language.LanguageRepository;
import com.salesmanager.core.business.utils.CacheUtils;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.MissingResourceException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {LanguageServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class LanguageServiceImplDiffblueTest {
  @MockBean(name = "cache")
  private CacheUtils cacheUtils;

  @MockBean private LanguageRepository languageRepository;

  @Autowired private LanguageServiceImpl languageServiceImpl;

  /**
   * Test {@link LanguageServiceImpl#getByCode(String)}.
   *
   * <ul>
   *   <li>Then return {@link Language#Language()}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#getByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.getByCode(String)"})
  public void testGetByCode_thenReturnLanguage() throws ServiceException {
    // Arrange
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
    when(languageRepository.findByCode(Mockito.<String>any())).thenReturn(language);

    // Act
    Language actualByCode = languageServiceImpl.getByCode("Code");

    // Assert
    verify(languageRepository).findByCode("Code");
    assertSame(language, actualByCode);
  }

  /**
   * Test {@link LanguageServiceImpl#getByCode(String)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#getByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.getByCode(String)"})
  public void testGetByCode_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(languageRepository.findByCode(Mockito.<String>any())).thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(ServiceException.class, () -> languageServiceImpl.getByCode("Code"));
    verify(languageRepository).findByCode("Code");
  }

  /**
   * Test {@link LanguageServiceImpl#toLocale(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@code Code}.
   *   <li>When {@code null}.
   *   <li>Then return Country is empty string.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLocale(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Locale LanguageServiceImpl.toLocale(Language, MerchantStore)"})
  public void testToLocale_givenCode_whenNull_thenReturnCountryIsEmptyString()
      throws MissingResourceException {
    // Arrange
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
    Locale actualToLocaleResult = languageServiceImpl.toLocale(language, null);

    // Assert
    assertEquals("", actualToLocaleResult.getCountry());
    assertEquals("", actualToLocaleResult.getDisplayCountry());
    assertEquals("", actualToLocaleResult.getISO3Country());
    assertEquals("code", actualToLocaleResult.getDisplayName());
  }

  /**
   * Test {@link LanguageServiceImpl#toLocale(Language, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   *   <li>Then return Country is {@code ISO CODE}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLocale(Language, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Locale LanguageServiceImpl.toLocale(Language, MerchantStore)"})
  public void testToLocale_givenGeoZoneCodeIsCode_thenReturnCountryIsIsoCode() {
    // Arrange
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

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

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

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection2);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone);

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(parent2);
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Store Logo");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Storecity");
    parent3.setStorename("Storename");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Storestateprovince");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(zone2);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone3);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country5);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country);
    store.setCurrency(currency);
    store.setCurrencyFormatNational(true);
    store.setDateBusinessSince("2020-03-01");
    store.setDefaultLanguage(defaultLanguage);
    store.setDomainName("Domain Name");
    store.setId(1);
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setParent(parent3);
    store.setRetailer(true);
    store.setSeizeunitcode("42");
    store.setStoreEmailAddress("42 Main St");
    store.setStoreLogo("Store Logo");
    store.setStoreTemplate("Store Template");
    store.setStoreaddress("42 Main St");
    store.setStorecity("Storecity");
    store.setStorename("Storename");
    store.setStorephone("6625550144");
    store.setStorepostalcode("Storepostalcode");
    store.setStores(new HashSet<>());
    store.setStorestateprovince("Storestateprovince");
    store.setUseCache(true);
    store.setWeightunitcode("42");
    store.setZone(zone3);

    // Act
    Locale actualToLocaleResult = languageServiceImpl.toLocale(language, store);

    // Assert
    assertEquals("ISO CODE", actualToLocaleResult.getCountry());
    assertEquals("ISO CODE", actualToLocaleResult.getDisplayCountry());
    assertEquals("code (ISO CODE)", actualToLocaleResult.getDisplayName());
  }

  /**
   * Test {@link LanguageServiceImpl#toLanguage(Locale)}.
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLanguage(Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.toLanguage(Locale)"})
  public void testToLanguage() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("LANGUAGES");
    language.setId(1);
    language.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language);
    when(languageRepository.findAll()).thenReturn(languageList);

    // Act
    Language actualToLanguageResult = languageServiceImpl.toLanguage(Constants.DEFAULT_LOCALE);

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertNull(actualToLanguageResult.getId());
    assertNull(actualToLanguageResult.getSortOrder());
    AuditSection auditSection2 = actualToLanguageResult.getAuditSection();
    assertNull(auditSection2.getModifiedBy());
    assertNull(auditSection2.getDateCreated());
    assertNull(auditSection2.getDateModified());
    assertTrue(actualToLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#toLanguage(Locale)}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then return Id is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLanguage(Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.toLanguage(Locale)"})
  public void testToLanguage_givenBeanNameCacheGetFromCacheReturnArrayList_thenReturnIdIsNull()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(new ArrayList<>());

    // Act
    Language actualToLanguageResult = languageServiceImpl.toLanguage(Constants.DEFAULT_LOCALE);

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    assertNull(actualToLanguageResult.getId());
    assertNull(actualToLanguageResult.getSortOrder());
    AuditSection auditSection = actualToLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualToLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#toLanguage(Locale)}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@code From Cache}.
   *   <li>Then return Id is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLanguage(Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.toLanguage(Locale)"})
  public void testToLanguage_givenBeanNameCacheGetFromCacheReturnFromCache_thenReturnIdIsNull()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn("From Cache");

    // Act
    Language actualToLanguageResult = languageServiceImpl.toLanguage(Constants.DEFAULT_LOCALE);

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    assertNull(actualToLanguageResult.getId());
    assertNull(actualToLanguageResult.getSortOrder());
    AuditSection auditSection = actualToLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualToLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#toLanguage(Locale)}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#putInCache(Object, String)} does nothing.
   *   <li>Then calls {@link CacheUtils#putInCache(Object, String)}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLanguage(Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.toLanguage(Locale)"})
  public void testToLanguage_givenBeanNameCachePutInCacheDoesNothing_thenCallsPutInCache()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(languageRepository.findAll()).thenReturn(new ArrayList<>());

    // Act
    Language actualToLanguageResult = languageServiceImpl.toLanguage(Constants.DEFAULT_LOCALE);

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertNull(actualToLanguageResult.getId());
    assertNull(actualToLanguageResult.getSortOrder());
    AuditSection auditSection = actualToLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualToLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#toLanguage(Locale)}.
   *
   * <ul>
   *   <li>Given {@link LanguageRepository} {@link LanguageRepository#findAll()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLanguage(Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.toLanguage(Locale)"})
  public void testToLanguage_givenLanguageRepositoryFindAllThrowRuntimeException()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    when(languageRepository.findAll()).thenThrow(new RuntimeException());

    // Act
    Language actualToLanguageResult = languageServiceImpl.toLanguage(Constants.DEFAULT_LOCALE);

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(languageRepository).findAll();
    assertNull(actualToLanguageResult.getId());
    assertNull(actualToLanguageResult.getSortOrder());
    AuditSection auditSection = actualToLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualToLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#toLanguage(Locale)}.
   *
   * <ul>
   *   <li>Given {@link LanguageServiceImpl#LanguageServiceImpl(LanguageRepository)} with {@link
   *       LanguageRepository}.
   *   <li>Then return Code is {@code en}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLanguage(Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.toLanguage(Locale)"})
  public void testToLanguage_givenLanguageServiceImplWithLanguageRepository_thenReturnCodeIsEn() {
    // Arrange and Act
    Language actualToLanguageResult =
        new LanguageServiceImpl(mock(LanguageRepository.class))
            .toLanguage(Constants.DEFAULT_LOCALE);

    // Assert
    assertEquals("en", actualToLanguageResult.getCode());
    assertNull(actualToLanguageResult.getId());
    assertNull(actualToLanguageResult.getSortOrder());
    AuditSection auditSection = actualToLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualToLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#toLanguage(Locale)}.
   *
   * <ul>
   *   <li>Then return {@link Language#Language()}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#toLanguage(Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.toLanguage(Locale)"})
  public void testToLanguage_thenReturnLanguage() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("LANGUAGES");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("en");
    language2.setId(2);
    language2.setSortOrder(2);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    languageList.add(language);
    when(languageRepository.findAll()).thenReturn(languageList);

    // Act
    Language actualToLanguageResult = languageServiceImpl.toLanguage(Constants.DEFAULT_LOCALE);

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertSame(language2, actualToLanguageResult);
  }

  /**
   * Test {@link LanguageServiceImpl#getLanguagesMap()}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@link
   *       ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#getLanguagesMap()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map LanguageServiceImpl.getLanguagesMap()"})
  public void testGetLanguagesMap_givenBeanNameCacheGetFromCacheReturnArrayList() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(new ArrayList<>());

    // Act
    Map<String, Language> actualLanguagesMap = languageServiceImpl.getLanguagesMap();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    assertTrue(actualLanguagesMap.isEmpty());
  }

  /**
   * Test {@link LanguageServiceImpl#getLanguagesMap()}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@code null}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#getLanguagesMap()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map LanguageServiceImpl.getLanguagesMap()"})
  public void testGetLanguagesMap_givenBeanNameCacheGetFromCacheReturnNull_thenReturnEmpty()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(languageRepository.findAll()).thenReturn(new ArrayList<>());

    // Act
    Map<String, Language> actualLanguagesMap = languageServiceImpl.getLanguagesMap();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertTrue(actualLanguagesMap.isEmpty());
  }

  /**
   * Test {@link LanguageServiceImpl#getLanguagesMap()}.
   *
   * <ul>
   *   <li>Then return size is one.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#getLanguagesMap()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Map LanguageServiceImpl.getLanguagesMap()"})
  public void testGetLanguagesMap_thenReturnSizeIsOne() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("LANGUAGES");
    language.setId(1);
    language.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language);
    when(languageRepository.findAll()).thenReturn(languageList);

    // Act
    Map<String, Language> actualLanguagesMap = languageServiceImpl.getLanguagesMap();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertEquals(1, actualLanguagesMap.size());
    assertSame(language, actualLanguagesMap.get("LANGUAGES"));
  }

  /**
   * Test {@link LanguageServiceImpl#getLanguages()}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@link
   *       ArrayList#ArrayList()}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#getLanguages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List LanguageServiceImpl.getLanguages()"})
  public void testGetLanguages_givenBeanNameCacheGetFromCacheReturnArrayList_thenReturnEmpty()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(new ArrayList<>());

    // Act
    List<Language> actualLanguages = languageServiceImpl.getLanguages();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    assertTrue(actualLanguages.isEmpty());
  }

  /**
   * Test {@link LanguageServiceImpl#getLanguages()}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#putInCache(Object, String)} does nothing.
   *   <li>Then calls {@link CacheUtils#putInCache(Object, String)}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#getLanguages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List LanguageServiceImpl.getLanguages()"})
  public void testGetLanguages_givenBeanNameCachePutInCacheDoesNothing_thenCallsPutInCache()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(languageRepository.findAll()).thenReturn(new ArrayList<>());

    // Act
    List<Language> actualLanguages = languageServiceImpl.getLanguages();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertTrue(actualLanguages.isEmpty());
  }

  /**
   * Test {@link LanguageServiceImpl#getLanguages()}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#getLanguages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List LanguageServiceImpl.getLanguages()"})
  public void testGetLanguages_thenThrowServiceException() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    when(languageRepository.findAll()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(ServiceException.class, () -> languageServiceImpl.getLanguages());
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(languageRepository).findAll();
  }

  /**
   * Test {@link LanguageServiceImpl#defaultLanguage()}.
   *
   * <p>Method under test: {@link LanguageServiceImpl#defaultLanguage()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.defaultLanguage()"})
  public void testDefaultLanguage() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("LANGUAGES");
    language.setId(1);
    language.setSortOrder(1);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language);
    when(languageRepository.findAll()).thenReturn(languageList);

    // Act
    Language actualDefaultLanguageResult = languageServiceImpl.defaultLanguage();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertNull(actualDefaultLanguageResult.getId());
    assertNull(actualDefaultLanguageResult.getSortOrder());
    AuditSection auditSection2 = actualDefaultLanguageResult.getAuditSection();
    assertNull(auditSection2.getModifiedBy());
    assertNull(auditSection2.getDateCreated());
    assertNull(auditSection2.getDateModified());
    assertTrue(actualDefaultLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#defaultLanguage()}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@link
   *       ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#defaultLanguage()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.defaultLanguage()"})
  public void testDefaultLanguage_givenBeanNameCacheGetFromCacheReturnArrayList() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(new ArrayList<>());

    // Act
    Language actualDefaultLanguageResult = languageServiceImpl.defaultLanguage();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    assertNull(actualDefaultLanguageResult.getId());
    assertNull(actualDefaultLanguageResult.getSortOrder());
    AuditSection auditSection = actualDefaultLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualDefaultLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#defaultLanguage()}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@code From Cache}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#defaultLanguage()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.defaultLanguage()"})
  public void testDefaultLanguage_givenBeanNameCacheGetFromCacheReturnFromCache() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn("From Cache");

    // Act
    Language actualDefaultLanguageResult = languageServiceImpl.defaultLanguage();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    assertNull(actualDefaultLanguageResult.getId());
    assertNull(actualDefaultLanguageResult.getSortOrder());
    AuditSection auditSection = actualDefaultLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualDefaultLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#defaultLanguage()}.
   *
   * <ul>
   *   <li>Given Bean Name{cache} {@link CacheUtils#getFromCache(String)} return {@code null}.
   *   <li>Then calls {@link CacheUtils#putInCache(Object, String)}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#defaultLanguage()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.defaultLanguage()"})
  public void testDefaultLanguage_givenBeanNameCacheGetFromCacheReturnNull_thenCallsPutInCache()
      throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());
    when(languageRepository.findAll()).thenReturn(new ArrayList<>());

    // Act
    Language actualDefaultLanguageResult = languageServiceImpl.defaultLanguage();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertNull(actualDefaultLanguageResult.getId());
    assertNull(actualDefaultLanguageResult.getSortOrder());
    AuditSection auditSection = actualDefaultLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualDefaultLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#defaultLanguage()}.
   *
   * <ul>
   *   <li>Then return Code is {@code en}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#defaultLanguage()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.defaultLanguage()"})
  public void testDefaultLanguage_thenReturnCodeIsEn() {
    // Arrange and Act
    Language actualDefaultLanguageResult =
        new LanguageServiceImpl(mock(LanguageRepository.class)).defaultLanguage();

    // Assert
    assertEquals("en", actualDefaultLanguageResult.getCode());
    assertNull(actualDefaultLanguageResult.getId());
    assertNull(actualDefaultLanguageResult.getSortOrder());
    AuditSection auditSection = actualDefaultLanguageResult.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualDefaultLanguageResult.isNew());
  }

  /**
   * Test {@link LanguageServiceImpl#defaultLanguage()}.
   *
   * <ul>
   *   <li>Then return {@link Language#Language()}.
   * </ul>
   *
   * <p>Method under test: {@link LanguageServiceImpl#defaultLanguage()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Language LanguageServiceImpl.defaultLanguage()"})
  public void testDefaultLanguage_thenReturnLanguage() throws Exception {
    // Arrange
    when(cacheUtils.getFromCache(Mockito.<String>any())).thenReturn(null);
    doNothing().when(cacheUtils).putInCache(Mockito.<Object>any(), Mockito.<String>any());

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("LANGUAGES");
    language.setId(1);
    language.setSortOrder(1);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    Language language2 = new Language();
    language2.setAuditSection(auditSection2);
    language2.setCode("en");
    language2.setId(2);
    language2.setSortOrder(2);

    ArrayList<Language> languageList = new ArrayList<>();
    languageList.add(language2);
    languageList.add(language);
    when(languageRepository.findAll()).thenReturn(languageList);

    // Act
    Language actualDefaultLanguageResult = languageServiceImpl.defaultLanguage();

    // Assert
    verify(cacheUtils).getFromCache("LANGUAGES");
    verify(cacheUtils).putInCache(isA(Object.class), eq("LANGUAGES"));
    verify(languageRepository).findAll();
    assertSame(language2, actualDefaultLanguageResult);
  }
}
