package com.salesmanager.shop.mapper.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.product.variant.ProductVariantImageService;
import com.salesmanager.core.business.services.catalog.product.variant.ProductVariantService;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCondition;
import com.salesmanager.core.model.catalog.product.RentalStatus;
import com.salesmanager.core.model.catalog.product.attribute.ProductOption;
import com.salesmanager.core.model.catalog.product.attribute.ProductOptionValue;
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
import com.salesmanager.shop.model.catalog.product.product.variantGroup.PersistableProductVariantGroup;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {PersistableProductVariantGroupMapper.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class PersistableProductVariantGroupMapperDiffblueTest {
  @Autowired private PersistableProductVariantGroupMapper persistableProductVariantGroupMapper;

  @MockBean private ProductVariantImageService productVariantImageService;

  @MockBean private ProductVariantService productVariantService;

  /**
   * Test {@link PersistableProductVariantGroupMapper#convert(PersistableProductVariantGroup,
   * MerchantStore, Language)} with {@code PersistableProductVariantGroup}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductVariantGroupMapper#convert(PersistableProductVariantGroup, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductVariantGroup PersistableProductVariantGroupMapper.convert(PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductVariantGroupMerchantStoreLanguage() {
    // Arrange
    when(productVariantImageService.listByProductVariantGroup(
            Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());
    when(productVariantService.getByIds(Mockito.<List<Long>>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());

    PersistableProductVariantGroup source = new PersistableProductVariantGroup();
    source.setId(1L);
    source.setproductVariants(new ArrayList<>());
    MerchantStore store = new MerchantStore();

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
    ProductVariantGroup actualConvertResult =
        persistableProductVariantGroupMapper.convert(source, store, language);

    // Assert
    verify(productVariantImageService).listByProductVariantGroup(eq(1L), isA(MerchantStore.class));
    verify(productVariantService).getByIds(isA(List.class), isA(MerchantStore.class));
    assertEquals(1L, actualConvertResult.getId().longValue());
    assertFalse(actualConvertResult.isNew());
    assertTrue(actualConvertResult.getProductVariants().isEmpty());
  }

  /**
   * Test {@link PersistableProductVariantGroupMapper#convert(PersistableProductVariantGroup,
   * MerchantStore, Language)} with {@code PersistableProductVariantGroup}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductVariantGroupMapper#convert(PersistableProductVariantGroup, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductVariantGroup PersistableProductVariantGroupMapper.convert(PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductVariantGroupMerchantStoreLanguage2()
      throws IOException {
    // Arrange
    when(productVariantImageService.listByProductVariantGroup(
            Mockito.<Long>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());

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

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(new AuditSection());
    merchantStore.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(new Country());
    merchantStore.setCurrency(new Currency());
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(new Language());
    merchantStore.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Language cannot be null");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(new MerchantStore());
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("42");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore.setStoreTemplate("Language cannot be null");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("Storepostalcode");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("42");
    merchantStore.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection2);
    manufacturer.setCode("PersistableproductVariantGroup cannot be null");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("PersistableproductVariantGroup cannot be null");
    manufacturer.setMerchantStore(merchantStore);
    manufacturer.setOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("PersistableproductVariantGroup cannot be null");
    country.setName("PersistableproductVariantGroup cannot be null");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("PersistableproductVariantGroup cannot be null");
    currency.setSupported(true);

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(new AuditSection());
    defaultLanguage.setCode("PersistableproductVariantGroup cannot be null");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("PersistableproductVariantGroup cannot be null");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("PersistableproductVariantGroup cannot be null");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Language cannot be null");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("PersistableproductVariantGroup cannot be null");
    parent.setStoreTemplate("Language cannot be null");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("PersistableproductVariantGroup cannot be null");
    parent.setStorename("PersistableproductVariantGroup cannot be null");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("PersistableproductVariantGroup cannot be null");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("PersistableproductVariantGroup cannot be null");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit2);
    merchantStore2.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country);
    merchantStore2.setCurrency(currency);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage);
    merchantStore2.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Language cannot be null");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("42");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore2.setStoreTemplate("Language cannot be null");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore2.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("Storepostalcode");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("42");
    merchantStore2.setZone(zone);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("PersistableproductVariantGroup cannot be null");
    billing.setCountry(new Country());
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("PersistableproductVariantGroup cannot be null");
    billing.setLongitude("PersistableproductVariantGroup cannot be null");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(new Zone());

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("PersistableproductVariantGroup cannot be null");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("PersistableproductVariantGroup cannot be null");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("PersistableproductVariantGroup cannot be null");
    delivery.setCountry(new Country());
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("PersistableproductVariantGroup cannot be null");
    delivery.setLongitude("PersistableproductVariantGroup cannot be null");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(new Zone());

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(new AuditSection());
    merchantStore3.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(new Country());
    merchantStore3.setCurrency(new Currency());
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(new Language());
    merchantStore3.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Language cannot be null");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(new MerchantStore());
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("42");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore3.setStoreTemplate("Language cannot be null");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore3.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("Storepostalcode");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("42");
    merchantStore3.setZone(new Zone());

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection3);
    owner.setBilling(billing);
    owner.setCompany("PersistableproductVariantGroup cannot be null");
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
    owner.setNick("PersistableproductVariantGroup cannot be null");
    owner.setPassword("iloveyou");
    owner.setProvider("PersistableproductVariantGroup cannot be null");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("PersistableproductVariantGroup cannot be null");
    owner.setShowCustomerStateList("PersistableproductVariantGroup cannot be null");
    owner.setShowDeliveryStateList("PersistableproductVariantGroup cannot be null");

    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(new AuditSection());
    merchantStore4.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(new Country());
    merchantStore4.setCurrency(new Currency());
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(new Language());
    merchantStore4.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Language cannot be null");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(new MerchantStore());
    merchantStore4.setRetailer(true);
    merchantStore4.setSeizeunitcode("42");
    merchantStore4.setStoreEmailAddress("42 Main St");
    merchantStore4.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore4.setStoreTemplate("Language cannot be null");
    merchantStore4.setStoreaddress("42 Main St");
    merchantStore4.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore4.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore4.setStorephone("6625550144");
    merchantStore4.setStorepostalcode("Storepostalcode");
    merchantStore4.setStores(new HashSet<>());
    merchantStore4.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore4.setUseCache(true);
    merchantStore4.setWeightunitcode("42");
    merchantStore4.setZone(new Zone());

    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore4);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(new AuditSection());
    merchantStore5.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(new Country());
    merchantStore5.setCurrency(new Currency());
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(new Language());
    merchantStore5.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Language cannot be null");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(new MerchantStore());
    merchantStore5.setRetailer(true);
    merchantStore5.setSeizeunitcode("42");
    merchantStore5.setStoreEmailAddress("42 Main St");
    merchantStore5.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore5.setStoreTemplate("Language cannot be null");
    merchantStore5.setStoreaddress("42 Main St");
    merchantStore5.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore5.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore5.setStorephone("6625550144");
    merchantStore5.setStorepostalcode("Storepostalcode");
    merchantStore5.setStores(new HashSet<>());
    merchantStore5.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore5.setUseCache(true);
    merchantStore5.setWeightunitcode("42");
    merchantStore5.setZone(new Zone());

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection4);
    type.setCode("PersistableproductVariantGroup cannot be null");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore5);
    type.setVisible(true);

    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(auditSection);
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
    product.setRefSku("PersistableproductVariantGroup cannot be null");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("PersistableproductVariantGroup cannot be null");
    product.setSortOrder(1);
    product.setTaxClass(taxClass);
    product.setType(type);
    product.setVariants(new HashSet<>());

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
    country2.setIsoCode("PersistableproductVariantGroup cannot be null");
    country2.setName("PersistableproductVariantGroup cannot be null");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("PersistableproductVariantGroup cannot be null");
    currency2.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("PersistableproductVariantGroup cannot be null");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(new AuditSection());
    parent2.setCode("PersistableproductVariantGroup cannot be null");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(new Country());
    parent2.setCurrency(new Currency());
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(new Language());
    parent2.setDomainName("PersistableproductVariantGroup cannot be null");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Language cannot be null");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(new MerchantStore());
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("PersistableproductVariantGroup cannot be null");
    parent2.setStoreTemplate("Language cannot be null");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("PersistableproductVariantGroup cannot be null");
    parent2.setStorename("PersistableproductVariantGroup cannot be null");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(new Zone());

    Zone zone2 = new Zone();
    zone2.setCode("PersistableproductVariantGroup cannot be null");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("PersistableproductVariantGroup cannot be null");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(audit3);
    merchantStore6.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(country2);
    merchantStore6.setCurrency(currency2);
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(defaultLanguage3);
    merchantStore6.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Language cannot be null");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(parent2);
    merchantStore6.setRetailer(true);
    merchantStore6.setSeizeunitcode("42");
    merchantStore6.setStoreEmailAddress("42 Main St");
    merchantStore6.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore6.setStoreTemplate("Language cannot be null");
    merchantStore6.setStoreaddress("42 Main St");
    merchantStore6.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore6.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore6.setStorephone("6625550144");
    merchantStore6.setStorepostalcode("Storepostalcode");
    merchantStore6.setStores(new HashSet<>());
    merchantStore6.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore6.setUseCache(true);
    merchantStore6.setWeightunitcode("42");
    merchantStore6.setZone(zone2);

    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(merchantStore6);
    productVariantGroup.setProductVariants(new HashSet<>());

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("PersistableproductVariantGroup cannot be null");
    country3.setName("PersistableproductVariantGroup cannot be null");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("PersistableproductVariantGroup cannot be null");
    currency3.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("PersistableproductVariantGroup cannot be null");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("PersistableproductVariantGroup cannot be null");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("PersistableproductVariantGroup cannot be null");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Language cannot be null");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("PersistableproductVariantGroup cannot be null");
    parent3.setStoreTemplate("Language cannot be null");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("PersistableproductVariantGroup cannot be null");
    parent3.setStorename("PersistableproductVariantGroup cannot be null");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("PersistableproductVariantGroup cannot be null");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("PersistableproductVariantGroup cannot be null");

    MerchantStore merchantStore7 = new MerchantStore();
    merchantStore7.setAuditSection(audit5);
    merchantStore7.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore7.setContinueshoppingurl("https://example.org/example");
    merchantStore7.setCountry(country3);
    merchantStore7.setCurrency(currency3);
    merchantStore7.setCurrencyFormatNational(true);
    merchantStore7.setDateBusinessSince("2020-03-01");
    merchantStore7.setDefaultLanguage(defaultLanguage4);
    merchantStore7.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore7.setId(1);
    merchantStore7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore7.setInvoiceTemplate("Language cannot be null");
    merchantStore7.setLanguages(new ArrayList<>());
    merchantStore7.setParent(parent3);
    merchantStore7.setRetailer(true);
    merchantStore7.setSeizeunitcode("42");
    merchantStore7.setStoreEmailAddress("42 Main St");
    merchantStore7.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore7.setStoreTemplate("Language cannot be null");
    merchantStore7.setStoreaddress("42 Main St");
    merchantStore7.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore7.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore7.setStorephone("6625550144");
    merchantStore7.setStorepostalcode("Storepostalcode");
    merchantStore7.setStores(new HashSet<>());
    merchantStore7.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore7.setUseCache(true);
    merchantStore7.setWeightunitcode("42");
    merchantStore7.setZone(zone3);

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(new AuditSection());
    merchantStore8.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(new Country());
    merchantStore8.setCurrency(new Currency());
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(new Language());
    merchantStore8.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Language cannot be null");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(new MerchantStore());
    merchantStore8.setRetailer(true);
    merchantStore8.setSeizeunitcode("42");
    merchantStore8.setStoreEmailAddress("42 Main St");
    merchantStore8.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore8.setStoreTemplate("Language cannot be null");
    merchantStore8.setStoreaddress("42 Main St");
    merchantStore8.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore8.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore8.setStorephone("6625550144");
    merchantStore8.setStorepostalcode("Storepostalcode");
    merchantStore8.setStores(new HashSet<>());
    merchantStore8.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore8.setUseCache(true);
    merchantStore8.setWeightunitcode("42");
    merchantStore8.setZone(new Zone());

    ProductOption productOption = new ProductOption();
    productOption.setCode("PersistableproductVariantGroup cannot be null");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(merchantStore8);
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    MerchantStore merchantStore9 = new MerchantStore();
    merchantStore9.setAuditSection(new AuditSection());
    merchantStore9.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore9.setContinueshoppingurl("https://example.org/example");
    merchantStore9.setCountry(new Country());
    merchantStore9.setCurrency(new Currency());
    merchantStore9.setCurrencyFormatNational(true);
    merchantStore9.setDateBusinessSince("2020-03-01");
    merchantStore9.setDefaultLanguage(new Language());
    merchantStore9.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore9.setId(1);
    merchantStore9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore9.setInvoiceTemplate("Language cannot be null");
    merchantStore9.setLanguages(new ArrayList<>());
    merchantStore9.setParent(new MerchantStore());
    merchantStore9.setRetailer(true);
    merchantStore9.setSeizeunitcode("42");
    merchantStore9.setStoreEmailAddress("42 Main St");
    merchantStore9.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore9.setStoreTemplate("Language cannot be null");
    merchantStore9.setStoreaddress("42 Main St");
    merchantStore9.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore9.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore9.setStorephone("6625550144");
    merchantStore9.setStorepostalcode("Storepostalcode");
    merchantStore9.setStores(new HashSet<>());
    merchantStore9.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore9.setUseCache(true);
    merchantStore9.setWeightunitcode("42");
    merchantStore9.setZone(new Zone());

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("PersistableproductVariantGroup cannot be null");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    MockMultipartFile image =
        new MockMultipartFile("PersistableproductVariantGroup cannot be null", (InputStream) null);
    productOptionValue.setImage(image);
    productOptionValue.setMerchantStore(merchantStore9);
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(audit4);
    variation.setCode("PersistableproductVariantGroup cannot be null");
    variation.setId(1L);
    variation.setMerchantStore(merchantStore7);
    variation.setProductOption(productOption);
    variation.setProductOptionValue(productOptionValue);
    variation.setSortOrder(1);
    variation.setVariantDefault(true);

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("PersistableproductVariantGroup cannot be null");
    country4.setName("PersistableproductVariantGroup cannot be null");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("PersistableproductVariantGroup cannot be null");
    currency4.setSupported(true);

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("PersistableproductVariantGroup cannot be null");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

    MerchantStore parent4 = new MerchantStore();
    parent4.setAuditSection(new AuditSection());
    parent4.setCode("PersistableproductVariantGroup cannot be null");
    parent4.setContinueshoppingurl("https://example.org/example");
    parent4.setCountry(new Country());
    parent4.setCurrency(new Currency());
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(new Language());
    parent4.setDomainName("PersistableproductVariantGroup cannot be null");
    parent4.setId(1);
    parent4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent4.setInvoiceTemplate("Language cannot be null");
    parent4.setLanguages(new ArrayList<>());
    parent4.setParent(new MerchantStore());
    parent4.setRetailer(true);
    parent4.setSeizeunitcode("42");
    parent4.setStoreEmailAddress("42 Main St");
    parent4.setStoreLogo("PersistableproductVariantGroup cannot be null");
    parent4.setStoreTemplate("Language cannot be null");
    parent4.setStoreaddress("42 Main St");
    parent4.setStorecity("PersistableproductVariantGroup cannot be null");
    parent4.setStorename("PersistableproductVariantGroup cannot be null");
    parent4.setStorephone("6625550144");
    parent4.setStorepostalcode("Storepostalcode");
    parent4.setStores(new HashSet<>());
    parent4.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    parent4.setUseCache(true);
    parent4.setWeightunitcode("42");
    parent4.setZone(new Zone());

    Zone zone4 = new Zone();
    zone4.setCode("PersistableproductVariantGroup cannot be null");
    zone4.setCountry(new Country());
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("PersistableproductVariantGroup cannot be null");

    MerchantStore merchantStore10 = new MerchantStore();
    merchantStore10.setAuditSection(audit7);
    merchantStore10.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore10.setContinueshoppingurl("https://example.org/example");
    merchantStore10.setCountry(country4);
    merchantStore10.setCurrency(currency4);
    merchantStore10.setCurrencyFormatNational(true);
    merchantStore10.setDateBusinessSince("2020-03-01");
    merchantStore10.setDefaultLanguage(defaultLanguage5);
    merchantStore10.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore10.setId(1);
    merchantStore10.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore10.setInvoiceTemplate("Language cannot be null");
    merchantStore10.setLanguages(new ArrayList<>());
    merchantStore10.setParent(parent4);
    merchantStore10.setRetailer(true);
    merchantStore10.setSeizeunitcode("42");
    merchantStore10.setStoreEmailAddress("42 Main St");
    merchantStore10.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore10.setStoreTemplate("Language cannot be null");
    merchantStore10.setStoreaddress("42 Main St");
    merchantStore10.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore10.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore10.setStorephone("6625550144");
    merchantStore10.setStorepostalcode("Storepostalcode");
    merchantStore10.setStores(new HashSet<>());
    merchantStore10.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore10.setUseCache(true);
    merchantStore10.setWeightunitcode("42");
    merchantStore10.setZone(zone4);

    MerchantStore merchantStore11 = new MerchantStore();
    merchantStore11.setAuditSection(new AuditSection());
    merchantStore11.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore11.setContinueshoppingurl("https://example.org/example");
    merchantStore11.setCountry(new Country());
    merchantStore11.setCurrency(new Currency());
    merchantStore11.setCurrencyFormatNational(true);
    merchantStore11.setDateBusinessSince("2020-03-01");
    merchantStore11.setDefaultLanguage(new Language());
    merchantStore11.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore11.setId(1);
    merchantStore11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore11.setInvoiceTemplate("Language cannot be null");
    merchantStore11.setLanguages(new ArrayList<>());
    merchantStore11.setParent(new MerchantStore());
    merchantStore11.setRetailer(true);
    merchantStore11.setSeizeunitcode("42");
    merchantStore11.setStoreEmailAddress("42 Main St");
    merchantStore11.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore11.setStoreTemplate("Language cannot be null");
    merchantStore11.setStoreaddress("42 Main St");
    merchantStore11.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore11.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore11.setStorephone("6625550144");
    merchantStore11.setStorepostalcode("Storepostalcode");
    merchantStore11.setStores(new HashSet<>());
    merchantStore11.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore11.setUseCache(true);
    merchantStore11.setWeightunitcode("42");
    merchantStore11.setZone(new Zone());

    ProductOption productOption2 = new ProductOption();
    productOption2.setCode("PersistableproductVariantGroup cannot be null");
    productOption2.setDescriptions(new HashSet<>());
    productOption2.setDescriptionsList(new ArrayList<>());
    productOption2.setId(1L);
    productOption2.setMerchantStore(merchantStore11);
    productOption2.setProductOptionSortOrder(1);
    productOption2.setProductOptionType("42");
    productOption2.setReadOnly(true);

    MerchantStore merchantStore12 = new MerchantStore();
    merchantStore12.setAuditSection(new AuditSection());
    merchantStore12.setCode("PersistableproductVariantGroup cannot be null");
    merchantStore12.setContinueshoppingurl("https://example.org/example");
    merchantStore12.setCountry(new Country());
    merchantStore12.setCurrency(new Currency());
    merchantStore12.setCurrencyFormatNational(true);
    merchantStore12.setDateBusinessSince("2020-03-01");
    merchantStore12.setDefaultLanguage(new Language());
    merchantStore12.setDomainName("PersistableproductVariantGroup cannot be null");
    merchantStore12.setId(1);
    merchantStore12.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore12.setInvoiceTemplate("Language cannot be null");
    merchantStore12.setLanguages(new ArrayList<>());
    merchantStore12.setParent(new MerchantStore());
    merchantStore12.setRetailer(true);
    merchantStore12.setSeizeunitcode("42");
    merchantStore12.setStoreEmailAddress("42 Main St");
    merchantStore12.setStoreLogo("PersistableproductVariantGroup cannot be null");
    merchantStore12.setStoreTemplate("Language cannot be null");
    merchantStore12.setStoreaddress("42 Main St");
    merchantStore12.setStorecity("PersistableproductVariantGroup cannot be null");
    merchantStore12.setStorename("PersistableproductVariantGroup cannot be null");
    merchantStore12.setStorephone("6625550144");
    merchantStore12.setStorepostalcode("Storepostalcode");
    merchantStore12.setStores(new HashSet<>());
    merchantStore12.setStorestateprovince("PersistableproductVariantGroup cannot be null");
    merchantStore12.setUseCache(true);
    merchantStore12.setWeightunitcode("42");
    merchantStore12.setZone(new Zone());

    ProductOptionValue productOptionValue2 = new ProductOptionValue();
    productOptionValue2.setCode("PersistableproductVariantGroup cannot be null");
    productOptionValue2.setDescriptions(new HashSet<>());
    productOptionValue2.setDescriptionsList(new ArrayList<>());
    productOptionValue2.setId(1L);
    MockMultipartFile image2 =
        new MockMultipartFile("PersistableproductVariantGroup cannot be null", (InputStream) null);
    productOptionValue2.setImage(image2);
    productOptionValue2.setMerchantStore(merchantStore12);
    productOptionValue2.setProductOptionDisplayOnly(true);
    productOptionValue2.setProductOptionValueImage("42");
    productOptionValue2.setProductOptionValueSortOrder(42);

    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(audit6);
    variationValue.setCode("PersistableproductVariantGroup cannot be null");
    variationValue.setId(1L);
    variationValue.setMerchantStore(merchantStore10);
    variationValue.setProductOption(productOption2);
    variationValue.setProductOptionValue(productOptionValue2);
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);

    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit);
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(true);
    productVariant.setCode("PersistableproductVariantGroup cannot be null");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(true);
    productVariant.setId(1L);
    productVariant.setProduct(product);
    productVariant.setProductVariantGroup(productVariantGroup);
    productVariant.setSku("PersistableproductVariantGroup cannot be null");
    productVariant.setSortOrder(1);
    productVariant.setVariation(variation);
    productVariant.setVariationValue(variationValue);

    ArrayList<ProductVariant> productVariantList = new ArrayList<>();
    productVariantList.add(productVariant);
    when(productVariantService.getByIds(Mockito.<List<Long>>any(), Mockito.<MerchantStore>any()))
        .thenReturn(productVariantList);

    PersistableProductVariantGroup source = new PersistableProductVariantGroup();
    source.setId(1L);
    source.setproductVariants(new ArrayList<>());
    MerchantStore store = new MerchantStore();

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection5);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    ProductVariantGroup actualConvertResult =
        persistableProductVariantGroupMapper.convert(source, store, language);

    // Assert
    verify(productVariantImageService).listByProductVariantGroup(eq(1L), isA(MerchantStore.class));
    verify(productVariantService).getByIds(isA(List.class), isA(MerchantStore.class));
    assertEquals(productVariantGroup, actualConvertResult);
  }

  /**
   * Test {@link PersistableProductVariantGroupMapper#convert(PersistableProductVariantGroup,
   * MerchantStore, Language)} with {@code PersistableProductVariantGroup}, {@code MerchantStore},
   * {@code Language}.
   *
   * <p>Method under test: {@link
   * PersistableProductVariantGroupMapper#convert(PersistableProductVariantGroup, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductVariantGroup PersistableProductVariantGroupMapper.convert(PersistableProductVariantGroup, MerchantStore, Language)"
  })
  public void testConvertWithPersistableProductVariantGroupMerchantStoreLanguage3() {
    // Arrange
    when(productVariantService.getByIds(Mockito.<List<Long>>any(), Mockito.<MerchantStore>any()))
        .thenReturn(new ArrayList<>());

    PersistableProductVariantGroup source = new PersistableProductVariantGroup();
    source.setId(null);
    source.setproductVariants(new ArrayList<>());
    MerchantStore store = new MerchantStore();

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
    ProductVariantGroup actualConvertResult =
        persistableProductVariantGroupMapper.convert(source, store, language);

    // Assert
    verify(productVariantService).getByIds(isA(List.class), isA(MerchantStore.class));
    assertNull(actualConvertResult.getId());
    assertTrue(actualConvertResult.isNew());
    assertTrue(actualConvertResult.getProductVariants().isEmpty());
  }
}
