package com.salesmanager.core.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCondition;
import com.salesmanager.core.model.catalog.product.ProductDimensions;
import com.salesmanager.core.model.catalog.product.RentalStatus;
import com.salesmanager.core.model.catalog.product.attribute.ProductAttribute;
import com.salesmanager.core.model.catalog.product.attribute.ProductOption;
import com.salesmanager.core.model.catalog.product.attribute.ProductOptionValue;
import com.salesmanager.core.model.catalog.product.availability.ProductAvailability;
import com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer;
import com.salesmanager.core.model.catalog.product.price.FinalPrice;
import com.salesmanager.core.model.catalog.product.price.ProductPrice;
import com.salesmanager.core.model.catalog.product.price.ProductPriceType;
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
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.mock.web.MockMultipartFile;

public class ShoppingCartAttributeItemDiffblueTest {
  /**
   * Test {@link ShoppingCartAttributeItem#ShoppingCartAttributeItem()}.
   *
   * <p>Method under test: {@link ShoppingCartAttributeItem#ShoppingCartAttributeItem()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShoppingCartAttributeItem.<init>()"})
  public void testNewShoppingCartAttributeItem() {
    // Arrange and Act
    ShoppingCartAttributeItem actualShoppingCartAttributeItem = new ShoppingCartAttributeItem();

    // Assert
    assertNull(actualShoppingCartAttributeItem.getProductAttribute());
    assertNull(actualShoppingCartAttributeItem.getShoppingCartItem());
    assertNull(actualShoppingCartAttributeItem.getId());
    assertNull(actualShoppingCartAttributeItem.getProductAttributeId());
    AuditSection auditSection = actualShoppingCartAttributeItem.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualShoppingCartAttributeItem.isNew());
  }

  /**
   * Test {@link ShoppingCartAttributeItem#ShoppingCartAttributeItem(ShoppingCartItem,
   * ProductAttribute)}.
   *
   * <p>Method under test: {@link
   * ShoppingCartAttributeItem#ShoppingCartAttributeItem(ShoppingCartItem, ProductAttribute)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShoppingCartAttributeItem.<init>(ShoppingCartItem, ProductAttribute)"})
  public void testNewShoppingCartAttributeItem2() throws IOException {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    ProductAvailability productAvailability = new ProductAvailability();
    productAvailability.setAuditSection(new AuditSection());
    productAvailability.setAvailable(true);
    productAvailability.setDimensions(new ProductDimensions());
    productAvailability.setId(1L);
    productAvailability.setMerchantStore(new MerchantStore());
    productAvailability.setOwner("Owner");
    productAvailability.setPrices(new HashSet<>());
    productAvailability.setProduct(new Product());
    productAvailability.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability.setProductIsAlwaysFreeShipping(true);
    productAvailability.setProductQuantity(1);
    productAvailability.setProductQuantityOrderMax(1);
    productAvailability.setProductQuantityOrderMin(1);
    productAvailability.setProductStatus(true);
    productAvailability.setProductVariant(new ProductVariant());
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

    FinalPrice finalPrice = new FinalPrice();
    finalPrice.setAdditionalPrices(new ArrayList<>());
    finalPrice.setDefaultPrice(true);
    finalPrice.setDiscountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    finalPrice.setDiscountPercent(3);
    finalPrice.setDiscounted(true);
    finalPrice.setDiscountedPrice(new BigDecimal("2.3"));
    finalPrice.setFinalPrice(new BigDecimal("2.3"));
    finalPrice.setOriginalPrice(new BigDecimal("2.3"));
    finalPrice.setProductPrice(productPrice);
    finalPrice.setStringDiscountedPrice("3");
    finalPrice.setStringPrice("String Price");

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
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(new Country());
    merchantStore.setCurrency(new Currency());
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(new Language());
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(new MerchantStore());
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
    merchantStore.setZone(new Zone());

    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection2);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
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

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit2);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country);
    merchantStore2.setCurrency(currency);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent);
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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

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

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(new AuditSection());
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(new Country());
    merchantStore3.setCurrency(new Currency());
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(new Language());
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(new MerchantStore());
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
    merchantStore3.setZone(new Zone());

    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection3);
    owner.setBilling(billing);
    owner.setCompany("Company");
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
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");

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

    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection4);
    type.setCode("Code");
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

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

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

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(new AuditSection());
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(new Country());
    parent2.setCurrency(new Currency());
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(new Language());
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(new MerchantStore());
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
    parent2.setZone(new Zone());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(audit4);
    merchantStore6.setCode("Code");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(country2);
    merchantStore6.setCurrency(currency2);
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(defaultLanguage3);
    merchantStore6.setDomainName("Domain Name");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(parent2);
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
    merchantStore6.setZone(zone2);

    ShoppingCart shoppingCart = new ShoppingCart();
    shoppingCart.setAuditSection(audit3);
    shoppingCart.setCustomerId(1L);
    shoppingCart.setId(1L);
    shoppingCart.setIpAddress("42 Main St");
    shoppingCart.setLineItems(new HashSet<>());
    shoppingCart.setMerchantStore(merchantStore6);
    shoppingCart.setObsolete(true);
    shoppingCart.setOrderId(1L);
    shoppingCart.setPromoAdded(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    shoppingCart.setPromoCode("Promo Code");
    shoppingCart.setShoppingCartCode("Shopping Cart Code");

    ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
    shoppingCartItem.setAttributes(new HashSet<>());
    shoppingCartItem.setAuditSection(audit);
    shoppingCartItem.setFinalPrice(finalPrice);
    shoppingCartItem.setId(1L);
    shoppingCartItem.setItemPrice(new BigDecimal("2.3"));
    shoppingCartItem.setObsolete(true);
    shoppingCartItem.setProduct(product);
    shoppingCartItem.setProductId(1L);
    shoppingCartItem.setProductVirtual(true);
    shoppingCartItem.setQuantity(1);
    shoppingCartItem.setShoppingCart(shoppingCart);
    shoppingCartItem.setSku("Sku");
    shoppingCartItem.setSubTotal(new BigDecimal("2.3"));
    shoppingCartItem.setVariant(1L);

    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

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
    manufacturer2.setAuditSection(auditSection6);
    manufacturer2.setCode("Code");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("Image");
    manufacturer2.setMerchantStore(merchantStore7);
    manufacturer2.setOrder(1);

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
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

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

    MerchantStore merchantStore8 = new MerchantStore();
    merchantStore8.setAuditSection(audit5);
    merchantStore8.setCode("Code");
    merchantStore8.setContinueshoppingurl("https://example.org/example");
    merchantStore8.setCountry(country3);
    merchantStore8.setCurrency(currency3);
    merchantStore8.setCurrencyFormatNational(true);
    merchantStore8.setDateBusinessSince("2020-03-01");
    merchantStore8.setDefaultLanguage(defaultLanguage4);
    merchantStore8.setDomainName("Domain Name");
    merchantStore8.setId(1);
    merchantStore8.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore8.setInvoiceTemplate("Invoice Template");
    merchantStore8.setLanguages(new ArrayList<>());
    merchantStore8.setParent(parent3);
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
    merchantStore8.setZone(zone3);

    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");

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

    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);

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
    owner2.setAuditSection(auditSection7);
    owner2.setBilling(billing2);
    owner2.setCompany("Company");
    owner2.setCredentialsResetRequest(credentialsResetRequest2);
    owner2.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(defaultLanguage5);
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

    AuditSection auditSection8 = new AuditSection();
    auditSection8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setModifiedBy("JaneDoe");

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
    type2.setAuditSection(auditSection8);
    type2.setCode("Code");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(merchantStore11);
    type2.setVisible(true);

    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection5);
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

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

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

    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(new AuditSection());
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);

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

    MerchantStore merchantStore12 = new MerchantStore();
    merchantStore12.setAuditSection(audit6);
    merchantStore12.setCode("Code");
    merchantStore12.setContinueshoppingurl("https://example.org/example");
    merchantStore12.setCountry(country4);
    merchantStore12.setCurrency(currency4);
    merchantStore12.setCurrencyFormatNational(true);
    merchantStore12.setDateBusinessSince("2020-03-01");
    merchantStore12.setDefaultLanguage(defaultLanguage6);
    merchantStore12.setDomainName("Domain Name");
    merchantStore12.setId(1);
    merchantStore12.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore12.setInvoiceTemplate("Invoice Template");
    merchantStore12.setLanguages(new ArrayList<>());
    merchantStore12.setParent(parent4);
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
    merchantStore12.setZone(zone4);

    ProductOption productOption = new ProductOption();
    productOption.setCode("Code");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(merchantStore12);
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);

    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

    Language defaultLanguage7 = new Language();
    defaultLanguage7.setAuditSection(new AuditSection());
    defaultLanguage7.setCode("Code");
    defaultLanguage7.setId(1);
    defaultLanguage7.setSortOrder(1);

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

    MerchantStore merchantStore13 = new MerchantStore();
    merchantStore13.setAuditSection(audit7);
    merchantStore13.setCode("Code");
    merchantStore13.setContinueshoppingurl("https://example.org/example");
    merchantStore13.setCountry(country5);
    merchantStore13.setCurrency(currency5);
    merchantStore13.setCurrencyFormatNational(true);
    merchantStore13.setDateBusinessSince("2020-03-01");
    merchantStore13.setDefaultLanguage(defaultLanguage7);
    merchantStore13.setDomainName("Domain Name");
    merchantStore13.setId(1);
    merchantStore13.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore13.setInvoiceTemplate("Invoice Template");
    merchantStore13.setLanguages(new ArrayList<>());
    merchantStore13.setParent(parent5);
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
    merchantStore13.setZone(zone5);

    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("Code");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    MockMultipartFile image =
        new MockMultipartFile("Name", new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    productOptionValue.setImage(image);
    productOptionValue.setMerchantStore(merchantStore13);
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);

    ProductAttribute productAttribute = new ProductAttribute();
    productAttribute.setAttributeAdditionalWeight("Attribute Additional Weight");
    productAttribute.setAttributeDefault(true);
    productAttribute.setAttributeDiscounted(true);
    productAttribute.setAttributeDisplayOnly(true);
    productAttribute.setAttributePrice("Attribute Price");
    productAttribute.setAttributeRequired(true);
    productAttribute.setAttributeSortOrder("asc");
    productAttribute.setId(1L);
    productAttribute.setProduct(product2);
    productAttribute.setProductAttributeIsFree(true);
    productAttribute.setProductAttributePrice(new BigDecimal("2.3"));
    productAttribute.setProductAttributeWeight(new BigDecimal("2.3"));
    productAttribute.setProductOption(productOption);
    productAttribute.setProductOptionSortOrder(1);
    productAttribute.setProductOptionValue(productOptionValue);

    // Act
    ShoppingCartAttributeItem actualShoppingCartAttributeItem =
        new ShoppingCartAttributeItem(shoppingCartItem, productAttribute);

    // Assert
    assertNull(actualShoppingCartAttributeItem.getId());
    assertEquals(1L, actualShoppingCartAttributeItem.getProductAttributeId().longValue());
    assertTrue(actualShoppingCartAttributeItem.isNew());
    assertSame(productAttribute, actualShoppingCartAttributeItem.getProductAttribute());
    assertSame(shoppingCartItem, actualShoppingCartAttributeItem.getShoppingCartItem());
  }

  /**
   * Test {@link ShoppingCartAttributeItem#ShoppingCartAttributeItem(ShoppingCartItem, Long)}.
   *
   * <p>Method under test: {@link
   * ShoppingCartAttributeItem#ShoppingCartAttributeItem(ShoppingCartItem, Long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShoppingCartAttributeItem.<init>(ShoppingCartItem, Long)"})
  public void testNewShoppingCartAttributeItem3() {
    // Arrange
    ShoppingCartItem shoppingCartItem = mock(ShoppingCartItem.class);

    // Act
    ShoppingCartAttributeItem actualShoppingCartAttributeItem =
        new ShoppingCartAttributeItem(shoppingCartItem, 1L);

    // Assert
    assertNull(actualShoppingCartAttributeItem.getProductAttribute());
    assertNull(actualShoppingCartAttributeItem.getId());
    AuditSection auditSection = actualShoppingCartAttributeItem.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertEquals(1L, actualShoppingCartAttributeItem.getProductAttributeId().longValue());
    assertTrue(actualShoppingCartAttributeItem.isNew());
    assertSame(shoppingCartItem, actualShoppingCartAttributeItem.getShoppingCartItem());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ShoppingCartAttributeItem#setAuditSection(AuditSection)}
   *   <li>{@link ShoppingCartAttributeItem#setId(Long)}
   *   <li>{@link ShoppingCartAttributeItem#setProductAttribute(ProductAttribute)}
   *   <li>{@link ShoppingCartAttributeItem#setProductAttributeId(Long)}
   *   <li>{@link ShoppingCartAttributeItem#setShoppingCartItem(ShoppingCartItem)}
   *   <li>{@link ShoppingCartAttributeItem#getAuditSection()}
   *   <li>{@link ShoppingCartAttributeItem#getProductAttribute()}
   *   <li>{@link ShoppingCartAttributeItem#getProductAttributeId()}
   *   <li>{@link ShoppingCartAttributeItem#getShoppingCartItem()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "AuditSection ShoppingCartAttributeItem.getAuditSection()",
    "ProductAttribute ShoppingCartAttributeItem.getProductAttribute()",
    "Long ShoppingCartAttributeItem.getProductAttributeId()",
    "ShoppingCartItem ShoppingCartAttributeItem.getShoppingCartItem()",
    "void ShoppingCartAttributeItem.setAuditSection(AuditSection)",
    "void ShoppingCartAttributeItem.setId(Long)",
    "void ShoppingCartAttributeItem.setProductAttribute(ProductAttribute)",
    "void ShoppingCartAttributeItem.setProductAttributeId(Long)",
    "void ShoppingCartAttributeItem.setShoppingCartItem(ShoppingCartItem)"
  })
  public void testGettersAndSetters() throws IOException {
    // Arrange
    ShoppingCartAttributeItem shoppingCartAttributeItem = new ShoppingCartAttributeItem();

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    // Act
    shoppingCartAttributeItem.setAuditSection(audit);
    shoppingCartAttributeItem.setId(1L);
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
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(new Country());
    merchantStore.setCurrency(new Currency());
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(new Language());
    merchantStore.setDomainName("Domain Name");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Invoice Template");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(new MerchantStore());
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
    merchantStore.setZone(new Zone());
    Manufacturer manufacturer = new Manufacturer();
    manufacturer.setAuditSection(auditSection2);
    manufacturer.setCode("Code");
    manufacturer.setDescriptions(new HashSet<>());
    manufacturer.setId(1L);
    manufacturer.setImage("Image");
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
    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit2);
    merchantStore2.setCode("Code");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country);
    merchantStore2.setCurrency(currency);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage);
    merchantStore2.setDomainName("Domain Name");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Invoice Template");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent);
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
    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);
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
    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(new AuditSection());
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(new Country());
    merchantStore3.setCurrency(new Currency());
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(new Language());
    merchantStore3.setDomainName("Domain Name");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Invoice Template");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(new MerchantStore());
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
    merchantStore3.setZone(new Zone());
    Customer owner = new Customer();
    owner.setAnonymous(true);
    owner.setAttributes(new HashSet<>());
    owner.setAuditSection(auditSection3);
    owner.setBilling(billing);
    owner.setCompany("Company");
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
    owner.setNick("Nick");
    owner.setPassword("iloveyou");
    owner.setProvider("Provider");
    owner.setReviews(new ArrayList<>());
    owner.setShowBillingStateList("Show Billing State List");
    owner.setShowCustomerStateList("Show Customer State List");
    owner.setShowDeliveryStateList("Show Delivery State List");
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
    ProductType type = new ProductType();
    type.setAllowAddToCart(true);
    type.setAuditSection(auditSection4);
    type.setCode("Code");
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
    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);
    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(new AuditSection());
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(new Country());
    parent2.setCurrency(new Currency());
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(new Language());
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(new MerchantStore());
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
    parent2.setZone(new Zone());
    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");
    MerchantStore merchantStore6 = new MerchantStore();
    merchantStore6.setAuditSection(audit3);
    merchantStore6.setCode("Code");
    merchantStore6.setContinueshoppingurl("https://example.org/example");
    merchantStore6.setCountry(country2);
    merchantStore6.setCurrency(currency2);
    merchantStore6.setCurrencyFormatNational(true);
    merchantStore6.setDateBusinessSince("2020-03-01");
    merchantStore6.setDefaultLanguage(defaultLanguage3);
    merchantStore6.setDomainName("Domain Name");
    merchantStore6.setId(1);
    merchantStore6.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore6.setInvoiceTemplate("Invoice Template");
    merchantStore6.setLanguages(new ArrayList<>());
    merchantStore6.setParent(parent2);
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
    merchantStore6.setZone(zone2);
    ProductOption productOption = new ProductOption();
    productOption.setCode("Code");
    productOption.setDescriptions(new HashSet<>());
    productOption.setDescriptionsList(new ArrayList<>());
    productOption.setId(1L);
    productOption.setMerchantStore(merchantStore6);
    productOption.setProductOptionSortOrder(1);
    productOption.setProductOptionType("42");
    productOption.setReadOnly(true);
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
    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);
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
    MerchantStore merchantStore7 = new MerchantStore();
    merchantStore7.setAuditSection(audit4);
    merchantStore7.setCode("Code");
    merchantStore7.setContinueshoppingurl("https://example.org/example");
    merchantStore7.setCountry(country3);
    merchantStore7.setCurrency(currency3);
    merchantStore7.setCurrencyFormatNational(true);
    merchantStore7.setDateBusinessSince("2020-03-01");
    merchantStore7.setDefaultLanguage(defaultLanguage4);
    merchantStore7.setDomainName("Domain Name");
    merchantStore7.setId(1);
    merchantStore7.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore7.setInvoiceTemplate("Invoice Template");
    merchantStore7.setLanguages(new ArrayList<>());
    merchantStore7.setParent(parent3);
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
    merchantStore7.setZone(zone3);
    ProductOptionValue productOptionValue = new ProductOptionValue();
    productOptionValue.setCode("Code");
    productOptionValue.setDescriptions(new HashSet<>());
    productOptionValue.setDescriptionsList(new ArrayList<>());
    productOptionValue.setId(1L);
    MockMultipartFile image =
        new MockMultipartFile("Name", new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));
    productOptionValue.setImage(image);
    productOptionValue.setMerchantStore(merchantStore7);
    productOptionValue.setProductOptionDisplayOnly(true);
    productOptionValue.setProductOptionValueImage("42");
    productOptionValue.setProductOptionValueSortOrder(42);
    ProductAttribute productAttribute = new ProductAttribute();
    productAttribute.setAttributeAdditionalWeight("Attribute Additional Weight");
    productAttribute.setAttributeDefault(true);
    productAttribute.setAttributeDiscounted(true);
    productAttribute.setAttributeDisplayOnly(true);
    productAttribute.setAttributePrice("Attribute Price");
    productAttribute.setAttributeRequired(true);
    productAttribute.setAttributeSortOrder("asc");
    productAttribute.setId(1L);
    productAttribute.setProduct(product);
    productAttribute.setProductAttributeIsFree(true);
    productAttribute.setProductAttributePrice(new BigDecimal("2.3"));
    productAttribute.setProductAttributeWeight(new BigDecimal("2.3"));
    productAttribute.setProductOption(productOption);
    productAttribute.setProductOptionSortOrder(1);
    productAttribute.setProductOptionValue(productOptionValue);
    shoppingCartAttributeItem.setProductAttribute(productAttribute);
    shoppingCartAttributeItem.setProductAttributeId(1L);
    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");
    ProductAvailability productAvailability = new ProductAvailability();
    productAvailability.setAuditSection(new AuditSection());
    productAvailability.setAvailable(true);
    productAvailability.setDimensions(new ProductDimensions());
    productAvailability.setId(1L);
    productAvailability.setMerchantStore(new MerchantStore());
    productAvailability.setOwner("Owner");
    productAvailability.setPrices(new HashSet<>());
    productAvailability.setProduct(new Product());
    productAvailability.setProductDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productAvailability.setProductIsAlwaysFreeShipping(true);
    productAvailability.setProductQuantity(1);
    productAvailability.setProductQuantityOrderMax(1);
    productAvailability.setProductQuantityOrderMin(1);
    productAvailability.setProductStatus(true);
    productAvailability.setProductVariant(new ProductVariant());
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
    FinalPrice finalPrice = new FinalPrice();
    finalPrice.setAdditionalPrices(new ArrayList<>());
    finalPrice.setDefaultPrice(true);
    finalPrice.setDiscountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    finalPrice.setDiscountPercent(3);
    finalPrice.setDiscounted(true);
    finalPrice.setDiscountedPrice(new BigDecimal("2.3"));
    finalPrice.setFinalPrice(new BigDecimal("2.3"));
    finalPrice.setOriginalPrice(new BigDecimal("2.3"));
    finalPrice.setProductPrice(productPrice);
    finalPrice.setStringDiscountedPrice("3");
    finalPrice.setStringPrice("String Price");
    AuditSection auditSection5 = new AuditSection();
    auditSection5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection5.setModifiedBy("JaneDoe");
    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");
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
    Manufacturer manufacturer2 = new Manufacturer();
    manufacturer2.setAuditSection(auditSection6);
    manufacturer2.setCode("Code");
    manufacturer2.setDescriptions(new HashSet<>());
    manufacturer2.setId(1L);
    manufacturer2.setImage("Image");
    manufacturer2.setMerchantStore(merchantStore8);
    manufacturer2.setOrder(1);
    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");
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
    Language defaultLanguage5 = new Language();
    defaultLanguage5.setAuditSection(new AuditSection());
    defaultLanguage5.setCode("Code");
    defaultLanguage5.setId(1);
    defaultLanguage5.setSortOrder(1);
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
    MerchantStore merchantStore9 = new MerchantStore();
    merchantStore9.setAuditSection(audit6);
    merchantStore9.setCode("Code");
    merchantStore9.setContinueshoppingurl("https://example.org/example");
    merchantStore9.setCountry(country4);
    merchantStore9.setCurrency(currency4);
    merchantStore9.setCurrencyFormatNational(true);
    merchantStore9.setDateBusinessSince("2020-03-01");
    merchantStore9.setDefaultLanguage(defaultLanguage5);
    merchantStore9.setDomainName("Domain Name");
    merchantStore9.setId(1);
    merchantStore9.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore9.setInvoiceTemplate("Invoice Template");
    merchantStore9.setLanguages(new ArrayList<>());
    merchantStore9.setParent(parent4);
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
    merchantStore9.setZone(zone4);
    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");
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
    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(new AuditSection());
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);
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
    Customer owner2 = new Customer();
    owner2.setAnonymous(true);
    owner2.setAttributes(new HashSet<>());
    owner2.setAuditSection(auditSection7);
    owner2.setBilling(billing2);
    owner2.setCompany("Company");
    owner2.setCredentialsResetRequest(credentialsResetRequest2);
    owner2.setCustomerReviewAvg(new BigDecimal("2.3"));
    owner2.setCustomerReviewCount(3);
    owner2.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    owner2.setDefaultLanguage(defaultLanguage6);
    owner2.setDelivery(delivery2);
    owner2.setEmailAddress("42 Main St");
    owner2.setGender(CustomerGender.M);
    owner2.setGroups(new ArrayList<>());
    owner2.setId(1L);
    owner2.setMerchantStore(merchantStore10);
    owner2.setNick("Nick");
    owner2.setPassword("iloveyou");
    owner2.setProvider("Provider");
    owner2.setReviews(new ArrayList<>());
    owner2.setShowBillingStateList("Show Billing State List");
    owner2.setShowCustomerStateList("Show Customer State List");
    owner2.setShowDeliveryStateList("Show Delivery State List");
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
    TaxClass taxClass2 = new TaxClass();
    taxClass2.setCode("Code");
    taxClass2.setId(1L);
    taxClass2.setMerchantStore(merchantStore11);
    taxClass2.setTaxRates(new ArrayList<>());
    taxClass2.setTitle("Dr");
    AuditSection auditSection8 = new AuditSection();
    auditSection8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection8.setModifiedBy("JaneDoe");
    MerchantStore merchantStore12 = new MerchantStore();
    merchantStore12.setAuditSection(new AuditSection());
    merchantStore12.setCode("Code");
    merchantStore12.setContinueshoppingurl("https://example.org/example");
    merchantStore12.setCountry(new Country());
    merchantStore12.setCurrency(new Currency());
    merchantStore12.setCurrencyFormatNational(true);
    merchantStore12.setDateBusinessSince("2020-03-01");
    merchantStore12.setDefaultLanguage(new Language());
    merchantStore12.setDomainName("Domain Name");
    merchantStore12.setId(1);
    merchantStore12.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore12.setInvoiceTemplate("Invoice Template");
    merchantStore12.setLanguages(new ArrayList<>());
    merchantStore12.setParent(new MerchantStore());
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
    merchantStore12.setZone(new Zone());
    ProductType type2 = new ProductType();
    type2.setAllowAddToCart(true);
    type2.setAuditSection(auditSection8);
    type2.setCode("Code");
    type2.setDescriptions(new HashSet<>());
    type2.setId(1L);
    type2.setMerchantStore(merchantStore12);
    type2.setVisible(true);
    Product product2 = new Product();
    product2.setAttributes(new HashSet<>());
    product2.setAuditSection(auditSection5);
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
    product2.setMerchantStore(merchantStore9);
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
    AuditSection audit7 = new AuditSection();
    audit7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit7.setModifiedBy("JaneDoe");
    AuditSection audit8 = new AuditSection();
    audit8.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit8.setModifiedBy("JaneDoe");
    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());
    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);
    Language defaultLanguage7 = new Language();
    defaultLanguage7.setAuditSection(new AuditSection());
    defaultLanguage7.setCode("Code");
    defaultLanguage7.setId(1);
    defaultLanguage7.setSortOrder(1);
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
    MerchantStore merchantStore13 = new MerchantStore();
    merchantStore13.setAuditSection(audit8);
    merchantStore13.setCode("Code");
    merchantStore13.setContinueshoppingurl("https://example.org/example");
    merchantStore13.setCountry(country5);
    merchantStore13.setCurrency(currency5);
    merchantStore13.setCurrencyFormatNational(true);
    merchantStore13.setDateBusinessSince("2020-03-01");
    merchantStore13.setDefaultLanguage(defaultLanguage7);
    merchantStore13.setDomainName("Domain Name");
    merchantStore13.setId(1);
    merchantStore13.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore13.setInvoiceTemplate("Invoice Template");
    merchantStore13.setLanguages(new ArrayList<>());
    merchantStore13.setParent(parent5);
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
    merchantStore13.setZone(zone5);
    ShoppingCart shoppingCart = new ShoppingCart();
    shoppingCart.setAuditSection(audit7);
    shoppingCart.setCustomerId(1L);
    shoppingCart.setId(1L);
    shoppingCart.setIpAddress("42 Main St");
    shoppingCart.setLineItems(new HashSet<>());
    shoppingCart.setMerchantStore(merchantStore13);
    shoppingCart.setObsolete(true);
    shoppingCart.setOrderId(1L);
    shoppingCart.setPromoAdded(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    shoppingCart.setPromoCode("Promo Code");
    shoppingCart.setShoppingCartCode("Shopping Cart Code");
    ShoppingCartItem shoppingCartItem = new ShoppingCartItem();
    shoppingCartItem.setAttributes(new HashSet<>());
    shoppingCartItem.setAuditSection(audit5);
    shoppingCartItem.setFinalPrice(finalPrice);
    shoppingCartItem.setId(1L);
    shoppingCartItem.setItemPrice(new BigDecimal("2.3"));
    shoppingCartItem.setObsolete(true);
    shoppingCartItem.setProduct(product2);
    shoppingCartItem.setProductId(1L);
    shoppingCartItem.setProductVirtual(true);
    shoppingCartItem.setQuantity(1);
    shoppingCartItem.setShoppingCart(shoppingCart);
    shoppingCartItem.setSku("Sku");
    shoppingCartItem.setSubTotal(new BigDecimal("2.3"));
    shoppingCartItem.setVariant(1L);
    shoppingCartAttributeItem.setShoppingCartItem(shoppingCartItem);
    AuditSection actualAuditSection = shoppingCartAttributeItem.getAuditSection();
    ProductAttribute actualProductAttribute = shoppingCartAttributeItem.getProductAttribute();
    Long actualProductAttributeId = shoppingCartAttributeItem.getProductAttributeId();
    ShoppingCartItem actualShoppingCartItem = shoppingCartAttributeItem.getShoppingCartItem();

    // Assert
    assertEquals(1L, actualProductAttributeId.longValue());
    assertSame(productAttribute, actualProductAttribute);
    assertSame(audit, actualAuditSection);
    assertSame(shoppingCartItem, actualShoppingCartItem);
  }

  /**
   * Test {@link ShoppingCartAttributeItem#getId()}.
   *
   * <p>Method under test: {@link ShoppingCartAttributeItem#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long ShoppingCartAttributeItem.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new ShoppingCartAttributeItem().getId());
  }
}
