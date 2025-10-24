package com.salesmanager.core.model.catalog.product.inventory;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCondition;
import com.salesmanager.core.model.catalog.product.ProductDimensions;
import com.salesmanager.core.model.catalog.product.RentalStatus;
import com.salesmanager.core.model.catalog.product.availability.ProductAvailability;
import com.salesmanager.core.model.catalog.product.manufacturer.Manufacturer;
import com.salesmanager.core.model.catalog.product.price.FinalPrice;
import com.salesmanager.core.model.catalog.product.price.ProductPrice;
import com.salesmanager.core.model.catalog.product.price.ProductPriceType;
import com.salesmanager.core.model.catalog.product.type.ProductType;
import com.salesmanager.core.model.catalog.product.variant.ProductVariant;
import com.salesmanager.core.model.catalog.product.variant.ProductVariantGroup;
import com.salesmanager.core.model.catalog.product.variation.ProductVariation;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.tax.taxclass.TaxClass;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductInventoryDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductInventory}
   *   <li>{@link ProductInventory#setPrice(FinalPrice)}
   *   <li>{@link ProductInventory#setQuantity(long)}
   *   <li>{@link ProductInventory#setSku(String)}
   *   <li>{@link ProductInventory#getPrice()}
   *   <li>{@link ProductInventory#getQuantity()}
   *   <li>{@link ProductInventory#getSku()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductInventory.<init>()",
    "FinalPrice ProductInventory.getPrice()",
    "long ProductInventory.getQuantity()",
    "String ProductInventory.getSku()",
    "void ProductInventory.setPrice(FinalPrice)",
    "void ProductInventory.setQuantity(long)",
    "void ProductInventory.setSku(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductInventory actualProductInventory = new ProductInventory();
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");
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
    Product product = new Product();
    product.setAttributes(new HashSet<>());
    product.setAuditSection(new AuditSection());
    product.setAvailabilities(new HashSet<>());
    product.setAvailable(true);
    product.setCategories(new HashSet<>());
    product.setCondition(ProductCondition.NEW);
    product.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    product.setDescriptions(new HashSet<>());
    product.setId(1L);
    product.setImages(new HashSet<>());
    product.setManufacturer(new Manufacturer());
    product.setMerchantStore(new MerchantStore());
    product.setOwner(new Customer());
    product.setPreOrder(true);
    product.setProductIsFree(true);
    product.setProductOrdered(1);
    product.setProductReviewCount(3);
    product.setProductShipeable(true);
    product.setProductVirtual(true);
    product.setRefSku("Ref Sku");
    product.setRelationships(new HashSet<>());
    product.setRentalDuration(1);
    product.setRentalPeriod(1);
    product.setRentalStatus(RentalStatus.RENTED);
    product.setSku("Sku");
    product.setSortOrder(1);
    product.setTaxClass(new TaxClass());
    product.setType(new ProductType());
    product.setVariants(new HashSet<>());
    ProductVariant productVariant = new ProductVariant();
    productVariant.setAuditSection(new AuditSection());
    productVariant.setAvailabilities(new HashSet<>());
    productVariant.setAvailable(true);
    productVariant.setCode("Code");
    productVariant.setDateAvailable(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    productVariant.setDefaultSelection(true);
    productVariant.setId(1L);
    productVariant.setProduct(new Product());
    productVariant.setProductVariantGroup(new ProductVariantGroup());
    productVariant.setSku("Sku");
    productVariant.setSortOrder(1);
    productVariant.setVariation(new ProductVariation());
    productVariant.setVariationValue(new ProductVariation());
    ProductAvailability productAvailability = new ProductAvailability();
    productAvailability.setAuditSection(audit);
    productAvailability.setAvailable(true);
    productAvailability.setDimensions(new ProductDimensions());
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
    FinalPrice price = new FinalPrice();
    price.setAdditionalPrices(new ArrayList<>());
    price.setDefaultPrice(true);
    price.setDiscountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    price.setDiscountPercent(3);
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setFinalPrice(new BigDecimal("2.3"));
    price.setOriginalPrice(new BigDecimal("2.3"));
    price.setProductPrice(productPrice);
    price.setStringDiscountedPrice("3");
    price.setStringPrice("String Price");
    actualProductInventory.setPrice(price);
    actualProductInventory.setQuantity(1L);
    actualProductInventory.setSku("Sku");
    FinalPrice actualPrice = actualProductInventory.getPrice();
    long actualQuantity = actualProductInventory.getQuantity();

    // Assert
    assertEquals("Sku", actualProductInventory.getSku());
    assertEquals(1L, actualQuantity);
    assertSame(price, actualPrice);
  }
}
