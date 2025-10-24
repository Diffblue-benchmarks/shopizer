package com.salesmanager.core.model.catalog.product.price;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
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
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class FinalPriceDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link FinalPrice}
   *   <li>{@link FinalPrice#setAdditionalPrices(List)}
   *   <li>{@link FinalPrice#setDefaultPrice(boolean)}
   *   <li>{@link FinalPrice#setDiscountEndDate(Date)}
   *   <li>{@link FinalPrice#setDiscountPercent(int)}
   *   <li>{@link FinalPrice#setDiscounted(boolean)}
   *   <li>{@link FinalPrice#setDiscountedPrice(BigDecimal)}
   *   <li>{@link FinalPrice#setFinalPrice(BigDecimal)}
   *   <li>{@link FinalPrice#setOriginalPrice(BigDecimal)}
   *   <li>{@link FinalPrice#setProductPrice(ProductPrice)}
   *   <li>{@link FinalPrice#setStringDiscountedPrice(String)}
   *   <li>{@link FinalPrice#setStringPrice(String)}
   *   <li>{@link FinalPrice#getAdditionalPrices()}
   *   <li>{@link FinalPrice#getDiscountEndDate()}
   *   <li>{@link FinalPrice#getDiscountPercent()}
   *   <li>{@link FinalPrice#getDiscountedPrice()}
   *   <li>{@link FinalPrice#getFinalPrice()}
   *   <li>{@link FinalPrice#getOriginalPrice()}
   *   <li>{@link FinalPrice#getProductPrice()}
   *   <li>{@link FinalPrice#getStringDiscountedPrice()}
   *   <li>{@link FinalPrice#getStringPrice()}
   *   <li>{@link FinalPrice#isDefaultPrice()}
   *   <li>{@link FinalPrice#isDiscounted()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void FinalPrice.<init>()",
    "List FinalPrice.getAdditionalPrices()",
    "Date FinalPrice.getDiscountEndDate()",
    "int FinalPrice.getDiscountPercent()",
    "BigDecimal FinalPrice.getDiscountedPrice()",
    "BigDecimal FinalPrice.getFinalPrice()",
    "BigDecimal FinalPrice.getOriginalPrice()",
    "ProductPrice FinalPrice.getProductPrice()",
    "String FinalPrice.getStringDiscountedPrice()",
    "String FinalPrice.getStringPrice()",
    "boolean FinalPrice.isDefaultPrice()",
    "boolean FinalPrice.isDiscounted()",
    "void FinalPrice.setAdditionalPrices(List)",
    "void FinalPrice.setDefaultPrice(boolean)",
    "void FinalPrice.setDiscountEndDate(Date)",
    "void FinalPrice.setDiscountPercent(int)",
    "void FinalPrice.setDiscounted(boolean)",
    "void FinalPrice.setDiscountedPrice(BigDecimal)",
    "void FinalPrice.setFinalPrice(BigDecimal)",
    "void FinalPrice.setOriginalPrice(BigDecimal)",
    "void FinalPrice.setProductPrice(ProductPrice)",
    "void FinalPrice.setStringDiscountedPrice(String)",
    "void FinalPrice.setStringPrice(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    FinalPrice actualFinalPrice = new FinalPrice();
    ArrayList<FinalPrice> additionalPrices = new ArrayList<>();
    actualFinalPrice.setAdditionalPrices(additionalPrices);
    actualFinalPrice.setDefaultPrice(true);
    Date discountEndDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualFinalPrice.setDiscountEndDate(discountEndDate);
    actualFinalPrice.setDiscountPercent(3);
    actualFinalPrice.setDiscounted(true);
    BigDecimal discountedPrice = new BigDecimal("2.3");
    actualFinalPrice.setDiscountedPrice(discountedPrice);
    BigDecimal finalPrice = new BigDecimal("2.3");
    actualFinalPrice.setFinalPrice(finalPrice);
    BigDecimal originalPrice = new BigDecimal("2.3");
    actualFinalPrice.setOriginalPrice(originalPrice);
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
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");
    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(new AuditSection());
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
    manufacturer.setMerchantStore(new MerchantStore());
    manufacturer.setOrder(1);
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
    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(new AuditSection());
    owner.setBilling(new Billing());
    owner.setCompany("Company");
    owner.setCredentialsResetRequest(new CredentialsReset());
    owner.setCustomerReviewCount(3);
    owner.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner.setDefaultLanguage(new Language());
    owner.setDelivery(new Delivery());
    owner.setEmailAddress("42 Main St");
    owner.setGender(CustomerGender.M);
    owner.setGroups(new ArrayList<>());
    owner.setId(1L);
    owner.setMerchantStore(new MerchantStore());
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");
    TaxClass taxClass = new TaxClass();
    taxClass.setCode("Code");
    taxClass.setId(1L);
    taxClass.setMerchantStore(new MerchantStore());
    taxClass.setTaxRates(new ArrayList<>());
    taxClass.setTitle("Dr");
    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(new AuditSection());
    type.setCode("Code");
    type.setDescriptions(new HashSet<>());
    type.setId(1L);
    type.setMerchantStore(new MerchantStore());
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
    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");
    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(new AuditSection());
    product2.setAvailabilities(new HashSet<>());
    product2.setAvailable(true);
    product2.setCategories(new HashSet<>());
    product2.setCondition(ProductCondition.NEW);
    product2.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product2.setDescriptions(new HashSet<>());
    product2.setId(1L);
    product2.setImages(new HashSet<>());
    product2.setManufacturer(new Manufacturer());
    product2.setMerchantStore(new MerchantStore());
    product2.setOwner(new Customer());
    product2.setPreOrder(true);
    product2.setProductIsFree(true);
    product2.setProductOrdered(1);
    product2.setProductReviewCount(3);
    product2.setProductShipeable(true);
    product2.setProductVirtual(true);
    product2.setRefSku("Ref Sku");
    product2.setRelationships(new HashSet<>());
    product2.setRentalDuration(1);
    product2.setRentalPeriod(1);
    product2.setRentalStatus(RentalStatus.RENTED);
    product2.setSku("Sku");
    product2.setSortOrder(1);
    product2.setTaxClass(new TaxClass());
    product2.setType(new ProductType());
    product2.setVariants(new HashSet<>());
    ProductVariantGroup productVariantGroup = new ProductVariantGroup();
    productVariantGroup.setId(1L);
    productVariantGroup.setImages(new ArrayList<>());
    productVariantGroup.setMerchantStore(new MerchantStore());
    productVariantGroup.setProductVariants(new HashSet<>());
    ProductVariation variation = new ProductVariation();
    variation.setAuditSection(new AuditSection());
    variation.setCode("Code");
    variation.setId(1L);
    variation.setMerchantStore(new MerchantStore());
    variation.setProductOption(new ProductOption());
    variation.setProductOptionValue(new ProductOptionValue());
    variation.setSortOrder(1);
    variation.setVariantDefault(true);
    ProductVariation variationValue = new ProductVariation();
    variationValue.setAuditSection(new AuditSection());
    variationValue.setCode("Code");
    variationValue.setId(1L);
    variationValue.setMerchantStore(new MerchantStore());
    variationValue.setProductOption(new ProductOption());
    variationValue.setProductOptionValue(new ProductOptionValue());
    variationValue.setSortOrder(1);
    variationValue.setVariantDefault(true);
    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(audit3);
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
    actualFinalPrice.setProductPrice(productPrice);
    actualFinalPrice.setStringDiscountedPrice("3");
    actualFinalPrice.setStringPrice("String Price");
    List<FinalPrice> actualAdditionalPrices = actualFinalPrice.getAdditionalPrices();
    Date actualDiscountEndDate = actualFinalPrice.getDiscountEndDate();
    int actualDiscountPercent = actualFinalPrice.getDiscountPercent();
    BigDecimal actualDiscountedPrice = actualFinalPrice.getDiscountedPrice();
    BigDecimal actualFinalPrice2 = actualFinalPrice.getFinalPrice();
    BigDecimal actualOriginalPrice = actualFinalPrice.getOriginalPrice();
    ProductPrice actualProductPrice = actualFinalPrice.getProductPrice();
    String actualStringDiscountedPrice = actualFinalPrice.getStringDiscountedPrice();
    String actualStringPrice = actualFinalPrice.getStringPrice();
    boolean actualIsDefaultPriceResult = actualFinalPrice.isDefaultPrice();

    // Assert
    assertEquals("3", actualStringDiscountedPrice);
    assertEquals("String Price", actualStringPrice);
    assertEquals(3, actualDiscountPercent);
    assertTrue(actualIsDefaultPriceResult);
    assertTrue(actualFinalPrice.isDiscounted());
    assertTrue(actualAdditionalPrices.isEmpty());
    assertEquals(new BigDecimal("2.3"), actualDiscountedPrice);
    assertEquals(new BigDecimal("2.3"), actualFinalPrice2);
    assertEquals(new BigDecimal("2.3"), actualOriginalPrice);
    assertSame(productPrice, actualProductPrice);
    assertSame(discountedPrice, actualDiscountedPrice);
    assertSame(finalPrice, actualFinalPrice2);
    assertSame(originalPrice, actualOriginalPrice);
    assertSame(additionalPrices, actualAdditionalPrices);
    assertSame(discountEndDate, actualDiscountEndDate);
  }
}
