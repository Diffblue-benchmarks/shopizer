package com.salesmanager.core.business.services.catalog.product.price;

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
import com.salesmanager.core.business.repositories.catalog.product.price.ProductPriceRepository;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCondition;
import com.salesmanager.core.model.catalog.product.ProductDimensions;
import com.salesmanager.core.model.catalog.product.RentalStatus;
import com.salesmanager.core.model.catalog.product.attribute.ProductOption;
import com.salesmanager.core.model.catalog.product.attribute.ProductOptionValue;
import com.salesmanager.core.model.catalog.product.availability.ProductAvailability;
import com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer;
import com.salesmanager.core.model.catalog.product.price.ProductPrice;
import com.salesmanager.core.model.catalog.product.price.ProductPriceDescription;
import com.salesmanager.core.model.catalog.product.price.ProductPriceType;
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
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;
import org.springframework.web.multipart.MultipartFile;

public class ProductPriceServiceImplDiffblueTest {
  /**
   * Test {@link ProductPriceServiceImpl#addDescription(ProductPrice, ProductPriceDescription)}.
   *
   * <p>Method under test: {@link ProductPriceServiceImpl#addDescription(ProductPrice,
   * ProductPriceDescription)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductPriceServiceImpl.addDescription(ProductPrice, ProductPriceDescription)"
  })
  public void testAddDescription() throws ServiceException {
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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(new AuditSection());
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(new Country());
    merchantStore2.setCurrency(new Currency());
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(new Language());
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(new MerchantStore());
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
    merchantStore2.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection3);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore2);
    manufacturer.setOrder(1);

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

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit4);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country4);
    merchantStore3.setCurrency(currency3);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage3);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent3);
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
    merchantStore3.setZone(zone3);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(new Country());
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(new Zone());

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(new Country());
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(new Zone());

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

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection4);
    owner.setBilling(billing);
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage4);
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

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(new AuditSection());
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(new Country());
    merchantStore5.setCurrency(new Currency());
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(new Language());
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(new MerchantStore());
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
    merchantStore5.setZone(new Zone());

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore5);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(new AuditSection());
    merchantStore6.setCode("Code");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(new Country());
    merchantStore6.setCurrency(new Currency());
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(new Language());
    merchantStore6.setDomainName("Domain Name");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(new MerchantStore());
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
    merchantStore6.setZone(new Zone());

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection5);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore6);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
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

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(new AuditSection());
    manufacturer2.setCode("Code");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("Image");
    manufacturer2.setMerchantStore(new MerchantStore());
    manufacturer2.setOrder(1);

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

    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(new AuditSection());
    owner2.setBilling(new Billing());
    owner2.setCompany("Company");
    owner2.setCredentialsResetRequest(new CredentialsReset());
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(new Language());
    owner2.setDelivery(new Delivery());
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(new MerchantStore());
    owner2.setNick("Nick");
    owner2.setPassword("iloveyou");
    owner2.setProvider("Provider");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("Show Billing State List");
    owner2.setShowCustomerStateList("Show Customer State List");
    owner2.setShowDeliveryStateList("Show Delivery State List");

    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("Code");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(new MerchantStore());
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");

    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(new AuditSection());
    type2.setCode("Code");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(new MerchantStore());
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection6);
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
    product2.setMerchantStore(merchantStore7);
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

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(new AuditSection());
    merchantStore8.setCode("Code");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(new Country());
    merchantStore8.setCurrency(new Currency());
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(new Language());
    merchantStore8.setDomainName("Domain Name");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Invoice Template");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(new MerchantStore());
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
    merchantStore8.setZone(new Zone());

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore8);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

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

    ProductOption productOption = new ProductOption();
    productOption.setCode("Code");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(new MerchantStore());
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("Code");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    productOptionValue.setImage(mock(MultipartFile.class));
    productOptionValue.setMerchantStore(new MerchantStore());
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit6);
    variation.setCode("Code");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore9);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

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

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("Code");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(new MerchantStore());
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("42");
    productOption2.setReadOnly(true);

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("Code");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    productOptionValue2.setImage(mock(MultipartFile.class));
    productOptionValue2.setMerchantStore(new MerchantStore());
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit7);
    variationValue.setCode("Code");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore10);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit5);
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

    ProductPrice productPrice = new ProductPrice();
    productPrice.setCode("Code");
    productPrice.setDefaultPrice(true);
    productPrice.setDescriptions(new HashSet<>());
    productPrice.setId(1L);
    productPrice.setProductAvailability(productAvailability);
    productPrice.setProductPriceAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceSpecialStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceType(ProductPriceType.ONE_TIME);

    ProductPriceRepository productPriceRepository = mock(ProductPriceRepository.class);
    when(productPriceRepository.saveAndFlush(Mockito.<ProductPrice>any())).thenReturn(productPrice);
    ProductPriceServiceImpl productPriceServiceImpl =
        new ProductPriceServiceImpl(productPriceRepository);

    ProductPrice price = mock(ProductPrice.class);
    when(price.getDescriptions()).thenReturn(new HashSet<>());

    // Act
    productPriceServiceImpl.addDescription(price, mock(ProductPriceDescription.class));

    // Assert
    verify(price).getDescriptions();
    verify(productPriceRepository).saveAndFlush(isA(ProductPrice.class));
  }

  /**
   * Test {@link ProductPriceServiceImpl#saveOrUpdate(ProductPrice)}.
   *
   * <p>Method under test: {@link ProductPriceServiceImpl#saveOrUpdate(ProductPrice)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ProductPrice ProductPriceServiceImpl.saveOrUpdate(ProductPrice)"})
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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(new AuditSection());
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(new Country());
    merchantStore2.setCurrency(new Currency());
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(new Language());
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(new MerchantStore());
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
    merchantStore2.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection3);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore2);
    manufacturer.setOrder(1);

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

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit4);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country4);
    merchantStore3.setCurrency(currency3);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage3);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent3);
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
    merchantStore3.setZone(zone3);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(new Country());
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(new Zone());

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(new Country());
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(new Zone());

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

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection4);
    owner.setBilling(billing);
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage4);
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

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(new AuditSection());
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(new Country());
    merchantStore5.setCurrency(new Currency());
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(new Language());
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(new MerchantStore());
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
    merchantStore5.setZone(new Zone());

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore5);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(new AuditSection());
    merchantStore6.setCode("Code");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(new Country());
    merchantStore6.setCurrency(new Currency());
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(new Language());
    merchantStore6.setDomainName("Domain Name");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(new MerchantStore());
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
    merchantStore6.setZone(new Zone());

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection5);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore6);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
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

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(new AuditSection());
    manufacturer2.setCode("Code");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("Image");
    manufacturer2.setMerchantStore(new MerchantStore());
    manufacturer2.setOrder(1);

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

    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(new AuditSection());
    owner2.setBilling(new Billing());
    owner2.setCompany("Company");
    owner2.setCredentialsResetRequest(new CredentialsReset());
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(new Language());
    owner2.setDelivery(new Delivery());
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(new MerchantStore());
    owner2.setNick("Nick");
    owner2.setPassword("iloveyou");
    owner2.setProvider("Provider");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("Show Billing State List");
    owner2.setShowCustomerStateList("Show Customer State List");
    owner2.setShowDeliveryStateList("Show Delivery State List");

    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("Code");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(new MerchantStore());
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");

    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(new AuditSection());
    type2.setCode("Code");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(new MerchantStore());
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection6);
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
    product2.setMerchantStore(merchantStore7);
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

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(new AuditSection());
    merchantStore8.setCode("Code");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(new Country());
    merchantStore8.setCurrency(new Currency());
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(new Language());
    merchantStore8.setDomainName("Domain Name");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Invoice Template");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(new MerchantStore());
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
    merchantStore8.setZone(new Zone());

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore8);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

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

    ProductOption productOption = new ProductOption();
    productOption.setCode("Code");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(new MerchantStore());
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("Code");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    productOptionValue.setImage(mock(MultipartFile.class));
    productOptionValue.setMerchantStore(new MerchantStore());
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit6);
    variation.setCode("Code");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore9);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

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

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("Code");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(new MerchantStore());
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("42");
    productOption2.setReadOnly(true);

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("Code");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    productOptionValue2.setImage(mock(MultipartFile.class));
    productOptionValue2.setMerchantStore(new MerchantStore());
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit7);
    variationValue.setCode("Code");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore10);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit5);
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

    ProductPrice productPrice = new ProductPrice();
    productPrice.setCode("Code");
    productPrice.setDefaultPrice(true);
    productPrice.setDescriptions(new HashSet<>());
    productPrice.setId(1L);
    productPrice.setProductAvailability(productAvailability);
    productPrice.setProductPriceAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceSpecialStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceType(ProductPriceType.ONE_TIME);

    ProductPriceRepository productPriceRepository = mock(ProductPriceRepository.class);
    when(productPriceRepository.save(Mockito.<ProductPrice>any())).thenReturn(productPrice);

    // Act
    ProductPrice actualSaveOrUpdateResult =
        new ProductPriceServiceImpl(productPriceRepository).saveOrUpdate(mock(ProductPrice.class));

    // Assert
    verify(productPriceRepository).save(isA(ProductPrice.class));
    assertSame(productPrice, actualSaveOrUpdateResult);
  }

  /**
   * Test {@link ProductPriceServiceImpl#delete(ProductPrice)} with {@code ProductPrice}.
   *
   * <p>Method under test: {@link ProductPriceServiceImpl#delete(ProductPrice)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductPriceServiceImpl.delete(ProductPrice)"})
  public void testDeleteWithProductPrice() throws ServiceException {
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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(new AuditSection());
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(new Country());
    merchantStore2.setCurrency(new Currency());
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(new Language());
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(new MerchantStore());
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
    merchantStore2.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection3);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore2);
    manufacturer.setOrder(1);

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

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit4);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country4);
    merchantStore3.setCurrency(currency3);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage3);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent3);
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
    merchantStore3.setZone(zone3);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(new Country());
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(new Zone());

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(new Country());
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(new Zone());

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

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection4);
    owner.setBilling(billing);
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage4);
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

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(new AuditSection());
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(new Country());
    merchantStore5.setCurrency(new Currency());
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(new Language());
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(new MerchantStore());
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
    merchantStore5.setZone(new Zone());

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore5);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(new AuditSection());
    merchantStore6.setCode("Code");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(new Country());
    merchantStore6.setCurrency(new Currency());
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(new Language());
    merchantStore6.setDomainName("Domain Name");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(new MerchantStore());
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
    merchantStore6.setZone(new Zone());

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection5);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore6);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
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

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(new AuditSection());
    manufacturer2.setCode("Code");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("Image");
    manufacturer2.setMerchantStore(new MerchantStore());
    manufacturer2.setOrder(1);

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

    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(new AuditSection());
    owner2.setBilling(new Billing());
    owner2.setCompany("Company");
    owner2.setCredentialsResetRequest(new CredentialsReset());
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(new Language());
    owner2.setDelivery(new Delivery());
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(new MerchantStore());
    owner2.setNick("Nick");
    owner2.setPassword("iloveyou");
    owner2.setProvider("Provider");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("Show Billing State List");
    owner2.setShowCustomerStateList("Show Customer State List");
    owner2.setShowDeliveryStateList("Show Delivery State List");

    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("Code");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(new MerchantStore());
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");

    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(new AuditSection());
    type2.setCode("Code");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(new MerchantStore());
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection6);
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
    product2.setMerchantStore(merchantStore7);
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

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(new AuditSection());
    merchantStore8.setCode("Code");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(new Country());
    merchantStore8.setCurrency(new Currency());
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(new Language());
    merchantStore8.setDomainName("Domain Name");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Invoice Template");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(new MerchantStore());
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
    merchantStore8.setZone(new Zone());

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore8);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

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

    ProductOption productOption = new ProductOption();
    productOption.setCode("Code");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(new MerchantStore());
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("Code");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    productOptionValue.setImage(mock(MultipartFile.class));
    productOptionValue.setMerchantStore(new MerchantStore());
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit6);
    variation.setCode("Code");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore9);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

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

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("Code");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(new MerchantStore());
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("42");
    productOption2.setReadOnly(true);

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("Code");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    productOptionValue2.setImage(mock(MultipartFile.class));
    productOptionValue2.setMerchantStore(new MerchantStore());
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit7);
    variationValue.setCode("Code");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore10);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit5);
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

    ProductPrice productPrice = new ProductPrice();
    productPrice.setCode("Code");
    productPrice.setDefaultPrice(true);
    productPrice.setDescriptions(new HashSet<>());
    productPrice.setId(1L);
    productPrice.setProductAvailability(productAvailability);
    productPrice.setProductPriceAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceSpecialStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceType(ProductPriceType.ONE_TIME);

    ProductPriceRepository productPriceRepository = mock(ProductPriceRepository.class);
    when(productPriceRepository.getOne(Mockito.<Long>any())).thenReturn(productPrice);
    doNothing().when(productPriceRepository).delete(Mockito.<ProductPrice>any());
    ProductPriceServiceImpl productPriceServiceImpl =
        new ProductPriceServiceImpl(productPriceRepository);

    ProductPrice price = mock(ProductPrice.class);
    when(price.getId()).thenReturn(1L);

    // Act
    productPriceServiceImpl.delete(price);

    // Assert
    verify(price).getId();
    verify(productPriceRepository).getOne(1L);
    verify(productPriceRepository).delete(isA(ProductPrice.class));
  }

  /**
   * Test {@link ProductPriceServiceImpl#findByProductSku(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ProductPriceServiceImpl#findByProductSku(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductPriceServiceImpl.findByProductSku(String, MerchantStore)"})
  public void testFindByProductSku() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductPriceRepository productPriceRepository = mock(ProductPriceRepository.class);
    when(productPriceRepository.findByProduct(Mockito.<String>any(), Mockito.<String>any()))
        .thenReturn(new ArrayList<>());
    ProductPriceServiceImpl productPriceServiceImpl =
        new ProductPriceServiceImpl(productPriceRepository);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    List<ProductPrice> actualFindByProductSkuResult =
        productPriceServiceImpl.findByProductSku("Sku", store);

    // Assert
    verify(productPriceRepository).findByProduct("Sku", "Code");
    verify(store).getCode();
    assertTrue(actualFindByProductSkuResult.isEmpty());
  }

  /**
   * Test {@link ProductPriceServiceImpl#findById(Long, String, MerchantStore)}.
   *
   * <p>Method under test: {@link ProductPriceServiceImpl#findById(Long, String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ProductPrice ProductPriceServiceImpl.findById(Long, String, MerchantStore)"})
  public void testFindById() {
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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(new AuditSection());
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(new Country());
    merchantStore2.setCurrency(new Currency());
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(new Language());
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(new MerchantStore());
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
    merchantStore2.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection3);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore2);
    manufacturer.setOrder(1);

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

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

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

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit4);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country4);
    merchantStore3.setCurrency(currency3);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage3);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent3);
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
    merchantStore3.setZone(zone3);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(new Country());
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(new Zone());

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(new Country());
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(new Zone());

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

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection4);
    owner.setBilling(billing);
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage4);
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

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(new AuditSection());
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(new Country());
    merchantStore5.setCurrency(new Currency());
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(new Language());
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(new MerchantStore());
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
    merchantStore5.setZone(new Zone());

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore5);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(new AuditSection());
    merchantStore6.setCode("Code");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(new Country());
    merchantStore6.setCurrency(new Currency());
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(new Language());
    merchantStore6.setDomainName("Domain Name");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(new MerchantStore());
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
    merchantStore6.setZone(new Zone());

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection5);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore6);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection2);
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

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(new AuditSection());
    manufacturer2.setCode("Code");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("Image");
    manufacturer2.setMerchantStore(new MerchantStore());
    manufacturer2.setOrder(1);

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

    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(new AuditSection());
    owner2.setBilling(new Billing());
    owner2.setCompany("Company");
    owner2.setCredentialsResetRequest(new CredentialsReset());
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(new Language());
    owner2.setDelivery(new Delivery());
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(new MerchantStore());
    owner2.setNick("Nick");
    owner2.setPassword("iloveyou");
    owner2.setProvider("Provider");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("Show Billing State List");
    owner2.setShowCustomerStateList("Show Customer State List");
    owner2.setShowDeliveryStateList("Show Delivery State List");

    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("Code");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(new MerchantStore());
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");

    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(new AuditSection());
    type2.setCode("Code");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(new MerchantStore());
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection6);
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
    product2.setMerchantStore(merchantStore7);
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

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(new AuditSection());
    merchantStore8.setCode("Code");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(new Country());
    merchantStore8.setCurrency(new Currency());
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(new Language());
    merchantStore8.setDomainName("Domain Name");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Invoice Template");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(new MerchantStore());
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
    merchantStore8.setZone(new Zone());

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore8);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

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

    ProductOption productOption = new ProductOption();
    productOption.setCode("Code");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(new MerchantStore());
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("Code");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    productOptionValue.setImage(mock(MultipartFile.class));
    productOptionValue.setMerchantStore(new MerchantStore());
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit6);
    variation.setCode("Code");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore9);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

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

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("Code");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(new MerchantStore());
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("42");
    productOption2.setReadOnly(true);

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("Code");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    productOptionValue2.setImage(mock(MultipartFile.class));
    productOptionValue2.setMerchantStore(new MerchantStore());
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit7);
    variationValue.setCode("Code");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore10);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit5);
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

    ProductPrice productPrice = new ProductPrice();
    productPrice.setCode("Code");
    productPrice.setDefaultPrice(true);
    productPrice.setDescriptions(new HashSet<>());
    productPrice.setId(1L);
    productPrice.setProductAvailability(productAvailability);
    productPrice.setProductPriceAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialAmount(new BigDecimal("2.3"));
    productPrice.setProductPriceSpecialEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceSpecialStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productPrice.setProductPriceType(ProductPriceType.ONE_TIME);

    ProductPriceRepository productPriceRepository = mock(ProductPriceRepository.class);
    when(productPriceRepository.findByProduct(
            Mockito.<String>any(), Mockito.<Long>any(), Mockito.<String>any()))
        .thenReturn(productPrice);
    ProductPriceServiceImpl productPriceServiceImpl =
        new ProductPriceServiceImpl(productPriceRepository);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    ProductPrice actualFindByIdResult = productPriceServiceImpl.findById(1L, "Sku", store);

    // Assert
    verify(productPriceRepository).findByProduct("Sku", 1L, "Code");
    verify(store).getCode();
    assertSame(productPrice, actualFindByIdResult);
  }

  /**
   * Test {@link ProductPriceServiceImpl#findByInventoryId(Long, String, MerchantStore)}.
   *
   * <p>Method under test: {@link ProductPriceServiceImpl#findByInventoryId(Long, String,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductPriceServiceImpl.findByInventoryId(Long, String, MerchantStore)"})
  public void testFindByInventoryId() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductPriceRepository productPriceRepository = mock(ProductPriceRepository.class);
    when(productPriceRepository.findByProductInventoty(
            Mockito.<String>any(), Mockito.<Long>any(), Mockito.<String>any()))
        .thenReturn(new ArrayList<>());
    ProductPriceServiceImpl productPriceServiceImpl =
        new ProductPriceServiceImpl(productPriceRepository);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getCode()).thenReturn("Code");

    // Act
    List<ProductPrice> actualFindByInventoryIdResult =
        productPriceServiceImpl.findByInventoryId(1L, "Sku", store);

    // Assert
    verify(productPriceRepository).findByProductInventoty("Sku", 1L, "Code");
    verify(store).getCode();
    assertTrue(actualFindByInventoryIdResult.isEmpty());
  }
}
