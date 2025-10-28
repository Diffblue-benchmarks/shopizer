package com.salesmanager.core.business.services.catalog.product.availability;

import static org.junit.Assert.assertSame;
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
import com.salesmanager.core.business.repositories.catalog.product.availability.PageableProductAvailabilityRepository;
import com.salesmanager.core.business.repositories.catalog.product.availability.ProductAvailabilityRepository;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCondition;
import com.salesmanager.core.model.catalog.product.ProductDimensions;
import com.salesmanager.core.model.catalog.product.RentalStatus;
import com.salesmanager.core.model.catalog.product.attribute.ProductOption;
import com.salesmanager.core.model.catalog.product.attribute.ProductOptionValue;
import com.salesmanager.core.model.catalog.product.availability.ProductAvailability;
import com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer;
import com.salesmanager.core.model.catalog.product.type.ProductType;
import com.salesmanager.core.model.catalog.product.variant.ProductVariant;
import com.salesmanager.core.model.catalog.product.variant.ProductVariantGroup;
import com.salesmanager.core.model.catalog.product.variation.ProductVariation;
import com.salesmanager.core.model.common.Billing;
import com.salesmanager.core.model.common.CredentialsReset;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.customer.CustomerGender;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.tax.taxclass.TaxClass;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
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
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ProductAvailabilityServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductAvailabilityServiceImplDiffblueTest {
  @MockBean private PageableProductAvailabilityRepository pageableProductAvailabilityRepository;

  @MockBean private ProductAvailabilityRepository productAvailabilityRepository;

  @Autowired private ProductAvailabilityServiceImpl productAvailabilityServiceImpl;

  /**
   * Test {@link ProductAvailabilityServiceImpl#saveOrUpdate(ProductAvailability)}.
   *
   * <p>Method under test: {@link ProductAvailabilityServiceImpl#saveOrUpdate(ProductAvailability)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductAvailability ProductAvailabilityServiceImpl.saveOrUpdate(ProductAvailability)"
  })
  public void testSaveOrUpdate() throws ServiceException, IOException {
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

    ProductDimensions dimensions = new ProductDimensions();
    dimensions.setLength(new BigDecimal("2.3"));
    dimensions.setWeight(new BigDecimal("2.3"));
    dimensions.setWidth(new BigDecimal("2.3"));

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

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
    parent2.setAuditSection(audit4);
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
    parent3.setAuditSection(audit3);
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

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(new AuditSection());
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(new Country());
    parent4.setCurrency(new Currency());
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(new Language());
    parent4.setDomainName("Domain Name");
    parent4.setId(1);
    parent4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent4.setInvoiceTemplate("Invoice Template");
    parent4.setLanguages(new ArrayList<>());
    parent4.setParent(new MerchantStore());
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
    parent4.setZone(new Zone());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(new Country());
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit5);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country6);
    merchantStore2.setCurrency(currency4);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage4);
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

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection4);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore2);
    manufacturer.setOrder(1);

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone4);
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(auditSection5);
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(new GeoZone());
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Currency currency6 = new Currency();
    currency6.setId(1L);
    currency6.setName("Name");
    currency6.setSupported(true);

    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(new AuditSection());
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);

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

    MerchantStore parent6 = new MerchantStore();
    parent6.setAuditSection(audit7);
    parent6.setCode("Code");
    parent6.setContinueshoppingurl("https://example.org/example");
    parent6.setCountry(country8);
    parent6.setCurrency(currency6);
    parent6.setCurrencyFormatNational(true);
    parent6.setDateBusinessSince("2020-03-01");
    parent6.setDefaultLanguage(defaultLanguage6);
    parent6.setDomainName("Domain Name");
    parent6.setId(1);
    parent6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent6.setInvoiceTemplate("Invoice Template");
    parent6.setLanguages(new ArrayList<>());
    parent6.setParent(parent5);
    parent6.setRetailer(true);
    parent6.setSeizeunitcode("42");
    parent6.setStoreEmailAddress("42 Main St");
    parent6.setStoreLogo("Store Logo");
    parent6.setStoreTemplate("Store Template");
    parent6.setStoreaddress("42 Main St");
    parent6.setStorecity("Storecity");
    parent6.setStorename("Storename");
    parent6.setStorephone("6625550144");
    parent6.setStorepostalcode("Storepostalcode");
    parent6.setStores(new HashSet<>());
    parent6.setStorestateprovince("Storestateprovince");
    parent6.setUseCache(true);
    parent6.setWeightunitcode("42");
    parent6.setZone(zone5);

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(new GeoZone());
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(country9);
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");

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
    merchantStore3.setParent(parent6);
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
    merchantStore3.setZone(zone6);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Country country10 = new Country();
    country10.setDescriptions(new HashSet<>());
    country10.setGeoZone(new GeoZone());
    country10.setId(1);
    country10.setIsoCode("Iso Code");
    country10.setName("Name");
    country10.setSupported(true);
    country10.setZones(new HashSet<>());

    Zone zone7 = new Zone();
    zone7.setCode("Code");
    zone7.setCountry(new Country());
    zone7.setDescriptons(new ArrayList<>());
    zone7.setId(1L);
    zone7.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country10);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone7);

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");

    Language defaultLanguage7 = new Language();
    defaultLanguage7.setAuditSection(auditSection7);
    defaultLanguage7.setCode("Code");
    defaultLanguage7.setId(1);
    defaultLanguage7.setSortOrder(1);

    Country country11 = new Country();
    country11.setDescriptions(new HashSet<>());
    country11.setGeoZone(new GeoZone());
    country11.setId(1);
    country11.setIsoCode("Iso Code");
    country11.setName("Name");
    country11.setSupported(true);
    country11.setZones(new HashSet<>());

    Zone zone8 = new Zone();
    zone8.setCode("Code");
    zone8.setCountry(new Country());
    zone8.setDescriptons(new ArrayList<>());
    zone8.setId(1L);
    zone8.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country11);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone8);

    AuditSection audit8 = new AuditSection();
    audit8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setModifiedBy("JaneDoe");

    Country country12 = new Country();
    country12.setDescriptions(new HashSet<>());
    country12.setGeoZone(new GeoZone());
    country12.setId(1);
    country12.setIsoCode("Iso Code");
    country12.setName("Name");
    country12.setSupported(true);
    country12.setZones(new HashSet<>());

    Currency currency7 = new Currency();
    currency7.setId(1L);
    currency7.setName("Name");
    currency7.setSupported(true);

    Language defaultLanguage8 = new Language();
    defaultLanguage8.setAuditSection(new AuditSection());
    defaultLanguage8.setCode("Code");
    defaultLanguage8.setId(1);
    defaultLanguage8.setSortOrder(1);

    MerchantStore parent7 = new MerchantStore();
    parent7.setAuditSection(new AuditSection());
    parent7.setCode("Code");
    parent7.setContinueshoppingurl("https://example.org/example");
    parent7.setCountry(new Country());
    parent7.setCurrency(new Currency());
    parent7.setCurrencyFormatNational(true);
    parent7.setDateBusinessSince("2020-03-01");
    parent7.setDefaultLanguage(new Language());
    parent7.setDomainName("Domain Name");
    parent7.setId(1);
    parent7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent7.setInvoiceTemplate("Invoice Template");
    parent7.setLanguages(new ArrayList<>());
    parent7.setParent(new MerchantStore());
    parent7.setRetailer(true);
    parent7.setSeizeunitcode("42");
    parent7.setStoreEmailAddress("42 Main St");
    parent7.setStoreLogo("Store Logo");
    parent7.setStoreTemplate("Store Template");
    parent7.setStoreaddress("42 Main St");
    parent7.setStorecity("Storecity");
    parent7.setStorename("Storename");
    parent7.setStorephone("6625550144");
    parent7.setStorepostalcode("Storepostalcode");
    parent7.setStores(new HashSet<>());
    parent7.setStorestateprovince("Storestateprovince");
    parent7.setUseCache(true);
    parent7.setWeightunitcode("42");
    parent7.setZone(new Zone());

    Zone zone9 = new Zone();
    zone9.setCode("Code");
    zone9.setCountry(new Country());
    zone9.setDescriptons(new ArrayList<>());
    zone9.setId(1L);
    zone9.setName("Name");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(audit8);
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(country12);
    merchantStore4.setCurrency(currency7);
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(defaultLanguage8);
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(parent7);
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
    merchantStore4.setZone(zone9);

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection6);
    owner.setBilling(billing);
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage7);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore4);
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");

    AuditSection audit9 = new AuditSection();
    audit9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setModifiedBy("JaneDoe");

    Country country13 = new Country();
    country13.setDescriptions(new HashSet<>());
    country13.setGeoZone(new GeoZone());
    country13.setId(1);
    country13.setIsoCode("Iso Code");
    country13.setName("Name");
    country13.setSupported(true);
    country13.setZones(new HashSet<>());

    Currency currency8 = new Currency();
    currency8.setId(1L);
    currency8.setName("Name");
    currency8.setSupported(true);

    Language defaultLanguage9 = new Language();
    defaultLanguage9.setAuditSection(new AuditSection());
    defaultLanguage9.setCode("Code");
    defaultLanguage9.setId(1);
    defaultLanguage9.setSortOrder(1);

    MerchantStore parent8 = new MerchantStore();
    parent8.setAuditSection(new AuditSection());
    parent8.setCode("Code");
    parent8.setContinueshoppingurl("https://example.org/example");
    parent8.setCountry(new Country());
    parent8.setCurrency(new Currency());
    parent8.setCurrencyFormatNational(true);
    parent8.setDateBusinessSince("2020-03-01");
    parent8.setDefaultLanguage(new Language());
    parent8.setDomainName("Domain Name");
    parent8.setId(1);
    parent8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent8.setInvoiceTemplate("Invoice Template");
    parent8.setLanguages(new ArrayList<>());
    parent8.setParent(new MerchantStore());
    parent8.setRetailer(true);
    parent8.setSeizeunitcode("42");
    parent8.setStoreEmailAddress("42 Main St");
    parent8.setStoreLogo("Store Logo");
    parent8.setStoreTemplate("Store Template");
    parent8.setStoreaddress("42 Main St");
    parent8.setStorecity("Storecity");
    parent8.setStorename("Storename");
    parent8.setStorephone("6625550144");
    parent8.setStorepostalcode("Storepostalcode");
    parent8.setStores(new HashSet<>());
    parent8.setStorestateprovince("Storestateprovince");
    parent8.setUseCache(true);
    parent8.setWeightunitcode("42");
    parent8.setZone(new Zone());

    Zone zone10 = new Zone();
    zone10.setCode("Code");
    zone10.setCountry(new Country());
    zone10.setDescriptons(new ArrayList<>());
    zone10.setId(1L);
    zone10.setName("Name");

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(audit9);
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(country13);
    merchantStore5.setCurrency(currency8);
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(defaultLanguage9);
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(parent8);
    merchantStore5.setRetailer(true);
    merchantStore5.setSeizeunitcode("42");
    merchantStore5.setStoreEmailAddress("42 Main St");
    merchantStore5.setStoreLogo("Store Logo");
    merchantStore5.setStoreTemplate("Store Template");
    merchantStore5.setStoreaddress("42 Main St");
    merchantStore5.setStorecity("Storecity");
    merchantStore5.setStorename("Storename");
    merchantStore5.setStorephone("6625550144");
    merchantStore5.setStorepostalcode("Storepostalcode");
    merchantStore5.setStores(new HashSet<>());
    merchantStore5.setStorestateprovince("Storestateprovince");
    merchantStore5.setUseCache(true);
    merchantStore5.setWeightunitcode("42");
    merchantStore5.setZone(zone10);

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore5);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection8 = new AuditSection();
    auditSection8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setModifiedBy("JaneDoe");

    AuditSection audit10 = new AuditSection();
    audit10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setModifiedBy("JaneDoe");

    Country country14 = new Country();
    country14.setDescriptions(new HashSet<>());
    country14.setGeoZone(new GeoZone());
    country14.setId(1);
    country14.setIsoCode("Iso Code");
    country14.setName("Name");
    country14.setSupported(true);
    country14.setZones(new HashSet<>());

    Currency currency9 = new Currency();
    currency9.setId(1L);
    currency9.setName("Name");
    currency9.setSupported(true);

    Language defaultLanguage10 = new Language();
    defaultLanguage10.setAuditSection(new AuditSection());
    defaultLanguage10.setCode("Code");
    defaultLanguage10.setId(1);
    defaultLanguage10.setSortOrder(1);

    MerchantStore parent9 = new MerchantStore();
    parent9.setAuditSection(new AuditSection());
    parent9.setCode("Code");
    parent9.setContinueshoppingurl("https://example.org/example");
    parent9.setCountry(new Country());
    parent9.setCurrency(new Currency());
    parent9.setCurrencyFormatNational(true);
    parent9.setDateBusinessSince("2020-03-01");
    parent9.setDefaultLanguage(new Language());
    parent9.setDomainName("Domain Name");
    parent9.setId(1);
    parent9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent9.setInvoiceTemplate("Invoice Template");
    parent9.setLanguages(new ArrayList<>());
    parent9.setParent(new MerchantStore());
    parent9.setRetailer(true);
    parent9.setSeizeunitcode("42");
    parent9.setStoreEmailAddress("42 Main St");
    parent9.setStoreLogo("Store Logo");
    parent9.setStoreTemplate("Store Template");
    parent9.setStoreaddress("42 Main St");
    parent9.setStorecity("Storecity");
    parent9.setStorename("Storename");
    parent9.setStorephone("6625550144");
    parent9.setStorepostalcode("Storepostalcode");
    parent9.setStores(new HashSet<>());
    parent9.setStorestateprovince("Storestateprovince");
    parent9.setUseCache(true);
    parent9.setWeightunitcode("42");
    parent9.setZone(new Zone());

    Zone zone11 = new Zone();
    zone11.setCode("Code");
    zone11.setCountry(new Country());
    zone11.setDescriptons(new ArrayList<>());
    zone11.setId(1L);
    zone11.setName("Name");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(audit10);
    merchantStore6.setCode("Code");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(country14);
    merchantStore6.setCurrency(currency9);
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(defaultLanguage10);
    merchantStore6.setDomainName("Domain Name");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(parent9);
    merchantStore6.setRetailer(true);
    merchantStore6.setSeizeunitcode("42");
    merchantStore6.setStoreEmailAddress("42 Main St");
    merchantStore6.setStoreLogo("Store Logo");
    merchantStore6.setStoreTemplate("Store Template");
    merchantStore6.setStoreaddress("42 Main St");
    merchantStore6.setStorecity("Storecity");
    merchantStore6.setStorename("Storename");
    merchantStore6.setStorephone("6625550144");
    merchantStore6.setStorepostalcode("Storepostalcode");
    merchantStore6.setStores(new HashSet<>());
    merchantStore6.setStorestateprovince("Storestateprovince");
    merchantStore6.setUseCache(true);
    merchantStore6.setWeightunitcode("42");
    merchantStore6.setZone(zone11);

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection8);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore6);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection3);
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(manufacturer);
    product.setMerchantStore(merchantStore3);
    product.setOwner(owner);
    product.setPreOrder(true);
    product.setProductHeight(new BigDecimal("2.3"));
    product.setProductIsFree(true);
    product.setProductLength(new BigDecimal("2.3"));
    product.setProductOrdered(1);
    product.setProductReviewAvg(new BigDecimal("2.3"));
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setProductWeight(new BigDecimal("2.3"));
    product.setProductWidth(new BigDecimal("2.3"));
    product.setRefSku("Ref Sku");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("Sku");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());

    AuditSection audit11 = new AuditSection();
    audit11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setModifiedBy("JaneDoe");

    AuditSection auditSection9 = new AuditSection();
    auditSection9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setModifiedBy("JaneDoe");

    AuditSection auditSection10 = new AuditSection();
    auditSection10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setModifiedBy("JaneDoe");

    MerchantStore merchantStore7 = new MerchantStore();
    merchantStore7.setAuditSection(new AuditSection());
    merchantStore7.setCode("Code");
    merchantStore7.setContinueshoppingurl("https://example.org/example");
    merchantStore7.setCountry(new Country());
    merchantStore7.setCurrency(new Currency());
    merchantStore7.setCurrencyFormatNational(true);
    merchantStore7.setDateBusinessSince("2020-03-01");
    merchantStore7.setDefaultLanguage(new Language());
    merchantStore7.setDomainName("Domain Name");
    merchantStore7.setId(1);
    merchantStore7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore7.setInvoiceTemplate("Invoice Template");
    merchantStore7.setLanguages(new ArrayList<>());
    merchantStore7.setParent(new MerchantStore());
    merchantStore7.setRetailer(true);
    merchantStore7.setSeizeunitcode("42");
    merchantStore7.setStoreEmailAddress("42 Main St");
    merchantStore7.setStoreLogo("Store Logo");
    merchantStore7.setStoreTemplate("Store Template");
    merchantStore7.setStoreaddress("42 Main St");
    merchantStore7.setStorecity("Storecity");
    merchantStore7.setStorename("Storename");
    merchantStore7.setStorephone("6625550144");
    merchantStore7.setStorepostalcode("Storepostalcode");
    merchantStore7.setStores(new HashSet<>());
    merchantStore7.setStorestateprovince("Storestateprovince");
    merchantStore7.setUseCache(true);
    merchantStore7.setWeightunitcode("42");
    merchantStore7.setZone(new Zone());

    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(auditSection10);
    manufacturer2.setCode("Code");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("Image");
    manufacturer2.setMerchantStore(merchantStore7);
    manufacturer2.setOrder(1);

    AuditSection audit12 = new AuditSection();
    audit12.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit12.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit12.setModifiedBy("JaneDoe");

    Country country15 = new Country();
    country15.setDescriptions(new HashSet<>());
    country15.setGeoZone(new GeoZone());
    country15.setId(1);
    country15.setIsoCode("Iso Code");
    country15.setName("Name");
    country15.setSupported(true);
    country15.setZones(new HashSet<>());

    Currency currency10 = new Currency();
    currency10.setId(1L);
    currency10.setName("Name");
    currency10.setSupported(true);

    Language defaultLanguage11 = new Language();
    defaultLanguage11.setAuditSection(new AuditSection());
    defaultLanguage11.setCode("Code");
    defaultLanguage11.setId(1);
    defaultLanguage11.setSortOrder(1);

    MerchantStore parent10 = new MerchantStore();
    parent10.setAuditSection(new AuditSection());
    parent10.setCode("Code");
    parent10.setContinueshoppingurl("https://example.org/example");
    parent10.setCountry(new Country());
    parent10.setCurrency(new Currency());
    parent10.setCurrencyFormatNational(true);
    parent10.setDateBusinessSince("2020-03-01");
    parent10.setDefaultLanguage(new Language());
    parent10.setDomainName("Domain Name");
    parent10.setId(1);
    parent10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent10.setInvoiceTemplate("Invoice Template");
    parent10.setLanguages(new ArrayList<>());
    parent10.setParent(new MerchantStore());
    parent10.setRetailer(true);
    parent10.setSeizeunitcode("42");
    parent10.setStoreEmailAddress("42 Main St");
    parent10.setStoreLogo("Store Logo");
    parent10.setStoreTemplate("Store Template");
    parent10.setStoreaddress("42 Main St");
    parent10.setStorecity("Storecity");
    parent10.setStorename("Storename");
    parent10.setStorephone("6625550144");
    parent10.setStorepostalcode("Storepostalcode");
    parent10.setStores(new HashSet<>());
    parent10.setStorestateprovince("Storestateprovince");
    parent10.setUseCache(true);
    parent10.setWeightunitcode("42");
    parent10.setZone(new Zone());

    Zone zone12 = new Zone();
    zone12.setCode("Code");
    zone12.setCountry(new Country());
    zone12.setDescriptons(new ArrayList<>());
    zone12.setId(1L);
    zone12.setName("Name");

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(audit12);
    merchantStore8.setCode("Code");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(country15);
    merchantStore8.setCurrency(currency10);
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(defaultLanguage11);
    merchantStore8.setDomainName("Domain Name");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Invoice Template");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(parent10);
    merchantStore8.setRetailer(true);
    merchantStore8.setSeizeunitcode("42");
    merchantStore8.setStoreEmailAddress("42 Main St");
    merchantStore8.setStoreLogo("Store Logo");
    merchantStore8.setStoreTemplate("Store Template");
    merchantStore8.setStoreaddress("42 Main St");
    merchantStore8.setStorecity("Storecity");
    merchantStore8.setStorename("Storename");
    merchantStore8.setStorephone("6625550144");
    merchantStore8.setStorepostalcode("Storepostalcode");
    merchantStore8.setStores(new HashSet<>());
    merchantStore8.setStorestateprovince("Storestateprovince");
    merchantStore8.setUseCache(true);
    merchantStore8.setWeightunitcode("42");
    merchantStore8.setZone(zone12);

    AuditSection auditSection11 = new AuditSection();
    auditSection11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setModifiedBy("JaneDoe");

    Billing billing2 = new Billing();
    billing2.setAddress("42 Main St");
    billing2.setCity("Oxford");
    billing2.setCompany("Company");
    billing2.setCountry(new Country());
    billing2.setFirstName("Jane");
    billing2.setLastName("Doe");
    billing2.setLatitude("Latitude");
    billing2.setLongitude("Longitude");
    billing2.setPostalCode("Postal Code");
    billing2.setState("MD");
    billing2.setTelephone("6625550144");
    billing2.setZone(new Zone());

    CredentialsReset credentialsResetRequest2 = new CredentialsReset();
    credentialsResetRequest2.setCredentialsRequest("Credentials Request");
    credentialsResetRequest2.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage12 = new Language();
    defaultLanguage12.setAuditSection(new AuditSection());
    defaultLanguage12.setCode("Code");
    defaultLanguage12.setId(1);
    defaultLanguage12.setSortOrder(1);

    Delivery delivery2 = new Delivery();
    delivery2.setAddress("42 Main St");
    delivery2.setCity("Oxford");
    delivery2.setCompany("Company");
    delivery2.setCountry(new Country());
    delivery2.setFirstName("Jane");
    delivery2.setLastName("Doe");
    delivery2.setLatitude("Latitude");
    delivery2.setLongitude("Longitude");
    delivery2.setPostalCode("Postal Code");
    delivery2.setState("MD");
    delivery2.setTelephone("6625550144");
    delivery2.setZone(new Zone());

    MerchantStore merchantStore9 = new MerchantStore();
    merchantStore9.setAuditSection(new AuditSection());
    merchantStore9.setCode("Code");
    merchantStore9.setContinueshoppingurl("https://example.org/example");
    merchantStore9.setCountry(new Country());
    merchantStore9.setCurrency(new Currency());
    merchantStore9.setCurrencyFormatNational(true);
    merchantStore9.setDateBusinessSince("2020-03-01");
    merchantStore9.setDefaultLanguage(new Language());
    merchantStore9.setDomainName("Domain Name");
    merchantStore9.setId(1);
    merchantStore9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore9.setInvoiceTemplate("Invoice Template");
    merchantStore9.setLanguages(new ArrayList<>());
    merchantStore9.setParent(new MerchantStore());
    merchantStore9.setRetailer(true);
    merchantStore9.setSeizeunitcode("42");
    merchantStore9.setStoreEmailAddress("42 Main St");
    merchantStore9.setStoreLogo("Store Logo");
    merchantStore9.setStoreTemplate("Store Template");
    merchantStore9.setStoreaddress("42 Main St");
    merchantStore9.setStorecity("Storecity");
    merchantStore9.setStorename("Storename");
    merchantStore9.setStorephone("6625550144");
    merchantStore9.setStorepostalcode("Storepostalcode");
    merchantStore9.setStores(new HashSet<>());
    merchantStore9.setStorestateprovince("Storestateprovince");
    merchantStore9.setUseCache(true);
    merchantStore9.setWeightunitcode("42");
    merchantStore9.setZone(new Zone());

    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(auditSection11);
    owner2.setBilling(billing2);
    owner2.setCompany("Company");
    owner2.setCredentialsResetRequest(credentialsResetRequest2);
    owner2.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(defaultLanguage12);
    owner2.setDelivery(delivery2);
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(merchantStore9);
    owner2.setNick("Nick");
    owner2.setPassword("iloveyou");
    owner2.setProvider("Provider");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("Show Billing State List");
    owner2.setShowCustomerStateList("Show Customer State List");
    owner2.setShowDeliveryStateList("Show Delivery State List");

    MerchantStore merchantStore10 = new MerchantStore();
    merchantStore10.setAuditSection(new AuditSection());
    merchantStore10.setCode("Code");
    merchantStore10.setContinueshoppingurl("https://example.org/example");
    merchantStore10.setCountry(new Country());
    merchantStore10.setCurrency(new Currency());
    merchantStore10.setCurrencyFormatNational(true);
    merchantStore10.setDateBusinessSince("2020-03-01");
    merchantStore10.setDefaultLanguage(new Language());
    merchantStore10.setDomainName("Domain Name");
    merchantStore10.setId(1);
    merchantStore10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore10.setInvoiceTemplate("Invoice Template");
    merchantStore10.setLanguages(new ArrayList<>());
    merchantStore10.setParent(new MerchantStore());
    merchantStore10.setRetailer(true);
    merchantStore10.setSeizeunitcode("42");
    merchantStore10.setStoreEmailAddress("42 Main St");
    merchantStore10.setStoreLogo("Store Logo");
    merchantStore10.setStoreTemplate("Store Template");
    merchantStore10.setStoreaddress("42 Main St");
    merchantStore10.setStorecity("Storecity");
    merchantStore10.setStorename("Storename");
    merchantStore10.setStorephone("6625550144");
    merchantStore10.setStorepostalcode("Storepostalcode");
    merchantStore10.setStores(new HashSet<>());
    merchantStore10.setStorestateprovince("Storestateprovince");
    merchantStore10.setUseCache(true);
    merchantStore10.setWeightunitcode("42");
    merchantStore10.setZone(new Zone());

    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("Code");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(merchantStore10);
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");

    AuditSection auditSection12 = new AuditSection();
    auditSection12.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection12.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection12.setModifiedBy("JaneDoe");

    MerchantStore merchantStore11 = new MerchantStore();
    merchantStore11.setAuditSection(new AuditSection());
    merchantStore11.setCode("Code");
    merchantStore11.setContinueshoppingurl("https://example.org/example");
    merchantStore11.setCountry(new Country());
    merchantStore11.setCurrency(new Currency());
    merchantStore11.setCurrencyFormatNational(true);
    merchantStore11.setDateBusinessSince("2020-03-01");
    merchantStore11.setDefaultLanguage(new Language());
    merchantStore11.setDomainName("Domain Name");
    merchantStore11.setId(1);
    merchantStore11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore11.setInvoiceTemplate("Invoice Template");
    merchantStore11.setLanguages(new ArrayList<>());
    merchantStore11.setParent(new MerchantStore());
    merchantStore11.setRetailer(true);
    merchantStore11.setSeizeunitcode("42");
    merchantStore11.setStoreEmailAddress("42 Main St");
    merchantStore11.setStoreLogo("Store Logo");
    merchantStore11.setStoreTemplate("Store Template");
    merchantStore11.setStoreaddress("42 Main St");
    merchantStore11.setStorecity("Storecity");
    merchantStore11.setStorename("Storename");
    merchantStore11.setStorephone("6625550144");
    merchantStore11.setStorepostalcode("Storepostalcode");
    merchantStore11.setStores(new HashSet<>());
    merchantStore11.setStorestateprovince("Storestateprovince");
    merchantStore11.setUseCache(true);
    merchantStore11.setWeightunitcode("42");
    merchantStore11.setZone(new Zone());

    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(auditSection12);
    type2.setCode("Code");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(merchantStore11);
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection9);
    product2.setAvailabilities(new HashSet<>());
    product2.setAvailable(true);
    product2.setCategories(new HashSet<>());
    product2.setCondition(ProductCondition.NEW);
    product2.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product2.setDescriptions(new HashSet<>());
    product2.setId(1L);
    product2.setImages(new HashSet<>());
    product2.setManufacturer(manufacturer2);
    product2.setMerchantStore(merchantStore8);
    product2.setOwner(owner2);
    product2.setPreOrder(true);
    product2.setProductHeight(new BigDecimal("2.3"));
    product2.setProductIsFree(true);
    product2.setProductLength(new BigDecimal("2.3"));
    product2.setProductOrdered(1);
    product2.setProductReviewAvg(new BigDecimal("2.3"));
    product2.setProductReviewCount(3);
    product2.setProductShipeable(true);
    product2.setProductVirtual(true);
    product2.setProductWeight(new BigDecimal("2.3"));
    product2.setProductWidth(new BigDecimal("2.3"));
    product2.setRefSku("Ref Sku");
    product2.setRelationships(new HashSet<>());
    product2.setRentalDuration(1);
    product2.setRentalPeriod(1);
    product2.setRentalStatus(RentalStatus.RENTED);
    product2.setSku("Sku");
    product2.setSortOrder(1);
    product2.setTaxClass(taxClass2);
    product2.setType(type2);
    product2.setVariants(new HashSet<>());

    AuditSection audit13 = new AuditSection();
    audit13.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit13.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit13.setModifiedBy("JaneDoe");

    Country country16 = new Country();
    country16.setDescriptions(new HashSet<>());
    country16.setGeoZone(new GeoZone());
    country16.setId(1);
    country16.setIsoCode("Iso Code");
    country16.setName("Name");
    country16.setSupported(true);
    country16.setZones(new HashSet<>());

    Currency currency11 = new Currency();
    currency11.setId(1L);
    currency11.setName("Name");
    currency11.setSupported(true);

    Language defaultLanguage13 = new Language();
    defaultLanguage13.setAuditSection(new AuditSection());
    defaultLanguage13.setCode("Code");
    defaultLanguage13.setId(1);
    defaultLanguage13.setSortOrder(1);

    MerchantStore parent11 = new MerchantStore();
    parent11.setAuditSection(new AuditSection());
    parent11.setCode("Code");
    parent11.setContinueshoppingurl("https://example.org/example");
    parent11.setCountry(new Country());
    parent11.setCurrency(new Currency());
    parent11.setCurrencyFormatNational(true);
    parent11.setDateBusinessSince("2020-03-01");
    parent11.setDefaultLanguage(new Language());
    parent11.setDomainName("Domain Name");
    parent11.setId(1);
    parent11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent11.setInvoiceTemplate("Invoice Template");
    parent11.setLanguages(new ArrayList<>());
    parent11.setParent(new MerchantStore());
    parent11.setRetailer(true);
    parent11.setSeizeunitcode("42");
    parent11.setStoreEmailAddress("42 Main St");
    parent11.setStoreLogo("Store Logo");
    parent11.setStoreTemplate("Store Template");
    parent11.setStoreaddress("42 Main St");
    parent11.setStorecity("Storecity");
    parent11.setStorename("Storename");
    parent11.setStorephone("6625550144");
    parent11.setStorepostalcode("Storepostalcode");
    parent11.setStores(new HashSet<>());
    parent11.setStorestateprovince("Storestateprovince");
    parent11.setUseCache(true);
    parent11.setWeightunitcode("42");
    parent11.setZone(new Zone());

    Zone zone13 = new Zone();
    zone13.setCode("Code");
    zone13.setCountry(new Country());
    zone13.setDescriptons(new ArrayList<>());
    zone13.setId(1L);
    zone13.setName("Name");

    MerchantStore merchantStore12 = new MerchantStore();
    merchantStore12.setAuditSection(audit13);
    merchantStore12.setCode("Code");
    merchantStore12.setContinueshoppingurl("https://example.org/example");
    merchantStore12.setCountry(country16);
    merchantStore12.setCurrency(currency11);
    merchantStore12.setCurrencyFormatNational(true);
    merchantStore12.setDateBusinessSince("2020-03-01");
    merchantStore12.setDefaultLanguage(defaultLanguage13);
    merchantStore12.setDomainName("Domain Name");
    merchantStore12.setId(1);
    merchantStore12.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore12.setInvoiceTemplate("Invoice Template");
    merchantStore12.setLanguages(new ArrayList<>());
    merchantStore12.setParent(parent11);
    merchantStore12.setRetailer(true);
    merchantStore12.setSeizeunitcode("42");
    merchantStore12.setStoreEmailAddress("42 Main St");
    merchantStore12.setStoreLogo("Store Logo");
    merchantStore12.setStoreTemplate("Store Template");
    merchantStore12.setStoreaddress("42 Main St");
    merchantStore12.setStorecity("Storecity");
    merchantStore12.setStorename("Storename");
    merchantStore12.setStorephone("6625550144");
    merchantStore12.setStorepostalcode("Storepostalcode");
    merchantStore12.setStores(new HashSet<>());
    merchantStore12.setStorestateprovince("Storestateprovince");
    merchantStore12.setUseCache(true);
    merchantStore12.setWeightunitcode("42");
    merchantStore12.setZone(zone13);

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore12);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit14 = new AuditSection();
    audit14.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit14.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit14.setModifiedBy("JaneDoe");

    AuditSection audit15 = new AuditSection();
    audit15.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit15.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit15.setModifiedBy("JaneDoe");

    Country country17 = new Country();
    country17.setDescriptions(new HashSet<>());
    country17.setGeoZone(new GeoZone());
    country17.setId(1);
    country17.setIsoCode("Iso Code");
    country17.setName("Name");
    country17.setSupported(true);
    country17.setZones(new HashSet<>());

    Currency currency12 = new Currency();
    currency12.setId(1L);
    currency12.setName("Name");
    currency12.setSupported(true);

    Language defaultLanguage14 = new Language();
    defaultLanguage14.setAuditSection(new AuditSection());
    defaultLanguage14.setCode("Code");
    defaultLanguage14.setId(1);
    defaultLanguage14.setSortOrder(1);

    MerchantStore parent12 = new MerchantStore();
    parent12.setAuditSection(new AuditSection());
    parent12.setCode("Code");
    parent12.setContinueshoppingurl("https://example.org/example");
    parent12.setCountry(new Country());
    parent12.setCurrency(new Currency());
    parent12.setCurrencyFormatNational(true);
    parent12.setDateBusinessSince("2020-03-01");
    parent12.setDefaultLanguage(new Language());
    parent12.setDomainName("Domain Name");
    parent12.setId(1);
    parent12.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent12.setInvoiceTemplate("Invoice Template");
    parent12.setLanguages(new ArrayList<>());
    parent12.setParent(new MerchantStore());
    parent12.setRetailer(true);
    parent12.setSeizeunitcode("42");
    parent12.setStoreEmailAddress("42 Main St");
    parent12.setStoreLogo("Store Logo");
    parent12.setStoreTemplate("Store Template");
    parent12.setStoreaddress("42 Main St");
    parent12.setStorecity("Storecity");
    parent12.setStorename("Storename");
    parent12.setStorephone("6625550144");
    parent12.setStorepostalcode("Storepostalcode");
    parent12.setStores(new HashSet<>());
    parent12.setStorestateprovince("Storestateprovince");
    parent12.setUseCache(true);
    parent12.setWeightunitcode("42");
    parent12.setZone(new Zone());

    Zone zone14 = new Zone();
    zone14.setCode("Code");
    zone14.setCountry(new Country());
    zone14.setDescriptons(new ArrayList<>());
    zone14.setId(1L);
    zone14.setName("Name");

    MerchantStore merchantStore13 = new MerchantStore();
    merchantStore13.setAuditSection(audit15);
    merchantStore13.setCode("Code");
    merchantStore13.setContinueshoppingurl("https://example.org/example");
    merchantStore13.setCountry(country17);
    merchantStore13.setCurrency(currency12);
    merchantStore13.setCurrencyFormatNational(true);
    merchantStore13.setDateBusinessSince("2020-03-01");
    merchantStore13.setDefaultLanguage(defaultLanguage14);
    merchantStore13.setDomainName("Domain Name");
    merchantStore13.setId(1);
    merchantStore13.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore13.setInvoiceTemplate("Invoice Template");
    merchantStore13.setLanguages(new ArrayList<>());
    merchantStore13.setParent(parent12);
    merchantStore13.setRetailer(true);
    merchantStore13.setSeizeunitcode("42");
    merchantStore13.setStoreEmailAddress("42 Main St");
    merchantStore13.setStoreLogo("Store Logo");
    merchantStore13.setStoreTemplate("Store Template");
    merchantStore13.setStoreaddress("42 Main St");
    merchantStore13.setStorecity("Storecity");
    merchantStore13.setStorename("Storename");
    merchantStore13.setStorephone("6625550144");
    merchantStore13.setStorepostalcode("Storepostalcode");
    merchantStore13.setStores(new HashSet<>());
    merchantStore13.setStorestateprovince("Storestateprovince");
    merchantStore13.setUseCache(true);
    merchantStore13.setWeightunitcode("42");
    merchantStore13.setZone(zone14);

    MerchantStore merchantStore14 = new MerchantStore();
    merchantStore14.setAuditSection(new AuditSection());
    merchantStore14.setCode("Code");
    merchantStore14.setContinueshoppingurl("https://example.org/example");
    merchantStore14.setCountry(new Country());
    merchantStore14.setCurrency(new Currency());
    merchantStore14.setCurrencyFormatNational(true);
    merchantStore14.setDateBusinessSince("2020-03-01");
    merchantStore14.setDefaultLanguage(new Language());
    merchantStore14.setDomainName("Domain Name");
    merchantStore14.setId(1);
    merchantStore14.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore14.setInvoiceTemplate("Invoice Template");
    merchantStore14.setLanguages(new ArrayList<>());
    merchantStore14.setParent(new MerchantStore());
    merchantStore14.setRetailer(true);
    merchantStore14.setSeizeunitcode("42");
    merchantStore14.setStoreEmailAddress("42 Main St");
    merchantStore14.setStoreLogo("Store Logo");
    merchantStore14.setStoreTemplate("Store Template");
    merchantStore14.setStoreaddress("42 Main St");
    merchantStore14.setStorecity("Storecity");
    merchantStore14.setStorename("Storename");
    merchantStore14.setStorephone("6625550144");
    merchantStore14.setStorepostalcode("Storepostalcode");
    merchantStore14.setStores(new HashSet<>());
    merchantStore14.setStorestateprovince("Storestateprovince");
    merchantStore14.setUseCache(true);
    merchantStore14.setWeightunitcode("42");
    merchantStore14.setZone(new Zone());

    ProductOption productOption = new ProductOption();
    productOption.setCode("Code");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(merchantStore14);
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    MerchantStore merchantStore15 = new MerchantStore();
    merchantStore15.setAuditSection(new AuditSection());
    merchantStore15.setCode("Code");
    merchantStore15.setContinueshoppingurl("https://example.org/example");
    merchantStore15.setCountry(new Country());
    merchantStore15.setCurrency(new Currency());
    merchantStore15.setCurrencyFormatNational(true);
    merchantStore15.setDateBusinessSince("2020-03-01");
    merchantStore15.setDefaultLanguage(new Language());
    merchantStore15.setDomainName("Domain Name");
    merchantStore15.setId(1);
    merchantStore15.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore15.setInvoiceTemplate("Invoice Template");
    merchantStore15.setLanguages(new ArrayList<>());
    merchantStore15.setParent(new MerchantStore());
    merchantStore15.setRetailer(true);
    merchantStore15.setSeizeunitcode("42");
    merchantStore15.setStoreEmailAddress("42 Main St");
    merchantStore15.setStoreLogo("Store Logo");
    merchantStore15.setStoreTemplate("Store Template");
    merchantStore15.setStoreaddress("42 Main St");
    merchantStore15.setStorecity("Storecity");
    merchantStore15.setStorename("Storename");
    merchantStore15.setStorephone("6625550144");
    merchantStore15.setStorepostalcode("Storepostalcode");
    merchantStore15.setStores(new HashSet<>());
    merchantStore15.setStorestateprovince("Storestateprovince");
    merchantStore15.setUseCache(true);
    merchantStore15.setWeightunitcode("42");
    merchantStore15.setZone(new Zone());

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("Code");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    MockMultipartFile image = new MockMultipartFile("Name", (InputStream) null);
    productOptionValue.setImage(image);
    productOptionValue.setMerchantStore(merchantStore15);
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit14);
    variation.setCode("Code");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore13);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit16 = new AuditSection();
    audit16.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit16.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit16.setModifiedBy("JaneDoe");

    AuditSection audit17 = new AuditSection();
    audit17.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit17.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit17.setModifiedBy("JaneDoe");

    Country country18 = new Country();
    country18.setDescriptions(new HashSet<>());
    country18.setGeoZone(new GeoZone());
    country18.setId(1);
    country18.setIsoCode("Iso Code");
    country18.setName("Name");
    country18.setSupported(true);
    country18.setZones(new HashSet<>());

    Currency currency13 = new Currency();
    currency13.setId(1L);
    currency13.setName("Name");
    currency13.setSupported(true);

    Language defaultLanguage15 = new Language();
    defaultLanguage15.setAuditSection(new AuditSection());
    defaultLanguage15.setCode("Code");
    defaultLanguage15.setId(1);
    defaultLanguage15.setSortOrder(1);

    MerchantStore parent13 = new MerchantStore();
    parent13.setAuditSection(new AuditSection());
    parent13.setCode("Code");
    parent13.setContinueshoppingurl("https://example.org/example");
    parent13.setCountry(new Country());
    parent13.setCurrency(new Currency());
    parent13.setCurrencyFormatNational(true);
    parent13.setDateBusinessSince("2020-03-01");
    parent13.setDefaultLanguage(new Language());
    parent13.setDomainName("Domain Name");
    parent13.setId(1);
    parent13.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent13.setInvoiceTemplate("Invoice Template");
    parent13.setLanguages(new ArrayList<>());
    parent13.setParent(new MerchantStore());
    parent13.setRetailer(true);
    parent13.setSeizeunitcode("42");
    parent13.setStoreEmailAddress("42 Main St");
    parent13.setStoreLogo("Store Logo");
    parent13.setStoreTemplate("Store Template");
    parent13.setStoreaddress("42 Main St");
    parent13.setStorecity("Storecity");
    parent13.setStorename("Storename");
    parent13.setStorephone("6625550144");
    parent13.setStorepostalcode("Storepostalcode");
    parent13.setStores(new HashSet<>());
    parent13.setStorestateprovince("Storestateprovince");
    parent13.setUseCache(true);
    parent13.setWeightunitcode("42");
    parent13.setZone(new Zone());

    Zone zone15 = new Zone();
    zone15.setCode("Code");
    zone15.setCountry(new Country());
    zone15.setDescriptons(new ArrayList<>());
    zone15.setId(1L);
    zone15.setName("Name");

    MerchantStore merchantStore16 = new MerchantStore();
    merchantStore16.setAuditSection(audit17);
    merchantStore16.setCode("Code");
    merchantStore16.setContinueshoppingurl("https://example.org/example");
    merchantStore16.setCountry(country18);
    merchantStore16.setCurrency(currency13);
    merchantStore16.setCurrencyFormatNational(true);
    merchantStore16.setDateBusinessSince("2020-03-01");
    merchantStore16.setDefaultLanguage(defaultLanguage15);
    merchantStore16.setDomainName("Domain Name");
    merchantStore16.setId(1);
    merchantStore16.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore16.setInvoiceTemplate("Invoice Template");
    merchantStore16.setLanguages(new ArrayList<>());
    merchantStore16.setParent(parent13);
    merchantStore16.setRetailer(true);
    merchantStore16.setSeizeunitcode("42");
    merchantStore16.setStoreEmailAddress("42 Main St");
    merchantStore16.setStoreLogo("Store Logo");
    merchantStore16.setStoreTemplate("Store Template");
    merchantStore16.setStoreaddress("42 Main St");
    merchantStore16.setStorecity("Storecity");
    merchantStore16.setStorename("Storename");
    merchantStore16.setStorephone("6625550144");
    merchantStore16.setStorepostalcode("Storepostalcode");
    merchantStore16.setStores(new HashSet<>());
    merchantStore16.setStorestateprovince("Storestateprovince");
    merchantStore16.setUseCache(true);
    merchantStore16.setWeightunitcode("42");
    merchantStore16.setZone(zone15);

    MerchantStore merchantStore17 = new MerchantStore();
    merchantStore17.setAuditSection(new AuditSection());
    merchantStore17.setCode("Code");
    merchantStore17.setContinueshoppingurl("https://example.org/example");
    merchantStore17.setCountry(new Country());
    merchantStore17.setCurrency(new Currency());
    merchantStore17.setCurrencyFormatNational(true);
    merchantStore17.setDateBusinessSince("2020-03-01");
    merchantStore17.setDefaultLanguage(new Language());
    merchantStore17.setDomainName("Domain Name");
    merchantStore17.setId(1);
    merchantStore17.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore17.setInvoiceTemplate("Invoice Template");
    merchantStore17.setLanguages(new ArrayList<>());
    merchantStore17.setParent(new MerchantStore());
    merchantStore17.setRetailer(true);
    merchantStore17.setSeizeunitcode("42");
    merchantStore17.setStoreEmailAddress("42 Main St");
    merchantStore17.setStoreLogo("Store Logo");
    merchantStore17.setStoreTemplate("Store Template");
    merchantStore17.setStoreaddress("42 Main St");
    merchantStore17.setStorecity("Storecity");
    merchantStore17.setStorename("Storename");
    merchantStore17.setStorephone("6625550144");
    merchantStore17.setStorepostalcode("Storepostalcode");
    merchantStore17.setStores(new HashSet<>());
    merchantStore17.setStorestateprovince("Storestateprovince");
    merchantStore17.setUseCache(true);
    merchantStore17.setWeightunitcode("42");
    merchantStore17.setZone(new Zone());

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("Code");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(merchantStore17);
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("42");
    productOption2.setReadOnly(true);

    MerchantStore merchantStore18 = new MerchantStore();
    merchantStore18.setAuditSection(new AuditSection());
    merchantStore18.setCode("Code");
    merchantStore18.setContinueshoppingurl("https://example.org/example");
    merchantStore18.setCountry(new Country());
    merchantStore18.setCurrency(new Currency());
    merchantStore18.setCurrencyFormatNational(true);
    merchantStore18.setDateBusinessSince("2020-03-01");
    merchantStore18.setDefaultLanguage(new Language());
    merchantStore18.setDomainName("Domain Name");
    merchantStore18.setId(1);
    merchantStore18.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore18.setInvoiceTemplate("Invoice Template");
    merchantStore18.setLanguages(new ArrayList<>());
    merchantStore18.setParent(new MerchantStore());
    merchantStore18.setRetailer(true);
    merchantStore18.setSeizeunitcode("42");
    merchantStore18.setStoreEmailAddress("42 Main St");
    merchantStore18.setStoreLogo("Store Logo");
    merchantStore18.setStoreTemplate("Store Template");
    merchantStore18.setStoreaddress("42 Main St");
    merchantStore18.setStorecity("Storecity");
    merchantStore18.setStorename("Storename");
    merchantStore18.setStorephone("6625550144");
    merchantStore18.setStorepostalcode("Storepostalcode");
    merchantStore18.setStores(new HashSet<>());
    merchantStore18.setStorestateprovince("Storestateprovince");
    merchantStore18.setUseCache(true);
    merchantStore18.setWeightunitcode("42");
    merchantStore18.setZone(new Zone());

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("Code");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    MockMultipartFile image2 = new MockMultipartFile("Name", (InputStream) null);
    productOptionValue2.setImage(image2);
    productOptionValue2.setMerchantStore(merchantStore18);
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit16);
    variationValue.setCode("Code");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore16);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit11);
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(true);
    productVariant.setCode("Code");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(true);
    productVariant.setId(1L);
    productVariant.setProduct(product2);
    productVariant.setProductVariantGroup(productVariantGroup);
    productVariant.setSku("Sku");
    productVariant.setSortOrder(1);
    productVariant.setVariation(variation);
    productVariant.setVariationValue(variationValue);

    ProductAvailability productAvailability = new ProductAvailability();
    productAvailability.setAuditSection(audit);
    productAvailability.setAvailable(true);
    productAvailability.setDimensions(dimensions);
    productAvailability.setId(1L);
    productAvailability.setMerchantStore(merchantStore);
    productAvailability.setOwner("Owner");
    productAvailability.setPrices(new HashSet<>());
    productAvailability.setProduct(product);
    productAvailability.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability.setProductIsAlwaysFreeShipping(true);
    productAvailability.setProductQuantity(1);
    productAvailability.setProductQuantityOrderMax(1);
    productAvailability.setProductQuantityOrderMin(1);
    productAvailability.setProductStatus(true);
    productAvailability.setProductVariant(productVariant);
    productAvailability.setRegion("us-east-2");
    productAvailability.setRegionVariant("us-east-2");
    productAvailability.setSku("Sku");

    ProductAvailabilityRepository productAvailabilityRepository =
        mock(ProductAvailabilityRepository.class);
    when(productAvailabilityRepository.saveAndFlush(Mockito.<ProductAvailability>any()))
        .thenReturn(productAvailability);
    ProductAvailabilityServiceImpl productAvailabilityServiceImpl =
        new ProductAvailabilityServiceImpl(productAvailabilityRepository);

    ProductAvailability availability = mock(ProductAvailability.class);
    when(availability.getId()).thenReturn(1L);

    // Act
    ProductAvailability actualSaveOrUpdateResult =
        productAvailabilityServiceImpl.saveOrUpdate(availability);

    // Assert
    verify(availability).getId();
    verify(productAvailabilityRepository).saveAndFlush(isA(ProductAvailability.class));
    assertSame(availability, actualSaveOrUpdateResult);
  }

  /**
   * Test {@link ProductAvailabilityServiceImpl#getById(Long, MerchantStore)} with {@code
   * availabilityId}, {@code store}.
   *
   * <ul>
   *   <li>Then return Present.
   * </ul>
   *
   * <p>Method under test: {@link ProductAvailabilityServiceImpl#getById(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional ProductAvailabilityServiceImpl.getById(Long, MerchantStore)"})
  public void testGetByIdWithAvailabilityIdStore_thenReturnPresent() throws IOException {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    ProductDimensions dimensions = new ProductDimensions();
    dimensions.setLength(new BigDecimal("2.3"));
    dimensions.setWeight(new BigDecimal("2.3"));
    dimensions.setWidth(new BigDecimal("2.3"));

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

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

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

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
    parent2.setAuditSection(audit4);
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
    parent3.setAuditSection(audit3);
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

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(new AuditSection());
    parent4.setCode("Code");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(new Country());
    parent4.setCurrency(new Currency());
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(new Language());
    parent4.setDomainName("Domain Name");
    parent4.setId(1);
    parent4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent4.setInvoiceTemplate("Invoice Template");
    parent4.setLanguages(new ArrayList<>());
    parent4.setParent(new MerchantStore());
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
    parent4.setZone(new Zone());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(new Country());
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit5);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country6);
    merchantStore2.setCurrency(currency4);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage4);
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

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection4);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore2);
    manufacturer.setOrder(1);

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone4);
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(auditSection5);
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(new GeoZone());
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Currency currency6 = new Currency();
    currency6.setId(1L);
    currency6.setName("Name");
    currency6.setSupported(true);

    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(new AuditSection());
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);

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

    MerchantStore parent6 = new MerchantStore();
    parent6.setAuditSection(audit7);
    parent6.setCode("Code");
    parent6.setContinueshoppingurl("https://example.org/example");
    parent6.setCountry(country8);
    parent6.setCurrency(currency6);
    parent6.setCurrencyFormatNational(true);
    parent6.setDateBusinessSince("2020-03-01");
    parent6.setDefaultLanguage(defaultLanguage6);
    parent6.setDomainName("Domain Name");
    parent6.setId(1);
    parent6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent6.setInvoiceTemplate("Invoice Template");
    parent6.setLanguages(new ArrayList<>());
    parent6.setParent(parent5);
    parent6.setRetailer(true);
    parent6.setSeizeunitcode("42");
    parent6.setStoreEmailAddress("42 Main St");
    parent6.setStoreLogo("Store Logo");
    parent6.setStoreTemplate("Store Template");
    parent6.setStoreaddress("42 Main St");
    parent6.setStorecity("Storecity");
    parent6.setStorename("Storename");
    parent6.setStorephone("6625550144");
    parent6.setStorepostalcode("Storepostalcode");
    parent6.setStores(new HashSet<>());
    parent6.setStorestateprovince("Storestateprovince");
    parent6.setUseCache(true);
    parent6.setWeightunitcode("42");
    parent6.setZone(zone5);

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(new GeoZone());
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(country9);
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");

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
    merchantStore3.setParent(parent6);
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
    merchantStore3.setZone(zone6);

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Country country10 = new Country();
    country10.setDescriptions(new HashSet<>());
    country10.setGeoZone(new GeoZone());
    country10.setId(1);
    country10.setIsoCode("Iso Code");
    country10.setName("Name");
    country10.setSupported(true);
    country10.setZones(new HashSet<>());

    Zone zone7 = new Zone();
    zone7.setCode("Code");
    zone7.setCountry(new Country());
    zone7.setDescriptons(new ArrayList<>());
    zone7.setId(1L);
    zone7.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country10);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone7);

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");

    Language defaultLanguage7 = new Language();
    defaultLanguage7.setAuditSection(auditSection7);
    defaultLanguage7.setCode("Code");
    defaultLanguage7.setId(1);
    defaultLanguage7.setSortOrder(1);

    Country country11 = new Country();
    country11.setDescriptions(new HashSet<>());
    country11.setGeoZone(new GeoZone());
    country11.setId(1);
    country11.setIsoCode("Iso Code");
    country11.setName("Name");
    country11.setSupported(true);
    country11.setZones(new HashSet<>());

    Zone zone8 = new Zone();
    zone8.setCode("Code");
    zone8.setCountry(new Country());
    zone8.setDescriptons(new ArrayList<>());
    zone8.setId(1L);
    zone8.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country11);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone8);

    AuditSection audit8 = new AuditSection();
    audit8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setModifiedBy("JaneDoe");

    Country country12 = new Country();
    country12.setDescriptions(new HashSet<>());
    country12.setGeoZone(new GeoZone());
    country12.setId(1);
    country12.setIsoCode("Iso Code");
    country12.setName("Name");
    country12.setSupported(true);
    country12.setZones(new HashSet<>());

    Currency currency7 = new Currency();
    currency7.setId(1L);
    currency7.setName("Name");
    currency7.setSupported(true);

    Language defaultLanguage8 = new Language();
    defaultLanguage8.setAuditSection(new AuditSection());
    defaultLanguage8.setCode("Code");
    defaultLanguage8.setId(1);
    defaultLanguage8.setSortOrder(1);

    MerchantStore parent7 = new MerchantStore();
    parent7.setAuditSection(new AuditSection());
    parent7.setCode("Code");
    parent7.setContinueshoppingurl("https://example.org/example");
    parent7.setCountry(new Country());
    parent7.setCurrency(new Currency());
    parent7.setCurrencyFormatNational(true);
    parent7.setDateBusinessSince("2020-03-01");
    parent7.setDefaultLanguage(new Language());
    parent7.setDomainName("Domain Name");
    parent7.setId(1);
    parent7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent7.setInvoiceTemplate("Invoice Template");
    parent7.setLanguages(new ArrayList<>());
    parent7.setParent(new MerchantStore());
    parent7.setRetailer(true);
    parent7.setSeizeunitcode("42");
    parent7.setStoreEmailAddress("42 Main St");
    parent7.setStoreLogo("Store Logo");
    parent7.setStoreTemplate("Store Template");
    parent7.setStoreaddress("42 Main St");
    parent7.setStorecity("Storecity");
    parent7.setStorename("Storename");
    parent7.setStorephone("6625550144");
    parent7.setStorepostalcode("Storepostalcode");
    parent7.setStores(new HashSet<>());
    parent7.setStorestateprovince("Storestateprovince");
    parent7.setUseCache(true);
    parent7.setWeightunitcode("42");
    parent7.setZone(new Zone());

    Zone zone9 = new Zone();
    zone9.setCode("Code");
    zone9.setCountry(new Country());
    zone9.setDescriptons(new ArrayList<>());
    zone9.setId(1L);
    zone9.setName("Name");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(audit8);
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(country12);
    merchantStore4.setCurrency(currency7);
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(defaultLanguage8);
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(parent7);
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
    merchantStore4.setZone(zone9);

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection6);
    owner.setBilling(billing);
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage7);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore4);
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");

    AuditSection audit9 = new AuditSection();
    audit9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setModifiedBy("JaneDoe");

    Country country13 = new Country();
    country13.setDescriptions(new HashSet<>());
    country13.setGeoZone(new GeoZone());
    country13.setId(1);
    country13.setIsoCode("Iso Code");
    country13.setName("Name");
    country13.setSupported(true);
    country13.setZones(new HashSet<>());

    Currency currency8 = new Currency();
    currency8.setId(1L);
    currency8.setName("Name");
    currency8.setSupported(true);

    Language defaultLanguage9 = new Language();
    defaultLanguage9.setAuditSection(new AuditSection());
    defaultLanguage9.setCode("Code");
    defaultLanguage9.setId(1);
    defaultLanguage9.setSortOrder(1);

    MerchantStore parent8 = new MerchantStore();
    parent8.setAuditSection(new AuditSection());
    parent8.setCode("Code");
    parent8.setContinueshoppingurl("https://example.org/example");
    parent8.setCountry(new Country());
    parent8.setCurrency(new Currency());
    parent8.setCurrencyFormatNational(true);
    parent8.setDateBusinessSince("2020-03-01");
    parent8.setDefaultLanguage(new Language());
    parent8.setDomainName("Domain Name");
    parent8.setId(1);
    parent8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent8.setInvoiceTemplate("Invoice Template");
    parent8.setLanguages(new ArrayList<>());
    parent8.setParent(new MerchantStore());
    parent8.setRetailer(true);
    parent8.setSeizeunitcode("42");
    parent8.setStoreEmailAddress("42 Main St");
    parent8.setStoreLogo("Store Logo");
    parent8.setStoreTemplate("Store Template");
    parent8.setStoreaddress("42 Main St");
    parent8.setStorecity("Storecity");
    parent8.setStorename("Storename");
    parent8.setStorephone("6625550144");
    parent8.setStorepostalcode("Storepostalcode");
    parent8.setStores(new HashSet<>());
    parent8.setStorestateprovince("Storestateprovince");
    parent8.setUseCache(true);
    parent8.setWeightunitcode("42");
    parent8.setZone(new Zone());

    Zone zone10 = new Zone();
    zone10.setCode("Code");
    zone10.setCountry(new Country());
    zone10.setDescriptons(new ArrayList<>());
    zone10.setId(1L);
    zone10.setName("Name");

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(audit9);
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(country13);
    merchantStore5.setCurrency(currency8);
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(defaultLanguage9);
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(parent8);
    merchantStore5.setRetailer(true);
    merchantStore5.setSeizeunitcode("42");
    merchantStore5.setStoreEmailAddress("42 Main St");
    merchantStore5.setStoreLogo("Store Logo");
    merchantStore5.setStoreTemplate("Store Template");
    merchantStore5.setStoreaddress("42 Main St");
    merchantStore5.setStorecity("Storecity");
    merchantStore5.setStorename("Storename");
    merchantStore5.setStorephone("6625550144");
    merchantStore5.setStorepostalcode("Storepostalcode");
    merchantStore5.setStores(new HashSet<>());
    merchantStore5.setStorestateprovince("Storestateprovince");
    merchantStore5.setUseCache(true);
    merchantStore5.setWeightunitcode("42");
    merchantStore5.setZone(zone10);

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore5);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection8 = new AuditSection();
    auditSection8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setModifiedBy("JaneDoe");

    AuditSection audit10 = new AuditSection();
    audit10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setModifiedBy("JaneDoe");

    Country country14 = new Country();
    country14.setDescriptions(new HashSet<>());
    country14.setGeoZone(new GeoZone());
    country14.setId(1);
    country14.setIsoCode("Iso Code");
    country14.setName("Name");
    country14.setSupported(true);
    country14.setZones(new HashSet<>());

    Currency currency9 = new Currency();
    currency9.setId(1L);
    currency9.setName("Name");
    currency9.setSupported(true);

    Language defaultLanguage10 = new Language();
    defaultLanguage10.setAuditSection(new AuditSection());
    defaultLanguage10.setCode("Code");
    defaultLanguage10.setId(1);
    defaultLanguage10.setSortOrder(1);

    MerchantStore parent9 = new MerchantStore();
    parent9.setAuditSection(new AuditSection());
    parent9.setCode("Code");
    parent9.setContinueshoppingurl("https://example.org/example");
    parent9.setCountry(new Country());
    parent9.setCurrency(new Currency());
    parent9.setCurrencyFormatNational(true);
    parent9.setDateBusinessSince("2020-03-01");
    parent9.setDefaultLanguage(new Language());
    parent9.setDomainName("Domain Name");
    parent9.setId(1);
    parent9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent9.setInvoiceTemplate("Invoice Template");
    parent9.setLanguages(new ArrayList<>());
    parent9.setParent(new MerchantStore());
    parent9.setRetailer(true);
    parent9.setSeizeunitcode("42");
    parent9.setStoreEmailAddress("42 Main St");
    parent9.setStoreLogo("Store Logo");
    parent9.setStoreTemplate("Store Template");
    parent9.setStoreaddress("42 Main St");
    parent9.setStorecity("Storecity");
    parent9.setStorename("Storename");
    parent9.setStorephone("6625550144");
    parent9.setStorepostalcode("Storepostalcode");
    parent9.setStores(new HashSet<>());
    parent9.setStorestateprovince("Storestateprovince");
    parent9.setUseCache(true);
    parent9.setWeightunitcode("42");
    parent9.setZone(new Zone());

    Zone zone11 = new Zone();
    zone11.setCode("Code");
    zone11.setCountry(new Country());
    zone11.setDescriptons(new ArrayList<>());
    zone11.setId(1L);
    zone11.setName("Name");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(audit10);
    merchantStore6.setCode("Code");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(country14);
    merchantStore6.setCurrency(currency9);
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(defaultLanguage10);
    merchantStore6.setDomainName("Domain Name");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(parent9);
    merchantStore6.setRetailer(true);
    merchantStore6.setSeizeunitcode("42");
    merchantStore6.setStoreEmailAddress("42 Main St");
    merchantStore6.setStoreLogo("Store Logo");
    merchantStore6.setStoreTemplate("Store Template");
    merchantStore6.setStoreaddress("42 Main St");
    merchantStore6.setStorecity("Storecity");
    merchantStore6.setStorename("Storename");
    merchantStore6.setStorephone("6625550144");
    merchantStore6.setStorepostalcode("Storepostalcode");
    merchantStore6.setStores(new HashSet<>());
    merchantStore6.setStorestateprovince("Storestateprovince");
    merchantStore6.setUseCache(true);
    merchantStore6.setWeightunitcode("42");
    merchantStore6.setZone(zone11);

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection8);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore6);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection3);
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(manufacturer);
    product.setMerchantStore(merchantStore3);
    product.setOwner(owner);
    product.setPreOrder(true);
    product.setProductHeight(new BigDecimal("2.3"));
    product.setProductIsFree(true);
    product.setProductLength(new BigDecimal("2.3"));
    product.setProductOrdered(1);
    product.setProductReviewAvg(new BigDecimal("2.3"));
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setProductWeight(new BigDecimal("2.3"));
    product.setProductWidth(new BigDecimal("2.3"));
    product.setRefSku("Ref Sku");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("Sku");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());

    AuditSection audit11 = new AuditSection();
    audit11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setModifiedBy("JaneDoe");

    AuditSection auditSection9 = new AuditSection();
    auditSection9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setModifiedBy("JaneDoe");

    AuditSection auditSection10 = new AuditSection();
    auditSection10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setModifiedBy("JaneDoe");

    MerchantStore merchantStore7 = new MerchantStore();
    merchantStore7.setAuditSection(new AuditSection());
    merchantStore7.setCode("Code");
    merchantStore7.setContinueshoppingurl("https://example.org/example");
    merchantStore7.setCountry(new Country());
    merchantStore7.setCurrency(new Currency());
    merchantStore7.setCurrencyFormatNational(true);
    merchantStore7.setDateBusinessSince("2020-03-01");
    merchantStore7.setDefaultLanguage(new Language());
    merchantStore7.setDomainName("Domain Name");
    merchantStore7.setId(1);
    merchantStore7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore7.setInvoiceTemplate("Invoice Template");
    merchantStore7.setLanguages(new ArrayList<>());
    merchantStore7.setParent(new MerchantStore());
    merchantStore7.setRetailer(true);
    merchantStore7.setSeizeunitcode("42");
    merchantStore7.setStoreEmailAddress("42 Main St");
    merchantStore7.setStoreLogo("Store Logo");
    merchantStore7.setStoreTemplate("Store Template");
    merchantStore7.setStoreaddress("42 Main St");
    merchantStore7.setStorecity("Storecity");
    merchantStore7.setStorename("Storename");
    merchantStore7.setStorephone("6625550144");
    merchantStore7.setStorepostalcode("Storepostalcode");
    merchantStore7.setStores(new HashSet<>());
    merchantStore7.setStorestateprovince("Storestateprovince");
    merchantStore7.setUseCache(true);
    merchantStore7.setWeightunitcode("42");
    merchantStore7.setZone(new Zone());

    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(auditSection10);
    manufacturer2.setCode("Code");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("Image");
    manufacturer2.setMerchantStore(merchantStore7);
    manufacturer2.setOrder(1);

    AuditSection audit12 = new AuditSection();
    audit12.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit12.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit12.setModifiedBy("JaneDoe");

    Country country15 = new Country();
    country15.setDescriptions(new HashSet<>());
    country15.setGeoZone(new GeoZone());
    country15.setId(1);
    country15.setIsoCode("Iso Code");
    country15.setName("Name");
    country15.setSupported(true);
    country15.setZones(new HashSet<>());

    Currency currency10 = new Currency();
    currency10.setId(1L);
    currency10.setName("Name");
    currency10.setSupported(true);

    Language defaultLanguage11 = new Language();
    defaultLanguage11.setAuditSection(new AuditSection());
    defaultLanguage11.setCode("Code");
    defaultLanguage11.setId(1);
    defaultLanguage11.setSortOrder(1);

    MerchantStore parent10 = new MerchantStore();
    parent10.setAuditSection(new AuditSection());
    parent10.setCode("Code");
    parent10.setContinueshoppingurl("https://example.org/example");
    parent10.setCountry(new Country());
    parent10.setCurrency(new Currency());
    parent10.setCurrencyFormatNational(true);
    parent10.setDateBusinessSince("2020-03-01");
    parent10.setDefaultLanguage(new Language());
    parent10.setDomainName("Domain Name");
    parent10.setId(1);
    parent10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent10.setInvoiceTemplate("Invoice Template");
    parent10.setLanguages(new ArrayList<>());
    parent10.setParent(new MerchantStore());
    parent10.setRetailer(true);
    parent10.setSeizeunitcode("42");
    parent10.setStoreEmailAddress("42 Main St");
    parent10.setStoreLogo("Store Logo");
    parent10.setStoreTemplate("Store Template");
    parent10.setStoreaddress("42 Main St");
    parent10.setStorecity("Storecity");
    parent10.setStorename("Storename");
    parent10.setStorephone("6625550144");
    parent10.setStorepostalcode("Storepostalcode");
    parent10.setStores(new HashSet<>());
    parent10.setStorestateprovince("Storestateprovince");
    parent10.setUseCache(true);
    parent10.setWeightunitcode("42");
    parent10.setZone(new Zone());

    Zone zone12 = new Zone();
    zone12.setCode("Code");
    zone12.setCountry(new Country());
    zone12.setDescriptons(new ArrayList<>());
    zone12.setId(1L);
    zone12.setName("Name");

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(audit12);
    merchantStore8.setCode("Code");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(country15);
    merchantStore8.setCurrency(currency10);
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(defaultLanguage11);
    merchantStore8.setDomainName("Domain Name");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Invoice Template");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(parent10);
    merchantStore8.setRetailer(true);
    merchantStore8.setSeizeunitcode("42");
    merchantStore8.setStoreEmailAddress("42 Main St");
    merchantStore8.setStoreLogo("Store Logo");
    merchantStore8.setStoreTemplate("Store Template");
    merchantStore8.setStoreaddress("42 Main St");
    merchantStore8.setStorecity("Storecity");
    merchantStore8.setStorename("Storename");
    merchantStore8.setStorephone("6625550144");
    merchantStore8.setStorepostalcode("Storepostalcode");
    merchantStore8.setStores(new HashSet<>());
    merchantStore8.setStorestateprovince("Storestateprovince");
    merchantStore8.setUseCache(true);
    merchantStore8.setWeightunitcode("42");
    merchantStore8.setZone(zone12);

    AuditSection auditSection11 = new AuditSection();
    auditSection11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setModifiedBy("JaneDoe");

    Billing billing2 = new Billing();
    billing2.setAddress("42 Main St");
    billing2.setCity("Oxford");
    billing2.setCompany("Company");
    billing2.setCountry(new Country());
    billing2.setFirstName("Jane");
    billing2.setLastName("Doe");
    billing2.setLatitude("Latitude");
    billing2.setLongitude("Longitude");
    billing2.setPostalCode("Postal Code");
    billing2.setState("MD");
    billing2.setTelephone("6625550144");
    billing2.setZone(new Zone());

    CredentialsReset credentialsResetRequest2 = new CredentialsReset();
    credentialsResetRequest2.setCredentialsRequest("Credentials Request");
    credentialsResetRequest2.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage12 = new Language();
    defaultLanguage12.setAuditSection(new AuditSection());
    defaultLanguage12.setCode("Code");
    defaultLanguage12.setId(1);
    defaultLanguage12.setSortOrder(1);

    Delivery delivery2 = new Delivery();
    delivery2.setAddress("42 Main St");
    delivery2.setCity("Oxford");
    delivery2.setCompany("Company");
    delivery2.setCountry(new Country());
    delivery2.setFirstName("Jane");
    delivery2.setLastName("Doe");
    delivery2.setLatitude("Latitude");
    delivery2.setLongitude("Longitude");
    delivery2.setPostalCode("Postal Code");
    delivery2.setState("MD");
    delivery2.setTelephone("6625550144");
    delivery2.setZone(new Zone());

    MerchantStore merchantStore9 = new MerchantStore();
    merchantStore9.setAuditSection(new AuditSection());
    merchantStore9.setCode("Code");
    merchantStore9.setContinueshoppingurl("https://example.org/example");
    merchantStore9.setCountry(new Country());
    merchantStore9.setCurrency(new Currency());
    merchantStore9.setCurrencyFormatNational(true);
    merchantStore9.setDateBusinessSince("2020-03-01");
    merchantStore9.setDefaultLanguage(new Language());
    merchantStore9.setDomainName("Domain Name");
    merchantStore9.setId(1);
    merchantStore9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore9.setInvoiceTemplate("Invoice Template");
    merchantStore9.setLanguages(new ArrayList<>());
    merchantStore9.setParent(new MerchantStore());
    merchantStore9.setRetailer(true);
    merchantStore9.setSeizeunitcode("42");
    merchantStore9.setStoreEmailAddress("42 Main St");
    merchantStore9.setStoreLogo("Store Logo");
    merchantStore9.setStoreTemplate("Store Template");
    merchantStore9.setStoreaddress("42 Main St");
    merchantStore9.setStorecity("Storecity");
    merchantStore9.setStorename("Storename");
    merchantStore9.setStorephone("6625550144");
    merchantStore9.setStorepostalcode("Storepostalcode");
    merchantStore9.setStores(new HashSet<>());
    merchantStore9.setStorestateprovince("Storestateprovince");
    merchantStore9.setUseCache(true);
    merchantStore9.setWeightunitcode("42");
    merchantStore9.setZone(new Zone());

    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(auditSection11);
    owner2.setBilling(billing2);
    owner2.setCompany("Company");
    owner2.setCredentialsResetRequest(credentialsResetRequest2);
    owner2.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(defaultLanguage12);
    owner2.setDelivery(delivery2);
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(merchantStore9);
    owner2.setNick("Nick");
    owner2.setPassword("iloveyou");
    owner2.setProvider("Provider");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("Show Billing State List");
    owner2.setShowCustomerStateList("Show Customer State List");
    owner2.setShowDeliveryStateList("Show Delivery State List");

    MerchantStore merchantStore10 = new MerchantStore();
    merchantStore10.setAuditSection(new AuditSection());
    merchantStore10.setCode("Code");
    merchantStore10.setContinueshoppingurl("https://example.org/example");
    merchantStore10.setCountry(new Country());
    merchantStore10.setCurrency(new Currency());
    merchantStore10.setCurrencyFormatNational(true);
    merchantStore10.setDateBusinessSince("2020-03-01");
    merchantStore10.setDefaultLanguage(new Language());
    merchantStore10.setDomainName("Domain Name");
    merchantStore10.setId(1);
    merchantStore10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore10.setInvoiceTemplate("Invoice Template");
    merchantStore10.setLanguages(new ArrayList<>());
    merchantStore10.setParent(new MerchantStore());
    merchantStore10.setRetailer(true);
    merchantStore10.setSeizeunitcode("42");
    merchantStore10.setStoreEmailAddress("42 Main St");
    merchantStore10.setStoreLogo("Store Logo");
    merchantStore10.setStoreTemplate("Store Template");
    merchantStore10.setStoreaddress("42 Main St");
    merchantStore10.setStorecity("Storecity");
    merchantStore10.setStorename("Storename");
    merchantStore10.setStorephone("6625550144");
    merchantStore10.setStorepostalcode("Storepostalcode");
    merchantStore10.setStores(new HashSet<>());
    merchantStore10.setStorestateprovince("Storestateprovince");
    merchantStore10.setUseCache(true);
    merchantStore10.setWeightunitcode("42");
    merchantStore10.setZone(new Zone());

    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("Code");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(merchantStore10);
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");

    AuditSection auditSection12 = new AuditSection();
    auditSection12.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection12.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection12.setModifiedBy("JaneDoe");

    MerchantStore merchantStore11 = new MerchantStore();
    merchantStore11.setAuditSection(new AuditSection());
    merchantStore11.setCode("Code");
    merchantStore11.setContinueshoppingurl("https://example.org/example");
    merchantStore11.setCountry(new Country());
    merchantStore11.setCurrency(new Currency());
    merchantStore11.setCurrencyFormatNational(true);
    merchantStore11.setDateBusinessSince("2020-03-01");
    merchantStore11.setDefaultLanguage(new Language());
    merchantStore11.setDomainName("Domain Name");
    merchantStore11.setId(1);
    merchantStore11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore11.setInvoiceTemplate("Invoice Template");
    merchantStore11.setLanguages(new ArrayList<>());
    merchantStore11.setParent(new MerchantStore());
    merchantStore11.setRetailer(true);
    merchantStore11.setSeizeunitcode("42");
    merchantStore11.setStoreEmailAddress("42 Main St");
    merchantStore11.setStoreLogo("Store Logo");
    merchantStore11.setStoreTemplate("Store Template");
    merchantStore11.setStoreaddress("42 Main St");
    merchantStore11.setStorecity("Storecity");
    merchantStore11.setStorename("Storename");
    merchantStore11.setStorephone("6625550144");
    merchantStore11.setStorepostalcode("Storepostalcode");
    merchantStore11.setStores(new HashSet<>());
    merchantStore11.setStorestateprovince("Storestateprovince");
    merchantStore11.setUseCache(true);
    merchantStore11.setWeightunitcode("42");
    merchantStore11.setZone(new Zone());

    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(auditSection12);
    type2.setCode("Code");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(merchantStore11);
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection9);
    product2.setAvailabilities(new HashSet<>());
    product2.setAvailable(true);
    product2.setCategories(new HashSet<>());
    product2.setCondition(ProductCondition.NEW);
    product2.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product2.setDescriptions(new HashSet<>());
    product2.setId(1L);
    product2.setImages(new HashSet<>());
    product2.setManufacturer(manufacturer2);
    product2.setMerchantStore(merchantStore8);
    product2.setOwner(owner2);
    product2.setPreOrder(true);
    product2.setProductHeight(new BigDecimal("2.3"));
    product2.setProductIsFree(true);
    product2.setProductLength(new BigDecimal("2.3"));
    product2.setProductOrdered(1);
    product2.setProductReviewAvg(new BigDecimal("2.3"));
    product2.setProductReviewCount(3);
    product2.setProductShipeable(true);
    product2.setProductVirtual(true);
    product2.setProductWeight(new BigDecimal("2.3"));
    product2.setProductWidth(new BigDecimal("2.3"));
    product2.setRefSku("Ref Sku");
    product2.setRelationships(new HashSet<>());
    product2.setRentalDuration(1);
    product2.setRentalPeriod(1);
    product2.setRentalStatus(RentalStatus.RENTED);
    product2.setSku("Sku");
    product2.setSortOrder(1);
    product2.setTaxClass(taxClass2);
    product2.setType(type2);
    product2.setVariants(new HashSet<>());

    AuditSection audit13 = new AuditSection();
    audit13.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit13.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit13.setModifiedBy("JaneDoe");

    Country country16 = new Country();
    country16.setDescriptions(new HashSet<>());
    country16.setGeoZone(new GeoZone());
    country16.setId(1);
    country16.setIsoCode("Iso Code");
    country16.setName("Name");
    country16.setSupported(true);
    country16.setZones(new HashSet<>());

    Currency currency11 = new Currency();
    currency11.setId(1L);
    currency11.setName("Name");
    currency11.setSupported(true);

    Language defaultLanguage13 = new Language();
    defaultLanguage13.setAuditSection(new AuditSection());
    defaultLanguage13.setCode("Code");
    defaultLanguage13.setId(1);
    defaultLanguage13.setSortOrder(1);

    MerchantStore parent11 = new MerchantStore();
    parent11.setAuditSection(new AuditSection());
    parent11.setCode("Code");
    parent11.setContinueshoppingurl("https://example.org/example");
    parent11.setCountry(new Country());
    parent11.setCurrency(new Currency());
    parent11.setCurrencyFormatNational(true);
    parent11.setDateBusinessSince("2020-03-01");
    parent11.setDefaultLanguage(new Language());
    parent11.setDomainName("Domain Name");
    parent11.setId(1);
    parent11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent11.setInvoiceTemplate("Invoice Template");
    parent11.setLanguages(new ArrayList<>());
    parent11.setParent(new MerchantStore());
    parent11.setRetailer(true);
    parent11.setSeizeunitcode("42");
    parent11.setStoreEmailAddress("42 Main St");
    parent11.setStoreLogo("Store Logo");
    parent11.setStoreTemplate("Store Template");
    parent11.setStoreaddress("42 Main St");
    parent11.setStorecity("Storecity");
    parent11.setStorename("Storename");
    parent11.setStorephone("6625550144");
    parent11.setStorepostalcode("Storepostalcode");
    parent11.setStores(new HashSet<>());
    parent11.setStorestateprovince("Storestateprovince");
    parent11.setUseCache(true);
    parent11.setWeightunitcode("42");
    parent11.setZone(new Zone());

    Zone zone13 = new Zone();
    zone13.setCode("Code");
    zone13.setCountry(new Country());
    zone13.setDescriptons(new ArrayList<>());
    zone13.setId(1L);
    zone13.setName("Name");

    MerchantStore merchantStore12 = new MerchantStore();
    merchantStore12.setAuditSection(audit13);
    merchantStore12.setCode("Code");
    merchantStore12.setContinueshoppingurl("https://example.org/example");
    merchantStore12.setCountry(country16);
    merchantStore12.setCurrency(currency11);
    merchantStore12.setCurrencyFormatNational(true);
    merchantStore12.setDateBusinessSince("2020-03-01");
    merchantStore12.setDefaultLanguage(defaultLanguage13);
    merchantStore12.setDomainName("Domain Name");
    merchantStore12.setId(1);
    merchantStore12.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore12.setInvoiceTemplate("Invoice Template");
    merchantStore12.setLanguages(new ArrayList<>());
    merchantStore12.setParent(parent11);
    merchantStore12.setRetailer(true);
    merchantStore12.setSeizeunitcode("42");
    merchantStore12.setStoreEmailAddress("42 Main St");
    merchantStore12.setStoreLogo("Store Logo");
    merchantStore12.setStoreTemplate("Store Template");
    merchantStore12.setStoreaddress("42 Main St");
    merchantStore12.setStorecity("Storecity");
    merchantStore12.setStorename("Storename");
    merchantStore12.setStorephone("6625550144");
    merchantStore12.setStorepostalcode("Storepostalcode");
    merchantStore12.setStores(new HashSet<>());
    merchantStore12.setStorestateprovince("Storestateprovince");
    merchantStore12.setUseCache(true);
    merchantStore12.setWeightunitcode("42");
    merchantStore12.setZone(zone13);

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore12);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit14 = new AuditSection();
    audit14.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit14.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit14.setModifiedBy("JaneDoe");

    AuditSection audit15 = new AuditSection();
    audit15.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit15.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit15.setModifiedBy("JaneDoe");

    Country country17 = new Country();
    country17.setDescriptions(new HashSet<>());
    country17.setGeoZone(new GeoZone());
    country17.setId(1);
    country17.setIsoCode("Iso Code");
    country17.setName("Name");
    country17.setSupported(true);
    country17.setZones(new HashSet<>());

    Currency currency12 = new Currency();
    currency12.setId(1L);
    currency12.setName("Name");
    currency12.setSupported(true);

    Language defaultLanguage14 = new Language();
    defaultLanguage14.setAuditSection(new AuditSection());
    defaultLanguage14.setCode("Code");
    defaultLanguage14.setId(1);
    defaultLanguage14.setSortOrder(1);

    MerchantStore parent12 = new MerchantStore();
    parent12.setAuditSection(new AuditSection());
    parent12.setCode("Code");
    parent12.setContinueshoppingurl("https://example.org/example");
    parent12.setCountry(new Country());
    parent12.setCurrency(new Currency());
    parent12.setCurrencyFormatNational(true);
    parent12.setDateBusinessSince("2020-03-01");
    parent12.setDefaultLanguage(new Language());
    parent12.setDomainName("Domain Name");
    parent12.setId(1);
    parent12.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent12.setInvoiceTemplate("Invoice Template");
    parent12.setLanguages(new ArrayList<>());
    parent12.setParent(new MerchantStore());
    parent12.setRetailer(true);
    parent12.setSeizeunitcode("42");
    parent12.setStoreEmailAddress("42 Main St");
    parent12.setStoreLogo("Store Logo");
    parent12.setStoreTemplate("Store Template");
    parent12.setStoreaddress("42 Main St");
    parent12.setStorecity("Storecity");
    parent12.setStorename("Storename");
    parent12.setStorephone("6625550144");
    parent12.setStorepostalcode("Storepostalcode");
    parent12.setStores(new HashSet<>());
    parent12.setStorestateprovince("Storestateprovince");
    parent12.setUseCache(true);
    parent12.setWeightunitcode("42");
    parent12.setZone(new Zone());

    Zone zone14 = new Zone();
    zone14.setCode("Code");
    zone14.setCountry(new Country());
    zone14.setDescriptons(new ArrayList<>());
    zone14.setId(1L);
    zone14.setName("Name");

    MerchantStore merchantStore13 = new MerchantStore();
    merchantStore13.setAuditSection(audit15);
    merchantStore13.setCode("Code");
    merchantStore13.setContinueshoppingurl("https://example.org/example");
    merchantStore13.setCountry(country17);
    merchantStore13.setCurrency(currency12);
    merchantStore13.setCurrencyFormatNational(true);
    merchantStore13.setDateBusinessSince("2020-03-01");
    merchantStore13.setDefaultLanguage(defaultLanguage14);
    merchantStore13.setDomainName("Domain Name");
    merchantStore13.setId(1);
    merchantStore13.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore13.setInvoiceTemplate("Invoice Template");
    merchantStore13.setLanguages(new ArrayList<>());
    merchantStore13.setParent(parent12);
    merchantStore13.setRetailer(true);
    merchantStore13.setSeizeunitcode("42");
    merchantStore13.setStoreEmailAddress("42 Main St");
    merchantStore13.setStoreLogo("Store Logo");
    merchantStore13.setStoreTemplate("Store Template");
    merchantStore13.setStoreaddress("42 Main St");
    merchantStore13.setStorecity("Storecity");
    merchantStore13.setStorename("Storename");
    merchantStore13.setStorephone("6625550144");
    merchantStore13.setStorepostalcode("Storepostalcode");
    merchantStore13.setStores(new HashSet<>());
    merchantStore13.setStorestateprovince("Storestateprovince");
    merchantStore13.setUseCache(true);
    merchantStore13.setWeightunitcode("42");
    merchantStore13.setZone(zone14);

    MerchantStore merchantStore14 = new MerchantStore();
    merchantStore14.setAuditSection(new AuditSection());
    merchantStore14.setCode("Code");
    merchantStore14.setContinueshoppingurl("https://example.org/example");
    merchantStore14.setCountry(new Country());
    merchantStore14.setCurrency(new Currency());
    merchantStore14.setCurrencyFormatNational(true);
    merchantStore14.setDateBusinessSince("2020-03-01");
    merchantStore14.setDefaultLanguage(new Language());
    merchantStore14.setDomainName("Domain Name");
    merchantStore14.setId(1);
    merchantStore14.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore14.setInvoiceTemplate("Invoice Template");
    merchantStore14.setLanguages(new ArrayList<>());
    merchantStore14.setParent(new MerchantStore());
    merchantStore14.setRetailer(true);
    merchantStore14.setSeizeunitcode("42");
    merchantStore14.setStoreEmailAddress("42 Main St");
    merchantStore14.setStoreLogo("Store Logo");
    merchantStore14.setStoreTemplate("Store Template");
    merchantStore14.setStoreaddress("42 Main St");
    merchantStore14.setStorecity("Storecity");
    merchantStore14.setStorename("Storename");
    merchantStore14.setStorephone("6625550144");
    merchantStore14.setStorepostalcode("Storepostalcode");
    merchantStore14.setStores(new HashSet<>());
    merchantStore14.setStorestateprovince("Storestateprovince");
    merchantStore14.setUseCache(true);
    merchantStore14.setWeightunitcode("42");
    merchantStore14.setZone(new Zone());

    ProductOption productOption = new ProductOption();
    productOption.setCode("Code");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(merchantStore14);
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    MerchantStore merchantStore15 = new MerchantStore();
    merchantStore15.setAuditSection(new AuditSection());
    merchantStore15.setCode("Code");
    merchantStore15.setContinueshoppingurl("https://example.org/example");
    merchantStore15.setCountry(new Country());
    merchantStore15.setCurrency(new Currency());
    merchantStore15.setCurrencyFormatNational(true);
    merchantStore15.setDateBusinessSince("2020-03-01");
    merchantStore15.setDefaultLanguage(new Language());
    merchantStore15.setDomainName("Domain Name");
    merchantStore15.setId(1);
    merchantStore15.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore15.setInvoiceTemplate("Invoice Template");
    merchantStore15.setLanguages(new ArrayList<>());
    merchantStore15.setParent(new MerchantStore());
    merchantStore15.setRetailer(true);
    merchantStore15.setSeizeunitcode("42");
    merchantStore15.setStoreEmailAddress("42 Main St");
    merchantStore15.setStoreLogo("Store Logo");
    merchantStore15.setStoreTemplate("Store Template");
    merchantStore15.setStoreaddress("42 Main St");
    merchantStore15.setStorecity("Storecity");
    merchantStore15.setStorename("Storename");
    merchantStore15.setStorephone("6625550144");
    merchantStore15.setStorepostalcode("Storepostalcode");
    merchantStore15.setStores(new HashSet<>());
    merchantStore15.setStorestateprovince("Storestateprovince");
    merchantStore15.setUseCache(true);
    merchantStore15.setWeightunitcode("42");
    merchantStore15.setZone(new Zone());

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("Code");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    MockMultipartFile image = new MockMultipartFile("Name", (InputStream) null);
    productOptionValue.setImage(image);
    productOptionValue.setMerchantStore(merchantStore15);
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit14);
    variation.setCode("Code");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore13);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit16 = new AuditSection();
    audit16.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit16.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit16.setModifiedBy("JaneDoe");

    AuditSection audit17 = new AuditSection();
    audit17.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit17.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit17.setModifiedBy("JaneDoe");

    Country country18 = new Country();
    country18.setDescriptions(new HashSet<>());
    country18.setGeoZone(new GeoZone());
    country18.setId(1);
    country18.setIsoCode("Iso Code");
    country18.setName("Name");
    country18.setSupported(true);
    country18.setZones(new HashSet<>());

    Currency currency13 = new Currency();
    currency13.setId(1L);
    currency13.setName("Name");
    currency13.setSupported(true);

    Language defaultLanguage15 = new Language();
    defaultLanguage15.setAuditSection(new AuditSection());
    defaultLanguage15.setCode("Code");
    defaultLanguage15.setId(1);
    defaultLanguage15.setSortOrder(1);

    MerchantStore parent13 = new MerchantStore();
    parent13.setAuditSection(new AuditSection());
    parent13.setCode("Code");
    parent13.setContinueshoppingurl("https://example.org/example");
    parent13.setCountry(new Country());
    parent13.setCurrency(new Currency());
    parent13.setCurrencyFormatNational(true);
    parent13.setDateBusinessSince("2020-03-01");
    parent13.setDefaultLanguage(new Language());
    parent13.setDomainName("Domain Name");
    parent13.setId(1);
    parent13.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent13.setInvoiceTemplate("Invoice Template");
    parent13.setLanguages(new ArrayList<>());
    parent13.setParent(new MerchantStore());
    parent13.setRetailer(true);
    parent13.setSeizeunitcode("42");
    parent13.setStoreEmailAddress("42 Main St");
    parent13.setStoreLogo("Store Logo");
    parent13.setStoreTemplate("Store Template");
    parent13.setStoreaddress("42 Main St");
    parent13.setStorecity("Storecity");
    parent13.setStorename("Storename");
    parent13.setStorephone("6625550144");
    parent13.setStorepostalcode("Storepostalcode");
    parent13.setStores(new HashSet<>());
    parent13.setStorestateprovince("Storestateprovince");
    parent13.setUseCache(true);
    parent13.setWeightunitcode("42");
    parent13.setZone(new Zone());

    Zone zone15 = new Zone();
    zone15.setCode("Code");
    zone15.setCountry(new Country());
    zone15.setDescriptons(new ArrayList<>());
    zone15.setId(1L);
    zone15.setName("Name");

    MerchantStore merchantStore16 = new MerchantStore();
    merchantStore16.setAuditSection(audit17);
    merchantStore16.setCode("Code");
    merchantStore16.setContinueshoppingurl("https://example.org/example");
    merchantStore16.setCountry(country18);
    merchantStore16.setCurrency(currency13);
    merchantStore16.setCurrencyFormatNational(true);
    merchantStore16.setDateBusinessSince("2020-03-01");
    merchantStore16.setDefaultLanguage(defaultLanguage15);
    merchantStore16.setDomainName("Domain Name");
    merchantStore16.setId(1);
    merchantStore16.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore16.setInvoiceTemplate("Invoice Template");
    merchantStore16.setLanguages(new ArrayList<>());
    merchantStore16.setParent(parent13);
    merchantStore16.setRetailer(true);
    merchantStore16.setSeizeunitcode("42");
    merchantStore16.setStoreEmailAddress("42 Main St");
    merchantStore16.setStoreLogo("Store Logo");
    merchantStore16.setStoreTemplate("Store Template");
    merchantStore16.setStoreaddress("42 Main St");
    merchantStore16.setStorecity("Storecity");
    merchantStore16.setStorename("Storename");
    merchantStore16.setStorephone("6625550144");
    merchantStore16.setStorepostalcode("Storepostalcode");
    merchantStore16.setStores(new HashSet<>());
    merchantStore16.setStorestateprovince("Storestateprovince");
    merchantStore16.setUseCache(true);
    merchantStore16.setWeightunitcode("42");
    merchantStore16.setZone(zone15);

    MerchantStore merchantStore17 = new MerchantStore();
    merchantStore17.setAuditSection(new AuditSection());
    merchantStore17.setCode("Code");
    merchantStore17.setContinueshoppingurl("https://example.org/example");
    merchantStore17.setCountry(new Country());
    merchantStore17.setCurrency(new Currency());
    merchantStore17.setCurrencyFormatNational(true);
    merchantStore17.setDateBusinessSince("2020-03-01");
    merchantStore17.setDefaultLanguage(new Language());
    merchantStore17.setDomainName("Domain Name");
    merchantStore17.setId(1);
    merchantStore17.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore17.setInvoiceTemplate("Invoice Template");
    merchantStore17.setLanguages(new ArrayList<>());
    merchantStore17.setParent(new MerchantStore());
    merchantStore17.setRetailer(true);
    merchantStore17.setSeizeunitcode("42");
    merchantStore17.setStoreEmailAddress("42 Main St");
    merchantStore17.setStoreLogo("Store Logo");
    merchantStore17.setStoreTemplate("Store Template");
    merchantStore17.setStoreaddress("42 Main St");
    merchantStore17.setStorecity("Storecity");
    merchantStore17.setStorename("Storename");
    merchantStore17.setStorephone("6625550144");
    merchantStore17.setStorepostalcode("Storepostalcode");
    merchantStore17.setStores(new HashSet<>());
    merchantStore17.setStorestateprovince("Storestateprovince");
    merchantStore17.setUseCache(true);
    merchantStore17.setWeightunitcode("42");
    merchantStore17.setZone(new Zone());

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("Code");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(merchantStore17);
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("42");
    productOption2.setReadOnly(true);

    MerchantStore merchantStore18 = new MerchantStore();
    merchantStore18.setAuditSection(new AuditSection());
    merchantStore18.setCode("Code");
    merchantStore18.setContinueshoppingurl("https://example.org/example");
    merchantStore18.setCountry(new Country());
    merchantStore18.setCurrency(new Currency());
    merchantStore18.setCurrencyFormatNational(true);
    merchantStore18.setDateBusinessSince("2020-03-01");
    merchantStore18.setDefaultLanguage(new Language());
    merchantStore18.setDomainName("Domain Name");
    merchantStore18.setId(1);
    merchantStore18.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore18.setInvoiceTemplate("Invoice Template");
    merchantStore18.setLanguages(new ArrayList<>());
    merchantStore18.setParent(new MerchantStore());
    merchantStore18.setRetailer(true);
    merchantStore18.setSeizeunitcode("42");
    merchantStore18.setStoreEmailAddress("42 Main St");
    merchantStore18.setStoreLogo("Store Logo");
    merchantStore18.setStoreTemplate("Store Template");
    merchantStore18.setStoreaddress("42 Main St");
    merchantStore18.setStorecity("Storecity");
    merchantStore18.setStorename("Storename");
    merchantStore18.setStorephone("6625550144");
    merchantStore18.setStorepostalcode("Storepostalcode");
    merchantStore18.setStores(new HashSet<>());
    merchantStore18.setStorestateprovince("Storestateprovince");
    merchantStore18.setUseCache(true);
    merchantStore18.setWeightunitcode("42");
    merchantStore18.setZone(new Zone());

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("Code");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    MockMultipartFile image2 = new MockMultipartFile("Name", (InputStream) null);
    productOptionValue2.setImage(image2);
    productOptionValue2.setMerchantStore(merchantStore18);
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit16);
    variationValue.setCode("Code");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore16);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit11);
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(true);
    productVariant.setCode("Code");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(true);
    productVariant.setId(1L);
    productVariant.setProduct(product2);
    productVariant.setProductVariantGroup(productVariantGroup);
    productVariant.setSku("Sku");
    productVariant.setSortOrder(1);
    productVariant.setVariation(variation);
    productVariant.setVariationValue(variationValue);

    ProductAvailability productAvailability = new ProductAvailability();
    productAvailability.setAuditSection(audit);
    productAvailability.setAvailable(true);
    productAvailability.setDimensions(dimensions);
    productAvailability.setId(1L);
    productAvailability.setMerchantStore(merchantStore);
    productAvailability.setOwner("Owner");
    productAvailability.setPrices(new HashSet<>());
    productAvailability.setProduct(product);
    productAvailability.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability.setProductIsAlwaysFreeShipping(true);
    productAvailability.setProductQuantity(1);
    productAvailability.setProductQuantityOrderMax(1);
    productAvailability.setProductQuantityOrderMin(1);
    productAvailability.setProductStatus(true);
    productAvailability.setProductVariant(productVariant);
    productAvailability.setRegion("us-east-2");
    productAvailability.setRegionVariant("us-east-2");
    productAvailability.setSku("Sku");
    when(productAvailabilityRepository.getById(Mockito.<Long>any()))
        .thenReturn(productAvailability);

    // Act
    Optional<ProductAvailability> actualById =
        productAvailabilityServiceImpl.getById(1L, new MerchantStore());

    // Assert
    verify(productAvailabilityRepository).getById(1L);
    assertTrue(actualById.isPresent());
    assertSame(productAvailability, actualById.get());
  }

  /**
   * Test {@link ProductAvailabilityServiceImpl#getBySku(String, int, int)} with {@code sku}, {@code
   * page}, {@code count}.
   *
   * <ul>
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link ProductAvailabilityServiceImpl#getBySku(String, int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Page ProductAvailabilityServiceImpl.getBySku(String, int, int)"})
  public void testGetBySkuWithSkuPageCount_thenReturnPageImpl() {
    // Arrange
    PageImpl<ProductAvailability> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableProductAvailabilityRepository.getBySku(
            Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);

    // Act
    Page<ProductAvailability> actualBySku = productAvailabilityServiceImpl.getBySku("Sku", 1, 3);

    // Assert
    verify(pageableProductAvailabilityRepository).getBySku(eq("Sku"), isA(Pageable.class));
    assertTrue(actualBySku instanceof PageImpl);
    assertTrue(actualBySku.toList().isEmpty());
    assertSame(pageImpl, actualBySku);
  }

  /**
   * Test {@link ProductAvailabilityServiceImpl#getBySku(String, MerchantStore, int, int)} with
   * {@code sku}, {@code store}, {@code page}, {@code count}.
   *
   * <ul>
   *   <li>Then return {@link PageImpl}.
   * </ul>
   *
   * <p>Method under test: {@link ProductAvailabilityServiceImpl#getBySku(String, MerchantStore,
   * int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Page ProductAvailabilityServiceImpl.getBySku(String, MerchantStore, int, int)"
  })
  public void testGetBySkuWithSkuStorePageCount_thenReturnPageImpl() {
    // Arrange
    PageImpl<ProductAvailability> pageImpl = new PageImpl<>(new ArrayList<>());
    when(pageableProductAvailabilityRepository.getBySku(
            Mockito.<String>any(), Mockito.<String>any(), Mockito.<Pageable>any()))
        .thenReturn(pageImpl);

    // Act
    Page<ProductAvailability> actualBySku =
        productAvailabilityServiceImpl.getBySku("Sku", new MerchantStore(), 0, 1);

    // Assert
    verify(pageableProductAvailabilityRepository)
        .getBySku(eq("Sku"), isNull(), isA(Pageable.class));
    assertTrue(actualBySku instanceof PageImpl);
    assertTrue(actualBySku.toList().isEmpty());
    assertSame(pageImpl, actualBySku);
  }

  /**
   * Test {@link ProductAvailabilityServiceImpl#getBySku(String, MerchantStore)} with {@code sku},
   * {@code store}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ProductAvailabilityServiceImpl#getBySku(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductAvailabilityServiceImpl.getBySku(String, MerchantStore)"})
  public void testGetBySkuWithSkuStore_thenReturnEmpty() {
    // Arrange
    when(productAvailabilityRepository.getBySku(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<ProductAvailability> actualBySku =
        productAvailabilityServiceImpl.getBySku("Sku", new MerchantStore());

    // Assert
    verify(productAvailabilityRepository).getBySku("Sku", null);
    assertTrue(actualBySku.isEmpty());
  }
}
