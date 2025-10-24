package com.salesmanager.core.business.services.merchant;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.merchant.MerchantRepository;
import com.salesmanager.core.business.repositories.merchant.PageableMerchantRepository;
import com.salesmanager.core.business.services.catalog.product.type.ProductTypeService;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import com.salesmanager.core.model.common.GenericEntityList;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.merchant.MerchantStoreCriteria;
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
import java.util.Optional;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {MerchantStoreServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class MerchantStoreServiceImplDiffblueTest {
  @MockBean private MerchantRepository merchantRepository;

  @Autowired private MerchantStoreServiceImpl merchantStoreServiceImpl;

  @MockBean private PageableMerchantRepository pageableMerchantRepository;

  @MockBean private ProductTypeService productTypeService;

  /**
   * Test {@link MerchantStoreServiceImpl#saveOrUpdate(MerchantStore)}.
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#saveOrUpdate(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreServiceImpl.saveOrUpdate(MerchantStore)"})
  public void testSaveOrUpdate() throws ServiceException {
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
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone4);
    MerchantRepository merchantRepository = mock(MerchantRepository.class);
    when(merchantRepository.saveAndFlush(Mockito.<MerchantStore>any())).thenReturn(merchantStore);

    // Act
    new MerchantStoreServiceImpl(merchantRepository).saveOrUpdate(mock(MerchantStore.class));

    // Assert
    verify(merchantRepository).saveAndFlush(isA(MerchantStore.class));
  }

  /**
   * Test {@link MerchantStoreServiceImpl#getByCode(String)}.
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#getByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"MerchantStore MerchantStoreServiceImpl.getByCode(String)"})
  public void testGetByCode() throws ServiceException {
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
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Storestateprovince");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(zone4);
    when(merchantRepository.findByCode(Mockito.<String>any())).thenReturn(merchantStore);

    // Act
    MerchantStore actualByCode = merchantStoreServiceImpl.getByCode("Code");

    // Assert
    verify(merchantRepository).findByCode("Code");
    assertSame(merchantStore, actualByCode);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#existByCode(String)}.
   *
   * <ul>
   *   <li>Given {@link MerchantRepository} {@link MerchantRepository#existsByCode(String)} return
   *       {@code false}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#existByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean MerchantStoreServiceImpl.existByCode(String)"})
  public void testExistByCode_givenMerchantRepositoryExistsByCodeReturnFalse_thenReturnFalse() {
    // Arrange
    when(merchantRepository.existsByCode(Mockito.<String>any())).thenReturn(false);

    // Act
    boolean actualExistByCodeResult = merchantStoreServiceImpl.existByCode("Code");

    // Assert
    verify(merchantRepository).existsByCode("Code");
    assertFalse(actualExistByCodeResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#existByCode(String)}.
   *
   * <ul>
   *   <li>Given {@link MerchantRepository} {@link MerchantRepository#existsByCode(String)} return
   *       {@code true}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#existByCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean MerchantStoreServiceImpl.existByCode(String)"})
  public void testExistByCode_givenMerchantRepositoryExistsByCodeReturnTrue_thenReturnTrue() {
    // Arrange
    when(merchantRepository.existsByCode(Mockito.<String>any())).thenReturn(true);

    // Act
    boolean actualExistByCodeResult = merchantStoreServiceImpl.existByCode("Code");

    // Assert
    verify(merchantRepository).existsByCode("Code");
    assertTrue(actualExistByCodeResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#getByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Then return {@link GenericEntityList} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#getByCriteria(MerchantStoreCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "GenericEntityList MerchantStoreServiceImpl.getByCriteria(MerchantStoreCriteria)"
  })
  public void testGetByCriteria_thenReturnGenericEntityList() throws ServiceException {
    // Arrange
    GenericEntityList<MerchantStore> genericEntityList = new GenericEntityList<>();
    genericEntityList.setList(new ArrayList<>());
    genericEntityList.setTotalCount(3L);
    genericEntityList.setTotalPages(1);
    when(merchantRepository.listByCriteria(Mockito.<MerchantStoreCriteria>any()))
        .thenReturn(genericEntityList);

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setRetailers(true);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setStores(true);
    criteria.setUser("User");

    // Act
    GenericEntityList<MerchantStore> actualByCriteria =
        merchantStoreServiceImpl.getByCriteria(criteria);

    // Assert
    verify(merchantRepository).listByCriteria(isA(MerchantStoreCriteria.class));
    assertSame(genericEntityList, actualByCriteria);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#getByCriteria(MerchantStoreCriteria)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#getByCriteria(MerchantStoreCriteria)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "GenericEntityList MerchantStoreServiceImpl.getByCriteria(MerchantStoreCriteria)"
  })
  public void testGetByCriteria_thenThrowServiceException() throws ServiceException {
    // Arrange
    when(merchantRepository.listByCriteria(Mockito.<MerchantStoreCriteria>any()))
        .thenThrow(new ServiceException(1));

    MerchantStoreCriteria criteria = new MerchantStoreCriteria();
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setRetailers(true);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    criteria.setStoreIds(new ArrayList<>());
    criteria.setStores(true);
    criteria.setUser("User");

    // Act and Assert
    assertThrows(ServiceException.class, () -> merchantStoreServiceImpl.getByCriteria(criteria));
    verify(merchantRepository).listByCriteria(isA(MerchantStoreCriteria.class));
  }

  /**
   * Test {@link MerchantStoreServiceImpl#listChildren(String, int, int)}.
   *
   * <ul>
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#listChildren(String, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Page MerchantStoreServiceImpl.listChildren(String, int, int)"})
  public void testListChildren_thenReturnPageImpl() throws ServiceException {
    // Arrange
    PageImpl<MerchantStore> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableMerchantRepository.listByStore(Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);

    // Act
    Page<MerchantStore> actualListChildrenResult =
        merchantStoreServiceImpl.listChildren("Code", 1, 3);

    // Assert
    verify(pageableMerchantRepository).listByStore(eq("Code"), isA(Pageable.class));
    assertTrue(actualListChildrenResult instanceof PageImpl);
    assertTrue(actualListChildrenResult.toList().isEmpty());
    assertSame(pageImpl, actualListChildrenResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#listAll(Optional, int, int)}.
   *
   * <ul>
   *   <li>When empty.
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#listAll(Optional, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Page MerchantStoreServiceImpl.listAll(Optional, int, int)"})
  public void testListAll_whenEmpty_thenReturnPageImpl() throws ServiceException {
    // Arrange
    PageImpl<MerchantStore> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableMerchantRepository.listAll(Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);
    Optional<String> storeName = Optional.empty();

    // Act
    Page<MerchantStore> actualListAllResult = merchantStoreServiceImpl.listAll(storeName, 1, 3);

    // Assert
    verify(pageableMerchantRepository).listAll(isNull(), isA(Pageable.class));
    assertTrue(actualListAllResult instanceof PageImpl);
    assertTrue(actualListAllResult.toList().isEmpty());
    assertSame(pageImpl, actualListAllResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#listAll(Optional, int, int)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#listAll(Optional, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Page MerchantStoreServiceImpl.listAll(Optional, int, int)"})
  public void testListAll_whenNull_thenReturnPageImpl() throws ServiceException {
    // Arrange
    PageImpl<MerchantStore> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableMerchantRepository.listAll(Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);

    // Act
    Page<MerchantStore> actualListAllResult = merchantStoreServiceImpl.listAll(null, 1, 3);

    // Assert
    verify(pageableMerchantRepository).listAll(isNull(), isA(Pageable.class));
    assertTrue(actualListAllResult instanceof PageImpl);
    assertTrue(actualListAllResult.toList().isEmpty());
    assertSame(pageImpl, actualListAllResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#listAll(Optional, int, int)}.
   *
   * <ul>
   *   <li>When of {@code foo}.
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#listAll(Optional, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Page MerchantStoreServiceImpl.listAll(Optional, int, int)"})
  public void testListAll_whenOfFoo_thenReturnPageImpl() throws ServiceException {
    // Arrange
    PageImpl<MerchantStore> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableMerchantRepository.listAll(Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);
    Optional<String> storeName = Optional.of("foo");

    // Act
    Page<MerchantStore> actualListAllResult = merchantStoreServiceImpl.listAll(storeName, 1, 3);

    // Assert
    verify(pageableMerchantRepository).listAll(eq("foo"), isA(Pageable.class));
    assertTrue(actualListAllResult instanceof PageImpl);
    assertTrue(actualListAllResult.toList().isEmpty());
    assertSame(pageImpl, actualListAllResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#findAllStoreCodeNameEmail()}.
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#findAllStoreCodeNameEmail()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List MerchantStoreServiceImpl.findAllStoreCodeNameEmail()"})
  public void testFindAllStoreCodeNameEmail() throws ServiceException {
    // Arrange
    when(merchantRepository.findAllStoreCodeNameEmail()).thenReturn(new ArrayList<>());

    // Act
    List<MerchantStore> actualFindAllStoreCodeNameEmailResult =
        merchantStoreServiceImpl.findAllStoreCodeNameEmail();

    // Assert
    verify(merchantRepository).findAllStoreCodeNameEmail();
    assertTrue(actualFindAllStoreCodeNameEmailResult.isEmpty());
  }

  /**
   * Test {@link MerchantStoreServiceImpl#listAllRetailers(Optional, int, int)}.
   *
   * <ul>
   *   <li>When empty.
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#listAllRetailers(Optional, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Page MerchantStoreServiceImpl.listAllRetailers(Optional, int, int)"})
  public void testListAllRetailers_whenEmpty_thenReturnPageImpl() throws ServiceException {
    // Arrange
    PageImpl<MerchantStore> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableMerchantRepository.listAllRetailers(
            Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);
    Optional<String> storeName = Optional.empty();

    // Act
    Page<MerchantStore> actualListAllRetailersResult =
        merchantStoreServiceImpl.listAllRetailers(storeName, 1, 3);

    // Assert
    verify(pageableMerchantRepository).listAllRetailers(isNull(), isA(Pageable.class));
    assertTrue(actualListAllRetailersResult instanceof PageImpl);
    assertTrue(actualListAllRetailersResult.toList().isEmpty());
    assertSame(pageImpl, actualListAllRetailersResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#listAllRetailers(Optional, int, int)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#listAllRetailers(Optional, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Page MerchantStoreServiceImpl.listAllRetailers(Optional, int, int)"})
  public void testListAllRetailers_whenNull_thenReturnPageImpl() throws ServiceException {
    // Arrange
    PageImpl<MerchantStore> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableMerchantRepository.listAllRetailers(
            Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);

    // Act
    Page<MerchantStore> actualListAllRetailersResult =
        merchantStoreServiceImpl.listAllRetailers(null, 1, 3);

    // Assert
    verify(pageableMerchantRepository).listAllRetailers(isNull(), isA(Pageable.class));
    assertTrue(actualListAllRetailersResult instanceof PageImpl);
    assertTrue(actualListAllRetailersResult.toList().isEmpty());
    assertSame(pageImpl, actualListAllRetailersResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#listAllRetailers(Optional, int, int)}.
   *
   * <ul>
   *   <li>When of {@code foo}.
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#listAllRetailers(Optional, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Page MerchantStoreServiceImpl.listAllRetailers(Optional, int, int)"})
  public void testListAllRetailers_whenOfFoo_thenReturnPageImpl() throws ServiceException {
    // Arrange
    PageImpl<MerchantStore> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableMerchantRepository.listAllRetailers(
            Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);
    Optional<String> storeName = Optional.of("foo");

    // Act
    Page<MerchantStore> actualListAllRetailersResult =
        merchantStoreServiceImpl.listAllRetailers(storeName, 1, 3);

    // Assert
    verify(pageableMerchantRepository).listAllRetailers(eq("foo"), isA(Pageable.class));
    assertTrue(actualListAllRetailersResult instanceof PageImpl);
    assertTrue(actualListAllRetailersResult.toList().isEmpty());
    assertSame(pageImpl, actualListAllRetailersResult);
  }

  /**
   * Test {@link MerchantStoreServiceImpl#findAllStoreNames()}.
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#findAllStoreNames()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List MerchantStoreServiceImpl.findAllStoreNames()"})
  public void testFindAllStoreNames() throws ServiceException {
    // Arrange
    when(merchantRepository.findAllStoreNames()).thenReturn(new ArrayList<>());

    // Act
    List<MerchantStore> actualFindAllStoreNamesResult =
        merchantStoreServiceImpl.findAllStoreNames();

    // Assert
    verify(merchantRepository).findAllStoreNames();
    assertTrue(actualFindAllStoreNamesResult.isEmpty());
  }

  /**
   * Test {@link MerchantStoreServiceImpl#findAllStoreNames(String)} with {@code String}.
   *
   * <p>Method under test: {@link MerchantStoreServiceImpl#findAllStoreNames(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List MerchantStoreServiceImpl.findAllStoreNames(String)"})
  public void testFindAllStoreNamesWithString() throws ServiceException {
    // Arrange
    when(merchantRepository.findAllStoreNames(Mockito.<String>any())).thenReturn(new ArrayList<>());

    // Act
    List<MerchantStore> actualFindAllStoreNamesResult =
        merchantStoreServiceImpl.findAllStoreNames("Code");

    // Assert
    verify(merchantRepository).findAllStoreNames("Code");
    assertTrue(actualFindAllStoreNamesResult.isEmpty());
  }
}
