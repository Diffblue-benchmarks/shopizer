package com.salesmanager.shop.populator.references;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ConversionException;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.country.CountryDescription;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.reference.zone.ZoneDescription;
import com.salesmanager.shop.model.references.ReadableCountry;
import com.salesmanager.shop.model.references.ReadableZone;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCountryPopulatorDiffblueTest {
  /**
   * Test {@link ReadableCountryPopulator#populate(Country, ReadableCountry, MerchantStore,
   * Language)} with {@code Country}, {@code ReadableCountry}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadableCountryPopulator#populate(Country, ReadableCountry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCountry ReadableCountryPopulator.populate(Country, ReadableCountry, MerchantStore, Language)"
  })
  public void testPopulateWithCountryReadableCountryMerchantStoreLanguage()
      throws ConversionException {
    // Arrange
    ReadableCountryPopulator readableCountryPopulator = new ReadableCountryPopulator();

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    CountryDescription countryDescription = new CountryDescription();
    countryDescription.setAuditSection(auditSection);
    countryDescription.setCountry(country);
    countryDescription.setDescription("The characteristics of someone or something");
    countryDescription.setId(1L);
    countryDescription.setLanguage(language);
    countryDescription.setName("Name");
    countryDescription.setTitle("Dr");

    LinkedHashSet<CountryDescription> descriptions = new LinkedHashSet<>();
    descriptions.add(countryDescription);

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

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection4);
    language2.setCode("Code");
    language2.setId(1);
    language2.setSortOrder(1);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone4);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country3);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    ZoneDescription zoneDescription = new ZoneDescription();
    zoneDescription.setAuditSection(auditSection3);
    zoneDescription.setDescription("The characteristics of someone or something");
    zoneDescription.setId(1L);
    zoneDescription.setLanguage(language2);
    zoneDescription.setName("Name");
    zoneDescription.setTitle("Dr");
    zoneDescription.setZone(zone);

    ArrayList<ZoneDescription> descriptions2 = new ArrayList<>();
    descriptions2.add(zoneDescription);

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country2);
    zone2.setId(1L);
    zone2.setName("Name");
    zone2.setDescriptons(descriptions2);

    LinkedHashSet<Zone> zones = new LinkedHashSet<>();
    zones.add(zone2);

    Country source = new Country();
    source.setGeoZone(geoZone);
    source.setId(1);
    source.setIsoCode("Iso Code");
    source.setName("Name");
    source.setSupported(true);
    source.setDescriptions(descriptions);
    source.setZones(zones);

    ReadableCountry target = new ReadableCountry();
    target.setCode("Code");
    target.setId(1L);
    target.setName("Name");
    target.setSupported(true);
    target.setZones(new ArrayList<>());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone5);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection5);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone6);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection6);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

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

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country6);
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
    parent2.setZone(zone3);

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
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

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country5);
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
    parent3.setZone(zone4);

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(geoZone7);
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country8);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country4);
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
    store.setZone(zone5);

    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");

    Language language3 = new Language();
    language3.setAuditSection(auditSection7);
    language3.setCode("Code");
    language3.setId(1);
    language3.setSortOrder(1);

    // Act
    ReadableCountry actualPopulateResult =
        readableCountryPopulator.populate(source, target, store, language3);

    // Assert
    assertEquals("Iso Code", target.getCode());
    assertSame(target, actualPopulateResult);
  }

  /**
   * Test {@link ReadableCountryPopulator#populate(Country, ReadableCountry, MerchantStore,
   * Language)} with {@code Country}, {@code ReadableCountry}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadableCountryPopulator#populate(Country, ReadableCountry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCountry ReadableCountryPopulator.populate(Country, ReadableCountry, MerchantStore, Language)"
  })
  public void testPopulateWithCountryReadableCountryMerchantStoreLanguage2()
      throws ConversionException {
    // Arrange
    ReadableCountryPopulator readableCountryPopulator = new ReadableCountryPopulator();

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    CountryDescription countryDescription = new CountryDescription();
    countryDescription.setAuditSection(auditSection);
    countryDescription.setCountry(country);
    countryDescription.setDescription("The characteristics of someone or something");
    countryDescription.setId(1L);
    countryDescription.setLanguage(language);
    countryDescription.setName("Name");
    countryDescription.setTitle("Dr");

    LinkedHashSet<CountryDescription> descriptions = new LinkedHashSet<>();
    descriptions.add(countryDescription);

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

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection4);
    language2.setCode("Code");
    language2.setId(1);
    language2.setSortOrder(1);

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone4);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country3);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    ZoneDescription zoneDescription = new ZoneDescription();
    zoneDescription.setAuditSection(auditSection3);
    zoneDescription.setDescription("The characteristics of someone or something");
    zoneDescription.setId(1L);
    zoneDescription.setLanguage(language2);
    zoneDescription.setName("Name");
    zoneDescription.setTitle("Dr");
    zoneDescription.setZone(zone);

    ArrayList<ZoneDescription> descriptions2 = new ArrayList<>();
    descriptions2.add(zoneDescription);

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country2);
    zone2.setId(1L);
    zone2.setName("Name");
    zone2.setDescriptons(descriptions2);

    LinkedHashSet<Zone> zones = new LinkedHashSet<>();
    zones.add(zone2);

    Country source = new Country();
    source.setGeoZone(geoZone);
    source.setId(1);
    source.setIsoCode("Iso Code");
    source.setName("Name");
    source.setSupported(true);
    source.setDescriptions(descriptions);
    source.setZones(zones);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone5);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection5);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone6);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection6);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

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

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country6);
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
    parent2.setZone(zone3);

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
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

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country5);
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
    parent3.setZone(zone4);

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(geoZone7);
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country8);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country4);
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
    store.setZone(zone5);

    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");

    Language language3 = new Language();
    language3.setAuditSection(auditSection7);
    language3.setCode("Code");
    language3.setId(1);
    language3.setSortOrder(1);

    // Act and Assert
    List<ReadableZone> zones2 =
        readableCountryPopulator.populate(source, null, store, language3).getZones();
    assertEquals(1, zones2.size());
    ReadableZone getResult = zones2.get(0);
    assertEquals("Iso Code", getResult.getCountryCode());
    assertEquals("Name", getResult.getName());
    assertNull(getResult.getCode());
    assertEquals(1L, getResult.getId().longValue());
  }

  /**
   * Test {@link ReadableCountryPopulator#populate(Country, ReadableCountry, MerchantStore,
   * Language)} with {@code Country}, {@code ReadableCountry}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadableCountryPopulator#populate(Country, ReadableCountry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCountry ReadableCountryPopulator.populate(Country, ReadableCountry, MerchantStore, Language)"
  })
  public void testPopulateWithCountryReadableCountryMerchantStoreLanguage3()
      throws ConversionException {
    // Arrange
    ReadableCountryPopulator readableCountryPopulator = new ReadableCountryPopulator();

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    CountryDescription countryDescription = new CountryDescription();
    countryDescription.setAuditSection(auditSection);
    countryDescription.setCountry(country);
    countryDescription.setDescription("The characteristics of someone or something");
    countryDescription.setId(1L);
    countryDescription.setLanguage(language);
    countryDescription.setName("Name");
    countryDescription.setTitle("Dr");

    LinkedHashSet<CountryDescription> descriptions = new LinkedHashSet<>();
    descriptions.add(countryDescription);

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
    zone.setId(1L);
    zone.setName("Name");
    zone.setDescriptons(new ArrayList<>());

    LinkedHashSet<Zone> zones = new LinkedHashSet<>();
    zones.add(zone);

    Country source = new Country();
    source.setGeoZone(geoZone);
    source.setId(1);
    source.setIsoCode("Iso Code");
    source.setName("Name");
    source.setSupported(true);
    source.setDescriptions(descriptions);
    source.setZones(zones);

    ReadableCountry target = new ReadableCountry();
    target.setCode("Code");
    target.setId(1L);
    target.setName("Name");
    target.setSupported(true);
    target.setZones(new ArrayList<>());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone4);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection3);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone5);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection4);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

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

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country5);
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
    parent2.setZone(zone2);

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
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

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country4);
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
    parent3.setZone(zone3);

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone6);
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

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country3);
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
    store.setZone(zone4);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection5);
    language2.setCode("Code");
    language2.setId(1);
    language2.setSortOrder(1);

    // Act
    ReadableCountry actualPopulateResult =
        readableCountryPopulator.populate(source, target, store, language2);

    // Assert
    assertEquals("Iso Code", target.getCode());
    assertSame(target, actualPopulateResult);
  }

  /**
   * Test {@link ReadableCountryPopulator#populate(Country, ReadableCountry, MerchantStore,
   * Language)} with {@code Country}, {@code ReadableCountry}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadableCountryPopulator#populate(Country, ReadableCountry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCountry ReadableCountryPopulator.populate(Country, ReadableCountry, MerchantStore, Language)"
  })
  public void testPopulateWithCountryReadableCountryMerchantStoreLanguage4()
      throws ConversionException {
    // Arrange
    ReadableCountryPopulator readableCountryPopulator = new ReadableCountryPopulator();

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    CountryDescription countryDescription = new CountryDescription();
    countryDescription.setAuditSection(auditSection);
    countryDescription.setCountry(country);
    countryDescription.setDescription("The characteristics of someone or something");
    countryDescription.setId(1L);
    countryDescription.setLanguage(language);
    countryDescription.setName("Name");
    countryDescription.setTitle("Dr");

    LinkedHashSet<CountryDescription> descriptions = new LinkedHashSet<>();
    descriptions.add(countryDescription);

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
    zone.setId(1L);
    zone.setName("Name");
    zone.setDescriptons(null);

    LinkedHashSet<Zone> zones = new LinkedHashSet<>();
    zones.add(zone);

    Country source = new Country();
    source.setGeoZone(geoZone);
    source.setId(1);
    source.setIsoCode("Iso Code");
    source.setName("Name");
    source.setSupported(true);
    source.setDescriptions(descriptions);
    source.setZones(zones);

    ReadableCountry target = new ReadableCountry();
    target.setCode("Code");
    target.setId(1L);
    target.setName("Name");
    target.setSupported(true);
    target.setZones(new ArrayList<>());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone4);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection3);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone5);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection4);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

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

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country5);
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
    parent2.setZone(zone2);

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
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

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country4);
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
    parent3.setZone(zone3);

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone6);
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

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country3);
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
    store.setZone(zone4);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection5);
    language2.setCode("Code");
    language2.setId(1);
    language2.setSortOrder(1);

    // Act
    ReadableCountry actualPopulateResult =
        readableCountryPopulator.populate(source, target, store, language2);

    // Assert
    assertEquals("Iso Code", target.getCode());
    assertSame(target, actualPopulateResult);
  }

  /**
   * Test {@link ReadableCountryPopulator#populate(Country, ReadableCountry, MerchantStore,
   * Language)} with {@code Country}, {@code ReadableCountry}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadableCountryPopulator#populate(Country, ReadableCountry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCountry ReadableCountryPopulator.populate(Country, ReadableCountry, MerchantStore, Language)"
  })
  public void testPopulateWithCountryReadableCountryMerchantStoreLanguage5()
      throws ConversionException {
    // Arrange
    ReadableCountryPopulator readableCountryPopulator = new ReadableCountryPopulator();

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    CountryDescription countryDescription = new CountryDescription();
    countryDescription.setAuditSection(auditSection);
    countryDescription.setCountry(country);
    countryDescription.setDescription("The characteristics of someone or something");
    countryDescription.setId(1L);
    countryDescription.setLanguage(language);
    countryDescription.setName("Name");
    countryDescription.setTitle("Dr");

    LinkedHashSet<CountryDescription> descriptions = new LinkedHashSet<>();
    descriptions.add(countryDescription);

    Country source = new Country();
    source.setGeoZone(geoZone);
    source.setId(1);
    source.setIsoCode("Iso Code");
    source.setName("Name");
    source.setSupported(true);
    source.setDescriptions(descriptions);
    source.setZones(new HashSet<>());

    ReadableCountry target = new ReadableCountry();
    target.setCode("Code");
    target.setId(1L);
    target.setName("Name");
    target.setSupported(true);
    target.setZones(new ArrayList<>());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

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

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection3);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone4);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection4);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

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
    parent2.setCountry(country4);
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
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country3);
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

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(geoZone5);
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

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country2);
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

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection5);
    language2.setCode("Code");
    language2.setId(1);
    language2.setSortOrder(1);

    // Act
    ReadableCountry actualPopulateResult =
        readableCountryPopulator.populate(source, target, store, language2);

    // Assert
    assertEquals("Iso Code", actualPopulateResult.getCode());
    assertEquals("Name", actualPopulateResult.getName());
    assertEquals(1L, actualPopulateResult.getId().longValue());
    assertTrue(actualPopulateResult.isSupported());
    assertTrue(actualPopulateResult.getZones().isEmpty());
  }

  /**
   * Test {@link ReadableCountryPopulator#populate(Country, ReadableCountry, MerchantStore,
   * Language)} with {@code Country}, {@code ReadableCountry}, {@code MerchantStore}, {@code
   * Language}.
   *
   * <p>Method under test: {@link ReadableCountryPopulator#populate(Country, ReadableCountry,
   * MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableCountry ReadableCountryPopulator.populate(Country, ReadableCountry, MerchantStore, Language)"
  })
  public void testPopulateWithCountryReadableCountryMerchantStoreLanguage6()
      throws ConversionException {
    // Arrange
    ReadableCountryPopulator readableCountryPopulator = new ReadableCountryPopulator();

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
    language.setSortOrder(1);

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
    zone2.setId(1L);
    zone2.setName("Name");
    zone2.setDescriptons(descriptions);

    LinkedHashSet<Zone> zones = new LinkedHashSet<>();
    zones.add(zone2);

    Country source = new Country();
    source.setGeoZone(geoZone);
    source.setId(1);
    source.setIsoCode("Iso Code");
    source.setName("Name");
    source.setSupported(true);
    source.setDescriptions(new HashSet<>());
    source.setZones(zones);

    ReadableCountry target = new ReadableCountry();
    target.setCode("Code");
    target.setId(1L);
    target.setName("Name");
    target.setSupported(true);
    target.setZones(new ArrayList<>());

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone4);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection3);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone5);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection4);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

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

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country5);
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
    parent2.setZone(zone3);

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

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country4);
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
    parent3.setZone(zone4);

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone6);
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country7);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country3);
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
    store.setZone(zone5);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language language2 = new Language();
    language2.setAuditSection(auditSection5);
    language2.setCode("Code");
    language2.setId(1);
    language2.setSortOrder(1);

    // Act
    ReadableCountry actualPopulateResult =
        readableCountryPopulator.populate(source, target, store, language2);

    // Assert
    assertEquals("Iso Code", target.getCode());
    assertSame(target, actualPopulateResult);
  }

  /**
   * Test {@link ReadableCountryPopulator#createTarget()}.
   *
   * <p>Method under test: {@link ReadableCountryPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableCountry ReadableCountryPopulator.createTarget()"})
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new ReadableCountryPopulator().createTarget());
  }

  /**
   * Test new {@link ReadableCountryPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableCountryPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableCountryPopulator.<init>()"})
  public void testNewReadableCountryPopulator() {
    // Arrange, Act and Assert
    assertNull(new ReadableCountryPopulator().getLocale());
  }
}
