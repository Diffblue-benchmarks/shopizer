package com.salesmanager.core.model.customer.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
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
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerOption}
   *   <li>{@link CustomerOption#setActive(boolean)}
   *   <li>{@link CustomerOption#setCode(String)}
   *   <li>{@link CustomerOption#setCustomerOptionType(String)}
   *   <li>{@link CustomerOption#setDescriptions(Set)}
   *   <li>{@link CustomerOption#setDescriptionsList(List)}
   *   <li>{@link CustomerOption#setId(Long)}
   *   <li>{@link CustomerOption#setMerchantStore(MerchantStore)}
   *   <li>{@link CustomerOption#setPublicOption(boolean)}
   *   <li>{@link CustomerOption#setSortOrder(Integer)}
   *   <li>{@link CustomerOption#getCode()}
   *   <li>{@link CustomerOption#getCustomerOptionType()}
   *   <li>{@link CustomerOption#getDescriptions()}
   *   <li>{@link CustomerOption#getDescriptionsList()}
   *   <li>{@link CustomerOption#getMerchantStore()}
   *   <li>{@link CustomerOption#getSortOrder()}
   *   <li>{@link CustomerOption#isActive()}
   *   <li>{@link CustomerOption#isPublicOption()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerOption.<init>()",
    "String CustomerOption.getCode()",
    "String CustomerOption.getCustomerOptionType()",
    "Set CustomerOption.getDescriptions()",
    "List CustomerOption.getDescriptionsList()",
    "MerchantStore CustomerOption.getMerchantStore()",
    "Integer CustomerOption.getSortOrder()",
    "boolean CustomerOption.isActive()",
    "boolean CustomerOption.isPublicOption()",
    "void CustomerOption.setActive(boolean)",
    "void CustomerOption.setCode(String)",
    "void CustomerOption.setCustomerOptionType(String)",
    "void CustomerOption.setDescriptions(Set)",
    "void CustomerOption.setDescriptionsList(List)",
    "void CustomerOption.setId(Long)",
    "void CustomerOption.setMerchantStore(MerchantStore)",
    "void CustomerOption.setPublicOption(boolean)",
    "void CustomerOption.setSortOrder(Integer)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerOption actualCustomerOption = new CustomerOption();
    actualCustomerOption.setActive(true);
    actualCustomerOption.setCode("Code");
    actualCustomerOption.setCustomerOptionType("42");
    HashSet<CustomerOptionDescription> descriptions = new HashSet<>();
    actualCustomerOption.setDescriptions(descriptions);
    ArrayList<CustomerOptionDescription> descriptionsList = new ArrayList<>();
    actualCustomerOption.setDescriptionsList(descriptionsList);
    actualCustomerOption.setId(1L);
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
    actualCustomerOption.setMerchantStore(merchantStore);
    actualCustomerOption.setPublicOption(true);
    actualCustomerOption.setSortOrder(1);
    String actualCode = actualCustomerOption.getCode();
    String actualCustomerOptionType = actualCustomerOption.getCustomerOptionType();
    Set<CustomerOptionDescription> actualDescriptions = actualCustomerOption.getDescriptions();
    List<CustomerOptionDescription> actualDescriptionsList =
        actualCustomerOption.getDescriptionsList();
    MerchantStore actualMerchantStore = actualCustomerOption.getMerchantStore();
    Integer actualSortOrder = actualCustomerOption.getSortOrder();
    boolean actualIsActiveResult = actualCustomerOption.isActive();
    boolean actualIsPublicOptionResult = actualCustomerOption.isPublicOption();

    // Assert
    assertEquals("42", actualCustomerOptionType);
    assertEquals("Code", actualCode);
    assertEquals(1, actualSortOrder.intValue());
    assertEquals(1L, actualCustomerOption.getId().longValue());
    assertTrue(actualIsActiveResult);
    assertTrue(actualIsPublicOptionResult);
    assertTrue(actualDescriptionsList.isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertSame(merchantStore, actualMerchantStore);
    assertSame(descriptionsList, actualDescriptionsList);
    assertSame(descriptions, actualDescriptions);
  }

  /**
   * Test {@link CustomerOption#getId()}.
   *
   * <p>Method under test: {@link CustomerOption#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long CustomerOption.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new CustomerOption().getId());
  }

  /**
   * Test {@link CustomerOption#getDescriptionsSettoList()}.
   *
   * <ul>
   *   <li>Given {@link CustomerOption} (default constructor).
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link CustomerOption#getDescriptionsSettoList()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CustomerOption.getDescriptionsSettoList()"})
  public void testGetDescriptionsSettoList_givenCustomerOption_thenReturnEmpty() {
    // Arrange, Act and Assert
    assertTrue(new CustomerOption().getDescriptionsSettoList().isEmpty());
  }

  /**
   * Test {@link CustomerOption#getDescriptionsSettoList()}.
   *
   * <ul>
   *   <li>Given {@link GeoZone} (default constructor) Code is {@code Code}.
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link CustomerOption#getDescriptionsSettoList()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CustomerOption.getDescriptionsSettoList()"})
  public void testGetDescriptionsSettoList_givenGeoZoneCodeIsCode_thenReturnEmpty() {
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
    parent2.setAuditSection(audit2);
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

    CustomerOption customerOption = new CustomerOption();
    customerOption.setActive(true);
    customerOption.setCode("Code");
    customerOption.setCustomerOptionType("42");
    customerOption.setDescriptions(new HashSet<>());
    customerOption.setId(1L);
    customerOption.setMerchantStore(merchantStore);
    customerOption.setPublicOption(true);
    customerOption.setSortOrder(1);
    customerOption.setDescriptionsList(null);

    // Act and Assert
    assertTrue(customerOption.getDescriptionsSettoList().isEmpty());
  }

  /**
   * Test {@link CustomerOption#getDescriptionsSettoList()}.
   *
   * <ul>
   *   <li>Then return {@link ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link CustomerOption#getDescriptionsSettoList()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List CustomerOption.getDescriptionsSettoList()"})
  public void testGetDescriptionsSettoList_thenReturnArrayList() {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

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
    merchantStore.setParent(parent);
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
    merchantStore.setZone(zone);

    CustomerOption customerOption = new CustomerOption();
    customerOption.setActive(true);
    customerOption.setCode("Code");
    customerOption.setCustomerOptionType("42");
    customerOption.setDescriptions(new HashSet<>());
    customerOption.setDescriptionsList(new ArrayList<>());
    customerOption.setId(1L);
    customerOption.setMerchantStore(merchantStore);
    customerOption.setPublicOption(true);
    customerOption.setSortOrder(1);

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

    CustomerOptionDescription customerOptionDescription = new CustomerOptionDescription();
    customerOptionDescription.setAuditSection(auditSection);
    customerOptionDescription.setCustomerOption(customerOption);
    customerOptionDescription.setCustomerOptionComment("Customer Option Comment");
    customerOptionDescription.setDescription("The characteristics of someone or something");
    customerOptionDescription.setId(1L);
    customerOptionDescription.setLanguage(language);
    customerOptionDescription.setName("Name");
    customerOptionDescription.setTitle("Dr");

    ArrayList<CustomerOptionDescription> descriptionsList = new ArrayList<>();
    descriptionsList.add(customerOptionDescription);

    CustomerOption customerOption2 = new CustomerOption();
    customerOption2.setDescriptionsList(descriptionsList);

    // Act and Assert
    assertSame(descriptionsList, customerOption2.getDescriptionsSettoList());
  }
}
