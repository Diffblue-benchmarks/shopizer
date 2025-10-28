package com.salesmanager.shop.store.controller.shoppingCart.facade;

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
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.shoppingcart.ShoppingCartService;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shoppingcart.ShoppingCart;
import com.salesmanager.shop.model.shoppingcart.PersistableShoppingCartItem;
import com.salesmanager.shop.model.shoppingcart.ShoppingCartData;
import com.salesmanager.shop.model.shoppingcart.ShoppingCartItem;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class ShoppingCartFacadeImplDiffblueTest {
  @Mock private ProductService productService;

  @InjectMocks private ShoppingCartFacadeImpl shoppingCartFacadeImpl;

  @Mock private ShoppingCartService shoppingCartService;

  /**
   * Test {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem,
   * MerchantStore, Language, Customer)}.
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData,
   * ShoppingCartItem, MerchantStore, Language, Customer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ShoppingCartData ShoppingCartFacadeImpl.addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem, MerchantStore, Language, Customer)"
  })
  public void testAddItemsToShoppingCart() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    doThrow(new ResourceNotFoundException("An error occurred"))
        .when(shoppingCartService)
        .create(Mockito.<ShoppingCart>any());

    ShoppingCartData shoppingCartData = mock(ShoppingCartData.class);
    when(shoppingCartData.getCode()).thenReturn("not blank");

    ShoppingCartItem item = mock(ShoppingCartItem.class);
    when(item.getCode()).thenReturn(" ");
    doNothing().when(item).setCode(Mockito.<String>any());
    MerchantStore store = mock(MerchantStore.class);
    Language language = mock(Language.class);

    Customer customer = mock(Customer.class);
    when(customer.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () ->
            shoppingCartFacadeImpl.addItemsToShoppingCart(
                shoppingCartData, item, store, language, customer));
    verify(shoppingCartService).create(isA(ShoppingCart.class));
    verify(customer).getId();
    verify(shoppingCartData, atLeast(1)).getCode();
    verify(item, atLeast(1)).getCode();
    verify(item).setCode("not blank");
  }

  /**
   * Test {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem,
   * MerchantStore, Language, Customer)}.
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData,
   * ShoppingCartItem, MerchantStore, Language, Customer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ShoppingCartData ShoppingCartFacadeImpl.addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem, MerchantStore, Language, Customer)"
  })
  public void testAddItemsToShoppingCart2() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(shoppingCartService.getByCode(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    ShoppingCartData shoppingCartData = mock(ShoppingCartData.class);

    ShoppingCartItem item = mock(ShoppingCartItem.class);
    when(item.getCode()).thenReturn("foo");

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () ->
            shoppingCartFacadeImpl.addItemsToShoppingCart(
                shoppingCartData,
                item,
                mock(MerchantStore.class),
                mock(Language.class),
                mock(Customer.class)));
    verify(shoppingCartService).getByCode(eq("foo"), isA(MerchantStore.class));
    verify(item, atLeast(1)).getCode();
  }

  /**
   * Test {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem,
   * MerchantStore, Language, Customer)}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData,
   * ShoppingCartItem, MerchantStore, Language, Customer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ShoppingCartData ShoppingCartFacadeImpl.addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem, MerchantStore, Language, Customer)"
  })
  public void testAddItemsToShoppingCart_givenEmptyString() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doNothing().when(shoppingCartService).create(Mockito.<ShoppingCart>any());

    ShoppingCartData shoppingCartData = mock(ShoppingCartData.class);
    when(shoppingCartData.getCode()).thenReturn("");

    ShoppingCartItem item = mock(ShoppingCartItem.class);
    when(item.getCode()).thenReturn(" ");
    when(item.getSku()).thenReturn("Sku");
    doNothing().when(item).setCode(Mockito.<String>any());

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

    MerchantStore store = mock(MerchantStore.class);
    when(store.getDefaultLanguage()).thenReturn(language);
    Language language2 = mock(Language.class);

    Customer customer = mock(Customer.class);
    when(customer.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () ->
            shoppingCartFacadeImpl.addItemsToShoppingCart(
                shoppingCartData, item, store, language2, customer));
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(shoppingCartService).create(isA(ShoppingCart.class));
    verify(customer).getId();
    verify(store).getDefaultLanguage();
    verify(shoppingCartData, atLeast(1)).getCode();
    verify(item, atLeast(1)).getCode();
    verify(item).getSku();
    verify(item).setCode("");
  }

  /**
   * Test {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem,
   * MerchantStore, Language, Customer)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>When {@link ShoppingCartData} {@link ShoppingCartData#getCode()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData,
   * ShoppingCartItem, MerchantStore, Language, Customer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ShoppingCartData ShoppingCartFacadeImpl.addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem, MerchantStore, Language, Customer)"
  })
  public void testAddItemsToShoppingCart_givenNull_whenShoppingCartDataGetCodeReturnNull()
      throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doNothing().when(shoppingCartService).create(Mockito.<ShoppingCart>any());

    ShoppingCartData shoppingCartData = mock(ShoppingCartData.class);
    when(shoppingCartData.getCode()).thenReturn(null);

    ShoppingCartItem item = mock(ShoppingCartItem.class);
    when(item.getCode()).thenReturn(" ");
    when(item.getSku()).thenReturn("Sku");
    doNothing().when(item).setCode(Mockito.<String>any());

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

    MerchantStore store = mock(MerchantStore.class);
    when(store.getDefaultLanguage()).thenReturn(language);
    Language language2 = mock(Language.class);

    Customer customer = mock(Customer.class);
    when(customer.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () ->
            shoppingCartFacadeImpl.addItemsToShoppingCart(
                shoppingCartData, item, store, language2, customer));
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(shoppingCartService).create(isA(ShoppingCart.class));
    verify(customer).getId();
    verify(store).getDefaultLanguage();
    verify(shoppingCartData, atLeast(1)).getCode();
    verify(item, atLeast(1)).getCode();
    verify(item).getSku();
    verify(item).setCode(null);
  }

  /**
   * Test {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem,
   * MerchantStore, Language, Customer)}.
   *
   * <ul>
   *   <li>Given {@link ShoppingCart} (default constructor) AuditSection is {@link AuditSection}
   *       (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData,
   * ShoppingCartItem, MerchantStore, Language, Customer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ShoppingCartData ShoppingCartFacadeImpl.addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem, MerchantStore, Language, Customer)"
  })
  public void testAddItemsToShoppingCart_givenShoppingCartAuditSectionIsAuditSection()
      throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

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

    ShoppingCart shoppingCart = new ShoppingCart();
    shoppingCart.setAuditSection(audit);
    shoppingCart.setCustomerId(1L);
    shoppingCart.setId(1L);
    shoppingCart.setIpAddress("42 Main St");
    shoppingCart.setLineItems(new HashSet<>());
    shoppingCart.setMerchantStore(merchantStore);
    shoppingCart.setObsolete(true);
    shoppingCart.setOrderId(1L);
    shoppingCart.setPromoAdded(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    shoppingCart.setPromoCode("Promo Code");
    shoppingCart.setShoppingCartCode("Shopping Cart Code");
    when(shoppingCartService.getByCode(Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(shoppingCart);
    ShoppingCartData shoppingCartData = mock(ShoppingCartData.class);

    ShoppingCartItem item = mock(ShoppingCartItem.class);
    when(item.getCode()).thenReturn("foo");
    when(item.getSku()).thenReturn("Sku");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection3);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getDefaultLanguage()).thenReturn(language);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () ->
            shoppingCartFacadeImpl.addItemsToShoppingCart(
                shoppingCartData, item, store, mock(Language.class), mock(Customer.class)));
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(shoppingCartService).getByCode(eq("foo"), isA(MerchantStore.class));
    verify(store).getDefaultLanguage();
    verify(item, atLeast(1)).getCode();
    verify(item).getSku();
  }

  /**
   * Test {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem,
   * MerchantStore, Language, Customer)}.
   *
   * <ul>
   *   <li>Given {@link ShoppingCartService} {@link ShoppingCartService#create(SalesManagerEntity)}
   *       does nothing.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#addItemsToShoppingCart(ShoppingCartData,
   * ShoppingCartItem, MerchantStore, Language, Customer)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ShoppingCartData ShoppingCartFacadeImpl.addItemsToShoppingCart(ShoppingCartData, ShoppingCartItem, MerchantStore, Language, Customer)"
  })
  public void testAddItemsToShoppingCart_givenShoppingCartServiceCreateDoesNothing()
      throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));
    doNothing().when(shoppingCartService).create(Mockito.<ShoppingCart>any());

    ShoppingCartData shoppingCartData = mock(ShoppingCartData.class);
    when(shoppingCartData.getCode()).thenReturn("not blank");

    ShoppingCartItem item = mock(ShoppingCartItem.class);
    when(item.getCode()).thenReturn(" ");
    when(item.getSku()).thenReturn("Sku");
    doNothing().when(item).setCode(Mockito.<String>any());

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

    MerchantStore store = mock(MerchantStore.class);
    when(store.getDefaultLanguage()).thenReturn(language);
    Language language2 = mock(Language.class);

    Customer customer = mock(Customer.class);
    when(customer.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () ->
            shoppingCartFacadeImpl.addItemsToShoppingCart(
                shoppingCartData, item, store, language2, customer));
    verify(productService).getBySku(eq("Sku"), isA(MerchantStore.class), isA(Language.class));
    verify(shoppingCartService).create(isA(ShoppingCart.class));
    verify(customer).getId();
    verify(store).getDefaultLanguage();
    verify(shoppingCartData, atLeast(1)).getCode();
    verify(item, atLeast(1)).getCode();
    verify(item).getSku();
    verify(item).setCode("not blank");
  }

  /**
   * Test {@link ShoppingCartFacadeImpl#addToCart(Customer, PersistableShoppingCartItem,
   * MerchantStore, Language)} with {@code customer}, {@code item}, {@code store}, {@code language}.
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#addToCart(Customer,
   * PersistableShoppingCartItem, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.shoppingcart.ReadableShoppingCart ShoppingCartFacadeImpl.addToCart(Customer, PersistableShoppingCartItem, MerchantStore, Language)"
  })
  public void testAddToCartWithCustomerItemStoreLanguage() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(shoppingCartService.getShoppingCart(Mockito.<Customer>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    Customer customer = mock(Customer.class);
    when(customer.getId()).thenReturn(1L);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () ->
            shoppingCartFacadeImpl.addToCart(
                customer,
                mock(PersistableShoppingCartItem.class),
                mock(MerchantStore.class),
                mock(Language.class)));
    verify(shoppingCartService).getShoppingCart(isA(Customer.class), isA(MerchantStore.class));
    verify(customer).getId();
  }

  /**
   * Test {@link ShoppingCartFacadeImpl#addToCart(Customer, PersistableShoppingCartItem,
   * MerchantStore, Language)} with {@code customer}, {@code item}, {@code store}, {@code language}.
   *
   * <ul>
   *   <li>Then calls {@link ProductService#getBySku(String, MerchantStore, Language)}.
   * </ul>
   *
   * <p>Method under test: {@link ShoppingCartFacadeImpl#addToCart(Customer,
   * PersistableShoppingCartItem, MerchantStore, Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.shoppingcart.ReadableShoppingCart ShoppingCartFacadeImpl.addToCart(Customer, PersistableShoppingCartItem, MerchantStore, Language)"
  })
  public void testAddToCartWithCustomerItemStoreLanguage_thenCallsGetBySku() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(productService.getBySku(
            Mockito.<String>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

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

    ShoppingCart shoppingCart = new ShoppingCart();
    shoppingCart.setAuditSection(audit);
    shoppingCart.setCustomerId(1L);
    shoppingCart.setId(1L);
    shoppingCart.setIpAddress("42 Main St");
    shoppingCart.setLineItems(new HashSet<>());
    shoppingCart.setMerchantStore(merchantStore);
    shoppingCart.setObsolete(true);
    shoppingCart.setOrderId(1L);
    shoppingCart.setPromoAdded(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    shoppingCart.setPromoCode("Promo Code");
    shoppingCart.setShoppingCartCode("Shopping Cart Code");
    when(shoppingCartService.getShoppingCart(Mockito.<Customer>any(), Mockito.<MerchantStore>any()))
        .thenReturn(shoppingCart);

    Customer customer = mock(Customer.class);
    when(customer.getId()).thenReturn(1L);

    PersistableShoppingCartItem item = mock(PersistableShoppingCartItem.class);
    when(item.getProduct()).thenReturn("Product");

    AuditSection auditSection3 = new AuditSection();
    auditSection3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection3.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection3);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    MerchantStore store = mock(MerchantStore.class);
    when(store.getDefaultLanguage()).thenReturn(language);

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> shoppingCartFacadeImpl.addToCart(customer, item, store, mock(Language.class)));
    verify(productService).getBySku(eq("Product"), isA(MerchantStore.class), isA(Language.class));
    verify(shoppingCartService).getShoppingCart(isA(Customer.class), isA(MerchantStore.class));
    verify(customer).getId();
    verify(store).getDefaultLanguage();
    verify(item).getProduct();
  }
}
