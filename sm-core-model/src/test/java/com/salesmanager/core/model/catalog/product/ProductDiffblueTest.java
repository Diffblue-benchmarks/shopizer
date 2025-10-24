package com.salesmanager.core.model.catalog.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.attribute.ProductAttribute;
import com.salesmanager.core.model.catalog.product.availability.ProductAvailability;
import com.salesmanager.core.model.catalog.product.description.ProductDescription;
import com.salesmanager.core.model.catalog.product.image.ProductImage;
import com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer;
import com.salesmanager.core.model.catalog.product.relationship.ProductRelationship;
import com.salesmanager.core.model.catalog.product.type.ProductType;
import com.salesmanager.core.model.catalog.product.variant.ProductVariant;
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
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductDiffblueTest {
  /**
   * Test new {@link Product} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link Product}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Product.<init>()"})
  public void testNewProduct() {
    // Arrange and Act
    Product actualProduct = new Product();

    // Assert
    assertNull(actualProduct.getCondition());
    assertNull(actualProduct.getRentalStatus());
    assertNull(actualProduct.getProductDescription());
    assertNull(actualProduct.getProductImage());
    assertNull(actualProduct.getManufacturer());
    assertNull(actualProduct.getType());
    assertNull(actualProduct.getOwner());
    assertNull(actualProduct.getMerchantStore());
    assertNull(actualProduct.getTaxClass());
    assertNull(actualProduct.getProductOrdered());
    assertNull(actualProduct.getProductReviewCount());
    assertNull(actualProduct.getRentalDuration());
    assertNull(actualProduct.getRentalPeriod());
    assertNull(actualProduct.getId());
    assertNull(actualProduct.getRefSku());
    assertNull(actualProduct.getSku());
    assertNull(actualProduct.getProductHeight());
    assertNull(actualProduct.getProductLength());
    assertNull(actualProduct.getProductReviewAvg());
    assertNull(actualProduct.getProductWeight());
    assertNull(actualProduct.getProductWidth());
    assertEquals(0, actualProduct.getSortOrder().intValue());
    assertFalse(actualProduct.getProductIsFree());
    assertFalse(actualProduct.getProductVirtual());
    assertFalse(actualProduct.isPreOrder());
    assertFalse(actualProduct.isProductShipeable());
    assertFalse(actualProduct.isProductVirtual());
    assertTrue(actualProduct.isAvailable());
    assertTrue(actualProduct.isNew());
    assertTrue(actualProduct.getAttributes().isEmpty());
    assertTrue(actualProduct.getAvailabilities().isEmpty());
    assertTrue(actualProduct.getCategories().isEmpty());
    assertTrue(actualProduct.getDescriptions().isEmpty());
    assertTrue(actualProduct.getImages().isEmpty());
    assertTrue(actualProduct.getRelationships().isEmpty());
    assertTrue(actualProduct.getVariants().isEmpty());
  }

  /**
   * Test new {@link Product} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link Product}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Product.<init>()"})
  public void testNewProduct2() {
    // Arrange and Act
    Product actualProduct = new Product();

    // Assert
    assertNull(actualProduct.getCondition());
    assertNull(actualProduct.getRentalStatus());
    assertNull(actualProduct.getProductDescription());
    assertNull(actualProduct.getProductImage());
    assertNull(actualProduct.getManufacturer());
    assertNull(actualProduct.getType());
    assertNull(actualProduct.getOwner());
    assertNull(actualProduct.getMerchantStore());
    assertNull(actualProduct.getTaxClass());
    assertNull(actualProduct.getProductOrdered());
    assertNull(actualProduct.getProductReviewCount());
    assertNull(actualProduct.getRentalDuration());
    assertNull(actualProduct.getRentalPeriod());
    assertNull(actualProduct.getId());
    assertNull(actualProduct.getRefSku());
    assertNull(actualProduct.getSku());
    assertNull(actualProduct.getProductHeight());
    assertNull(actualProduct.getProductLength());
    assertNull(actualProduct.getProductReviewAvg());
    assertNull(actualProduct.getProductWeight());
    assertNull(actualProduct.getProductWidth());
    assertEquals(0, actualProduct.getSortOrder().intValue());
    assertFalse(actualProduct.getProductIsFree());
    assertFalse(actualProduct.getProductVirtual());
    assertFalse(actualProduct.isPreOrder());
    assertFalse(actualProduct.isProductShipeable());
    assertFalse(actualProduct.isProductVirtual());
    assertTrue(actualProduct.isAvailable());
    assertTrue(actualProduct.isNew());
    assertTrue(actualProduct.getAttributes().isEmpty());
    assertTrue(actualProduct.getAvailabilities().isEmpty());
    assertTrue(actualProduct.getCategories().isEmpty());
    assertTrue(actualProduct.getDescriptions().isEmpty());
    assertTrue(actualProduct.getImages().isEmpty());
    assertTrue(actualProduct.getRelationships().isEmpty());
    assertTrue(actualProduct.getVariants().isEmpty());
  }

  /**
   * Test {@link Product#getId()}.
   *
   * <p>Method under test: {@link Product#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long Product.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new Product().getId());
  }

  /**
   * Test {@link Product#getId()}.
   *
   * <p>Method under test: {@link Product#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long Product.getId()"})
  public void testGetId2() {
    // Arrange, Act and Assert
    assertNull(new Product().getId());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Product#setAttributes(Set)}
   *   <li>{@link Product#setAuditSection(AuditSection)}
   *   <li>{@link Product#setAvailabilities(Set)}
   *   <li>{@link Product#setAvailable(boolean)}
   *   <li>{@link Product#setCategories(Set)}
   *   <li>{@link Product#setCondition(ProductCondition)}
   *   <li>{@link Product#setDateAvailable(Date)}
   *   <li>{@link Product#setDescriptions(Set)}
   *   <li>{@link Product#setId(Long)}
   *   <li>{@link Product#setImages(Set)}
   *   <li>{@link Product#setManufacturer(Manufacturer)}
   *   <li>{@link Product#setMerchantStore(MerchantStore)}
   *   <li>{@link Product#setOwner(Customer)}
   *   <li>{@link Product#setPreOrder(boolean)}
   *   <li>{@link Product#setProductHeight(BigDecimal)}
   *   <li>{@link Product#setProductIsFree(boolean)}
   *   <li>{@link Product#setProductLength(BigDecimal)}
   *   <li>{@link Product#setProductOrdered(Integer)}
   *   <li>{@link Product#setProductReviewAvg(BigDecimal)}
   *   <li>{@link Product#setProductReviewCount(Integer)}
   *   <li>{@link Product#setProductShipeable(boolean)}
   *   <li>{@link Product#setProductVirtual(boolean)}
   *   <li>{@link Product#setProductWeight(BigDecimal)}
   *   <li>{@link Product#setProductWidth(BigDecimal)}
   *   <li>{@link Product#setRefSku(String)}
   *   <li>{@link Product#setRelationships(Set)}
   *   <li>{@link Product#setRentalDuration(Integer)}
   *   <li>{@link Product#setRentalPeriod(Integer)}
   *   <li>{@link Product#setRentalStatus(RentalStatus)}
   *   <li>{@link Product#setSku(String)}
   *   <li>{@link Product#setSortOrder(Integer)}
   *   <li>{@link Product#setTaxClass(TaxClass)}
   *   <li>{@link Product#setType(ProductType)}
   *   <li>{@link Product#setVariants(Set)}
   *   <li>{@link Product#getAttributes()}
   *   <li>{@link Product#getAuditSection()}
   *   <li>{@link Product#getAvailabilities()}
   *   <li>{@link Product#getCategories()}
   *   <li>{@link Product#getCondition()}
   *   <li>{@link Product#getDateAvailable()}
   *   <li>{@link Product#getDescriptions()}
   *   <li>{@link Product#getImages()}
   *   <li>{@link Product#getManufacturer()}
   *   <li>{@link Product#getMerchantStore()}
   *   <li>{@link Product#getOwner()}
   *   <li>{@link Product#getProductHeight()}
   *   <li>{@link Product#getProductIsFree()}
   *   <li>{@link Product#getProductLength()}
   *   <li>{@link Product#getProductOrdered()}
   *   <li>{@link Product#getProductReviewAvg()}
   *   <li>{@link Product#getProductReviewCount()}
   *   <li>{@link Product#getProductVirtual()}
   *   <li>{@link Product#getProductWeight()}
   *   <li>{@link Product#getProductWidth()}
   *   <li>{@link Product#getRefSku()}
   *   <li>{@link Product#getRelationships()}
   *   <li>{@link Product#getRentalDuration()}
   *   <li>{@link Product#getRentalPeriod()}
   *   <li>{@link Product#getRentalStatus()}
   *   <li>{@link Product#getSku()}
   *   <li>{@link Product#getSortOrder()}
   *   <li>{@link Product#getTaxClass()}
   *   <li>{@link Product#getType()}
   *   <li>{@link Product#getVariants()}
   *   <li>{@link Product#isAvailable()}
   *   <li>{@link Product#isPreOrder()}
   *   <li>{@link Product#isProductShipeable()}
   *   <li>{@link Product#isProductVirtual()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Set Product.getAttributes()",
    "AuditSection Product.getAuditSection()",
    "Set Product.getAvailabilities()",
    "Set Product.getCategories()",
    "ProductCondition Product.getCondition()",
    "Date Product.getDateAvailable()",
    "Set Product.getDescriptions()",
    "Set Product.getImages()",
    "Manufacturer Product.getManufacturer()",
    "MerchantStore Product.getMerchantStore()",
    "Customer Product.getOwner()",
    "BigDecimal Product.getProductHeight()",
    "boolean Product.getProductIsFree()",
    "BigDecimal Product.getProductLength()",
    "Integer Product.getProductOrdered()",
    "BigDecimal Product.getProductReviewAvg()",
    "Integer Product.getProductReviewCount()",
    "boolean Product.getProductVirtual()",
    "BigDecimal Product.getProductWeight()",
    "BigDecimal Product.getProductWidth()",
    "String Product.getRefSku()",
    "Set Product.getRelationships()",
    "Integer Product.getRentalDuration()",
    "Integer Product.getRentalPeriod()",
    "RentalStatus Product.getRentalStatus()",
    "String Product.getSku()",
    "Integer Product.getSortOrder()",
    "TaxClass Product.getTaxClass()",
    "ProductType Product.getType()",
    "Set Product.getVariants()",
    "boolean Product.isAvailable()",
    "boolean Product.isPreOrder()",
    "boolean Product.isProductShipeable()",
    "boolean Product.isProductVirtual()",
    "void Product.setAttributes(Set)",
    "void Product.setAuditSection(AuditSection)",
    "void Product.setAvailabilities(Set)",
    "void Product.setAvailable(boolean)",
    "void Product.setCategories(Set)",
    "void Product.setCondition(ProductCondition)",
    "void Product.setDateAvailable(Date)",
    "void Product.setDescriptions(Set)",
    "void Product.setId(Long)",
    "void Product.setImages(Set)",
    "void Product.setManufacturer(Manufacturer)",
    "void Product.setMerchantStore(MerchantStore)",
    "void Product.setOwner(Customer)",
    "void Product.setPreOrder(boolean)",
    "void Product.setProductHeight(BigDecimal)",
    "void Product.setProductIsFree(boolean)",
    "void Product.setProductLength(BigDecimal)",
    "void Product.setProductOrdered(Integer)",
    "void Product.setProductReviewAvg(BigDecimal)",
    "void Product.setProductReviewCount(Integer)",
    "void Product.setProductShipeable(boolean)",
    "void Product.setProductVirtual(boolean)",
    "void Product.setProductWeight(BigDecimal)",
    "void Product.setProductWidth(BigDecimal)",
    "void Product.setRefSku(String)",
    "void Product.setRelationships(Set)",
    "void Product.setRentalDuration(Integer)",
    "void Product.setRentalPeriod(Integer)",
    "void Product.setRentalStatus(RentalStatus)",
    "void Product.setSku(String)",
    "void Product.setSortOrder(Integer)",
    "void Product.setTaxClass(TaxClass)",
    "void Product.setType(ProductType)",
    "void Product.setVariants(Set)"
  })
  public void testGettersAndSetters() {
    // Arrange
    Product product = new Product();
    HashSet<ProductAttribute> attributes = new HashSet<>();

    // Act
    product.setAttributes(attributes);
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");
    product.setAuditSection(auditSection);
    HashSet<ProductAvailability> availabilities = new HashSet<>();
    product.setAvailabilities(availabilities);
    product.setAvailable(true);
    HashSet<com.salesmanager.core.model.catalog.category.Category> categories = new HashSet<>();
    product.setCategories(categories);
    product.setCondition(ProductCondition.NEW);
    Date dateAvailable =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    product.setDateAvailable(dateAvailable);
    HashSet<ProductDescription> descriptions = new HashSet<>();
    product.setDescriptions(descriptions);
    product.setId(1L);
    HashSet<ProductImage> images = new HashSet<>();
    product.setImages(images);
    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");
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
    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection2);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore);
    manufacturer.setOrder(1);
    product.setManufacturer(manufacturer);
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
    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");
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
    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);
    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");
    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(auditSection5);
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);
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
    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);
    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);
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
    parent4.setCountry(country6);
    parent4.setCurrency(currency5);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage5);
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
    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(audit4);
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(country5);
    parent5.setCurrency(currency4);
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(defaultLanguage4);
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(parent4);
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
    parent5.setZone(zone4);
    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");
    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(geoZone4);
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
    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit3);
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
    merchantStore2.setParent(parent5);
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
    merchantStore2.setZone(zone5);
    product.setMerchantStore(merchantStore2);
    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");
    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");
    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(geoZone5);
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());
    Country country10 = new Country();
    country10.setDescriptions(new HashSet<>());
    country10.setGeoZone(new GeoZone());
    country10.setId(1);
    country10.setIsoCode("Iso Code");
    country10.setName("Name");
    country10.setSupported(true);
    country10.setZones(new HashSet<>());
    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(country10);
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");
    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country9);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone6);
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
    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(auditSection7);
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);
    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");
    Country country11 = new Country();
    country11.setDescriptions(new HashSet<>());
    country11.setGeoZone(geoZone6);
    country11.setId(1);
    country11.setIsoCode("Iso Code");
    country11.setName("Name");
    country11.setSupported(true);
    country11.setZones(new HashSet<>());
    Country country12 = new Country();
    country12.setDescriptions(new HashSet<>());
    country12.setGeoZone(new GeoZone());
    country12.setId(1);
    country12.setIsoCode("Iso Code");
    country12.setName("Name");
    country12.setSupported(true);
    country12.setZones(new HashSet<>());
    Zone zone7 = new Zone();
    zone7.setCode("Code");
    zone7.setCountry(country12);
    zone7.setDescriptons(new ArrayList<>());
    zone7.setId(1L);
    zone7.setName("Name");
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
    delivery.setZone(zone7);
    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");
    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");
    Country country13 = new Country();
    country13.setDescriptions(new HashSet<>());
    country13.setGeoZone(geoZone7);
    country13.setId(1);
    country13.setIsoCode("Iso Code");
    country13.setName("Name");
    country13.setSupported(true);
    country13.setZones(new HashSet<>());
    Currency currency6 = new Currency();
    currency6.setId(1L);
    currency6.setName("Name");
    currency6.setSupported(true);
    AuditSection auditSection8 = new AuditSection();
    auditSection8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setModifiedBy("JaneDoe");
    Language defaultLanguage7 = new Language();
    defaultLanguage7.setAuditSection(auditSection8);
    defaultLanguage7.setCode("Code");
    defaultLanguage7.setId(1);
    defaultLanguage7.setSortOrder(1);
    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");
    Country country14 = new Country();
    country14.setDescriptions(new HashSet<>());
    country14.setGeoZone(new GeoZone());
    country14.setId(1);
    country14.setIsoCode("Iso Code");
    country14.setName("Name");
    country14.setSupported(true);
    country14.setZones(new HashSet<>());
    Currency currency7 = new Currency();
    currency7.setId(1L);
    currency7.setName("Name");
    currency7.setSupported(true);
    Language defaultLanguage8 = new Language();
    defaultLanguage8.setAuditSection(new AuditSection());
    defaultLanguage8.setCode("Code");
    defaultLanguage8.setId(1);
    defaultLanguage8.setSortOrder(1);
    MerchantStore parent6 = new MerchantStore();
    parent6.setAuditSection(new AuditSection());
    parent6.setCode("Code");
    parent6.setContinueshoppingurl("https://example.org/example");
    parent6.setCountry(new Country());
    parent6.setCurrency(new Currency());
    parent6.setCurrencyFormatNational(true);
    parent6.setDateBusinessSince("2020-03-01");
    parent6.setDefaultLanguage(new Language());
    parent6.setDomainName("Domain Name");
    parent6.setId(1);
    parent6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent6.setInvoiceTemplate("Invoice Template");
    parent6.setLanguages(new ArrayList<>());
    parent6.setParent(new MerchantStore());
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
    parent6.setZone(new Zone());
    Zone zone8 = new Zone();
    zone8.setCode("Code");
    zone8.setCountry(new Country());
    zone8.setDescriptons(new ArrayList<>());
    zone8.setId(1L);
    zone8.setName("Name");
    MerchantStore parent7 = new MerchantStore();
    parent7.setAuditSection(audit7);
    parent7.setCode("Code");
    parent7.setContinueshoppingurl("https://example.org/example");
    parent7.setCountry(country14);
    parent7.setCurrency(currency7);
    parent7.setCurrencyFormatNational(true);
    parent7.setDateBusinessSince("2020-03-01");
    parent7.setDefaultLanguage(defaultLanguage8);
    parent7.setDomainName("Domain Name");
    parent7.setId(1);
    parent7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent7.setInvoiceTemplate("Invoice Template");
    parent7.setLanguages(new ArrayList<>());
    parent7.setParent(parent6);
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
    parent7.setZone(zone8);
    Country country15 = new Country();
    country15.setDescriptions(new HashSet<>());
    country15.setGeoZone(new GeoZone());
    country15.setId(1);
    country15.setIsoCode("Iso Code");
    country15.setName("Name");
    country15.setSupported(true);
    country15.setZones(new HashSet<>());
    Zone zone9 = new Zone();
    zone9.setCode("Code");
    zone9.setCountry(country15);
    zone9.setDescriptons(new ArrayList<>());
    zone9.setId(1L);
    zone9.setName("Name");
    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country13);
    merchantStore3.setCurrency(currency6);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage7);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent7);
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
    merchantStore3.setZone(zone9);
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
    owner.setDefaultLanguage(defaultLanguage6);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore3);
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");
    product.setOwner(owner);
    product.setPreOrder(true);
    BigDecimal productHeight = new BigDecimal("2.3");
    product.setProductHeight(productHeight);
    product.setProductIsFree(true);
    BigDecimal productLength = new BigDecimal("2.3");
    product.setProductLength(productLength);
    product.setProductOrdered(1);
    BigDecimal productReviewAvg = new BigDecimal("2.3");
    product.setProductReviewAvg(productReviewAvg);
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    BigDecimal productWeight = new BigDecimal("2.3");
    product.setProductWeight(productWeight);
    BigDecimal productWidth = new BigDecimal("2.3");
    product.setProductWidth(productWidth);
    product.setRefSku("Ref Sku");
    HashSet<ProductRelationship> relationships = new HashSet<>();
    product.setRelationships(relationships);
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("Sku");
    product.setSortOrder(1);
    AuditSection audit8 = new AuditSection();
    audit8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setModifiedBy("JaneDoe");
    GeoZone geoZone8 = new GeoZone();
    geoZone8.setCode("Code");
    geoZone8.setCountries(new ArrayList<>());
    geoZone8.setDescriptions(new ArrayList<>());
    geoZone8.setId(1L);
    geoZone8.setName("Name");
    Country country16 = new Country();
    country16.setDescriptions(new HashSet<>());
    country16.setGeoZone(geoZone8);
    country16.setId(1);
    country16.setIsoCode("Iso Code");
    country16.setName("Name");
    country16.setSupported(true);
    country16.setZones(new HashSet<>());
    Currency currency8 = new Currency();
    currency8.setId(1L);
    currency8.setName("Name");
    currency8.setSupported(true);
    AuditSection auditSection9 = new AuditSection();
    auditSection9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setModifiedBy("JaneDoe");
    Language defaultLanguage9 = new Language();
    defaultLanguage9.setAuditSection(auditSection9);
    defaultLanguage9.setCode("Code");
    defaultLanguage9.setId(1);
    defaultLanguage9.setSortOrder(1);
    AuditSection audit9 = new AuditSection();
    audit9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setModifiedBy("JaneDoe");
    Country country17 = new Country();
    country17.setDescriptions(new HashSet<>());
    country17.setGeoZone(new GeoZone());
    country17.setId(1);
    country17.setIsoCode("Iso Code");
    country17.setName("Name");
    country17.setSupported(true);
    country17.setZones(new HashSet<>());
    Currency currency9 = new Currency();
    currency9.setId(1L);
    currency9.setName("Name");
    currency9.setSupported(true);
    Language defaultLanguage10 = new Language();
    defaultLanguage10.setAuditSection(new AuditSection());
    defaultLanguage10.setCode("Code");
    defaultLanguage10.setId(1);
    defaultLanguage10.setSortOrder(1);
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
    MerchantStore parent9 = new MerchantStore();
    parent9.setAuditSection(audit9);
    parent9.setCode("Code");
    parent9.setContinueshoppingurl("https://example.org/example");
    parent9.setCountry(country17);
    parent9.setCurrency(currency9);
    parent9.setCurrencyFormatNational(true);
    parent9.setDateBusinessSince("2020-03-01");
    parent9.setDefaultLanguage(defaultLanguage10);
    parent9.setDomainName("Domain Name");
    parent9.setId(1);
    parent9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent9.setInvoiceTemplate("Invoice Template");
    parent9.setLanguages(new ArrayList<>());
    parent9.setParent(parent8);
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
    parent9.setZone(zone10);
    Country country18 = new Country();
    country18.setDescriptions(new HashSet<>());
    country18.setGeoZone(new GeoZone());
    country18.setId(1);
    country18.setIsoCode("Iso Code");
    country18.setName("Name");
    country18.setSupported(true);
    country18.setZones(new HashSet<>());
    Zone zone11 = new Zone();
    zone11.setCode("Code");
    zone11.setCountry(country18);
    zone11.setDescriptons(new ArrayList<>());
    zone11.setId(1L);
    zone11.setName("Name");
    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(audit8);
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(country16);
    merchantStore4.setCurrency(currency8);
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(defaultLanguage9);
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(parent9);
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
    merchantStore4.setZone(zone11);
    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore4);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");
    product.setTaxClass(taxClass);
    AuditSection auditSection10 = new AuditSection();
    auditSection10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setModifiedBy("JaneDoe");
    AuditSection audit10 = new AuditSection();
    audit10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setModifiedBy("JaneDoe");
    GeoZone geoZone9 = new GeoZone();
    geoZone9.setCode("Code");
    geoZone9.setCountries(new ArrayList<>());
    geoZone9.setDescriptions(new ArrayList<>());
    geoZone9.setId(1L);
    geoZone9.setName("Name");
    Country country19 = new Country();
    country19.setDescriptions(new HashSet<>());
    country19.setGeoZone(geoZone9);
    country19.setId(1);
    country19.setIsoCode("Iso Code");
    country19.setName("Name");
    country19.setSupported(true);
    country19.setZones(new HashSet<>());
    Currency currency10 = new Currency();
    currency10.setId(1L);
    currency10.setName("Name");
    currency10.setSupported(true);
    AuditSection auditSection11 = new AuditSection();
    auditSection11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setModifiedBy("JaneDoe");
    Language defaultLanguage11 = new Language();
    defaultLanguage11.setAuditSection(auditSection11);
    defaultLanguage11.setCode("Code");
    defaultLanguage11.setId(1);
    defaultLanguage11.setSortOrder(1);
    AuditSection audit11 = new AuditSection();
    audit11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setModifiedBy("JaneDoe");
    Country country20 = new Country();
    country20.setDescriptions(new HashSet<>());
    country20.setGeoZone(new GeoZone());
    country20.setId(1);
    country20.setIsoCode("Iso Code");
    country20.setName("Name");
    country20.setSupported(true);
    country20.setZones(new HashSet<>());
    Currency currency11 = new Currency();
    currency11.setId(1L);
    currency11.setName("Name");
    currency11.setSupported(true);
    Language defaultLanguage12 = new Language();
    defaultLanguage12.setAuditSection(new AuditSection());
    defaultLanguage12.setCode("Code");
    defaultLanguage12.setId(1);
    defaultLanguage12.setSortOrder(1);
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
    MerchantStore parent11 = new MerchantStore();
    parent11.setAuditSection(audit11);
    parent11.setCode("Code");
    parent11.setContinueshoppingurl("https://example.org/example");
    parent11.setCountry(country20);
    parent11.setCurrency(currency11);
    parent11.setCurrencyFormatNational(true);
    parent11.setDateBusinessSince("2020-03-01");
    parent11.setDefaultLanguage(defaultLanguage12);
    parent11.setDomainName("Domain Name");
    parent11.setId(1);
    parent11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent11.setInvoiceTemplate("Invoice Template");
    parent11.setLanguages(new ArrayList<>());
    parent11.setParent(parent10);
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
    parent11.setZone(zone12);
    Country country21 = new Country();
    country21.setDescriptions(new HashSet<>());
    country21.setGeoZone(new GeoZone());
    country21.setId(1);
    country21.setIsoCode("Iso Code");
    country21.setName("Name");
    country21.setSupported(true);
    country21.setZones(new HashSet<>());
    Zone zone13 = new Zone();
    zone13.setCode("Code");
    zone13.setCountry(country21);
    zone13.setDescriptons(new ArrayList<>());
    zone13.setId(1L);
    zone13.setName("Name");
    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(audit10);
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(country19);
    merchantStore5.setCurrency(currency10);
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(defaultLanguage11);
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(parent11);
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
    merchantStore5.setZone(zone13);
    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection10);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore5);
    type.setVisible(true);
    product.setType(type);
    HashSet<ProductVariant> variants = new HashSet<>();
    product.setVariants(variants);
    Set<ProductAttribute> actualAttributes = product.getAttributes();
    AuditSection actualAuditSection = product.getAuditSection();
    Set<ProductAvailability> actualAvailabilities = product.getAvailabilities();
    Set<com.salesmanager.core.model.catalog.category.Category> actualCategories =
        product.getCategories();
    ProductCondition actualCondition = product.getCondition();
    Date actualDateAvailable = product.getDateAvailable();
    Set<ProductDescription> actualDescriptions = product.getDescriptions();
    Set<ProductImage> actualImages = product.getImages();
    Manufacturer actualManufacturer = product.getManufacturer();
    MerchantStore actualMerchantStore = product.getMerchantStore();
    Customer actualOwner = product.getOwner();
    BigDecimal actualProductHeight = product.getProductHeight();
    boolean actualProductIsFree = product.getProductIsFree();
    BigDecimal actualProductLength = product.getProductLength();
    Integer actualProductOrdered = product.getProductOrdered();
    BigDecimal actualProductReviewAvg = product.getProductReviewAvg();
    Integer actualProductReviewCount = product.getProductReviewCount();
    boolean actualProductVirtual = product.getProductVirtual();
    BigDecimal actualProductWeight = product.getProductWeight();
    BigDecimal actualProductWidth = product.getProductWidth();
    String actualRefSku = product.getRefSku();
    Set<ProductRelationship> actualRelationships = product.getRelationships();
    Integer actualRentalDuration = product.getRentalDuration();
    Integer actualRentalPeriod = product.getRentalPeriod();
    RentalStatus actualRentalStatus = product.getRentalStatus();
    String actualSku = product.getSku();
    Integer actualSortOrder = product.getSortOrder();
    TaxClass actualTaxClass = product.getTaxClass();
    ProductType actualType = product.getType();
    Set<ProductVariant> actualVariants = product.getVariants();
    boolean actualIsAvailableResult = product.isAvailable();
    boolean actualIsPreOrderResult = product.isPreOrder();
    boolean actualIsProductShipeableResult = product.isProductShipeable();
    boolean actualIsProductVirtualResult = product.isProductVirtual();

    // Assert
    assertEquals("Ref Sku", actualRefSku);
    assertEquals("Sku", actualSku);
    assertEquals(1, actualProductOrdered.intValue());
    assertEquals(1, actualRentalDuration.intValue());
    assertEquals(1, actualRentalPeriod.intValue());
    assertEquals(1, actualSortOrder.intValue());
    assertEquals(3, actualProductReviewCount.intValue());
    assertEquals(ProductCondition.NEW, actualCondition);
    assertEquals(RentalStatus.RENTED, actualRentalStatus);
    assertTrue(actualProductIsFree);
    assertTrue(actualProductVirtual);
    assertTrue(actualIsAvailableResult);
    assertTrue(actualIsPreOrderResult);
    assertTrue(actualIsProductShipeableResult);
    assertTrue(actualIsProductVirtualResult);
    assertTrue(actualAttributes.isEmpty());
    assertTrue(actualAvailabilities.isEmpty());
    assertTrue(actualCategories.isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertTrue(actualImages.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualProductHeight);
    assertEquals(new BigDecimal("2.3"), actualProductLength);
    assertEquals(new BigDecimal("2.3"), actualProductReviewAvg);
    assertEquals(new BigDecimal("2.3"), actualProductWeight);
    assertEquals(new BigDecimal("2.3"), actualProductWidth);
    assertSame(manufacturer, actualManufacturer);
    assertSame(type, actualType);
    assertSame(auditSection, actualAuditSection);
    assertSame(owner, actualOwner);
    assertSame(merchantStore2, actualMerchantStore);
    assertSame(taxClass, actualTaxClass);
    assertSame(productHeight, actualProductHeight);
    assertSame(productLength, actualProductLength);
    assertSame(productReviewAvg, actualProductReviewAvg);
    assertSame(productWeight, actualProductWeight);
    assertSame(productWidth, actualProductWidth);
    assertSame(attributes, actualAttributes);
    assertSame(availabilities, actualAvailabilities);
    assertSame(categories, actualCategories);
    assertSame(descriptions, actualDescriptions);
    assertSame(images, actualImages);
    assertSame(relationships, actualRelationships);
    assertSame(variants, actualVariants);
    assertSame(dateAvailable, actualDateAvailable);
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Product#setAttributes(Set)}
   *   <li>{@link Product#setAuditSection(AuditSection)}
   *   <li>{@link Product#setAvailabilities(Set)}
   *   <li>{@link Product#setAvailable(boolean)}
   *   <li>{@link Product#setCategories(Set)}
   *   <li>{@link Product#setCondition(ProductCondition)}
   *   <li>{@link Product#setDateAvailable(Date)}
   *   <li>{@link Product#setDescriptions(Set)}
   *   <li>{@link Product#setId(Long)}
   *   <li>{@link Product#setImages(Set)}
   *   <li>{@link Product#setManufacturer(Manufacturer)}
   *   <li>{@link Product#setMerchantStore(MerchantStore)}
   *   <li>{@link Product#setOwner(Customer)}
   *   <li>{@link Product#setPreOrder(boolean)}
   *   <li>{@link Product#setProductHeight(BigDecimal)}
   *   <li>{@link Product#setProductIsFree(boolean)}
   *   <li>{@link Product#setProductLength(BigDecimal)}
   *   <li>{@link Product#setProductOrdered(Integer)}
   *   <li>{@link Product#setProductReviewAvg(BigDecimal)}
   *   <li>{@link Product#setProductReviewCount(Integer)}
   *   <li>{@link Product#setProductShipeable(boolean)}
   *   <li>{@link Product#setProductVirtual(boolean)}
   *   <li>{@link Product#setProductWeight(BigDecimal)}
   *   <li>{@link Product#setProductWidth(BigDecimal)}
   *   <li>{@link Product#setRefSku(String)}
   *   <li>{@link Product#setRelationships(Set)}
   *   <li>{@link Product#setRentalDuration(Integer)}
   *   <li>{@link Product#setRentalPeriod(Integer)}
   *   <li>{@link Product#setRentalStatus(RentalStatus)}
   *   <li>{@link Product#setSku(String)}
   *   <li>{@link Product#setSortOrder(Integer)}
   *   <li>{@link Product#setTaxClass(TaxClass)}
   *   <li>{@link Product#setType(ProductType)}
   *   <li>{@link Product#setVariants(Set)}
   *   <li>{@link Product#getAttributes()}
   *   <li>{@link Product#getAuditSection()}
   *   <li>{@link Product#getAvailabilities()}
   *   <li>{@link Product#getCategories()}
   *   <li>{@link Product#getCondition()}
   *   <li>{@link Product#getDateAvailable()}
   *   <li>{@link Product#getDescriptions()}
   *   <li>{@link Product#getImages()}
   *   <li>{@link Product#getManufacturer()}
   *   <li>{@link Product#getMerchantStore()}
   *   <li>{@link Product#getOwner()}
   *   <li>{@link Product#getProductHeight()}
   *   <li>{@link Product#getProductIsFree()}
   *   <li>{@link Product#getProductLength()}
   *   <li>{@link Product#getProductOrdered()}
   *   <li>{@link Product#getProductReviewAvg()}
   *   <li>{@link Product#getProductReviewCount()}
   *   <li>{@link Product#getProductVirtual()}
   *   <li>{@link Product#getProductWeight()}
   *   <li>{@link Product#getProductWidth()}
   *   <li>{@link Product#getRefSku()}
   *   <li>{@link Product#getRelationships()}
   *   <li>{@link Product#getRentalDuration()}
   *   <li>{@link Product#getRentalPeriod()}
   *   <li>{@link Product#getRentalStatus()}
   *   <li>{@link Product#getSku()}
   *   <li>{@link Product#getSortOrder()}
   *   <li>{@link Product#getTaxClass()}
   *   <li>{@link Product#getType()}
   *   <li>{@link Product#getVariants()}
   *   <li>{@link Product#isAvailable()}
   *   <li>{@link Product#isPreOrder()}
   *   <li>{@link Product#isProductShipeable()}
   *   <li>{@link Product#isProductVirtual()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Set Product.getAttributes()",
    "AuditSection Product.getAuditSection()",
    "Set Product.getAvailabilities()",
    "Set Product.getCategories()",
    "ProductCondition Product.getCondition()",
    "Date Product.getDateAvailable()",
    "Set Product.getDescriptions()",
    "Set Product.getImages()",
    "Manufacturer Product.getManufacturer()",
    "MerchantStore Product.getMerchantStore()",
    "Customer Product.getOwner()",
    "BigDecimal Product.getProductHeight()",
    "boolean Product.getProductIsFree()",
    "BigDecimal Product.getProductLength()",
    "Integer Product.getProductOrdered()",
    "BigDecimal Product.getProductReviewAvg()",
    "Integer Product.getProductReviewCount()",
    "boolean Product.getProductVirtual()",
    "BigDecimal Product.getProductWeight()",
    "BigDecimal Product.getProductWidth()",
    "String Product.getRefSku()",
    "Set Product.getRelationships()",
    "Integer Product.getRentalDuration()",
    "Integer Product.getRentalPeriod()",
    "RentalStatus Product.getRentalStatus()",
    "String Product.getSku()",
    "Integer Product.getSortOrder()",
    "TaxClass Product.getTaxClass()",
    "ProductType Product.getType()",
    "Set Product.getVariants()",
    "boolean Product.isAvailable()",
    "boolean Product.isPreOrder()",
    "boolean Product.isProductShipeable()",
    "boolean Product.isProductVirtual()",
    "void Product.setAttributes(Set)",
    "void Product.setAuditSection(AuditSection)",
    "void Product.setAvailabilities(Set)",
    "void Product.setAvailable(boolean)",
    "void Product.setCategories(Set)",
    "void Product.setCondition(ProductCondition)",
    "void Product.setDateAvailable(Date)",
    "void Product.setDescriptions(Set)",
    "void Product.setId(Long)",
    "void Product.setImages(Set)",
    "void Product.setManufacturer(Manufacturer)",
    "void Product.setMerchantStore(MerchantStore)",
    "void Product.setOwner(Customer)",
    "void Product.setPreOrder(boolean)",
    "void Product.setProductHeight(BigDecimal)",
    "void Product.setProductIsFree(boolean)",
    "void Product.setProductLength(BigDecimal)",
    "void Product.setProductOrdered(Integer)",
    "void Product.setProductReviewAvg(BigDecimal)",
    "void Product.setProductReviewCount(Integer)",
    "void Product.setProductShipeable(boolean)",
    "void Product.setProductVirtual(boolean)",
    "void Product.setProductWeight(BigDecimal)",
    "void Product.setProductWidth(BigDecimal)",
    "void Product.setRefSku(String)",
    "void Product.setRelationships(Set)",
    "void Product.setRentalDuration(Integer)",
    "void Product.setRentalPeriod(Integer)",
    "void Product.setRentalStatus(RentalStatus)",
    "void Product.setSku(String)",
    "void Product.setSortOrder(Integer)",
    "void Product.setTaxClass(TaxClass)",
    "void Product.setType(ProductType)",
    "void Product.setVariants(Set)"
  })
  public void testGettersAndSetters2() {
    // Arrange
    Product product = new Product();
    HashSet<ProductAttribute> attributes = new HashSet<>();

    // Act
    product.setAttributes(attributes);
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");
    product.setAuditSection(auditSection);
    HashSet<ProductAvailability> availabilities = new HashSet<>();
    product.setAvailabilities(availabilities);
    product.setAvailable(true);
    HashSet<com.salesmanager.core.model.catalog.category.Category> categories = new HashSet<>();
    product.setCategories(categories);
    product.setCondition(ProductCondition.NEW);
    Date dateAvailable =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    product.setDateAvailable(dateAvailable);
    HashSet<ProductDescription> descriptions = new HashSet<>();
    product.setDescriptions(descriptions);
    product.setId(1L);
    HashSet<ProductImage> images = new HashSet<>();
    product.setImages(images);
    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");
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
    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection2);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(merchantStore);
    manufacturer.setOrder(1);
    product.setManufacturer(manufacturer);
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
    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");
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
    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);
    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");
    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(auditSection5);
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);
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
    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);
    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);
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
    parent4.setCountry(country6);
    parent4.setCurrency(currency5);
    parent4.setCurrencyFormatNational(true);
    parent4.setDateBusinessSince("2020-03-01");
    parent4.setDefaultLanguage(defaultLanguage5);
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
    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(audit4);
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(country5);
    parent5.setCurrency(currency4);
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(defaultLanguage4);
    parent5.setDomainName("Domain Name");
    parent5.setId(1);
    parent5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent5.setInvoiceTemplate("Invoice Template");
    parent5.setLanguages(new ArrayList<>());
    parent5.setParent(parent4);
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
    parent5.setZone(zone4);
    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");
    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(geoZone4);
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
    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit3);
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
    merchantStore2.setParent(parent5);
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
    merchantStore2.setZone(zone5);
    product.setMerchantStore(merchantStore2);
    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");
    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");
    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(geoZone5);
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());
    Country country10 = new Country();
    country10.setDescriptions(new HashSet<>());
    country10.setGeoZone(new GeoZone());
    country10.setId(1);
    country10.setIsoCode("Iso Code");
    country10.setName("Name");
    country10.setSupported(true);
    country10.setZones(new HashSet<>());
    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(country10);
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");
    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country9);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone6);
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
    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(auditSection7);
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);
    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");
    Country country11 = new Country();
    country11.setDescriptions(new HashSet<>());
    country11.setGeoZone(geoZone6);
    country11.setId(1);
    country11.setIsoCode("Iso Code");
    country11.setName("Name");
    country11.setSupported(true);
    country11.setZones(new HashSet<>());
    Country country12 = new Country();
    country12.setDescriptions(new HashSet<>());
    country12.setGeoZone(new GeoZone());
    country12.setId(1);
    country12.setIsoCode("Iso Code");
    country12.setName("Name");
    country12.setSupported(true);
    country12.setZones(new HashSet<>());
    Zone zone7 = new Zone();
    zone7.setCode("Code");
    zone7.setCountry(country12);
    zone7.setDescriptons(new ArrayList<>());
    zone7.setId(1L);
    zone7.setName("Name");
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
    delivery.setZone(zone7);
    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");
    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");
    Country country13 = new Country();
    country13.setDescriptions(new HashSet<>());
    country13.setGeoZone(geoZone7);
    country13.setId(1);
    country13.setIsoCode("Iso Code");
    country13.setName("Name");
    country13.setSupported(true);
    country13.setZones(new HashSet<>());
    Currency currency6 = new Currency();
    currency6.setId(1L);
    currency6.setName("Name");
    currency6.setSupported(true);
    AuditSection auditSection8 = new AuditSection();
    auditSection8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setModifiedBy("JaneDoe");
    Language defaultLanguage7 = new Language();
    defaultLanguage7.setAuditSection(auditSection8);
    defaultLanguage7.setCode("Code");
    defaultLanguage7.setId(1);
    defaultLanguage7.setSortOrder(1);
    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");
    Country country14 = new Country();
    country14.setDescriptions(new HashSet<>());
    country14.setGeoZone(new GeoZone());
    country14.setId(1);
    country14.setIsoCode("Iso Code");
    country14.setName("Name");
    country14.setSupported(true);
    country14.setZones(new HashSet<>());
    Currency currency7 = new Currency();
    currency7.setId(1L);
    currency7.setName("Name");
    currency7.setSupported(true);
    Language defaultLanguage8 = new Language();
    defaultLanguage8.setAuditSection(new AuditSection());
    defaultLanguage8.setCode("Code");
    defaultLanguage8.setId(1);
    defaultLanguage8.setSortOrder(1);
    MerchantStore parent6 = new MerchantStore();
    parent6.setAuditSection(new AuditSection());
    parent6.setCode("Code");
    parent6.setContinueshoppingurl("https://example.org/example");
    parent6.setCountry(new Country());
    parent6.setCurrency(new Currency());
    parent6.setCurrencyFormatNational(true);
    parent6.setDateBusinessSince("2020-03-01");
    parent6.setDefaultLanguage(new Language());
    parent6.setDomainName("Domain Name");
    parent6.setId(1);
    parent6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent6.setInvoiceTemplate("Invoice Template");
    parent6.setLanguages(new ArrayList<>());
    parent6.setParent(new MerchantStore());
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
    parent6.setZone(new Zone());
    Zone zone8 = new Zone();
    zone8.setCode("Code");
    zone8.setCountry(new Country());
    zone8.setDescriptons(new ArrayList<>());
    zone8.setId(1L);
    zone8.setName("Name");
    MerchantStore parent7 = new MerchantStore();
    parent7.setAuditSection(audit7);
    parent7.setCode("Code");
    parent7.setContinueshoppingurl("https://example.org/example");
    parent7.setCountry(country14);
    parent7.setCurrency(currency7);
    parent7.setCurrencyFormatNational(true);
    parent7.setDateBusinessSince("2020-03-01");
    parent7.setDefaultLanguage(defaultLanguage8);
    parent7.setDomainName("Domain Name");
    parent7.setId(1);
    parent7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent7.setInvoiceTemplate("Invoice Template");
    parent7.setLanguages(new ArrayList<>());
    parent7.setParent(parent6);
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
    parent7.setZone(zone8);
    Country country15 = new Country();
    country15.setDescriptions(new HashSet<>());
    country15.setGeoZone(new GeoZone());
    country15.setId(1);
    country15.setIsoCode("Iso Code");
    country15.setName("Name");
    country15.setSupported(true);
    country15.setZones(new HashSet<>());
    Zone zone9 = new Zone();
    zone9.setCode("Code");
    zone9.setCountry(country15);
    zone9.setDescriptons(new ArrayList<>());
    zone9.setId(1L);
    zone9.setName("Name");
    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country13);
    merchantStore3.setCurrency(currency6);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage7);
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(parent7);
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
    merchantStore3.setZone(zone9);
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
    owner.setDefaultLanguage(defaultLanguage6);
    owner.setDelivery(delivery);
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(merchantStore3);
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");
    product.setOwner(owner);
    product.setPreOrder(true);
    BigDecimal productHeight = new BigDecimal("2.3");
    product.setProductHeight(productHeight);
    product.setProductIsFree(true);
    BigDecimal productLength = new BigDecimal("2.3");
    product.setProductLength(productLength);
    product.setProductOrdered(1);
    BigDecimal productReviewAvg = new BigDecimal("2.3");
    product.setProductReviewAvg(productReviewAvg);
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    BigDecimal productWeight = new BigDecimal("2.3");
    product.setProductWeight(productWeight);
    BigDecimal productWidth = new BigDecimal("2.3");
    product.setProductWidth(productWidth);
    product.setRefSku("Ref Sku");
    HashSet<ProductRelationship> relationships = new HashSet<>();
    product.setRelationships(relationships);
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("Sku");
    product.setSortOrder(1);
    AuditSection audit8 = new AuditSection();
    audit8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setModifiedBy("JaneDoe");
    GeoZone geoZone8 = new GeoZone();
    geoZone8.setCode("Code");
    geoZone8.setCountries(new ArrayList<>());
    geoZone8.setDescriptions(new ArrayList<>());
    geoZone8.setId(1L);
    geoZone8.setName("Name");
    Country country16 = new Country();
    country16.setDescriptions(new HashSet<>());
    country16.setGeoZone(geoZone8);
    country16.setId(1);
    country16.setIsoCode("Iso Code");
    country16.setName("Name");
    country16.setSupported(true);
    country16.setZones(new HashSet<>());
    Currency currency8 = new Currency();
    currency8.setId(1L);
    currency8.setName("Name");
    currency8.setSupported(true);
    AuditSection auditSection9 = new AuditSection();
    auditSection9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection9.setModifiedBy("JaneDoe");
    Language defaultLanguage9 = new Language();
    defaultLanguage9.setAuditSection(auditSection9);
    defaultLanguage9.setCode("Code");
    defaultLanguage9.setId(1);
    defaultLanguage9.setSortOrder(1);
    AuditSection audit9 = new AuditSection();
    audit9.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit9.setModifiedBy("JaneDoe");
    Country country17 = new Country();
    country17.setDescriptions(new HashSet<>());
    country17.setGeoZone(new GeoZone());
    country17.setId(1);
    country17.setIsoCode("Iso Code");
    country17.setName("Name");
    country17.setSupported(true);
    country17.setZones(new HashSet<>());
    Currency currency9 = new Currency();
    currency9.setId(1L);
    currency9.setName("Name");
    currency9.setSupported(true);
    Language defaultLanguage10 = new Language();
    defaultLanguage10.setAuditSection(new AuditSection());
    defaultLanguage10.setCode("Code");
    defaultLanguage10.setId(1);
    defaultLanguage10.setSortOrder(1);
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
    MerchantStore parent9 = new MerchantStore();
    parent9.setAuditSection(audit9);
    parent9.setCode("Code");
    parent9.setContinueshoppingurl("https://example.org/example");
    parent9.setCountry(country17);
    parent9.setCurrency(currency9);
    parent9.setCurrencyFormatNational(true);
    parent9.setDateBusinessSince("2020-03-01");
    parent9.setDefaultLanguage(defaultLanguage10);
    parent9.setDomainName("Domain Name");
    parent9.setId(1);
    parent9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent9.setInvoiceTemplate("Invoice Template");
    parent9.setLanguages(new ArrayList<>());
    parent9.setParent(parent8);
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
    parent9.setZone(zone10);
    Country country18 = new Country();
    country18.setDescriptions(new HashSet<>());
    country18.setGeoZone(new GeoZone());
    country18.setId(1);
    country18.setIsoCode("Iso Code");
    country18.setName("Name");
    country18.setSupported(true);
    country18.setZones(new HashSet<>());
    Zone zone11 = new Zone();
    zone11.setCode("Code");
    zone11.setCountry(country18);
    zone11.setDescriptons(new ArrayList<>());
    zone11.setId(1L);
    zone11.setName("Name");
    MerchantStore merchantStore4 = new MerchantStore();
    merchantStore4.setAuditSection(audit8);
    merchantStore4.setCode("Code");
    merchantStore4.setContinueshoppingurl("https://example.org/example");
    merchantStore4.setCountry(country16);
    merchantStore4.setCurrency(currency8);
    merchantStore4.setCurrencyFormatNational(true);
    merchantStore4.setDateBusinessSince("2020-03-01");
    merchantStore4.setDefaultLanguage(defaultLanguage9);
    merchantStore4.setDomainName("Domain Name");
    merchantStore4.setId(1);
    merchantStore4.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore4.setInvoiceTemplate("Invoice Template");
    merchantStore4.setLanguages(new ArrayList<>());
    merchantStore4.setParent(parent9);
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
    merchantStore4.setZone(zone11);
    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(merchantStore4);
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");
    product.setTaxClass(taxClass);
    AuditSection auditSection10 = new AuditSection();
    auditSection10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection10.setModifiedBy("JaneDoe");
    AuditSection audit10 = new AuditSection();
    audit10.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit10.setModifiedBy("JaneDoe");
    GeoZone geoZone9 = new GeoZone();
    geoZone9.setCode("Code");
    geoZone9.setCountries(new ArrayList<>());
    geoZone9.setDescriptions(new ArrayList<>());
    geoZone9.setId(1L);
    geoZone9.setName("Name");
    Country country19 = new Country();
    country19.setDescriptions(new HashSet<>());
    country19.setGeoZone(geoZone9);
    country19.setId(1);
    country19.setIsoCode("Iso Code");
    country19.setName("Name");
    country19.setSupported(true);
    country19.setZones(new HashSet<>());
    Currency currency10 = new Currency();
    currency10.setId(1L);
    currency10.setName("Name");
    currency10.setSupported(true);
    AuditSection auditSection11 = new AuditSection();
    auditSection11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection11.setModifiedBy("JaneDoe");
    Language defaultLanguage11 = new Language();
    defaultLanguage11.setAuditSection(auditSection11);
    defaultLanguage11.setCode("Code");
    defaultLanguage11.setId(1);
    defaultLanguage11.setSortOrder(1);
    AuditSection audit11 = new AuditSection();
    audit11.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit11.setModifiedBy("JaneDoe");
    Country country20 = new Country();
    country20.setDescriptions(new HashSet<>());
    country20.setGeoZone(new GeoZone());
    country20.setId(1);
    country20.setIsoCode("Iso Code");
    country20.setName("Name");
    country20.setSupported(true);
    country20.setZones(new HashSet<>());
    Currency currency11 = new Currency();
    currency11.setId(1L);
    currency11.setName("Name");
    currency11.setSupported(true);
    Language defaultLanguage12 = new Language();
    defaultLanguage12.setAuditSection(new AuditSection());
    defaultLanguage12.setCode("Code");
    defaultLanguage12.setId(1);
    defaultLanguage12.setSortOrder(1);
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
    MerchantStore parent11 = new MerchantStore();
    parent11.setAuditSection(audit11);
    parent11.setCode("Code");
    parent11.setContinueshoppingurl("https://example.org/example");
    parent11.setCountry(country20);
    parent11.setCurrency(currency11);
    parent11.setCurrencyFormatNational(true);
    parent11.setDateBusinessSince("2020-03-01");
    parent11.setDefaultLanguage(defaultLanguage12);
    parent11.setDomainName("Domain Name");
    parent11.setId(1);
    parent11.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent11.setInvoiceTemplate("Invoice Template");
    parent11.setLanguages(new ArrayList<>());
    parent11.setParent(parent10);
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
    parent11.setZone(zone12);
    Country country21 = new Country();
    country21.setDescriptions(new HashSet<>());
    country21.setGeoZone(new GeoZone());
    country21.setId(1);
    country21.setIsoCode("Iso Code");
    country21.setName("Name");
    country21.setSupported(true);
    country21.setZones(new HashSet<>());
    Zone zone13 = new Zone();
    zone13.setCode("Code");
    zone13.setCountry(country21);
    zone13.setDescriptons(new ArrayList<>());
    zone13.setId(1L);
    zone13.setName("Name");
    MerchantStore merchantStore5 = new MerchantStore();
    merchantStore5.setAuditSection(audit10);
    merchantStore5.setCode("Code");
    merchantStore5.setContinueshoppingurl("https://example.org/example");
    merchantStore5.setCountry(country19);
    merchantStore5.setCurrency(currency10);
    merchantStore5.setCurrencyFormatNational(true);
    merchantStore5.setDateBusinessSince("2020-03-01");
    merchantStore5.setDefaultLanguage(defaultLanguage11);
    merchantStore5.setDomainName("Domain Name");
    merchantStore5.setId(1);
    merchantStore5.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore5.setInvoiceTemplate("Invoice Template");
    merchantStore5.setLanguages(new ArrayList<>());
    merchantStore5.setParent(parent11);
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
    merchantStore5.setZone(zone13);
    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection10);
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(merchantStore5);
    type.setVisible(true);
    product.setType(type);
    HashSet<ProductVariant> variants = new HashSet<>();
    product.setVariants(variants);
    Set<ProductAttribute> actualAttributes = product.getAttributes();
    AuditSection actualAuditSection = product.getAuditSection();
    Set<ProductAvailability> actualAvailabilities = product.getAvailabilities();
    Set<com.salesmanager.core.model.catalog.category.Category> actualCategories =
        product.getCategories();
    ProductCondition actualCondition = product.getCondition();
    Date actualDateAvailable = product.getDateAvailable();
    Set<ProductDescription> actualDescriptions = product.getDescriptions();
    Set<ProductImage> actualImages = product.getImages();
    Manufacturer actualManufacturer = product.getManufacturer();
    MerchantStore actualMerchantStore = product.getMerchantStore();
    Customer actualOwner = product.getOwner();
    BigDecimal actualProductHeight = product.getProductHeight();
    boolean actualProductIsFree = product.getProductIsFree();
    BigDecimal actualProductLength = product.getProductLength();
    Integer actualProductOrdered = product.getProductOrdered();
    BigDecimal actualProductReviewAvg = product.getProductReviewAvg();
    Integer actualProductReviewCount = product.getProductReviewCount();
    boolean actualProductVirtual = product.getProductVirtual();
    BigDecimal actualProductWeight = product.getProductWeight();
    BigDecimal actualProductWidth = product.getProductWidth();
    String actualRefSku = product.getRefSku();
    Set<ProductRelationship> actualRelationships = product.getRelationships();
    Integer actualRentalDuration = product.getRentalDuration();
    Integer actualRentalPeriod = product.getRentalPeriod();
    RentalStatus actualRentalStatus = product.getRentalStatus();
    String actualSku = product.getSku();
    Integer actualSortOrder = product.getSortOrder();
    TaxClass actualTaxClass = product.getTaxClass();
    ProductType actualType = product.getType();
    Set<ProductVariant> actualVariants = product.getVariants();
    boolean actualIsAvailableResult = product.isAvailable();
    boolean actualIsPreOrderResult = product.isPreOrder();
    boolean actualIsProductShipeableResult = product.isProductShipeable();
    boolean actualIsProductVirtualResult = product.isProductVirtual();

    // Assert
    assertEquals("Ref Sku", actualRefSku);
    assertEquals("Sku", actualSku);
    assertEquals(1, actualProductOrdered.intValue());
    assertEquals(1, actualRentalDuration.intValue());
    assertEquals(1, actualRentalPeriod.intValue());
    assertEquals(1, actualSortOrder.intValue());
    assertEquals(3, actualProductReviewCount.intValue());
    assertEquals(ProductCondition.NEW, actualCondition);
    assertEquals(RentalStatus.RENTED, actualRentalStatus);
    assertTrue(actualProductIsFree);
    assertTrue(actualProductVirtual);
    assertTrue(actualIsAvailableResult);
    assertTrue(actualIsPreOrderResult);
    assertTrue(actualIsProductShipeableResult);
    assertTrue(actualIsProductVirtualResult);
    assertTrue(actualAttributes.isEmpty());
    assertTrue(actualAvailabilities.isEmpty());
    assertTrue(actualCategories.isEmpty());
    assertTrue(actualDescriptions.isEmpty());
    assertTrue(actualImages.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualProductHeight);
    assertEquals(new BigDecimal("2.3"), actualProductLength);
    assertEquals(new BigDecimal("2.3"), actualProductReviewAvg);
    assertEquals(new BigDecimal("2.3"), actualProductWeight);
    assertEquals(new BigDecimal("2.3"), actualProductWidth);
    assertSame(manufacturer, actualManufacturer);
    assertSame(type, actualType);
    assertSame(auditSection, actualAuditSection);
    assertSame(owner, actualOwner);
    assertSame(merchantStore2, actualMerchantStore);
    assertSame(taxClass, actualTaxClass);
    assertSame(productHeight, actualProductHeight);
    assertSame(productLength, actualProductLength);
    assertSame(productReviewAvg, actualProductReviewAvg);
    assertSame(productWeight, actualProductWeight);
    assertSame(productWidth, actualProductWidth);
    assertSame(attributes, actualAttributes);
    assertSame(availabilities, actualAvailabilities);
    assertSame(categories, actualCategories);
    assertSame(descriptions, actualDescriptions);
    assertSame(images, actualImages);
    assertSame(relationships, actualRelationships);
    assertSame(variants, actualVariants);
    assertSame(dateAvailable, actualDateAvailable);
  }
}
