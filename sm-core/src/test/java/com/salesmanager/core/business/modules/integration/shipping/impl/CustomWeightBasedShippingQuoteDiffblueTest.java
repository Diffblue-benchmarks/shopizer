package com.salesmanager.core.business.modules.integration.shipping.impl;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.constants.Constants;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.system.MerchantConfigurationService;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shipping.PackageDetails;
import com.salesmanager.core.model.shipping.ShippingConfiguration;
import com.salesmanager.core.model.shipping.ShippingOption;
import com.salesmanager.core.model.shipping.ShippingOrigin;
import com.salesmanager.core.model.shipping.ShippingQuote;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.core.model.system.MerchantConfiguration;
import com.salesmanager.core.model.system.MerchantConfigurationType;
import com.salesmanager.core.modules.integration.IntegrationException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class CustomWeightBasedShippingQuoteDiffblueTest {
  @InjectMocks private CustomWeightBasedShippingQuote customWeightBasedShippingQuote;

  @Mock private MerchantConfigurationService merchantConfigurationService;

  /**
   * Test {@link CustomWeightBasedShippingQuote#getCustomModuleConfiguration(MerchantStore)}.
   *
   * <ul>
   *   <li>Then throw {@link IntegrationException}.
   * </ul>
   *
   * <p>Method under test: {@link
   * CustomWeightBasedShippingQuote#getCustomModuleConfiguration(MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.system.CustomIntegrationConfiguration CustomWeightBasedShippingQuote.getCustomModuleConfiguration(MerchantStore)"
  })
  public void testGetCustomModuleConfiguration_thenThrowIntegrationException()
      throws ServiceException {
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

    MerchantConfiguration merchantConfiguration = new MerchantConfiguration();
    merchantConfiguration.setActive(true);
    merchantConfiguration.setAuditSection(auditSection);
    merchantConfiguration.setId(1L);
    merchantConfiguration.setKey("Key");
    merchantConfiguration.setMerchantConfigurationType(MerchantConfigurationType.INTEGRATION);
    merchantConfiguration.setMerchantStore(merchantStore);
    merchantConfiguration.setValue("42");
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(merchantConfiguration);

    // Act and Assert
    assertThrows(
        IntegrationException.class,
        () ->
            customWeightBasedShippingQuote.getCustomModuleConfiguration(mock(MerchantStore.class)));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("weightBased"), isA(MerchantStore.class));
  }

  /**
   * Test {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, Locale)}.
   *
   * <p>Method under test: {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote,
   * List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CustomWeightBasedShippingQuote.getShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, Locale)"
  })
  public void testGetShippingQuotes() throws ServiceException {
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

    MerchantConfiguration merchantConfiguration = new MerchantConfiguration();
    merchantConfiguration.setActive(true);
    merchantConfiguration.setAuditSection(auditSection);
    merchantConfiguration.setId(1L);
    merchantConfiguration.setKey("Key");
    merchantConfiguration.setMerchantConfigurationType(MerchantConfigurationType.INTEGRATION);
    merchantConfiguration.setMerchantStore(merchantStore);
    merchantConfiguration.setValue("42");
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(merchantConfiguration);
    ShippingQuote shippingQuote = mock(ShippingQuote.class);
    ArrayList<PackageDetails> packages = new ArrayList<>();
    BigDecimal orderTotal = new BigDecimal("2.3");

    Delivery delivery = mock(Delivery.class);
    when(delivery.getPostalCode()).thenReturn("Postal Code");

    // Act and Assert
    assertThrows(
        IntegrationException.class,
        () ->
            customWeightBasedShippingQuote.getShippingQuotes(
                shippingQuote,
                packages,
                orderTotal,
                delivery,
                mock(ShippingOrigin.class),
                mock(MerchantStore.class),
                mock(IntegrationConfiguration.class),
                mock(IntegrationModule.class),
                mock(ShippingConfiguration.class),
                Constants.DEFAULT_LOCALE));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("weightBased"), isA(MerchantStore.class));
    verify(delivery).getPostalCode();
  }

  /**
   * Test {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, Locale)}.
   *
   * <p>Method under test: {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote,
   * List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CustomWeightBasedShippingQuote.getShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, Locale)"
  })
  public void testGetShippingQuotes2() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());
    ShippingQuote shippingQuote = mock(ShippingQuote.class);
    ArrayList<PackageDetails> packages = new ArrayList<>();
    BigDecimal orderTotal = new BigDecimal("2.3");

    Delivery delivery = mock(Delivery.class);
    when(delivery.getPostalCode()).thenReturn("Postal Code");

    // Act and Assert
    assertThrows(
        IntegrationException.class,
        () ->
            customWeightBasedShippingQuote.getShippingQuotes(
                shippingQuote,
                packages,
                orderTotal,
                delivery,
                mock(ShippingOrigin.class),
                mock(MerchantStore.class),
                mock(IntegrationConfiguration.class),
                mock(IntegrationModule.class),
                mock(ShippingConfiguration.class),
                Constants.DEFAULT_LOCALE));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("weightBased"), isA(MerchantStore.class));
    verify(delivery).getPostalCode();
  }

  /**
   * Test {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, Locale)}.
   *
   * <ul>
   *   <li>Given {@link CustomWeightBasedShippingQuote} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote,
   * List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CustomWeightBasedShippingQuote.getShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, Locale)"
  })
  public void testGetShippingQuotes_givenCustomWeightBasedShippingQuote_thenReturnNull()
      throws IntegrationException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CustomWeightBasedShippingQuote customWeightBasedShippingQuote =
        new CustomWeightBasedShippingQuote();
    ShippingQuote shippingQuote = mock(ShippingQuote.class);
    ArrayList<PackageDetails> packages = new ArrayList<>();
    BigDecimal orderTotal = new BigDecimal("2.3");

    Delivery delivery = mock(Delivery.class);
    when(delivery.getPostalCode()).thenReturn("");

    // Act
    List<ShippingOption> actualShippingQuotes =
        customWeightBasedShippingQuote.getShippingQuotes(
            shippingQuote,
            packages,
            orderTotal,
            delivery,
            mock(ShippingOrigin.class),
            mock(MerchantStore.class),
            mock(IntegrationConfiguration.class),
            mock(IntegrationModule.class),
            mock(ShippingConfiguration.class),
            Constants.DEFAULT_LOCALE);

    // Assert
    verify(delivery).getPostalCode();
    assertNull(actualShippingQuotes);
  }

  /**
   * Test {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, Locale)}.
   *
   * <ul>
   *   <li>Given {@link PackageDetails} (default constructor) Code is {@code Code}.
   * </ul>
   *
   * <p>Method under test: {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote,
   * List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CustomWeightBasedShippingQuote.getShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, Locale)"
  })
  public void testGetShippingQuotes_givenPackageDetailsCodeIsCode() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());
    ShippingQuote shippingQuote = mock(ShippingQuote.class);

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode(CustomWeightBasedShippingQuote.MODULE_CODE);
    packageDetails.setItemName(CustomWeightBasedShippingQuote.MODULE_CODE);
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType(CustomWeightBasedShippingQuote.MODULE_CODE);

    PackageDetails packageDetails2 = new PackageDetails();
    packageDetails2.setCode("Code");
    packageDetails2.setItemName("Item Name");
    packageDetails2.setShippingHeight(0.5d);
    packageDetails2.setShippingLength(0.5d);
    packageDetails2.setShippingMaxWeight(0.5d);
    packageDetails2.setShippingQuantity(0);
    packageDetails2.setShippingWeight(0.5d);
    packageDetails2.setShippingWidth(0.5d);
    packageDetails2.setTreshold(0);
    packageDetails2.setType("Type");

    ArrayList<PackageDetails> packages = new ArrayList<>();
    packages.add(packageDetails2);
    packages.add(packageDetails);
    BigDecimal orderTotal = new BigDecimal("2.3");

    Delivery delivery = mock(Delivery.class);
    when(delivery.getPostalCode()).thenReturn("Postal Code");

    // Act and Assert
    assertThrows(
        IntegrationException.class,
        () ->
            customWeightBasedShippingQuote.getShippingQuotes(
                shippingQuote,
                packages,
                orderTotal,
                delivery,
                mock(ShippingOrigin.class),
                mock(MerchantStore.class),
                mock(IntegrationConfiguration.class),
                mock(IntegrationModule.class),
                mock(ShippingConfiguration.class),
                Constants.DEFAULT_LOCALE));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("weightBased"), isA(MerchantStore.class));
    verify(delivery).getPostalCode();
  }

  /**
   * Test {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote, List, BigDecimal,
   * Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule,
   * ShippingConfiguration, Locale)}.
   *
   * <ul>
   *   <li>Given {@link PackageDetails} (default constructor) Code is {@link
   *       CustomWeightBasedShippingQuote#MODULE_CODE}.
   * </ul>
   *
   * <p>Method under test: {@link CustomWeightBasedShippingQuote#getShippingQuotes(ShippingQuote,
   * List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration,
   * IntegrationModule, ShippingConfiguration, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List CustomWeightBasedShippingQuote.getShippingQuotes(ShippingQuote, List, BigDecimal, Delivery, ShippingOrigin, MerchantStore, IntegrationConfiguration, IntegrationModule, ShippingConfiguration, Locale)"
  })
  public void testGetShippingQuotes_givenPackageDetailsCodeIsModule_code() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(merchantConfigurationService.getMerchantConfiguration(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ServiceException());
    ShippingQuote shippingQuote = mock(ShippingQuote.class);

    PackageDetails packageDetails = new PackageDetails();
    packageDetails.setCode(CustomWeightBasedShippingQuote.MODULE_CODE);
    packageDetails.setItemName(CustomWeightBasedShippingQuote.MODULE_CODE);
    packageDetails.setShippingHeight(10.0d);
    packageDetails.setShippingLength(10.0d);
    packageDetails.setShippingMaxWeight(10.0d);
    packageDetails.setShippingQuantity(1);
    packageDetails.setShippingWeight(10.0d);
    packageDetails.setShippingWidth(10.0d);
    packageDetails.setTreshold(1);
    packageDetails.setType(CustomWeightBasedShippingQuote.MODULE_CODE);

    ArrayList<PackageDetails> packages = new ArrayList<>();
    packages.add(packageDetails);
    BigDecimal orderTotal = new BigDecimal("2.3");

    Delivery delivery = mock(Delivery.class);
    when(delivery.getPostalCode()).thenReturn("Postal Code");

    // Act and Assert
    assertThrows(
        IntegrationException.class,
        () ->
            customWeightBasedShippingQuote.getShippingQuotes(
                shippingQuote,
                packages,
                orderTotal,
                delivery,
                mock(ShippingOrigin.class),
                mock(MerchantStore.class),
                mock(IntegrationConfiguration.class),
                mock(IntegrationModule.class),
                mock(ShippingConfiguration.class),
                Constants.DEFAULT_LOCALE));
    verify(merchantConfigurationService)
        .getMerchantConfiguration(eq("weightBased"), isA(MerchantStore.class));
    verify(delivery).getPostalCode();
  }
}
