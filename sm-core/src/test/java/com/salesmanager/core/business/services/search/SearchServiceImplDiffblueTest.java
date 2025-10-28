package com.salesmanager.core.business.services.search;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.utils.CoreConfiguration;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCondition;
import com.salesmanager.core.model.catalog.product.RentalStatus;
import com.salesmanager.core.model.catalog.product.description.ProductDescription;
import com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer;
import com.salesmanager.core.model.catalog.product.type.ProductType;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import modules.commons.search.SearchModule;
import modules.commons.search.request.Document;
import modules.commons.search.request.RequestOptions;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class SearchServiceImplDiffblueTest {
  @Mock private CoreConfiguration coreConfiguration;

  @Mock private SearchModule searchModule;

  @InjectMocks private SearchServiceImpl searchServiceImpl;

  /**
   * Test {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}.
   *
   * <p>Method under test: {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SearchServiceImpl.deleteDocument(MerchantStore, Product)"})
  public void testDeleteDocument() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn("Property");
    doNothing().when(searchModule).delete(Mockito.<List<String>>any(), Mockito.<Long>any());
    MerchantStore store = mock(MerchantStore.class);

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
    language.setCode("INDEX_PRODUCTS");
    language.setId(1);
    language.setSortOrder(1);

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

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(new AuditSection());
    merchantStore.setCode("INDEX_PRODUCTS");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(new Country());
    merchantStore.setCurrency(new Currency());
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(new Language());
    merchantStore.setDomainName("INDEX_PRODUCTS");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("INDEX_PRODUCTS");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(new MerchantStore());
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode(Boolean.FALSE.toString());
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("INDEX_PRODUCTS");
    merchantStore.setStoreTemplate("INDEX_PRODUCTS");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("INDEX_PRODUCTS");
    merchantStore.setStorename("INDEX_PRODUCTS");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("INDEX_PRODUCTS");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("INDEX_PRODUCTS");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode(Boolean.FALSE.toString());
    merchantStore.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection4);
    manufacturer.setCode("INDEX_PRODUCTS");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("INDEX_PRODUCTS");
    manufacturer.setMerchantStore(merchantStore);
    manufacturer.setOrder(1);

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
    country.setIsoCode("INDEX_PRODUCTS");
    country.setName("INDEX_PRODUCTS");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("INDEX_PRODUCTS");
    currency.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("INDEX_PRODUCTS");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("INDEX_PRODUCTS");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("INDEX_PRODUCTS");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("INDEX_PRODUCTS");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode(Boolean.FALSE.toString());
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("INDEX_PRODUCTS");
    parent.setStoreTemplate("INDEX_PRODUCTS");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("INDEX_PRODUCTS");
    parent.setStorename("INDEX_PRODUCTS");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("INDEX_PRODUCTS");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("INDEX_PRODUCTS");
    parent.setUseCache(true);
    parent.setWeightunitcode(Boolean.FALSE.toString());
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("INDEX_PRODUCTS");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("INDEX_PRODUCTS");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit);
    merchantStore2.setCode("INDEX_PRODUCTS");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country);
    merchantStore2.setCurrency(currency);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage);
    merchantStore2.setDomainName("INDEX_PRODUCTS");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("INDEX_PRODUCTS");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode(Boolean.FALSE.toString());
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("INDEX_PRODUCTS");
    merchantStore2.setStoreTemplate("INDEX_PRODUCTS");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("INDEX_PRODUCTS");
    merchantStore2.setStorename("INDEX_PRODUCTS");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("INDEX_PRODUCTS");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("INDEX_PRODUCTS");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode(Boolean.FALSE.toString());
    merchantStore2.setZone(zone);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("INDEX_PRODUCTS");
    billing.setCountry(new Country());
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("INDEX_PRODUCTS");
    billing.setLongitude("INDEX_PRODUCTS");
    billing.setPostalCode("INDEX_PRODUCTS");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(new Zone());

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("INDEX_PRODUCTS");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("INDEX_PRODUCTS");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("INDEX_PRODUCTS");
    delivery.setCountry(new Country());
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("INDEX_PRODUCTS");
    delivery.setLongitude("INDEX_PRODUCTS");
    delivery.setPostalCode("INDEX_PRODUCTS");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(new Zone());

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(new AuditSection());
    merchantStore3.setCode("INDEX_PRODUCTS");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(new Country());
    merchantStore3.setCurrency(new Currency());
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(new Language());
    merchantStore3.setDomainName("INDEX_PRODUCTS");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("INDEX_PRODUCTS");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(new MerchantStore());
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode(Boolean.FALSE.toString());
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("INDEX_PRODUCTS");
    merchantStore3.setStoreTemplate("INDEX_PRODUCTS");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("INDEX_PRODUCTS");
    merchantStore3.setStorename("INDEX_PRODUCTS");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("INDEX_PRODUCTS");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("INDEX_PRODUCTS");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode(Boolean.FALSE.toString());
    merchantStore3.setZone(new Zone());

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection5);
    owner.setBilling(billing);
    owner.setCompany("INDEX_PRODUCTS");
    owner.setCredentialsResetRequest(credentialsResetRequest);
    owner.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(defaultLanguage2);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore3);
    owner.setNick("INDEX_PRODUCTS");
    owner.setPassword("iloveyou");
    owner.setProvider("INDEX_PRODUCTS");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("INDEX_PRODUCTS");
    owner.setShowCustomerStateList("INDEX_PRODUCTS");
    owner.setShowDeliveryStateList("INDEX_PRODUCTS");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("INDEX_PRODUCTS");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("INDEX_PRODUCTS");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("INDEX_PRODUCTS");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode(Boolean.FALSE.toString());
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("INDEX_PRODUCTS");
    merchantStore4.setStoreTemplate("INDEX_PRODUCTS");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("INDEX_PRODUCTS");
    merchantStore4.setStorename("INDEX_PRODUCTS");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("INDEX_PRODUCTS");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("INDEX_PRODUCTS");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode(Boolean.FALSE.toString());
    merchantStore4.setZone(new Zone());

    TaxClass taxClass = new TaxClass();
    taxClass.setCode(Boolean.FALSE.toString());
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore4);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(new AuditSection());
    merchantStore5.setCode("INDEX_PRODUCTS");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(new Country());
    merchantStore5.setCurrency(new Currency());
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(new Language());
    merchantStore5.setDomainName("INDEX_PRODUCTS");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("INDEX_PRODUCTS");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(new MerchantStore());
    merchantStore5.setRetailer(true);
    merchantStore5.setSeizeunitcode(Boolean.FALSE.toString());
    merchantStore5.setStoreEmailAddress("42 Main St");
    merchantStore5.setStoreLogo("INDEX_PRODUCTS");
    merchantStore5.setStoreTemplate("INDEX_PRODUCTS");
    merchantStore5.setStoreaddress("42 Main St");
    merchantStore5.setStorecity("INDEX_PRODUCTS");
    merchantStore5.setStorename("INDEX_PRODUCTS");
    merchantStore5.setStorephone("6625550144");
    merchantStore5.setStorepostalcode("INDEX_PRODUCTS");
    merchantStore5.setStores(new HashSet<>());
    merchantStore5.setStorestateprovince("INDEX_PRODUCTS");
    merchantStore5.setUseCache(true);
    merchantStore5.setWeightunitcode(Boolean.FALSE.toString());
    merchantStore5.setZone(new Zone());

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection6);
    type.setCode("INDEX_PRODUCTS");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore5);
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
    product.setMerchantStore(merchantStore2);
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
    product.setRefSku("INDEX_PRODUCTS");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("INDEX_PRODUCTS");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());

    ProductDescription productDescription = new ProductDescription();
    productDescription.setAuditSection(auditSection);
    productDescription.setDescription("The characteristics of someone or something");
    productDescription.setId(1L);
    productDescription.setLanguage(language);
    productDescription.setMetatagDescription("INDEX_PRODUCTS");
    productDescription.setMetatagKeywords("INDEX_PRODUCTS");
    productDescription.setMetatagTitle("Dr");
    productDescription.setName("INDEX_PRODUCTS");
    productDescription.setProduct(product);
    productDescription.setProductExternalDl("INDEX_PRODUCTS");
    productDescription.setProductHighlight("INDEX_PRODUCTS");
    productDescription.setSeUrl("https://example.org/example");
    productDescription.setTitle("Dr");

    HashSet<ProductDescription> productDescriptionSet = new HashSet<>();
    productDescriptionSet.add(productDescription);

    Product product2 = mock(Product.class);
    when(product2.getId()).thenReturn(1L);
    when(product2.getDescriptions()).thenReturn(productDescriptionSet);

    // Act
    searchServiceImpl.deleteDocument(store, product2);

    // Assert
    verify(coreConfiguration, atLeast(1)).getProperty("INDEX_PRODUCTS");
    verify(product2).getDescriptions();
    verify(product2).getId();
    verify(searchModule).delete(isA(List.class), eq(1L));
  }

  /**
   * Test {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}.
   *
   * <ul>
   *   <li>Given {@link CoreConfiguration} {@link CoreConfiguration#getProperty(String)} return
   *       {@link Boolean#FALSE} toString.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SearchServiceImpl.deleteDocument(MerchantStore, Product)"})
  public void testDeleteDocument_givenCoreConfigurationGetPropertyReturnFalseToString()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn(Boolean.FALSE.toString());

    // Act
    searchServiceImpl.deleteDocument(mock(MerchantStore.class), mock(Product.class));

    // Assert
    verify(coreConfiguration, atLeast(1)).getProperty("INDEX_PRODUCTS");
  }

  /**
   * Test {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}.
   *
   * <ul>
   *   <li>Given {@link CoreConfiguration} {@link CoreConfiguration#getProperty(String)} return
   *       {@code null}.
   *   <li>When {@link Product}.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SearchServiceImpl.deleteDocument(MerchantStore, Product)"})
  public void testDeleteDocument_givenCoreConfigurationGetPropertyReturnNull_whenProduct()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn(null);

    // Act
    searchServiceImpl.deleteDocument(mock(MerchantStore.class), mock(Product.class));

    // Assert
    verify(coreConfiguration).getProperty("INDEX_PRODUCTS");
  }

  /**
   * Test {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}.
   *
   * <ul>
   *   <li>Given {@link SearchModule} {@link SearchModule#delete(List, Long)} does nothing.
   *   <li>Then calls {@link Product#getId()}.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SearchServiceImpl.deleteDocument(MerchantStore, Product)"})
  public void testDeleteDocument_givenSearchModuleDeleteDoesNothing_thenCallsGetId()
      throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn("Property");
    doNothing().when(searchModule).delete(Mockito.<List<String>>any(), Mockito.<Long>any());
    MerchantStore store = mock(MerchantStore.class);

    Product product = mock(Product.class);
    when(product.getId()).thenReturn(1L);
    when(product.getDescriptions()).thenReturn(new HashSet<>());

    // Act
    searchServiceImpl.deleteDocument(store, product);

    // Assert
    verify(coreConfiguration, atLeast(1)).getProperty("INDEX_PRODUCTS");
    verify(product).getDescriptions();
    verify(product).getId();
    verify(searchModule).delete(isA(List.class), eq(1L));
  }

  /**
   * Test {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalStateException}.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SearchServiceImpl.deleteDocument(MerchantStore, Product)"})
  public void testDeleteDocument_thenThrowIllegalStateException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any()))
        .thenThrow(new IllegalStateException());

    // Act and Assert
    assertThrows(
        IllegalStateException.class,
        () -> searchServiceImpl.deleteDocument(mock(MerchantStore.class), mock(Product.class)));
    verify(coreConfiguration).getProperty("INDEX_PRODUCTS");
  }

  /**
   * Test {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#deleteDocument(MerchantStore, Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SearchServiceImpl.deleteDocument(MerchantStore, Product)"})
  public void testDeleteDocument_thenThrowServiceException() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn("Property");
    doThrow(new ServiceException())
        .when(searchModule)
        .delete(Mockito.<List<String>>any(), Mockito.<Long>any());
    MerchantStore store = mock(MerchantStore.class);

    Product product = mock(Product.class);
    when(product.getId()).thenReturn(1L);
    when(product.getDescriptions()).thenReturn(new HashSet<>());

    // Act and Assert
    assertThrows(ServiceException.class, () -> searchServiceImpl.deleteDocument(store, product));
    verify(coreConfiguration, atLeast(1)).getProperty("INDEX_PRODUCTS");
    verify(product).getDescriptions();
    verify(product).getId();
    verify(searchModule).delete(isA(List.class), eq(1L));
  }

  /**
   * Test {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}.
   *
   * <ul>
   *   <li>Given {@link CoreConfiguration} {@link CoreConfiguration#getProperty(String)} return
   *       {@link Boolean#FALSE} toString.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional SearchServiceImpl.getDocument(String, MerchantStore, Long)"})
  public void testGetDocument_givenCoreConfigurationGetPropertyReturnFalseToString()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn(Boolean.FALSE.toString());

    // Act
    Optional<Document> actualDocument =
        searchServiceImpl.getDocument("en", mock(MerchantStore.class), 1L);

    // Assert
    verify(coreConfiguration, atLeast(1)).getProperty("INDEX_PRODUCTS");
    assertNull(actualDocument);
  }

  /**
   * Test {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}.
   *
   * <ul>
   *   <li>Given {@link CoreConfiguration} {@link CoreConfiguration#getProperty(String)} return
   *       {@code null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional SearchServiceImpl.getDocument(String, MerchantStore, Long)"})
  public void testGetDocument_givenCoreConfigurationGetPropertyReturnNull_thenReturnNull()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn(null);

    // Act
    Optional<Document> actualDocument =
        searchServiceImpl.getDocument("en", mock(MerchantStore.class), 1L);

    // Assert
    verify(coreConfiguration).getProperty("INDEX_PRODUCTS");
    assertNull(actualDocument);
  }

  /**
   * Test {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}.
   *
   * <ul>
   *   <li>Given {@link Document} (default constructor) AddToCart is {@code true}.
   *   <li>Then return of {@link Document} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional SearchServiceImpl.getDocument(String, MerchantStore, Long)"})
  public void testGetDocument_givenDocumentAddToCartIsTrue_thenReturnOfDocument() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn("Property");

    Document document = new Document();
    document.setAddToCart(true);
    document.setAttributes(new HashMap<>());
    document.setBrand("Brand");
    document.setCategory("Category");
    document.setDescription("The characteristics of someone or something");
    document.setDocumentId("42");
    document.setId(1L);
    document.setImage("Image");
    document.setInventory(new ArrayList<>());
    document.setLanguage("en");
    document.setLink("Link");
    document.setName("Name");
    document.setReviews("Reviews");
    document.setStore("Store");
    document.setVariants(new ArrayList<>());
    Optional<Document> ofResult = Optional.of(document);
    when(searchModule.getDocument(
            Mockito.<Long>any(), Mockito.<String>any(), Mockito.<RequestOptions>any()))
        .thenReturn(ofResult);

    // Act
    Optional<Document> actualDocument =
        searchServiceImpl.getDocument("en", mock(MerchantStore.class), 1L);

    // Assert
    verify(coreConfiguration, atLeast(1)).getProperty("INDEX_PRODUCTS");
    verify(searchModule).getDocument(1L, "en", RequestOptions.DEFAULT);
    assertSame(ofResult, actualDocument);
  }

  /**
   * Test {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalStateException}.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional SearchServiceImpl.getDocument(String, MerchantStore, Long)"})
  public void testGetDocument_thenThrowIllegalStateException() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any()))
        .thenThrow(new IllegalStateException());

    // Act and Assert
    assertThrows(
        IllegalStateException.class,
        () -> searchServiceImpl.getDocument("en", mock(MerchantStore.class), 1L));
    verify(coreConfiguration).getProperty("INDEX_PRODUCTS");
  }

  /**
   * Test {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link SearchServiceImpl#getDocument(String, MerchantStore, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Optional SearchServiceImpl.getDocument(String, MerchantStore, Long)"})
  public void testGetDocument_thenThrowServiceException() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(coreConfiguration.getProperty(Mockito.<String>any())).thenReturn("Property");
    when(searchModule.getDocument(
            Mockito.<Long>any(), Mockito.<String>any(), Mockito.<RequestOptions>any()))
        .thenThrow(new ServiceException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> searchServiceImpl.getDocument("en", mock(MerchantStore.class), 1L));
    verify(coreConfiguration, atLeast(1)).getProperty("INDEX_PRODUCTS");
    verify(searchModule).getDocument(1L, "en", RequestOptions.DEFAULT);
  }
}
