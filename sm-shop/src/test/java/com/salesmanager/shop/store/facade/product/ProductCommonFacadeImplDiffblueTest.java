package com.salesmanager.shop.store.facade.product;

import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.review.ProductReviewService;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.model.catalog.category.Category;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.shop.mapper.catalog.product.PersistableProductMapper;
import com.salesmanager.shop.store.api.exception.OperationNotAllowedException;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.utils.ImageFilePath;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ProductCommonFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductCommonFacadeImplDiffblueTest {
  @MockBean private CustomerService customerService;

  @MockBean(name = "img")
  private ImageFilePath imageFilePath;

  @MockBean private LanguageService languageService;

  @MockBean private PersistableProductMapper persistableProductMapper;

  @MockBean private PricingService pricingService;

  @Autowired private ProductCommonFacadeImpl productCommonFacadeImpl;

  @MockBean private ProductReviewService productReviewService;

  @MockBean private ProductService productService;

  /**
   * Test {@link ProductCommonFacadeImpl#deleteProduct(Long, MerchantStore)} with {@code id}, {@code
   * store}.
   *
   * <ul>
   *   <li>Then throw {@link ServiceRuntimeException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductCommonFacadeImpl#deleteProduct(Long, MerchantStore)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductCommonFacadeImpl.deleteProduct(Long, MerchantStore)"})
  public void testDeleteProductWithIdStore_thenThrowServiceRuntimeException() {
    // Arrange
    when(productService.getById(Mockito.<Long>any()))
        .thenThrow(new ServiceRuntimeException("An error occurred"));

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> productCommonFacadeImpl.deleteProduct(2L, new MerchantStore()));
    verify(productService).getById(2L);
  }

  /**
   * Test {@link ProductCommonFacadeImpl#addProductToCategory(Category, Product, Language)}.
   *
   * <ul>
   *   <li>Then throw {@link OperationNotAllowedException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductCommonFacadeImpl#addProductToCategory(Category, Product,
   * Language)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.catalog.product.ReadableProduct ProductCommonFacadeImpl.addProductToCategory(Category, Product, Language)"
  })
  public void testAddProductToCategory_thenThrowOperationNotAllowedException() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    ProductCommonFacadeImpl productCommonFacadeImpl = new ProductCommonFacadeImpl();
    Category category = mock(Category.class);
    when(category.getId()).thenReturn(1L);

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
    geoZone.setCode("Category cannot be null");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Category cannot be null");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Category cannot be null");
    country.setName("Category cannot be null");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Category cannot be null");
    currency.setSupported(true);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection2);
    defaultLanguage.setCode("Category cannot be null");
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
    country2.setIsoCode("Category cannot be null");
    country2.setName("Category cannot be null");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Category cannot be null");
    currency2.setSupported(true);

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Category cannot be null");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Category cannot be null");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Category cannot be null");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Category cannot be null");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("0");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Category cannot be null");
    parent.setStoreTemplate("Category cannot be null");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Category cannot be null");
    parent.setStorename("Category cannot be null");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("0");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Category cannot be null");
    parent.setUseCache(true);
    parent.setWeightunitcode("0");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("Category cannot be null");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Category cannot be null");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit2);
    parent2.setCode("Category cannot be null");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country2);
    parent2.setCurrency(currency2);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage2);
    parent2.setDomainName("Category cannot be null");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Category cannot be null");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("0");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Category cannot be null");
    parent2.setStoreTemplate("Category cannot be null");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Category cannot be null");
    parent2.setStorename("Category cannot be null");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("0");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Category cannot be null");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("0");
    parent2.setZone(zone);

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Category cannot be null");
    country3.setName("Category cannot be null");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Category cannot be null");
    zone2.setCountry(country3);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Category cannot be null");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Category cannot be null");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage);
    merchantStore.setDomainName("Category cannot be null");
    merchantStore.setId(1);
    merchantStore.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore.setInvoiceTemplate("Category cannot be null");
    merchantStore.setLanguages(new ArrayList<>());
    merchantStore.setParent(parent2);
    merchantStore.setRetailer(true);
    merchantStore.setSeizeunitcode("0");
    merchantStore.setStoreEmailAddress("42 Main St");
    merchantStore.setStoreLogo("Category cannot be null");
    merchantStore.setStoreTemplate("Category cannot be null");
    merchantStore.setStoreaddress("42 Main St");
    merchantStore.setStorecity("Category cannot be null");
    merchantStore.setStorename("Category cannot be null");
    merchantStore.setStorephone("6625550144");
    merchantStore.setStorepostalcode("0");
    merchantStore.setStores(new HashSet<>());
    merchantStore.setStorestateprovince("Category cannot be null");
    merchantStore.setUseCache(true);
    merchantStore.setWeightunitcode("0");
    merchantStore.setZone(zone2);

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Category cannot be null");
    country4.setName("Category cannot be null");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Category cannot be null");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Category cannot be null");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(new AuditSection());
    parent3.setCode("Category cannot be null");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(new Country());
    parent3.setCurrency(new Currency());
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(new Language());
    parent3.setDomainName("Category cannot be null");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Category cannot be null");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(new MerchantStore());
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("0");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Category cannot be null");
    parent3.setStoreTemplate("Category cannot be null");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Category cannot be null");
    parent3.setStorename("Category cannot be null");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("0");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Category cannot be null");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("0");
    parent3.setZone(new Zone());

    Zone zone3 = new Zone();
    zone3.setCode("Category cannot be null");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Category cannot be null");

    MerchantStore merchantStore2 = new MerchantStore();
    merchantStore2.setAuditSection(audit3);
    merchantStore2.setCode("Category cannot be null");
    merchantStore2.setContinueshoppingurl("https://example.org/example");
    merchantStore2.setCountry(country4);
    merchantStore2.setCurrency(currency3);
    merchantStore2.setCurrencyFormatNational(true);
    merchantStore2.setDateBusinessSince("2020-03-01");
    merchantStore2.setDefaultLanguage(defaultLanguage3);
    merchantStore2.setDomainName("Category cannot be null");
    merchantStore2.setId(1);
    merchantStore2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore2.setInvoiceTemplate("Category cannot be null");
    merchantStore2.setLanguages(new ArrayList<>());
    merchantStore2.setParent(parent3);
    merchantStore2.setRetailer(true);
    merchantStore2.setSeizeunitcode("0");
    merchantStore2.setStoreEmailAddress("42 Main St");
    merchantStore2.setStoreLogo("Category cannot be null");
    merchantStore2.setStoreTemplate("Category cannot be null");
    merchantStore2.setStoreaddress("42 Main St");
    merchantStore2.setStorecity("Category cannot be null");
    merchantStore2.setStorename("Category cannot be null");
    merchantStore2.setStorephone("6625550144");
    merchantStore2.setStorepostalcode("0");
    merchantStore2.setStores(new HashSet<>());
    merchantStore2.setStorestateprovince("Category cannot be null");
    merchantStore2.setUseCache(true);
    merchantStore2.setWeightunitcode("0");
    merchantStore2.setZone(zone3);

    AuditSection auditSection4 = new AuditSection();
    auditSection4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection4.setModifiedBy("JaneDoe");

    MerchantStore merchantStore3 = new MerchantStore();
    merchantStore3.setAuditSection(new AuditSection());
    merchantStore3.setCode("Category cannot be null");
    merchantStore3.setContinueshoppingurl("https://example.org/example");
    merchantStore3.setCountry(new Country());
    merchantStore3.setCurrency(new Currency());
    merchantStore3.setCurrencyFormatNational(true);
    merchantStore3.setDateBusinessSince("2020-03-01");
    merchantStore3.setDefaultLanguage(new Language());
    merchantStore3.setDomainName("Category cannot be null");
    merchantStore3.setId(1);
    merchantStore3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchantStore3.setInvoiceTemplate("Category cannot be null");
    merchantStore3.setLanguages(new ArrayList<>());
    merchantStore3.setParent(new MerchantStore());
    merchantStore3.setRetailer(true);
    merchantStore3.setSeizeunitcode("0");
    merchantStore3.setStoreEmailAddress("42 Main St");
    merchantStore3.setStoreLogo("Category cannot be null");
    merchantStore3.setStoreTemplate("Category cannot be null");
    merchantStore3.setStoreaddress("42 Main St");
    merchantStore3.setStorecity("Category cannot be null");
    merchantStore3.setStorename("Category cannot be null");
    merchantStore3.setStorephone("6625550144");
    merchantStore3.setStorepostalcode("0");
    merchantStore3.setStores(new HashSet<>());
    merchantStore3.setStorestateprovince("Category cannot be null");
    merchantStore3.setUseCache(true);
    merchantStore3.setWeightunitcode("0");
    merchantStore3.setZone(new Zone());

    Category parent4 = new Category();
    parent4.setAuditSection(new AuditSection());
    parent4.setCategories(new ArrayList<>());
    parent4.setCategoryImage("Category cannot be null");
    parent4.setCategoryStatus(true);
    parent4.setCode("Category cannot be null");
    parent4.setDepth(2);
    parent4.setDescriptions(new HashSet<>());
    parent4.setFeatured(true);
    parent4.setId(1L);
    parent4.setLineage("Category cannot be null");
    parent4.setMerchantStore(new MerchantStore());
    parent4.setParent(new Category());
    parent4.setSortOrder(1);
    parent4.setVisible(true);

    Category parent5 = new Category();
    parent5.setAuditSection(auditSection4);
    parent5.setCategories(new ArrayList<>());
    parent5.setCategoryImage("Category cannot be null");
    parent5.setCategoryStatus(true);
    parent5.setCode("Category cannot be null");
    parent5.setDepth(2);
    parent5.setDescriptions(new HashSet<>());
    parent5.setFeatured(true);
    parent5.setId(1L);
    parent5.setLineage("Category cannot be null");
    parent5.setMerchantStore(merchantStore3);
    parent5.setParent(parent4);
    parent5.setSortOrder(1);
    parent5.setVisible(true);

    Category parent6 = new Category();
    parent6.setAuditSection(auditSection3);
    parent6.setCategories(new ArrayList<>());
    parent6.setCategoryImage("Category cannot be null");
    parent6.setCategoryStatus(true);
    parent6.setCode("Category cannot be null");
    parent6.setDepth(2);
    parent6.setDescriptions(new HashSet<>());
    parent6.setFeatured(true);
    parent6.setId(1L);
    parent6.setLineage("Category cannot be null");
    parent6.setMerchantStore(merchantStore2);
    parent6.setParent(parent5);
    parent6.setSortOrder(1);
    parent6.setVisible(true);

    Category category2 = new Category();
    category2.setAuditSection(auditSection);
    category2.setCategories(new ArrayList<>());
    category2.setCategoryImage("Category cannot be null");
    category2.setCategoryStatus(true);
    category2.setCode("Category cannot be null");
    category2.setDepth(2);
    category2.setDescriptions(new HashSet<>());
    category2.setFeatured(true);
    category2.setId(1L);
    category2.setLineage("Category cannot be null");
    category2.setMerchantStore(merchantStore);
    category2.setParent(parent6);
    category2.setSortOrder(1);
    category2.setVisible(true);

    HashSet<Category> categorySet = new HashSet<>();
    categorySet.add(category2);
    Product product = mock(Product.class);
    when(product.getId()).thenReturn(1L);
    when(product.getCategories()).thenReturn(categorySet);

    // Act and Assert
    assertThrows(
        OperationNotAllowedException.class,
        () ->
            productCommonFacadeImpl.addProductToCategory(category, product, mock(Language.class)));
    verify(category, atLeast(1)).getId();
    verify(product).getCategories();
    verify(product).getId();
  }
}
