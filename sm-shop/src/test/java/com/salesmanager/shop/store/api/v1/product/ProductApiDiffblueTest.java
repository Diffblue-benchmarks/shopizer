package com.salesmanager.shop.store.api.v1.product;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.salesmanager.core.business.services.catalog.category.CategoryService;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.ProductCondition;
import com.salesmanager.core.model.catalog.product.ProductCriteria;
import com.salesmanager.core.model.catalog.product.RentalStatus;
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
import com.salesmanager.shop.model.catalog.manufacturer.ManufacturerDescription;
import com.salesmanager.shop.model.catalog.manufacturer.ReadableManufacturer;
import com.salesmanager.shop.model.catalog.product.LightPersistableProduct;
import com.salesmanager.shop.model.catalog.product.PersistableProductPrice;
import com.salesmanager.shop.model.catalog.product.ProductDescription;
import com.salesmanager.shop.model.catalog.product.ProductPriceDescription;
import com.salesmanager.shop.model.catalog.product.ReadableImage;
import com.salesmanager.shop.model.catalog.product.ReadableProduct;
import com.salesmanager.shop.model.catalog.product.ReadableProductList;
import com.salesmanager.shop.model.catalog.product.ReadableProductPrice;
import com.salesmanager.shop.model.catalog.product.RentalOwner;
import com.salesmanager.shop.model.catalog.product.product.PersistableProduct;
import com.salesmanager.shop.model.catalog.product.product.PersistableProductInventory;
import com.salesmanager.shop.model.catalog.product.product.ProductSpecification;
import com.salesmanager.shop.model.catalog.product.type.ProductTypeDescription;
import com.salesmanager.shop.model.catalog.product.type.ReadableProductType;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.model.references.DimensionUnitOfMeasure;
import com.salesmanager.shop.model.references.WeightUnitOfMeasure;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.product.facade.ProductCommonFacade;
import com.salesmanager.shop.store.controller.product.facade.ProductFacade;
import com.salesmanager.shop.utils.ImageFilePath;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ProductApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductApiDiffblueTest {
  @MockBean private CategoryService categoryService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean(name = "img")
  private ImageFilePath imageFilePath;

  @Autowired private ProductApi productApi;

  @MockBean private ProductCommonFacade productCommonFacade;

  @MockBean private ProductFacade productFacade;

  @MockBean private ProductService productService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ProductApi#create(PersistableProduct, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductCommonFacade} {@link ProductCommonFacade#saveProduct(MerchantStore,
   *       PersistableProduct, Language)} return one.
   *   <li>Then status {@link StatusResultMatchers#isCreated()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#create(PersistableProduct, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductApi.create(PersistableProduct, MerchantStore, Language)"
  })
  public void testCreate_givenProductCommonFacadeSaveProductReturnOne_thenStatusIsCreated()
      throws Exception {
    // Arrange
    when(productCommonFacade.saveProduct(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProduct>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProduct persistableProduct = new PersistableProduct();
    persistableProduct.setAttributes(new ArrayList<>());
    persistableProduct.setAvailable(true);
    persistableProduct.setCategories(new ArrayList<>());
    persistableProduct.setCreationDate("2020-03-01");
    persistableProduct.setDateAvailable("2020-03-01");
    persistableProduct.setDescriptions(new ArrayList<>());
    persistableProduct.setId(1L);
    persistableProduct.setImages(new ArrayList<>());
    persistableProduct.setInventory(inventory);
    persistableProduct.setPreOrder(true);
    persistableProduct.setPrice(new BigDecimal("2.3"));
    persistableProduct.setProductIsFree(true);
    persistableProduct.setProductShipeable(true);
    persistableProduct.setProductSpecifications(productSpecifications);
    persistableProduct.setProductVirtual(true);
    persistableProduct.setQuantity(1);
    persistableProduct.setQuantityOrderMaximum(1);
    persistableProduct.setQuantityOrderMinimum(1);
    persistableProduct.setRating(10.0d);
    persistableProduct.setRatingCount(3);
    persistableProduct.setRefSku("Ref Sku");
    persistableProduct.setRentalDuration(1);
    persistableProduct.setRentalPeriod(1);
    persistableProduct.setSku("Sku");
    persistableProduct.setSortOrder(1);
    persistableProduct.setType("Type");
    persistableProduct.setVariants(new ArrayList<>());
    persistableProduct.setVisible(true);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProduct));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isCreated())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"id\":1}"));
  }

  /**
   * Test {@link ProductApi#create(PersistableProduct, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#create(PersistableProduct, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.entity.Entity ProductApi.create(PersistableProduct, MerchantStore, Language)"
  })
  public void testCreate_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(productCommonFacade.saveProduct(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProduct>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProduct persistableProduct = new PersistableProduct();
    persistableProduct.setAttributes(new ArrayList<>());
    persistableProduct.setAvailable(true);
    persistableProduct.setCategories(new ArrayList<>());
    persistableProduct.setCreationDate("2020-03-01");
    persistableProduct.setDateAvailable("2020-03-01");
    persistableProduct.setDescriptions(new ArrayList<>());
    persistableProduct.setId(1L);
    persistableProduct.setImages(new ArrayList<>());
    persistableProduct.setInventory(inventory);
    persistableProduct.setPreOrder(true);
    persistableProduct.setPrice(new BigDecimal("2.3"));
    persistableProduct.setProductIsFree(true);
    persistableProduct.setProductShipeable(true);
    persistableProduct.setProductSpecifications(productSpecifications);
    persistableProduct.setProductVirtual(true);
    persistableProduct.setQuantity(1);
    persistableProduct.setQuantityOrderMaximum(1);
    persistableProduct.setQuantityOrderMinimum(1);
    persistableProduct.setRating(10.0d);
    persistableProduct.setRatingCount(3);
    persistableProduct.setRefSku("Ref Sku");
    persistableProduct.setRentalDuration(1);
    persistableProduct.setRentalPeriod(1);
    persistableProduct.setSku("Sku");
    persistableProduct.setSortOrder(1);
    persistableProduct.setType("Type");
    persistableProduct.setVariants(new ArrayList<>());
    persistableProduct.setVisible(true);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/private/product")
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProduct));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductApi#update(Long, LightPersistableProduct, MerchantStore, Language)} with
   * {@code id}, {@code product}, {@code merchantStore}, {@code language}.
   *
   * <p>Method under test: {@link ProductApi#update(Long, LightPersistableProduct, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.update(Long, LightPersistableProduct, MerchantStore, Language)"
  })
  public void testUpdateWithIdProductMerchantStoreLanguage() throws Exception {
    // Arrange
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
    when(productService.getById(Mockito.<Long>any())).thenReturn(product);

    LightPersistableProduct lightPersistableProduct = new LightPersistableProduct();
    lightPersistableProduct.setAvailable(true);
    lightPersistableProduct.setPrice("Price");
    lightPersistableProduct.setProductShipeable(true);
    lightPersistableProduct.setQuantity(1);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/product/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(lightPersistableProduct));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }

  /**
   * Test {@link ProductApi#update(Long, PersistableProduct, MerchantStore, HttpServletRequest,
   * HttpServletResponse)} with {@code id}, {@code product}, {@code merchantStore}, {@code request},
   * {@code response}.
   *
   * <p>Method under test: {@link ProductApi#update(Long, PersistableProduct, MerchantStore,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.update(Long, PersistableProduct, MerchantStore, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdateWithIdProductMerchantStoreRequestResponse() throws Exception {
    // Arrange
    when(productCommonFacade.saveProduct(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProduct>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProduct persistableProduct = new PersistableProduct();
    persistableProduct.setAttributes(new ArrayList<>());
    persistableProduct.setAvailable(true);
    persistableProduct.setCategories(new ArrayList<>());
    persistableProduct.setCreationDate("2020-03-01");
    persistableProduct.setDateAvailable("2020-03-01");
    persistableProduct.setDescriptions(new ArrayList<>());
    persistableProduct.setId(1L);
    persistableProduct.setImages(new ArrayList<>());
    persistableProduct.setInventory(inventory);
    persistableProduct.setPreOrder(true);
    persistableProduct.setPrice(new BigDecimal("2.3"));
    persistableProduct.setProductIsFree(true);
    persistableProduct.setProductShipeable(true);
    persistableProduct.setProductSpecifications(productSpecifications);
    persistableProduct.setProductVirtual(true);
    persistableProduct.setQuantity(1);
    persistableProduct.setQuantityOrderMaximum(1);
    persistableProduct.setQuantityOrderMinimum(1);
    persistableProduct.setRating(10.0d);
    persistableProduct.setRatingCount(3);
    persistableProduct.setRefSku("Ref Sku");
    persistableProduct.setRentalDuration(1);
    persistableProduct.setRentalPeriod(1);
    persistableProduct.setSku("Sku");
    persistableProduct.setSortOrder(1);
    persistableProduct.setType("Type");
    persistableProduct.setVariants(new ArrayList<>());
    persistableProduct.setVisible(true);

    MockHttpServletRequestBuilder putResult =
        MockMvcRequestBuilders.put("/api/v1/private/product/{id}", "Uri Vars", "Uri Vars");

    MockHttpServletRequestBuilder requestBuilder =
        putResult
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProduct));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"UriVars\\\","
                        + " For input string: \\\"UriVars\\\"\"}"));
  }

  /**
   * Test {@link ProductApi#update(Long, PersistableProduct, MerchantStore, HttpServletRequest,
   * HttpServletResponse)} with {@code id}, {@code product}, {@code merchantStore}, {@code request},
   * {@code response}.
   *
   * <ul>
   *   <li>Then status five hundred three.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#update(Long, PersistableProduct, MerchantStore,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.update(Long, PersistableProduct, MerchantStore, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdateWithIdProductMerchantStoreRequestResponse_thenStatusFiveHundredThree()
      throws Exception {
    // Arrange
    when(productCommonFacade.saveProduct(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProduct>any(),
            Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProduct persistableProduct = new PersistableProduct();
    persistableProduct.setAttributes(new ArrayList<>());
    persistableProduct.setAvailable(true);
    persistableProduct.setCategories(new ArrayList<>());
    persistableProduct.setCreationDate("2020-03-01");
    persistableProduct.setDateAvailable("2020-03-01");
    persistableProduct.setDescriptions(new ArrayList<>());
    persistableProduct.setId(1L);
    persistableProduct.setImages(new ArrayList<>());
    persistableProduct.setInventory(inventory);
    persistableProduct.setPreOrder(true);
    persistableProduct.setPrice(new BigDecimal("2.3"));
    persistableProduct.setProductIsFree(true);
    persistableProduct.setProductShipeable(true);
    persistableProduct.setProductSpecifications(productSpecifications);
    persistableProduct.setProductVirtual(true);
    persistableProduct.setQuantity(1);
    persistableProduct.setQuantityOrderMaximum(1);
    persistableProduct.setQuantityOrderMinimum(1);
    persistableProduct.setRating(10.0d);
    persistableProduct.setRatingCount(3);
    persistableProduct.setRefSku("Ref Sku");
    persistableProduct.setRentalDuration(1);
    persistableProduct.setRentalPeriod(1);
    persistableProduct.setSku("Sku");
    persistableProduct.setSortOrder(1);
    persistableProduct.setType("Type");
    persistableProduct.setVariants(new ArrayList<>());
    persistableProduct.setVisible(true);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProduct));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(503));
  }

  /**
   * Test {@link ProductApi#update(Long, PersistableProduct, MerchantStore, HttpServletRequest,
   * HttpServletResponse)} with {@code id}, {@code product}, {@code merchantStore}, {@code request},
   * {@code response}.
   *
   * <ul>
   *   <li>Then status four hundred.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#update(Long, PersistableProduct, MerchantStore,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.update(Long, PersistableProduct, MerchantStore, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdateWithIdProductMerchantStoreRequestResponse_thenStatusFourHundred()
      throws Exception {
    // Arrange
    when(productCommonFacade.saveProduct(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProduct>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProduct persistableProduct = new PersistableProduct();
    persistableProduct.setAttributes(new ArrayList<>());
    persistableProduct.setAvailable(true);
    persistableProduct.setCategories(new ArrayList<>());
    persistableProduct.setCreationDate("2020-03-01");
    persistableProduct.setDateAvailable("2020-03-01");
    persistableProduct.setDescriptions(new ArrayList<>());
    persistableProduct.setId(2L);
    persistableProduct.setImages(new ArrayList<>());
    persistableProduct.setInventory(inventory);
    persistableProduct.setPreOrder(true);
    persistableProduct.setPrice(new BigDecimal("2.3"));
    persistableProduct.setProductIsFree(true);
    persistableProduct.setProductShipeable(true);
    persistableProduct.setProductSpecifications(productSpecifications);
    persistableProduct.setProductVirtual(true);
    persistableProduct.setQuantity(1);
    persistableProduct.setQuantityOrderMaximum(1);
    persistableProduct.setQuantityOrderMinimum(1);
    persistableProduct.setRating(10.0d);
    persistableProduct.setRatingCount(3);
    persistableProduct.setRefSku("Ref Sku");
    persistableProduct.setRentalDuration(1);
    persistableProduct.setRentalPeriod(1);
    persistableProduct.setSku("Sku");
    persistableProduct.setSortOrder(1);
    persistableProduct.setType("Type");
    persistableProduct.setVariants(new ArrayList<>());
    persistableProduct.setVisible(true);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProduct));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400));
  }

  /**
   * Test {@link ProductApi#update(Long, PersistableProduct, MerchantStore, HttpServletRequest,
   * HttpServletResponse)} with {@code id}, {@code product}, {@code merchantStore}, {@code request},
   * {@code response}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#update(Long, PersistableProduct, MerchantStore,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.update(Long, PersistableProduct, MerchantStore, HttpServletRequest, HttpServletResponse)"
  })
  public void testUpdateWithIdProductMerchantStoreRequestResponse_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(productCommonFacade.saveProduct(
            Mockito.<MerchantStore>any(),
            Mockito.<PersistableProduct>any(),
            Mockito.<Language>any()))
        .thenReturn(1L);

    PersistableProductPrice price = new PersistableProductPrice();
    price.setCode("Code");
    price.setDefaultPrice(true);
    price.setDescriptions(new ArrayList<>());
    price.setDiscountEndDate("2020-03-01");
    price.setDiscountStartDate("2020-03-01");
    price.setDiscounted(true);
    price.setDiscountedPrice(new BigDecimal("2.3"));
    price.setId(1L);
    price.setPrice(new BigDecimal("2.3"));
    price.setProductAvailabilityId(1L);
    price.setSku("Sku");

    PersistableProductInventory inventory = new PersistableProductInventory();
    inventory.setPrice(price);
    inventory.setQuantity(1);
    inventory.setSku("Sku");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    PersistableProduct persistableProduct = new PersistableProduct();
    persistableProduct.setAttributes(new ArrayList<>());
    persistableProduct.setAvailable(true);
    persistableProduct.setCategories(new ArrayList<>());
    persistableProduct.setCreationDate("2020-03-01");
    persistableProduct.setDateAvailable("2020-03-01");
    persistableProduct.setDescriptions(new ArrayList<>());
    persistableProduct.setId(1L);
    persistableProduct.setImages(new ArrayList<>());
    persistableProduct.setInventory(inventory);
    persistableProduct.setPreOrder(true);
    persistableProduct.setPrice(new BigDecimal("2.3"));
    persistableProduct.setProductIsFree(true);
    persistableProduct.setProductShipeable(true);
    persistableProduct.setProductSpecifications(productSpecifications);
    persistableProduct.setProductVirtual(true);
    persistableProduct.setQuantity(1);
    persistableProduct.setQuantityOrderMaximum(1);
    persistableProduct.setQuantityOrderMinimum(1);
    persistableProduct.setRating(10.0d);
    persistableProduct.setRatingCount(3);
    persistableProduct.setRefSku("Ref Sku");
    persistableProduct.setRentalDuration(1);
    persistableProduct.setRentalPeriod(1);
    persistableProduct.setSku("Sku");
    persistableProduct.setSortOrder(1);
    persistableProduct.setType("Type");
    persistableProduct.setVariants(new ArrayList<>());
    persistableProduct.setVisible(true);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.put("/api/v1/private/product/{id}", 1L)
            .contentType(MediaType.APPLICATION_JSON)
            .content(
                JsonMapper.builder()
                    .findAndAddModules()
                    .build()
                    .writeValueAsString(persistableProduct));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }

  /**
   * Test {@link ProductApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given array of {@link Object} with one.
   *   <li>When {@code Id}.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_givenArrayOfObjectWithOne_whenId_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    doNothing()
        .when(productCommonFacade)
        .deleteProduct(Mockito.<Long>any(), Mockito.<MerchantStore>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/{id}", "Id");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"Id\\\", For"
                        + " input string: \\\"Id\\\"\"}"));
  }

  /**
   * Test {@link ProductApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductCommonFacade} {@link ProductCommonFacade#deleteProduct(Long,
   *       MerchantStore)} does nothing.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_givenProductCommonFacadeDeleteProductDoesNothing_thenStatusIsOk()
      throws Exception {
    // Arrange
    doNothing()
        .when(productCommonFacade)
        .deleteProduct(Mockito.<Long>any(), Mockito.<MerchantStore>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }

  /**
   * Test {@link ProductApi#delete(Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#delete(Long, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductApi.delete(Long, MerchantStore, Language)"})
  public void testDelete_thenStatusIsNotFound() throws Exception {
    // Arrange
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(productCommonFacade)
        .deleteProduct(Mockito.<Long>any(), Mockito.<MerchantStore>any());

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete("/api/v1/private/product/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList() throws Exception {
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

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(geoZone4);
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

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

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency5 = new Currency();
    currency5.setId(1L);
    currency5.setName("Name");
    currency5.setSupported(true);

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

    MerchantStore parent5 = new MerchantStore();
    parent5.setAuditSection(audit5);
    parent5.setCode("Code");
    parent5.setContinueshoppingurl("https://example.org/example");
    parent5.setCountry(country7);
    parent5.setCurrency(currency5);
    parent5.setCurrencyFormatNational(true);
    parent5.setDateBusinessSince("2020-03-01");
    parent5.setDefaultLanguage(defaultLanguage5);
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

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(new GeoZone());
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
    merchantStore2.setAuditSection(audit4);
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

    AuditSection auditSection6 = new AuditSection();
    auditSection6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection6.setModifiedBy("JaneDoe");

    AuditSection audit6 = new AuditSection();
    audit6.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit6.setModifiedBy("JaneDoe");

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(new GeoZone());
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Currency currency6 = new Currency();
    currency6.setId(1L);
    currency6.setName("Name");
    currency6.setSupported(true);

    Language defaultLanguage6 = new Language();
    defaultLanguage6.setAuditSection(new AuditSection());
    defaultLanguage6.setCode("Code");
    defaultLanguage6.setId(1);
    defaultLanguage6.setSortOrder(1);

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

    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(new Country());
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(audit6);
    merchantStore3.setCode("Code");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(country9);
    merchantStore3.setCurrency(currency6);
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(defaultLanguage6);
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

    AuditSection auditSection7 = new AuditSection();
    auditSection7.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection7.setModifiedBy("JaneDoe");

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

    com.salesmanager.core.model.catalog.category.Category parent7 =
        new com.salesmanager.core.model.catalog.category.Category();
    parent7.setAuditSection(new AuditSection());
    parent7.setCategories(new ArrayList<>());
    parent7.setCategoryImage("Category Image");
    parent7.setCategoryStatus(true);
    parent7.setCode("Code");
    parent7.setDepth(2);
    parent7.setDescriptions(new HashSet<>());
    parent7.setFeatured(true);
    parent7.setId(1L);
    parent7.setLineage("Lineage");
    parent7.setMerchantStore(new MerchantStore());
    parent7.setParent(new com.salesmanager.core.model.catalog.category.Category());
    parent7.setSortOrder(1);
    parent7.setVisible(true);

    com.salesmanager.core.model.catalog.category.Category parent8 =
        new com.salesmanager.core.model.catalog.category.Category();
    parent8.setAuditSection(auditSection7);
    parent8.setCategories(new ArrayList<>());
    parent8.setCategoryImage("Category Image");
    parent8.setCategoryStatus(true);
    parent8.setCode("Code");
    parent8.setDepth(2);
    parent8.setDescriptions(new HashSet<>());
    parent8.setFeatured(true);
    parent8.setId(1L);
    parent8.setLineage("Lineage");
    parent8.setMerchantStore(merchantStore4);
    parent8.setParent(parent7);
    parent8.setSortOrder(1);
    parent8.setVisible(true);

    com.salesmanager.core.model.catalog.category.Category parent9 =
        new com.salesmanager.core.model.catalog.category.Category();
    parent9.setAuditSection(auditSection6);
    parent9.setCategories(new ArrayList<>());
    parent9.setCategoryImage("Category Image");
    parent9.setCategoryStatus(true);
    parent9.setCode("Code");
    parent9.setDepth(2);
    parent9.setDescriptions(new HashSet<>());
    parent9.setFeatured(true);
    parent9.setId(1L);
    parent9.setLineage("Lineage");
    parent9.setMerchantStore(merchantStore3);
    parent9.setParent(parent8);
    parent9.setSortOrder(1);
    parent9.setVisible(true);

    com.salesmanager.core.model.catalog.category.Category parent10 =
        new com.salesmanager.core.model.catalog.category.Category();
    parent10.setAuditSection(auditSection4);
    parent10.setCategories(new ArrayList<>());
    parent10.setCategoryImage("Category Image");
    parent10.setCategoryStatus(true);
    parent10.setCode("Code");
    parent10.setDepth(2);
    parent10.setDescriptions(new HashSet<>());
    parent10.setFeatured(true);
    parent10.setId(1L);
    parent10.setLineage("Lineage");
    parent10.setMerchantStore(merchantStore2);
    parent10.setParent(parent9);
    parent10.setSortOrder(1);
    parent10.setVisible(true);

    com.salesmanager.core.model.catalog.category.Category category =
        new com.salesmanager.core.model.catalog.category.Category();
    category.setAuditSection(auditSection);
    category.setCategories(new ArrayList<>());
    category.setCategoryImage("Category Image");
    category.setCategoryStatus(true);
    category.setCode("Code");
    category.setDepth(2);
    category.setDescriptions(new HashSet<>());
    category.setFeatured(true);
    category.setId(1L);
    category.setLineage("Lineage");
    category.setMerchantStore(merchantStore);
    category.setParent(parent10);
    category.setSortOrder(1);
    category.setVisible(true);
    when(categoryService.getBySeUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(category);

    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("slug", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CategoryService}.
   *   <li>When {@link MockMvcRequestBuilders#get(String, Object[])} {@code /api/v1/products}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_givenCategoryService_whenGetApiV1Products_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v1/products");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CategoryService}.
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code category} is
   *       valueOf one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_givenCategoryService_whenParamCategoryIsValueOfOne_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("category", String.valueOf(1L));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CategoryService}.
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code lang} is {@code
   *       foo}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_givenCategoryService_whenParamLangIsFoo_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("lang", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CategoryService}.
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code manufacturer}
   *       is valueOf one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_givenCategoryService_whenParamManufacturerIsValueOfOne_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("manufacturer", String.valueOf(1L));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CategoryService}.
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code name} is {@code
   *       foo}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_givenCategoryService_whenParamNameIsFoo_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("name", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CategoryService}.
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code owner} is
   *       valueOf one.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_givenCategoryService_whenParamOwnerIsValueOfOne_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("owner", String.valueOf(1L));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CategoryService}.
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code sku} is {@code
   *       foo}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_givenCategoryService_whenParamSkuIsFoo_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("sku", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link CategoryService}.
   *   <li>When valueOf {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_givenCategoryService_whenValueOfTrue_thenStatusIsOk() throws Exception {
    // Arrange
    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("available", String.valueOf(true));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"totalPages\":3,\"number\":10,\"recordsTotal\":1,\"recordsFiltered\":1,\"products\":[]}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status five hundred three.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_thenStatusFiveHundredThree() throws Exception {
    // Arrange
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/api/v1/products");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(503));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(categoryService.getBySeUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("slug", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductApi#list(String, Long, String, String, Long, List, String, Long, Integer,
   * String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequestBuilder#param(String, String[])} {@code status} is
   *       {@code foo}.
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#list(String, Long, String, String, Long, List, String,
   * Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProductList ProductApi.list(String, Long, String, String, Long, List, String, Long, Integer, String, Integer, String, Boolean, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testList_whenParamStatusIsFoo_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(categoryService.getBySeUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    ReadableProductList readableProductList = new ReadableProductList();
    readableProductList.setNumber(10);
    readableProductList.setProducts(new ArrayList<>());
    readableProductList.setRecordsFiltered(1);
    readableProductList.setRecordsTotal(1L);
    readableProductList.setTotalPages(3);
    when(productFacade.getProductListsByCriterias(
            Mockito.<MerchantStore>any(), Mockito.<Language>any(), Mockito.<ProductCriteria>any()))
        .thenReturn(readableProductList);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/products").param("slug", "foo").param("status", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductApi#getByfriendlyUrl(String, String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link ProductFacade}.
   *   <li>When {@code https://example.org/example}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#getByfriendlyUrl(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProduct ProductApi.getByfriendlyUrl(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByfriendlyUrl_givenProductFacade_whenHttpsExampleOrgExample()
      throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/product/{friendlyUrl}", "https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound());
  }

  /**
   * Test {@link ProductApi#getByfriendlyUrl(String, String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@link ReadableImage} (default constructor) DefaultImage is {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#getByfriendlyUrl(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProduct ProductApi.getByfriendlyUrl(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByfriendlyUrl_givenReadableImageDefaultImageIsTrue_thenStatusIsOk()
      throws Exception {
    // Arrange
    ReadableImage image = new ReadableImage();
    image.setDefaultImage(true);
    image.setExternalUrl("https://example.org/example");
    image.setId(1L);
    image.setImageName("Image Name");
    image.setImageType(1);
    image.setImageUrl("https://example.org/example");
    image.setOrder(1);
    image.setVideoUrl("https://example.org/example");

    ReadableManufacturer manufacturer = new ReadableManufacturer();
    manufacturer.setCode("Code");
    manufacturer.setDescription(new ManufacturerDescription());
    manufacturer.setId(1L);
    manufacturer.setOrder(1);

    Address address = new Address();
    address.setAddress("42 Main St");
    address.setBillingAddress(true);
    address.setBilstateOther("Bilstate Other");
    address.setCity("Oxford");
    address.setCompany("Company");
    address.setCountry("GB");
    address.setCountryCode("GB");
    address.setFirstName("Jane");
    address.setLastName("Doe");
    address.setLatitude("Latitude");
    address.setLongitude("Longitude");
    address.setPhone("6625550144");
    address.setPostalCode("Postal Code");
    address.setStateProvince("MD");
    address.setZone("Zone");

    RentalOwner owner = new RentalOwner();
    owner.setAddress(address);
    owner.setEmailAddress("42 Main St");
    owner.setFirstName("Jane");
    owner.setId(1L);
    owner.setLastName("Doe");

    ProductPriceDescription description = new ProductPriceDescription();
    description.setDescription("The characteristics of someone or something");
    description.setFriendlyUrl("https://example.org/example");
    description.setHighlights("Highlights");
    description.setId(1L);
    description.setKeyWords("Key Words");
    description.setLanguage("en");
    description.setMetaDescription("Meta Description");
    description.setName("Name");
    description.setPriceAppender("Price Appender");
    description.setTitle("Dr");

    ReadableProductPrice productPrice = new ReadableProductPrice();
    productPrice.setDefaultPrice(true);
    productPrice.setDescription(description);
    productPrice.setDiscounted(true);
    productPrice.setFinalPrice("Final Price");
    productPrice.setId(1L);
    productPrice.setOriginalPrice("Original Price");

    ProductSpecification productSpecifications = new ProductSpecification();
    productSpecifications.setDimensionUnitOfMeasure(DimensionUnitOfMeasure.cm);
    productSpecifications.setHeight(new BigDecimal("2.3"));
    productSpecifications.setLength(new BigDecimal("2.3"));
    productSpecifications.setManufacturer("Manufacturer");
    productSpecifications.setModel("Model");
    productSpecifications.setWeight(new BigDecimal("2.3"));
    productSpecifications.setWeightUnitOfMeasure(WeightUnitOfMeasure.g);
    productSpecifications.setWidth(new BigDecimal("2.3"));

    ReadableProductType type = new ReadableProductType();
    type.setAllowAddToCart(true);
    type.setCode("Code");
    type.setDescription(new ProductTypeDescription());
    type.setId(1L);
    type.setVisible(true);

    ReadableProduct readableProduct = new ReadableProduct();
    readableProduct.setAttributes(new ArrayList<>());
    readableProduct.setAvailable(true);
    readableProduct.setCanBePurchased(true);
    readableProduct.setCategories(new ArrayList<>());
    readableProduct.setCreationDate("2020-03-01");
    readableProduct.setDateAvailable("2020-03-01");
    readableProduct.setDescription(new ProductDescription());
    readableProduct.setDiscounted(true);
    readableProduct.setFinalPrice("Final Price");
    readableProduct.setId(1L);
    readableProduct.setImage(image);
    readableProduct.setImages(new ArrayList<>());
    readableProduct.setManufacturer(manufacturer);
    readableProduct.setOptions(new ArrayList<>());
    readableProduct.setOriginalPrice("Original Price");
    readableProduct.setOwner(owner);
    readableProduct.setPreOrder(true);
    readableProduct.setPrice(new BigDecimal("2.3"));
    readableProduct.setProductIsFree(true);
    readableProduct.setProductPrice(productPrice);
    readableProduct.setProductShipeable(true);
    readableProduct.setProductSpecifications(productSpecifications);
    readableProduct.setProductVirtual(true);
    readableProduct.setProperties(new ArrayList<>());
    readableProduct.setQuantity(1);
    readableProduct.setQuantityOrderMaximum(1);
    readableProduct.setQuantityOrderMinimum(1);
    readableProduct.setRating(10.0d);
    readableProduct.setRatingCount(3);
    readableProduct.setRefSku("Ref Sku");
    readableProduct.setRentalDuration(1);
    readableProduct.setRentalPeriod(1);
    readableProduct.setSku("Sku");
    readableProduct.setSortOrder(1);
    readableProduct.setType(type);
    readableProduct.setVariants(new ArrayList<>());
    readableProduct.setVisible(true);
    when(productFacade.getProductBySeUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenReturn(readableProduct);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/product/{friendlyUrl}", "Friendly Url");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"id\":1,\"productShipeable\":true,\"available\":true,\"visible\":true,\"sortOrder\":1,\"dateAvailable\":\"2020"
                        + "-03-01\",\"creationDate\":\"2020-03-01\",\"price\":2.3,\"quantity\":1,\"sku\":\"Sku\",\"preOrder\":true,\"productVirtual"
                        + "\":true,\"quantityOrderMaximum\":1,\"quantityOrderMinimum\":1,\"productIsFree\":true,\"productSpecifications"
                        + "\":{\"height\":2.3,\"weight\":2.3,\"length\":2.3,\"width\":2.3,\"model\":\"Model\",\"manufacturer\":\"Manufacturer\","
                        + "\"dimensionUnitOfMeasure\":\"cm\",\"weightUnitOfMeasure\":\"g\"},\"rating\":10.0,\"ratingCount\":3,\"refSku\":\"Ref"
                        + " Sku\",\"rentalDuration\":1,\"rentalPeriod\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,\"description"
                        + "\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title\":null},"
                        + "\"productPrice\":{\"id\":1,\"originalPrice\":\"Original Price\",\"finalPrice\":\"Final Price\",\"defaultPrice\":true"
                        + ",\"discounted\":true,\"description\":{\"id\":1,\"language\":\"en\",\"name\":\"Name\",\"description\":\"The characteristics"
                        + " of someone or something\",\"friendlyUrl\":\"https://example.org/example\",\"keyWords\":\"Key Words\",\"highlights"
                        + "\":\"Highlights\",\"metaDescription\":\"Meta Description\",\"title\":\"Dr\",\"priceAppender\":\"Price Appender\"}},"
                        + "\"finalPrice\":\"Final Price\",\"originalPrice\":\"Original Price\",\"discounted\":true,\"image\":{\"id\":1,\"imageName"
                        + "\":\"Image Name\",\"imageUrl\":\"https://example.org/example\",\"externalUrl\":\"https://example.org/example\","
                        + "\"videoUrl\":\"https://example.org/example\",\"imageType\":1,\"order\":1,\"defaultImage\":true},\"images\":[],"
                        + "\"manufacturer\":{\"id\":1,\"code\":\"Code\",\"order\":1,\"description\":{\"id\":0,\"language\":null,\"name\":null,"
                        + "\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title"
                        + "\":null}},\"attributes\":[],\"options\":[],\"variants\":[],\"properties\":[],\"categories\":[],\"type\":{\"id\":1,"
                        + "\"code\":\"Code\",\"visible\":true,\"allowAddToCart\":true,\"description\":{\"id\":0,\"language\":null,\"name\":null"
                        + ",\"description\":null,\"friendlyUrl\":null,\"keyWords\":null,\"highlights\":null,\"metaDescription\":null,\"title"
                        + "\":null}},\"canBePurchased\":true,\"owner\":{\"id\":1,\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"address\":{\"postalCode"
                        + "\":\"Postal Code\",\"countryCode\":\"GB\",\"firstName\":\"Jane\",\"lastName\":\"Doe\",\"bilstateOther\":\"Bilstate"
                        + " Other\",\"company\":\"Company\",\"phone\":\"6625550144\",\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince"
                        + "\":\"MD\",\"billingAddress\":true,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Zone\",\"country\":"
                        + "\"GB\"},\"emailAddress\":\"42 Main St\"}}"));
  }

  /**
   * Test {@link ProductApi#getByfriendlyUrl(String, String, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"404","message":"An error occurred"}}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#getByfriendlyUrl(String, String, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableProduct ProductApi.getByfriendlyUrl(String, String, MerchantStore, Language, HttpServletResponse)"
  })
  public void testGetByfriendlyUrl_thenContentStringErrorCode404MessageAnErrorOccurred()
      throws Exception {
    // Arrange
    when(productFacade.getProductBySeUrl(
            Mockito.<MerchantStore>any(), Mockito.<String>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/product/{friendlyUrl}", "Friendly Url");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given {@link ProductCommonFacade} {@link ProductCommonFacade#exists(String,
   *       MerchantStore)} return {@code true}.
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_givenProductCommonFacadeExistsReturnTrue_thenStatusIsOk()
      throws Exception {
    // Arrange
    when(productCommonFacade.exists(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(true);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"exists\":true}"));
  }

  /**
   * Test {@link ProductApi#exists(String, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#exists(String, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "org.springframework.http.ResponseEntity ProductApi.exists(String, MerchantStore, Language)"
  })
  public void testExists_thenStatusIsNotFound() throws Exception {
    // Arrange
    when(productCommonFacade.exists(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/private/product/unique").param("code", "foo");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isNotFound())
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"404\",\"message\":\"An error occurred\"}"));
  }

  /**
   * Test {@link ProductApi#addProductToCategory(Long, Long, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link ProductApi#addProductToCategory(Long, Long, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.addProductToCategory(Long, Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testAddProductToCategory() throws Exception {
    // Arrange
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
    when(productService.getById(Mockito.<Long>any())).thenReturn(product);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post(
            "/api/v1/private/product/{productId}/category/{categoryId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Cannot invoke \\\"java.lang.Integer.intValue()\\\" because the return value"
                        + " of \\\"com.salesmanager.core.model.merchant.MerchantStore.getId()\\\" is null\"}"));
  }

  /**
   * Test {@link ProductApi#addProductToCategory(Long, Long, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#addProductToCategory(Long, Long, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.addProductToCategory(Long, Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testAddProductToCategory_givenOne_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    when(productService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post(
            "/api/v1/private/product/{productId}/category/{categoryId}", "Product Id", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"ProductId\\\","
                        + " For input string: \\\"ProductId\\\"\"}"));
  }

  /**
   * Test {@link ProductApi#addProductToCategory(Long, Long, MerchantStore, Language,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"500","message":null}}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#addProductToCategory(Long, Long, MerchantStore,
   * Language, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.addProductToCategory(Long, Long, MerchantStore, Language, HttpServletResponse)"
  })
  public void testAddProductToCategory_thenContentStringErrorCode500MessageNull() throws Exception {
    // Arrange
    when(productService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post(
            "/api/v1/private/product/{productId}/category/{categoryId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ProductApi#removeProductFromCategory(Long, Long, MerchantStore, Language)}.
   *
   * <p>Method under test: {@link ProductApi#removeProductFromCategory(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.removeProductFromCategory(Long, Long, MerchantStore, Language)"
  })
  public void testRemoveProductFromCategory() throws Exception {
    // Arrange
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
    when(productService.getById(Mockito.<Long>any())).thenReturn(product);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v1/private/product/{productId}/category/{categoryId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Cannot invoke \\\"java.lang.Integer.intValue()\\\" because the return value"
                        + " of \\\"com.salesmanager.core.model.merchant.MerchantStore.getId()\\\" is null\"}"));
  }

  /**
   * Test {@link ProductApi#removeProductFromCategory(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#removeProductFromCategory(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.removeProductFromCategory(Long, Long, MerchantStore, Language)"
  })
  public void testRemoveProductFromCategory_givenOne_thenStatusIsInternalServerError()
      throws Exception {
    // Arrange
    when(productService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v1/private/product/{productId}/category/{categoryId}", "Product Id", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"ProductId\\\","
                        + " For input string: \\\"ProductId\\\"\"}"));
  }

  /**
   * Test {@link ProductApi#removeProductFromCategory(Long, Long, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then content string {@code {"errorCode":"500","message":null}}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#removeProductFromCategory(Long, Long, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductApi.removeProductFromCategory(Long, Long, MerchantStore, Language)"
  })
  public void testRemoveProductFromCategory_thenContentStringErrorCode500MessageNull()
      throws Exception {
    // Arrange
    when(productService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.delete(
            "/api/v1/private/product/{productId}/category/{categoryId}", 1L, 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().is(400))
        .andExpect(content().contentType("application/json"))
        .andExpect(content().string("{\"errorCode\":\"500\",\"message\":null}"));
  }

  /**
   * Test {@link ProductApi#changeProductOrder(Long, Integer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isInternalServerError()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#changeProductOrder(Long, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductApi.changeProductOrder(Long, Integer, MerchantStore, Language)"})
  public void testChangeProductOrder_thenStatusIsInternalServerError() throws Exception {
    // Arrange
    when(productService.getById(Mockito.<Long>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/product/{id}", "Id");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isInternalServerError())
        .andExpect(content().contentType("application/json"))
        .andExpect(
            content()
                .string(
                    "{\"errorCode\":\"500\",\"message\":\"Failed to convert value of type 'java.lang.String' to required type"
                        + " 'java.lang.Long'; nested exception is java.lang.NumberFormatException: For input string: \\\"Id\\\", For"
                        + " input string: \\\"Id\\\"\"}"));
  }

  /**
   * Test {@link ProductApi#changeProductOrder(Long, Integer, MerchantStore, Language)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductApi#changeProductOrder(Long, Integer, MerchantStore,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductApi.changeProductOrder(Long, Integer, MerchantStore, Language)"})
  public void testChangeProductOrder_thenStatusIsOk() throws Exception {
    // Arrange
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
    when(productService.getById(Mockito.<Long>any())).thenReturn(product);

    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.patch("/api/v1/private/product/{id}", 1L);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(productApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(status().isOk());
  }
}
