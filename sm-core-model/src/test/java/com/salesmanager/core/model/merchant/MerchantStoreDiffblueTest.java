package com.salesmanager.core.model.merchant;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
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
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class MerchantStoreDiffblueTest {
  /**
   * Test {@link MerchantStore#MerchantStore()}.
   *
   * <p>Method under test: {@link MerchantStore#MerchantStore()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStore.<init>()"})
  public void testNewMerchantStore() {
    // Arrange and Act
    MerchantStore actualMerchantStore = new MerchantStore();

    // Assert
    assertEquals("IN", actualMerchantStore.getSeizeunitcode());
    assertEquals("LB", actualMerchantStore.getWeightunitcode());
    assertNull(actualMerchantStore.getParent());
    assertNull(actualMerchantStore.getCountry());
    assertNull(actualMerchantStore.getCurrency());
    assertNull(actualMerchantStore.getDefaultLanguage());
    assertNull(actualMerchantStore.getZone());
    assertNull(actualMerchantStore.getId());
    assertNull(actualMerchantStore.getCode());
    assertNull(actualMerchantStore.getContinueshoppingurl());
    assertNull(actualMerchantStore.getDateBusinessSince());
    assertNull(actualMerchantStore.getDomainName());
    assertNull(actualMerchantStore.getInvoiceTemplate());
    assertNull(actualMerchantStore.getStoreEmailAddress());
    assertNull(actualMerchantStore.getStoreLogo());
    assertNull(actualMerchantStore.getStoreTemplate());
    assertNull(actualMerchantStore.getStoreaddress());
    assertNull(actualMerchantStore.getStorecity());
    assertNull(actualMerchantStore.getStorename());
    assertNull(actualMerchantStore.getStorephone());
    assertNull(actualMerchantStore.getStorepostalcode());
    assertNull(actualMerchantStore.getStorestateprovince());
    assertFalse(actualMerchantStore.isCurrencyFormatNational());
    assertFalse(actualMerchantStore.isRetailer());
    assertFalse(actualMerchantStore.isUseCache());
    assertTrue(actualMerchantStore.isNew());
    assertTrue(actualMerchantStore.getLanguages().isEmpty());
    assertTrue(actualMerchantStore.getStores().isEmpty());
  }

  /**
   * Test {@link MerchantStore#MerchantStore(Integer, String, String)}.
   *
   * <p>Method under test: {@link MerchantStore#MerchantStore(Integer, String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStore.<init>(Integer, String, String)"})
  public void testNewMerchantStore2() {
    // Arrange and Act
    MerchantStore actualMerchantStore = new MerchantStore(1, "Code", "Name");

    // Assert
    assertEquals("Code", actualMerchantStore.getCode());
    assertEquals("IN", actualMerchantStore.getSeizeunitcode());
    assertEquals("LB", actualMerchantStore.getWeightunitcode());
    assertEquals("Name", actualMerchantStore.getStorename());
    assertNull(actualMerchantStore.getParent());
    assertNull(actualMerchantStore.getCountry());
    assertNull(actualMerchantStore.getCurrency());
    assertNull(actualMerchantStore.getDefaultLanguage());
    assertNull(actualMerchantStore.getZone());
    assertNull(actualMerchantStore.getContinueshoppingurl());
    assertNull(actualMerchantStore.getDateBusinessSince());
    assertNull(actualMerchantStore.getDomainName());
    assertNull(actualMerchantStore.getInvoiceTemplate());
    assertNull(actualMerchantStore.getStoreEmailAddress());
    assertNull(actualMerchantStore.getStoreLogo());
    assertNull(actualMerchantStore.getStoreTemplate());
    assertNull(actualMerchantStore.getStoreaddress());
    assertNull(actualMerchantStore.getStorecity());
    assertNull(actualMerchantStore.getStorephone());
    assertNull(actualMerchantStore.getStorepostalcode());
    assertNull(actualMerchantStore.getStorestateprovince());
    assertEquals(1, actualMerchantStore.getId().intValue());
    assertFalse(actualMerchantStore.isNew());
    assertFalse(actualMerchantStore.isCurrencyFormatNational());
    assertFalse(actualMerchantStore.isRetailer());
    assertFalse(actualMerchantStore.isUseCache());
    assertTrue(actualMerchantStore.getLanguages().isEmpty());
    assertTrue(actualMerchantStore.getStores().isEmpty());
  }

  /**
   * Test {@link MerchantStore#MerchantStore(Integer, String, String, String)}.
   *
   * <p>Method under test: {@link MerchantStore#MerchantStore(Integer, String, String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStore.<init>(Integer, String, String, String)"})
  public void testNewMerchantStore3() {
    // Arrange and Act
    MerchantStore actualMerchantStore = new MerchantStore(1, "Code", "Name", "42 Main St");

    // Assert
    assertEquals("42 Main St", actualMerchantStore.getStoreEmailAddress());
    assertEquals("Code", actualMerchantStore.getCode());
    assertEquals("IN", actualMerchantStore.getSeizeunitcode());
    assertEquals("LB", actualMerchantStore.getWeightunitcode());
    assertEquals("Name", actualMerchantStore.getStorename());
    assertNull(actualMerchantStore.getParent());
    assertNull(actualMerchantStore.getCountry());
    assertNull(actualMerchantStore.getCurrency());
    assertNull(actualMerchantStore.getDefaultLanguage());
    assertNull(actualMerchantStore.getZone());
    assertNull(actualMerchantStore.getContinueshoppingurl());
    assertNull(actualMerchantStore.getDateBusinessSince());
    assertNull(actualMerchantStore.getDomainName());
    assertNull(actualMerchantStore.getInvoiceTemplate());
    assertNull(actualMerchantStore.getStoreLogo());
    assertNull(actualMerchantStore.getStoreTemplate());
    assertNull(actualMerchantStore.getStoreaddress());
    assertNull(actualMerchantStore.getStorecity());
    assertNull(actualMerchantStore.getStorephone());
    assertNull(actualMerchantStore.getStorepostalcode());
    assertNull(actualMerchantStore.getStorestateprovince());
    assertEquals(1, actualMerchantStore.getId().intValue());
    assertFalse(actualMerchantStore.isNew());
    assertFalse(actualMerchantStore.isCurrencyFormatNational());
    assertFalse(actualMerchantStore.isRetailer());
    assertFalse(actualMerchantStore.isUseCache());
    assertTrue(actualMerchantStore.getLanguages().isEmpty());
    assertTrue(actualMerchantStore.getStores().isEmpty());
  }

  /**
   * Test {@link MerchantStore#getId()}.
   *
   * <p>Method under test: {@link MerchantStore#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Integer MerchantStore.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new MerchantStore().getId());
  }

  /**
   * Test {@link MerchantStore#getInBusinessSince()}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStore#getInBusinessSince()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date MerchantStore.getInBusinessSince()"})
  public void testGetInBusinessSince_thenReturnNull() {
    // Arrange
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

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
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

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent3);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("Store Logo");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("Storecity");
    merchantStore.setStorename("Storename");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone3);
    merchantStore.setInBusinessSince(null);

    // Act and Assert
    assertNull(merchantStore.getInBusinessSince());
  }

  /**
   * Test {@link MerchantStore#setInBusinessSince(Date)}.
   *
   * <ul>
   *   <li>Then {@link MerchantStore#MerchantStore()} InBusinessSince is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStore#setInBusinessSince(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStore.setInBusinessSince(Date)"})
  public void testSetInBusinessSince_thenMerchantStoreInBusinessSinceIsNull() {
    // Arrange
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

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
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

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent3);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("Store Logo");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("Storecity");
    merchantStore.setStorename("Storename");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone3);

    // Act
    merchantStore.setInBusinessSince(null);

    // Assert
    assertNull(merchantStore.getInBusinessSince());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link MerchantStore#setAuditSection(AuditSection)}
   *   <li>{@link MerchantStore#setCode(String)}
   *   <li>{@link MerchantStore#setContinueshoppingurl(String)}
   *   <li>{@link MerchantStore#setCountry(Country)}
   *   <li>{@link MerchantStore#setCurrency(Currency)}
   *   <li>{@link MerchantStore#setCurrencyFormatNational(boolean)}
   *   <li>{@link MerchantStore#setDateBusinessSince(String)}
   *   <li>{@link MerchantStore#setDefaultLanguage(Language)}
   *   <li>{@link MerchantStore#setDomainName(String)}
   *   <li>{@link MerchantStore#setId(Integer)}
   *   <li>{@link MerchantStore#setInvoiceTemplate(String)}
   *   <li>{@link MerchantStore#setLanguages(List)}
   *   <li>{@link MerchantStore#setParent(MerchantStore)}
   *   <li>{@link MerchantStore#setRetailer(Boolean)}
   *   <li>{@link MerchantStore#setSeizeunitcode(String)}
   *   <li>{@link MerchantStore#setStoreEmailAddress(String)}
   *   <li>{@link MerchantStore#setStoreLogo(String)}
   *   <li>{@link MerchantStore#setStoreTemplate(String)}
   *   <li>{@link MerchantStore#setStoreaddress(String)}
   *   <li>{@link MerchantStore#setStorecity(String)}
   *   <li>{@link MerchantStore#setStorename(String)}
   *   <li>{@link MerchantStore#setStorephone(String)}
   *   <li>{@link MerchantStore#setStorepostalcode(String)}
   *   <li>{@link MerchantStore#setStores(Set)}
   *   <li>{@link MerchantStore#setStorestateprovince(String)}
   *   <li>{@link MerchantStore#setUseCache(boolean)}
   *   <li>{@link MerchantStore#setWeightunitcode(String)}
   *   <li>{@link MerchantStore#setZone(Zone)}
   *   <li>{@link MerchantStore#getAuditSection()}
   *   <li>{@link MerchantStore#getCode()}
   *   <li>{@link MerchantStore#getContinueshoppingurl()}
   *   <li>{@link MerchantStore#getCountry()}
   *   <li>{@link MerchantStore#getCurrency()}
   *   <li>{@link MerchantStore#getDateBusinessSince()}
   *   <li>{@link MerchantStore#getDefaultLanguage()}
   *   <li>{@link MerchantStore#getDomainName()}
   *   <li>{@link MerchantStore#getInvoiceTemplate()}
   *   <li>{@link MerchantStore#getLanguages()}
   *   <li>{@link MerchantStore#getParent()}
   *   <li>{@link MerchantStore#getSeizeunitcode()}
   *   <li>{@link MerchantStore#getStoreEmailAddress()}
   *   <li>{@link MerchantStore#getStoreLogo()}
   *   <li>{@link MerchantStore#getStoreTemplate()}
   *   <li>{@link MerchantStore#getStoreaddress()}
   *   <li>{@link MerchantStore#getStorecity()}
   *   <li>{@link MerchantStore#getStorename()}
   *   <li>{@link MerchantStore#getStorephone()}
   *   <li>{@link MerchantStore#getStorepostalcode()}
   *   <li>{@link MerchantStore#getStores()}
   *   <li>{@link MerchantStore#getStorestateprovince()}
   *   <li>{@link MerchantStore#getWeightunitcode()}
   *   <li>{@link MerchantStore#getZone()}
   *   <li>{@link MerchantStore#isCurrencyFormatNational()}
   *   <li>{@link MerchantStore#isRetailer()}
   *   <li>{@link MerchantStore#isUseCache()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "AuditSection MerchantStore.getAuditSection()",
    "String MerchantStore.getCode()",
    "String MerchantStore.getContinueshoppingurl()",
    "Country MerchantStore.getCountry()",
    "Currency MerchantStore.getCurrency()",
    "String MerchantStore.getDateBusinessSince()",
    "Language MerchantStore.getDefaultLanguage()",
    "String MerchantStore.getDomainName()",
    "String MerchantStore.getInvoiceTemplate()",
    "List MerchantStore.getLanguages()",
    "MerchantStore MerchantStore.getParent()",
    "String MerchantStore.getSeizeunitcode()",
    "String MerchantStore.getStoreEmailAddress()",
    "String MerchantStore.getStoreLogo()",
    "String MerchantStore.getStoreTemplate()",
    "String MerchantStore.getStoreaddress()",
    "String MerchantStore.getStorecity()",
    "String MerchantStore.getStorename()",
    "String MerchantStore.getStorephone()",
    "String MerchantStore.getStorepostalcode()",
    "Set MerchantStore.getStores()",
    "String MerchantStore.getStorestateprovince()",
    "String MerchantStore.getWeightunitcode()",
    "Zone MerchantStore.getZone()",
    "boolean MerchantStore.isCurrencyFormatNational()",
    "Boolean MerchantStore.isRetailer()",
    "boolean MerchantStore.isUseCache()",
    "void MerchantStore.setAuditSection(AuditSection)",
    "void MerchantStore.setCode(String)",
    "void MerchantStore.setContinueshoppingurl(String)",
    "void MerchantStore.setCountry(Country)",
    "void MerchantStore.setCurrency(Currency)",
    "void MerchantStore.setCurrencyFormatNational(boolean)",
    "void MerchantStore.setDateBusinessSince(String)",
    "void MerchantStore.setDefaultLanguage(Language)",
    "void MerchantStore.setDomainName(String)",
    "void MerchantStore.setId(Integer)",
    "void MerchantStore.setInvoiceTemplate(String)",
    "void MerchantStore.setLanguages(List)",
    "void MerchantStore.setParent(MerchantStore)",
    "void MerchantStore.setRetailer(Boolean)",
    "void MerchantStore.setSeizeunitcode(String)",
    "void MerchantStore.setStoreEmailAddress(String)",
    "void MerchantStore.setStoreLogo(String)",
    "void MerchantStore.setStoreTemplate(String)",
    "void MerchantStore.setStoreaddress(String)",
    "void MerchantStore.setStorecity(String)",
    "void MerchantStore.setStorename(String)",
    "void MerchantStore.setStorephone(String)",
    "void MerchantStore.setStorepostalcode(String)",
    "void MerchantStore.setStores(Set)",
    "void MerchantStore.setStorestateprovince(String)",
    "void MerchantStore.setUseCache(boolean)",
    "void MerchantStore.setWeightunitcode(String)",
    "void MerchantStore.setZone(Zone)"
  })
  public void testGettersAndSetters() {
    // Arrange
    MerchantStore merchantStore = new MerchantStore();

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    // Act
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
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
    merchantStore.setCountry(country);
    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");
    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInvoiceTemplate("Invoice Template");
    ArrayList<Language> languages = new ArrayList<>();
    merchantStore.setLanguages(languages);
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
    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");
    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);
    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");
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
    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);
    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");
    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection3);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);
    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");
    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());
    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);
    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);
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
    parent2.setAuditSection(audit4);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country4);
    parent2.setCurrency(currency4);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage4);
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
    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());
    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country5);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");
    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit3);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country3);
    parent3.setCurrency(currency3);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage3);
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
    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");
    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(geoZone4);
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());
    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country6);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");
    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit2);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country2);
    parent4.setCurrency(currency2);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage2);
    parent4.setDomainName("Domain Name");
    parent4.setId(1);
    parent4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent4.setInvoiceTemplate("Invoice Template");
    parent4.setLanguages(new ArrayList<>());
    parent4.setParent(parent3);
    parent4.setRetailer(true);
    parent4.setSeizeunitcode("42");
    parent4.setStoreEmailAddress("42 Main St");
    parent4.setStoreLogo("Store Logo");
    parent4.setStoreTemplate("Store Template");
    parent4.setStoreaddress("42 Main St");
    parent4.setStorecity("Storecity");
    parent4.setStorename("Storename");
    parent4.setStorephone("6625550144");
    parent4.setStorepostalcode("Storepostalcode");
    parent4.setStores(new HashSet<>());
    parent4.setStorestateprovince("Storestateprovince");
    parent4.setUseCache(true);
    parent4.setWeightunitcode("42");
    parent4.setZone(zone3);
    merchantStore.setParent(parent4);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("Store Logo");
    merchantStore.setStoreTemplate("Store Template");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("Storecity");
    merchantStore.setStorename("Storename");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    HashSet<MerchantStore> stores = new HashSet<>();
    merchantStore.setStores(stores);
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");
    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone5);
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());
    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country7);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");
    merchantStore.setZone(zone4);
    AuditSection actualAuditSection = merchantStore.getAuditSection();
    String actualCode = merchantStore.getCode();
    String actualContinueshoppingurl = merchantStore.getContinueshoppingurl();
    Country actualCountry = merchantStore.getCountry();
    Currency actualCurrency = merchantStore.getCurrency();
    String actualDateBusinessSince = merchantStore.getDateBusinessSince();
    Language actualDefaultLanguage = merchantStore.getDefaultLanguage();
    String actualDomainName = merchantStore.getDomainName();
    String actualInvoiceTemplate = merchantStore.getInvoiceTemplate();
    List<Language> actualLanguages = merchantStore.getLanguages();
    MerchantStore actualParent = merchantStore.getParent();
    String actualSeizeunitcode = merchantStore.getSeizeunitcode();
    String actualStoreEmailAddress = merchantStore.getStoreEmailAddress();
    String actualStoreLogo = merchantStore.getStoreLogo();
    String actualStoreTemplate = merchantStore.getStoreTemplate();
    String actualStoreaddress = merchantStore.getStoreaddress();
    String actualStorecity = merchantStore.getStorecity();
    String actualStorename = merchantStore.getStorename();
    String actualStorephone = merchantStore.getStorephone();
    String actualStorepostalcode = merchantStore.getStorepostalcode();
    Set<MerchantStore> actualStores = merchantStore.getStores();
    String actualStorestateprovince = merchantStore.getStorestateprovince();
    String actualWeightunitcode = merchantStore.getWeightunitcode();
    Zone actualZone = merchantStore.getZone();
    boolean actualIsCurrencyFormatNationalResult = merchantStore.isCurrencyFormatNational();
    Boolean actualIsRetailerResult = merchantStore.isRetailer();

    // Assert
    assertEquals("2020-03-01", actualDateBusinessSince);
    assertEquals("42 Main St", actualStoreEmailAddress);
    assertEquals("42 Main St", actualStoreaddress);
    assertEquals("42", actualSeizeunitcode);
    assertEquals("42", actualWeightunitcode);
    assertEquals("6625550144", actualStorephone);
    assertEquals("Code", actualCode);
    assertEquals("Domain Name", actualDomainName);
    assertEquals("Invoice Template", actualInvoiceTemplate);
    assertEquals("Store Logo", actualStoreLogo);
    assertEquals("Store Template", actualStoreTemplate);
    assertEquals("Storecity", actualStorecity);
    assertEquals("Storename", actualStorename);
    assertEquals("Storepostalcode", actualStorepostalcode);
    assertEquals("Storestateprovince", actualStorestateprovince);
    assertEquals("https://example.org/example", actualContinueshoppingurl);
    assertTrue(actualIsCurrencyFormatNationalResult);
    assertTrue(actualIsRetailerResult);
    assertTrue(merchantStore.isUseCache());
    assertTrue(actualLanguages.isEmpty());
    assertTrue(actualStores.isEmpty());
    assertSame(audit, actualAuditSection);
    assertSame(parent4, actualParent);
    assertSame(country, actualCountry);
    assertSame(currency, actualCurrency);
    assertSame(defaultLanguage, actualDefaultLanguage);
    assertSame(zone4, actualZone);
    assertSame(languages, actualLanguages);
    assertSame(stores, actualStores);
  }
}
