package com.salesmanager.core.business.services.common.generic;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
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
import com.salesmanager.core.business.repositories.catalog.catalog.CatalogEntryRepository;
import com.salesmanager.core.business.repositories.catalog.catalog.PageableCatalogEntryRepository;
import com.salesmanager.core.business.services.catalog.catalog.CatalogEntryServiceImpl;
import com.salesmanager.core.model.catalog.catalog.Catalog;
import com.salesmanager.core.model.catalog.catalog.CatalogCategoryEntry;
import com.salesmanager.core.model.catalog.category.Category;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.generic.SalesManagerEntity;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CatalogEntryServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class SalesManagerEntityServiceImplDiffblueTest {
  @MockBean private CatalogEntryRepository catalogEntryRepository;

  @MockBean private PageableCatalogEntryRepository pageableCatalogEntryRepository;

  @Autowired
  private SalesManagerEntityServiceImpl<Long, CatalogCategoryEntry> salesManagerEntityServiceImpl;

  /**
   * Test {@link SalesManagerEntityServiceImpl#getObjectClass()}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#getObjectClass()}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Class SalesManagerEntityServiceImpl.getObjectClass()"})
  public void testGetObjectClass() {
    // Arrange and Act
    Class<CatalogCategoryEntry> actualObjectClass = salesManagerEntityServiceImpl.getObjectClass();

    // Assert
    Class<CatalogCategoryEntry> expectedObjectClass = CatalogCategoryEntry.class;
    assertEquals(expectedObjectClass, actualObjectClass);
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#getById(Serializable)}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#getById(Serializable)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SalesManagerEntity SalesManagerEntityServiceImpl.getById(Serializable)"})
  public void testGetById() {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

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
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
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

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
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
    merchantStore.setParent(parent2);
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
    merchantStore.setZone(zone2);

    Catalog catalog = new Catalog();
    catalog.setAuditSection(auditSection);
    catalog.setCode("Code");
    catalog.setDefaultCatalog(true);
    catalog.setEntry(new HashSet<>());
    catalog.setId(1L);
    catalog.setMerchantStore(merchantStore);
    catalog.setSortOrder(1);
    catalog.setVisible(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone2);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection4);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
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
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit5);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country5);
    parent4.setCurrency(currency4);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage4);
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

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country6);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit4);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country4);
    merchantStore2.setCurrency(currency3);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage3);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent4);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("Store Logo");
    merchantStore2.setStoreTemplate("Store Template");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("Storecity");
    merchantStore2.setStorename("Storename");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("Storestateprovince");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(zone4);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(new AuditSection());
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(new Country());
    parent5.setCurrency(new Currency());
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(new Language());
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(new MerchantStore());
    parent5.setRetailer(true);
    parent5.setSeizeunitcode("42");
    parent5.setStoreEmailAddress("42 Main St");
    parent5.setStoreLogo("Store Logo");
    parent5.setStoreTemplate("Store Template");
    parent5.setStoreaddress("42 Main St");
    parent5.setStorecity("Storecity");
    parent5.setStorename("Storename");
    parent5.setStorephone("6625550144");
    parent5.setStorepostalcode("Storepostalcode");
    parent5.setStores(new HashSet<>());
    parent5.setStorestateprovince("Storestateprovince");
    parent5.setUseCache(true);
    parent5.setWeightunitcode("42");
    parent5.setZone(new Zone());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(new Country());
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country7);
    merchantStore3.setCurrency(currency5);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage5);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent5);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("Store Logo");
    merchantStore3.setStoreTemplate("Store Template");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("Storecity");
    merchantStore3.setStorename("Storename");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("Storestateprovince");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(zone5);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("Store Logo");
    merchantStore4.setStoreTemplate("Store Template");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("Storecity");
    merchantStore4.setStorename("Storename");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("Storestateprovince");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(new Zone());

    Category parent6 = new Category();
    parent6.setAuditSection(new AuditSection());
    parent6.setCategories(new ArrayList<>());
    parent6.setCategoryImage("Category Image");
    parent6.setCategoryStatus(true);
    parent6.setCode("Code");
    parent6.setDepth(2);
    parent6.setDescriptions(new HashSet<>());
    parent6.setFeatured(true);
    parent6.setId(1L);
    parent6.setLineage("Lineage");
    parent6.setMerchantStore(new MerchantStore());
    parent6.setParent(new Category());
    parent6.setSortOrder(1);
    parent6.setVisible(true);

    Category parent7 = new Category();
    parent7.setAuditSection(auditSection6);
    parent7.setCategories(new ArrayList<>());
    parent7.setCategoryImage("Category Image");
    parent7.setCategoryStatus(true);
    parent7.setCode("Code");
    parent7.setDepth(2);
    parent7.setDescriptions(new HashSet<>());
    parent7.setFeatured(true);
    parent7.setId(1L);
    parent7.setLineage("Lineage");
    parent7.setMerchantStore(merchantStore4);
    parent7.setParent(parent6);
    parent7.setSortOrder(1);
    parent7.setVisible(true);

    Category parent8 = new Category();
    parent8.setAuditSection(auditSection5);
    parent8.setCategories(new ArrayList<>());
    parent8.setCategoryImage("Category Image");
    parent8.setCategoryStatus(true);
    parent8.setCode("Code");
    parent8.setDepth(2);
    parent8.setDescriptions(new HashSet<>());
    parent8.setFeatured(true);
    parent8.setId(1L);
    parent8.setLineage("Lineage");
    parent8.setMerchantStore(merchantStore3);
    parent8.setParent(parent7);
    parent8.setSortOrder(1);
    parent8.setVisible(true);

    Category category = new Category();
    category.setAuditSection(auditSection3);
    category.setCategories(new ArrayList<>());
    category.setCategoryImage("Category Image");
    category.setCategoryStatus(true);
    category.setCode("Code");
    category.setDepth(2);
    category.setDescriptions(new HashSet<>());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setMerchantStore(merchantStore2);
    category.setParent(parent8);
    category.setSortOrder(1);
    category.setVisible(true);

    CatalogCategoryEntry catalogCategoryEntry = new CatalogCategoryEntry();
    catalogCategoryEntry.setAuditSection(audit);
    catalogCategoryEntry.setCatalog(catalog);
    catalogCategoryEntry.setCategory(category);
    catalogCategoryEntry.setId(1L);
    catalogCategoryEntry.setVisible(true);
    when(catalogEntryRepository.getOne(Mockito.<Long>any())).thenReturn(catalogCategoryEntry);

    // Act
    CatalogCategoryEntry actualById = salesManagerEntityServiceImpl.getById(1L);

    // Assert
    verify(catalogEntryRepository).getOne(1L);
    assertSame(catalogCategoryEntry, actualById);
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#save(SalesManagerEntity)}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#save(SalesManagerEntity)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SalesManagerEntityServiceImpl.save(SalesManagerEntity)"})
  public void testSave() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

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
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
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

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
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
    merchantStore.setParent(parent2);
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
    merchantStore.setZone(zone2);

    Catalog catalog = new Catalog();
    catalog.setAuditSection(auditSection);
    catalog.setCode("Code");
    catalog.setDefaultCatalog(true);
    catalog.setEntry(new HashSet<>());
    catalog.setId(1L);
    catalog.setMerchantStore(merchantStore);
    catalog.setSortOrder(1);
    catalog.setVisible(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone2);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection4);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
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
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit5);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country5);
    parent4.setCurrency(currency4);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage4);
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

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country6);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit4);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country4);
    merchantStore2.setCurrency(currency3);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage3);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent4);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("Store Logo");
    merchantStore2.setStoreTemplate("Store Template");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("Storecity");
    merchantStore2.setStorename("Storename");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("Storestateprovince");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(zone4);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(new AuditSection());
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(new Country());
    parent5.setCurrency(new Currency());
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(new Language());
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(new MerchantStore());
    parent5.setRetailer(true);
    parent5.setSeizeunitcode("42");
    parent5.setStoreEmailAddress("42 Main St");
    parent5.setStoreLogo("Store Logo");
    parent5.setStoreTemplate("Store Template");
    parent5.setStoreaddress("42 Main St");
    parent5.setStorecity("Storecity");
    parent5.setStorename("Storename");
    parent5.setStorephone("6625550144");
    parent5.setStorepostalcode("Storepostalcode");
    parent5.setStores(new HashSet<>());
    parent5.setStorestateprovince("Storestateprovince");
    parent5.setUseCache(true);
    parent5.setWeightunitcode("42");
    parent5.setZone(new Zone());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(new Country());
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country7);
    merchantStore3.setCurrency(currency5);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage5);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent5);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("Store Logo");
    merchantStore3.setStoreTemplate("Store Template");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("Storecity");
    merchantStore3.setStorename("Storename");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("Storestateprovince");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(zone5);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("Store Logo");
    merchantStore4.setStoreTemplate("Store Template");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("Storecity");
    merchantStore4.setStorename("Storename");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("Storestateprovince");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(new Zone());

    Category parent6 = new Category();
    parent6.setAuditSection(new AuditSection());
    parent6.setCategories(new ArrayList<>());
    parent6.setCategoryImage("Category Image");
    parent6.setCategoryStatus(true);
    parent6.setCode("Code");
    parent6.setDepth(2);
    parent6.setDescriptions(new HashSet<>());
    parent6.setFeatured(true);
    parent6.setId(1L);
    parent6.setLineage("Lineage");
    parent6.setMerchantStore(new MerchantStore());
    parent6.setParent(new Category());
    parent6.setSortOrder(1);
    parent6.setVisible(true);

    Category parent7 = new Category();
    parent7.setAuditSection(auditSection6);
    parent7.setCategories(new ArrayList<>());
    parent7.setCategoryImage("Category Image");
    parent7.setCategoryStatus(true);
    parent7.setCode("Code");
    parent7.setDepth(2);
    parent7.setDescriptions(new HashSet<>());
    parent7.setFeatured(true);
    parent7.setId(1L);
    parent7.setLineage("Lineage");
    parent7.setMerchantStore(merchantStore4);
    parent7.setParent(parent6);
    parent7.setSortOrder(1);
    parent7.setVisible(true);

    Category parent8 = new Category();
    parent8.setAuditSection(auditSection5);
    parent8.setCategories(new ArrayList<>());
    parent8.setCategoryImage("Category Image");
    parent8.setCategoryStatus(true);
    parent8.setCode("Code");
    parent8.setDepth(2);
    parent8.setDescriptions(new HashSet<>());
    parent8.setFeatured(true);
    parent8.setId(1L);
    parent8.setLineage("Lineage");
    parent8.setMerchantStore(merchantStore3);
    parent8.setParent(parent7);
    parent8.setSortOrder(1);
    parent8.setVisible(true);

    Category category = new Category();
    category.setAuditSection(auditSection3);
    category.setCategories(new ArrayList<>());
    category.setCategoryImage("Category Image");
    category.setCategoryStatus(true);
    category.setCode("Code");
    category.setDepth(2);
    category.setDescriptions(new HashSet<>());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setMerchantStore(merchantStore2);
    category.setParent(parent8);
    category.setSortOrder(1);
    category.setVisible(true);

    CatalogCategoryEntry catalogCategoryEntry = new CatalogCategoryEntry();
    catalogCategoryEntry.setAuditSection(audit);
    catalogCategoryEntry.setCatalog(catalog);
    catalogCategoryEntry.setCategory(category);
    catalogCategoryEntry.setId(1L);
    catalogCategoryEntry.setVisible(true);

    CatalogEntryRepository repository = mock(CatalogEntryRepository.class);
    when(repository.saveAndFlush(Mockito.<CatalogCategoryEntry>any()))
        .thenReturn(catalogCategoryEntry);

    // Act
    new CatalogEntryServiceImpl(repository).save(mock(CatalogCategoryEntry.class));

    // Assert
    verify(repository).saveAndFlush(isA(CatalogCategoryEntry.class));
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#saveAll(Iterable)}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#saveAll(Iterable)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SalesManagerEntityServiceImpl.saveAll(Iterable)"})
  public void testSaveAll() throws ServiceException {
    // Arrange
    when(catalogEntryRepository.saveAll(Mockito.<Iterable<CatalogCategoryEntry>>any()))
        .thenReturn(new ArrayList<>());

    // Act
    salesManagerEntityServiceImpl.saveAll(new ArrayList<>());

    // Assert
    verify(catalogEntryRepository).saveAll(isA(Iterable.class));
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#create(SalesManagerEntity)}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#create(SalesManagerEntity)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SalesManagerEntityServiceImpl.create(SalesManagerEntity)"})
  public void testCreate() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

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
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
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

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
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
    merchantStore.setParent(parent2);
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
    merchantStore.setZone(zone2);

    Catalog catalog = new Catalog();
    catalog.setAuditSection(auditSection);
    catalog.setCode("Code");
    catalog.setDefaultCatalog(true);
    catalog.setEntry(new HashSet<>());
    catalog.setId(1L);
    catalog.setMerchantStore(merchantStore);
    catalog.setSortOrder(1);
    catalog.setVisible(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone2);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection4);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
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
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit5);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country5);
    parent4.setCurrency(currency4);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage4);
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

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country6);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit4);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country4);
    merchantStore2.setCurrency(currency3);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage3);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent4);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("Store Logo");
    merchantStore2.setStoreTemplate("Store Template");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("Storecity");
    merchantStore2.setStorename("Storename");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("Storestateprovince");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(zone4);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(new AuditSection());
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(new Country());
    parent5.setCurrency(new Currency());
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(new Language());
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(new MerchantStore());
    parent5.setRetailer(true);
    parent5.setSeizeunitcode("42");
    parent5.setStoreEmailAddress("42 Main St");
    parent5.setStoreLogo("Store Logo");
    parent5.setStoreTemplate("Store Template");
    parent5.setStoreaddress("42 Main St");
    parent5.setStorecity("Storecity");
    parent5.setStorename("Storename");
    parent5.setStorephone("6625550144");
    parent5.setStorepostalcode("Storepostalcode");
    parent5.setStores(new HashSet<>());
    parent5.setStorestateprovince("Storestateprovince");
    parent5.setUseCache(true);
    parent5.setWeightunitcode("42");
    parent5.setZone(new Zone());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(new Country());
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country7);
    merchantStore3.setCurrency(currency5);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage5);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent5);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("Store Logo");
    merchantStore3.setStoreTemplate("Store Template");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("Storecity");
    merchantStore3.setStorename("Storename");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("Storestateprovince");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(zone5);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("Store Logo");
    merchantStore4.setStoreTemplate("Store Template");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("Storecity");
    merchantStore4.setStorename("Storename");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("Storestateprovince");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(new Zone());

    Category parent6 = new Category();
    parent6.setAuditSection(new AuditSection());
    parent6.setCategories(new ArrayList<>());
    parent6.setCategoryImage("Category Image");
    parent6.setCategoryStatus(true);
    parent6.setCode("Code");
    parent6.setDepth(2);
    parent6.setDescriptions(new HashSet<>());
    parent6.setFeatured(true);
    parent6.setId(1L);
    parent6.setLineage("Lineage");
    parent6.setMerchantStore(new MerchantStore());
    parent6.setParent(new Category());
    parent6.setSortOrder(1);
    parent6.setVisible(true);

    Category parent7 = new Category();
    parent7.setAuditSection(auditSection6);
    parent7.setCategories(new ArrayList<>());
    parent7.setCategoryImage("Category Image");
    parent7.setCategoryStatus(true);
    parent7.setCode("Code");
    parent7.setDepth(2);
    parent7.setDescriptions(new HashSet<>());
    parent7.setFeatured(true);
    parent7.setId(1L);
    parent7.setLineage("Lineage");
    parent7.setMerchantStore(merchantStore4);
    parent7.setParent(parent6);
    parent7.setSortOrder(1);
    parent7.setVisible(true);

    Category parent8 = new Category();
    parent8.setAuditSection(auditSection5);
    parent8.setCategories(new ArrayList<>());
    parent8.setCategoryImage("Category Image");
    parent8.setCategoryStatus(true);
    parent8.setCode("Code");
    parent8.setDepth(2);
    parent8.setDescriptions(new HashSet<>());
    parent8.setFeatured(true);
    parent8.setId(1L);
    parent8.setLineage("Lineage");
    parent8.setMerchantStore(merchantStore3);
    parent8.setParent(parent7);
    parent8.setSortOrder(1);
    parent8.setVisible(true);

    Category category = new Category();
    category.setAuditSection(auditSection3);
    category.setCategories(new ArrayList<>());
    category.setCategoryImage("Category Image");
    category.setCategoryStatus(true);
    category.setCode("Code");
    category.setDepth(2);
    category.setDescriptions(new HashSet<>());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setMerchantStore(merchantStore2);
    category.setParent(parent8);
    category.setSortOrder(1);
    category.setVisible(true);

    CatalogCategoryEntry catalogCategoryEntry = new CatalogCategoryEntry();
    catalogCategoryEntry.setAuditSection(audit);
    catalogCategoryEntry.setCatalog(catalog);
    catalogCategoryEntry.setCategory(category);
    catalogCategoryEntry.setId(1L);
    catalogCategoryEntry.setVisible(true);

    CatalogEntryRepository repository = mock(CatalogEntryRepository.class);
    when(repository.saveAndFlush(Mockito.<CatalogCategoryEntry>any()))
        .thenReturn(catalogCategoryEntry);

    // Act
    new CatalogEntryServiceImpl(repository).create(mock(CatalogCategoryEntry.class));

    // Assert
    verify(repository).saveAndFlush(isA(CatalogCategoryEntry.class));
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#update(SalesManagerEntity)}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#update(SalesManagerEntity)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SalesManagerEntityServiceImpl.update(SalesManagerEntity)"})
  public void testUpdate() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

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
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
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

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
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
    merchantStore.setParent(parent2);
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
    merchantStore.setZone(zone2);

    Catalog catalog = new Catalog();
    catalog.setAuditSection(auditSection);
    catalog.setCode("Code");
    catalog.setDefaultCatalog(true);
    catalog.setEntry(new HashSet<>());
    catalog.setId(1L);
    catalog.setMerchantStore(merchantStore);
    catalog.setSortOrder(1);
    catalog.setVisible(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone2);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection4);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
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
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit5);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country5);
    parent4.setCurrency(currency4);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage4);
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

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country6);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit4);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country4);
    merchantStore2.setCurrency(currency3);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage3);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent4);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("Store Logo");
    merchantStore2.setStoreTemplate("Store Template");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("Storecity");
    merchantStore2.setStorename("Storename");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("Storestateprovince");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(zone4);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(new AuditSection());
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(new Country());
    parent5.setCurrency(new Currency());
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(new Language());
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(new MerchantStore());
    parent5.setRetailer(true);
    parent5.setSeizeunitcode("42");
    parent5.setStoreEmailAddress("42 Main St");
    parent5.setStoreLogo("Store Logo");
    parent5.setStoreTemplate("Store Template");
    parent5.setStoreaddress("42 Main St");
    parent5.setStorecity("Storecity");
    parent5.setStorename("Storename");
    parent5.setStorephone("6625550144");
    parent5.setStorepostalcode("Storepostalcode");
    parent5.setStores(new HashSet<>());
    parent5.setStorestateprovince("Storestateprovince");
    parent5.setUseCache(true);
    parent5.setWeightunitcode("42");
    parent5.setZone(new Zone());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(new Country());
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country7);
    merchantStore3.setCurrency(currency5);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage5);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent5);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("Store Logo");
    merchantStore3.setStoreTemplate("Store Template");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("Storecity");
    merchantStore3.setStorename("Storename");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("Storestateprovince");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(zone5);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("Store Logo");
    merchantStore4.setStoreTemplate("Store Template");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("Storecity");
    merchantStore4.setStorename("Storename");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("Storestateprovince");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(new Zone());

    Category parent6 = new Category();
    parent6.setAuditSection(new AuditSection());
    parent6.setCategories(new ArrayList<>());
    parent6.setCategoryImage("Category Image");
    parent6.setCategoryStatus(true);
    parent6.setCode("Code");
    parent6.setDepth(2);
    parent6.setDescriptions(new HashSet<>());
    parent6.setFeatured(true);
    parent6.setId(1L);
    parent6.setLineage("Lineage");
    parent6.setMerchantStore(new MerchantStore());
    parent6.setParent(new Category());
    parent6.setSortOrder(1);
    parent6.setVisible(true);

    Category parent7 = new Category();
    parent7.setAuditSection(auditSection6);
    parent7.setCategories(new ArrayList<>());
    parent7.setCategoryImage("Category Image");
    parent7.setCategoryStatus(true);
    parent7.setCode("Code");
    parent7.setDepth(2);
    parent7.setDescriptions(new HashSet<>());
    parent7.setFeatured(true);
    parent7.setId(1L);
    parent7.setLineage("Lineage");
    parent7.setMerchantStore(merchantStore4);
    parent7.setParent(parent6);
    parent7.setSortOrder(1);
    parent7.setVisible(true);

    Category parent8 = new Category();
    parent8.setAuditSection(auditSection5);
    parent8.setCategories(new ArrayList<>());
    parent8.setCategoryImage("Category Image");
    parent8.setCategoryStatus(true);
    parent8.setCode("Code");
    parent8.setDepth(2);
    parent8.setDescriptions(new HashSet<>());
    parent8.setFeatured(true);
    parent8.setId(1L);
    parent8.setLineage("Lineage");
    parent8.setMerchantStore(merchantStore3);
    parent8.setParent(parent7);
    parent8.setSortOrder(1);
    parent8.setVisible(true);

    Category category = new Category();
    category.setAuditSection(auditSection3);
    category.setCategories(new ArrayList<>());
    category.setCategoryImage("Category Image");
    category.setCategoryStatus(true);
    category.setCode("Code");
    category.setDepth(2);
    category.setDescriptions(new HashSet<>());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setMerchantStore(merchantStore2);
    category.setParent(parent8);
    category.setSortOrder(1);
    category.setVisible(true);

    CatalogCategoryEntry catalogCategoryEntry = new CatalogCategoryEntry();
    catalogCategoryEntry.setAuditSection(audit);
    catalogCategoryEntry.setCatalog(catalog);
    catalogCategoryEntry.setCategory(category);
    catalogCategoryEntry.setId(1L);
    catalogCategoryEntry.setVisible(true);

    CatalogEntryRepository repository = mock(CatalogEntryRepository.class);
    when(repository.saveAndFlush(Mockito.<CatalogCategoryEntry>any()))
        .thenReturn(catalogCategoryEntry);

    // Act
    new CatalogEntryServiceImpl(repository).update(mock(CatalogCategoryEntry.class));

    // Assert
    verify(repository).saveAndFlush(isA(CatalogCategoryEntry.class));
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#delete(SalesManagerEntity)}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#delete(SalesManagerEntity)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SalesManagerEntityServiceImpl.delete(SalesManagerEntity)"})
  public void testDelete() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CatalogEntryRepository repository = mock(CatalogEntryRepository.class);
    doNothing().when(repository).delete(Mockito.<CatalogCategoryEntry>any());

    // Act
    new CatalogEntryServiceImpl(repository).delete(mock(CatalogCategoryEntry.class));

    // Assert
    verify(repository).delete(isA(CatalogCategoryEntry.class));
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#flush()}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#flush()}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SalesManagerEntityServiceImpl.flush()"})
  public void testFlush() {
    // Arrange
    doNothing().when(catalogEntryRepository).flush();

    // Act
    salesManagerEntityServiceImpl.flush();

    // Assert
    verify(catalogEntryRepository).flush();
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#list()}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#list()}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List SalesManagerEntityServiceImpl.list()"})
  public void testList() {
    // Arrange
    when(catalogEntryRepository.findAll()).thenReturn(new ArrayList<>());

    // Act
    List<CatalogCategoryEntry> actualListResult = salesManagerEntityServiceImpl.list();

    // Assert
    verify(catalogEntryRepository).findAll();
    assertTrue(actualListResult.isEmpty());
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#count()}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#count()}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long SalesManagerEntityServiceImpl.count()"})
  public void testCount() {
    // Arrange
    when(catalogEntryRepository.count()).thenReturn(3L);

    // Act
    Long actualCountResult = salesManagerEntityServiceImpl.count();

    // Assert
    verify(catalogEntryRepository).count();
    assertEquals(3L, actualCountResult.longValue());
  }

  /**
   * Test {@link SalesManagerEntityServiceImpl#saveAndFlush(SalesManagerEntity)}.
   *
   * <p>Method under test: {@link SalesManagerEntityServiceImpl#saveAndFlush(SalesManagerEntity)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "SalesManagerEntity SalesManagerEntityServiceImpl.saveAndFlush(SalesManagerEntity)"
  })
  public void testSaveAndFlush() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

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
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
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

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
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
    merchantStore.setParent(parent2);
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
    merchantStore.setZone(zone2);

    Catalog catalog = new Catalog();
    catalog.setAuditSection(auditSection);
    catalog.setCode("Code");
    catalog.setDefaultCatalog(true);
    catalog.setEntry(new HashSet<>());
    catalog.setId(1L);
    catalog.setMerchantStore(merchantStore);
    catalog.setSortOrder(1);
    catalog.setVisible(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone2);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(auditSection4);
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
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
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(audit5);
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(country5);
    parent4.setCurrency(currency4);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage4);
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

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country6);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit4);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country4);
    merchantStore2.setCurrency(currency3);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage3);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent4);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("Store Logo");
    merchantStore2.setStoreTemplate("Store Template");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("Storecity");
    merchantStore2.setStorename("Storename");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("Storestateprovince");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(zone4);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(new AuditSection());
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(new Country());
    parent5.setCurrency(new Currency());
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(new Language());
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(new MerchantStore());
    parent5.setRetailer(true);
    parent5.setSeizeunitcode("42");
    parent5.setStoreEmailAddress("42 Main St");
    parent5.setStoreLogo("Store Logo");
    parent5.setStoreTemplate("Store Template");
    parent5.setStoreaddress("42 Main St");
    parent5.setStorecity("Storecity");
    parent5.setStorename("Storename");
    parent5.setStorephone("6625550144");
    parent5.setStorepostalcode("Storepostalcode");
    parent5.setStores(new HashSet<>());
    parent5.setStorestateprovince("Storestateprovince");
    parent5.setUseCache(true);
    parent5.setWeightunitcode("42");
    parent5.setZone(new Zone());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(new Country());
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country7);
    merchantStore3.setCurrency(currency5);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage5);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent5);
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("Store Logo");
    merchantStore3.setStoreTemplate("Store Template");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("Storecity");
    merchantStore3.setStorename("Storename");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("Storestateprovince");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(zone5);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("Store Logo");
    merchantStore4.setStoreTemplate("Store Template");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("Storecity");
    merchantStore4.setStorename("Storename");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("Storestateprovince");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(new Zone());

    Category parent6 = new Category();
    parent6.setAuditSection(new AuditSection());
    parent6.setCategories(new ArrayList<>());
    parent6.setCategoryImage("Category Image");
    parent6.setCategoryStatus(true);
    parent6.setCode("Code");
    parent6.setDepth(2);
    parent6.setDescriptions(new HashSet<>());
    parent6.setFeatured(true);
    parent6.setId(1L);
    parent6.setLineage("Lineage");
    parent6.setMerchantStore(new MerchantStore());
    parent6.setParent(new Category());
    parent6.setSortOrder(1);
    parent6.setVisible(true);

    Category parent7 = new Category();
    parent7.setAuditSection(auditSection6);
    parent7.setCategories(new ArrayList<>());
    parent7.setCategoryImage("Category Image");
    parent7.setCategoryStatus(true);
    parent7.setCode("Code");
    parent7.setDepth(2);
    parent7.setDescriptions(new HashSet<>());
    parent7.setFeatured(true);
    parent7.setId(1L);
    parent7.setLineage("Lineage");
    parent7.setMerchantStore(merchantStore4);
    parent7.setParent(parent6);
    parent7.setSortOrder(1);
    parent7.setVisible(true);

    Category parent8 = new Category();
    parent8.setAuditSection(auditSection5);
    parent8.setCategories(new ArrayList<>());
    parent8.setCategoryImage("Category Image");
    parent8.setCategoryStatus(true);
    parent8.setCode("Code");
    parent8.setDepth(2);
    parent8.setDescriptions(new HashSet<>());
    parent8.setFeatured(true);
    parent8.setId(1L);
    parent8.setLineage("Lineage");
    parent8.setMerchantStore(merchantStore3);
    parent8.setParent(parent7);
    parent8.setSortOrder(1);
    parent8.setVisible(true);

    Category category = new Category();
    category.setAuditSection(auditSection3);
    category.setCategories(new ArrayList<>());
    category.setCategoryImage("Category Image");
    category.setCategoryStatus(true);
    category.setCode("Code");
    category.setDepth(2);
    category.setDescriptions(new HashSet<>());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setMerchantStore(merchantStore2);
    category.setParent(parent8);
    category.setSortOrder(1);
    category.setVisible(true);

    CatalogCategoryEntry catalogCategoryEntry = new CatalogCategoryEntry();
    catalogCategoryEntry.setAuditSection(audit);
    catalogCategoryEntry.setCatalog(catalog);
    catalogCategoryEntry.setCategory(category);
    catalogCategoryEntry.setId(1L);
    catalogCategoryEntry.setVisible(true);

    CatalogEntryRepository repository = mock(CatalogEntryRepository.class);
    when(repository.saveAndFlush(Mockito.<CatalogCategoryEntry>any()))
        .thenReturn(catalogCategoryEntry);

    // Act
    CatalogCategoryEntry actualSaveAndFlushResult =
        new CatalogEntryServiceImpl(repository).saveAndFlush(mock(CatalogCategoryEntry.class));

    // Assert
    verify(repository).saveAndFlush(isA(CatalogCategoryEntry.class));
    assertSame(catalogCategoryEntry, actualSaveAndFlushResult);
  }
}
