package com.salesmanager.shop.store.api.v1.order;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.customer.CustomerService;
import com.salesmanager.core.business.services.reference.country.CountryService;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shipping.ShippingOption;
import com.salesmanager.core.model.shipping.ShippingQuote;
import com.salesmanager.core.model.shipping.ShippingSummary;
import com.salesmanager.core.model.shoppingcart.ShoppingCart;
import com.salesmanager.core.model.system.IntegrationModule;
import com.salesmanager.shop.model.customer.address.AddressLocation;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import com.salesmanager.shop.store.controller.order.facade.OrderFacade;
import com.salesmanager.shop.store.controller.shoppingCart.facade.ShoppingCartFacade;
import com.salesmanager.shop.utils.LabelUtils;
import com.sun.security.auth.UserPrincipal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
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
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      OrderShippingApi.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class OrderShippingApiDiffblueTest {
  @MockBean private CountryService countryService;

  @MockBean private CustomerService customerService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @MockBean private LabelUtils labelUtils;

  @MockBean private OrderFacade orderFacade;

  @Autowired private OrderShippingApi orderShippingApi;

  @MockBean private PricingService pricingService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  @MockBean private ShoppingCartFacade shoppingCartFacade;

  /**
   * Test {@link OrderShippingApi#shipping(String, AddressLocation, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code code}, {@code address}, {@code
   * merchantStore}, {@code language}, {@code request}, {@code response}.
   *
   * <p>Method under test: {@link OrderShippingApi#shipping(String, AddressLocation, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.shipping.ReadableShippingSummary OrderShippingApi.shipping(String, AddressLocation, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testShippingWithCodeAddressMerchantStoreLanguageRequestResponse() throws Exception {
    // Arrange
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
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    when(orderFacade.getShippingQuote(
            Mockito.<Customer>any(),
            Mockito.<ShoppingCart>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new Exception());
    when(orderFacade.getShippingSummary(
            Mockito.<ShippingQuote>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new RuntimeException());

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

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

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
    parent2.setCountry(country4);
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

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country5);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit3);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country3);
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

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country6);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit2);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country2);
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
    when(shoppingCartFacade.getShoppingCartModel(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(shoppingCart);

    AddressLocation addressLocation = new AddressLocation();
    addressLocation.setCountryCode("GB");
    addressLocation.setPostalCode("Postal Code");
    String content = new ObjectMapper().writeValueAsString(addressLocation);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/shipping", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderShippingApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link OrderShippingApi#shipping(String, AddressLocation, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code code}, {@code address}, {@code
   * merchantStore}, {@code language}, {@code request}, {@code response}.
   *
   * <p>Method under test: {@link OrderShippingApi#shipping(String, AddressLocation, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.shipping.ReadableShippingSummary OrderShippingApi.shipping(String, AddressLocation, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testShippingWithCodeAddressMerchantStoreLanguageRequestResponse2() throws Exception {
    // Arrange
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
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);
    when(orderFacade.getShippingQuote(
            Mockito.<Customer>any(),
            Mockito.<ShoppingCart>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new Exception());
    when(orderFacade.getShippingSummary(
            Mockito.<ShippingQuote>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenThrow(new RuntimeException());
    when(shoppingCartFacade.getShoppingCartModel(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new Exception());

    AddressLocation addressLocation = new AddressLocation();
    addressLocation.setCountryCode("GB");
    addressLocation.setPostalCode("Postal Code");
    String content = new ObjectMapper().writeValueAsString(addressLocation);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/shipping", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderShippingApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link OrderShippingApi#shipping(String, AddressLocation, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code code}, {@code address}, {@code
   * merchantStore}, {@code language}, {@code request}, {@code response}.
   *
   * <p>Method under test: {@link OrderShippingApi#shipping(String, AddressLocation, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.shipping.ReadableShippingSummary OrderShippingApi.shipping(String, AddressLocation, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testShippingWithCodeAddressMerchantStoreLanguageRequestResponse3() throws Exception {
    // Arrange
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
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule currentShippingModule = new IntegrationModule();
    currentShippingModule.setAuditSection(audit);
    currentShippingModule.setBinaryImage("Binary Image");
    currentShippingModule.setCode("Code");
    currentShippingModule.setConfigDetails("Config Details");
    currentShippingModule.setConfigurable("Configurable");
    currentShippingModule.setConfiguration("Configuration");
    currentShippingModule.setCustomModule(true);
    currentShippingModule.setDetails(new HashMap<>());
    currentShippingModule.setId(1L);
    currentShippingModule.setImage("Image");
    currentShippingModule.setModule("Module");
    currentShippingModule.setModuleConfigs(new HashMap<>());
    currentShippingModule.setRegions("us-east-2");
    currentShippingModule.setRegionsSet(new HashSet<>());
    currentShippingModule.setType("Type");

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

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country3);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Delivery deliveryAddress = new Delivery();
    deliveryAddress.setAddress("42 Main St");
    deliveryAddress.setCity("Oxford");
    deliveryAddress.setCompany("Company");
    deliveryAddress.setCountry(country2);
    deliveryAddress.setFirstName("Jane");
    deliveryAddress.setLastName("Doe");
    deliveryAddress.setLatitude("Latitude");
    deliveryAddress.setLongitude("Longitude");
    deliveryAddress.setPostalCode("Postal Code");
    deliveryAddress.setState("MD");
    deliveryAddress.setTelephone("6625550144");
    deliveryAddress.setZone(zone);

    ShippingOption selectedShippingOption = new ShippingOption();
    selectedShippingOption.setDescription("The characteristics of someone or something");
    selectedShippingOption.setEstimatedNumberOfDays("42");
    selectedShippingOption.setNote("Note");
    selectedShippingOption.setOptionCode("Option Code");
    selectedShippingOption.setOptionDeliveryDate("2020-03-01");
    selectedShippingOption.setOptionId("42");
    selectedShippingOption.setOptionName("Option Name");
    selectedShippingOption.setOptionPrice(new BigDecimal("2.3"));
    selectedShippingOption.setOptionPriceText("Option Price Text");
    selectedShippingOption.setOptionShippingDate("2020-03-01");
    selectedShippingOption.setShippingModuleCode("Shipping Module Code");
    selectedShippingOption.setShippingQuoteOptionId(1L);

    ShippingQuote shippingQuote = new ShippingQuote();
    shippingQuote.setApplyTaxOnShipping(true);
    shippingQuote.setCurrentShippingModule(currentShippingModule);
    shippingQuote.setDeliveryAddress(deliveryAddress);
    shippingQuote.setFreeShipping(true);
    shippingQuote.setFreeShippingAmount(new BigDecimal("2.3"));
    shippingQuote.setHandlingFees(new BigDecimal("2.3"));
    shippingQuote.setQuoteError("An error occurred");
    shippingQuote.setQuoteInformations(new HashMap<>());
    shippingQuote.setSelectedShippingOption(selectedShippingOption);
    shippingQuote.setShippingModuleCode("Shipping Module Code");
    shippingQuote.setShippingOptions(new ArrayList<>());
    shippingQuote.setShippingReturnCode("Shipping Return Code");
    shippingQuote.setWarnings(new ArrayList<>());

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone4);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone5);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country5);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery deliveryAddress2 = new Delivery();
    deliveryAddress2.setAddress("42 Main St");
    deliveryAddress2.setCity("Oxford");
    deliveryAddress2.setCompany("Company");
    deliveryAddress2.setCountry(country4);
    deliveryAddress2.setFirstName("Jane");
    deliveryAddress2.setLastName("Doe");
    deliveryAddress2.setLatitude("Latitude");
    deliveryAddress2.setLongitude("Longitude");
    deliveryAddress2.setPostalCode("Postal Code");
    deliveryAddress2.setState("MD");
    deliveryAddress2.setTelephone("6625550144");
    deliveryAddress2.setZone(zone2);

    ShippingSummary shippingSummary = new ShippingSummary();
    shippingSummary.setDeliveryAddress(deliveryAddress2);
    shippingSummary.setFreeShipping(true);
    shippingSummary.setHandling(new BigDecimal("2.3"));
    shippingSummary.setShipping(new BigDecimal("2.3"));
    shippingSummary.setShippingModule("Shipping Module");
    shippingSummary.setShippingOption("Shipping Option");
    shippingSummary.setShippingOptionCode("Shipping Option Code");
    shippingSummary.setShippingQuote(true);
    shippingSummary.setTaxOnShipping(true);
    when(orderFacade.getShippingQuote(
            Mockito.<Customer>any(),
            Mockito.<ShoppingCart>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(shippingQuote);
    when(orderFacade.getShippingSummary(
            Mockito.<ShippingQuote>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(shippingSummary);
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenThrow(new RuntimeException());

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(geoZone6);
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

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

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone7);
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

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

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(new GeoZone());
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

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

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit5);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country8);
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
    parent2.setZone(zone3);

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(new GeoZone());
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country9);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit4);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country7);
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
    parent3.setZone(zone4);

    GeoZone geoZone8 = new GeoZone();
    geoZone8.setCode("Code");
    geoZone8.setCountries(new ArrayList<>());
    geoZone8.setDescriptions(new ArrayList<>());
    geoZone8.setId(1L);
    geoZone8.setName("Name");

    Country country10 = new Country();
    country10.setDescriptions(new HashSet<>());
    country10.setGeoZone(geoZone8);
    country10.setId(1);
    country10.setIsoCode("Iso Code");
    country10.setName("Name");
    country10.setSupported(true);
    country10.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country10);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit3);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country6);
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
    merchantStore.setZone(zone5);

    ShoppingCart shoppingCart = new ShoppingCart();
    shoppingCart.setAuditSection(audit2);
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
    when(shoppingCartFacade.getShoppingCartModel(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(shoppingCart);

    AddressLocation addressLocation = new AddressLocation();
    addressLocation.setCountryCode("GB");
    addressLocation.setPostalCode("Postal Code");
    String content = new ObjectMapper().writeValueAsString(addressLocation);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/shipping", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderShippingApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link OrderShippingApi#shipping(String, AddressLocation, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)} with {@code code}, {@code address}, {@code
   * merchantStore}, {@code language}, {@code request}, {@code response}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link OrderShippingApi#shipping(String, AddressLocation, MerchantStore,
   * Language, HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.shipping.ReadableShippingSummary OrderShippingApi.shipping(String, AddressLocation, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testShippingWithCodeAddressMerchantStoreLanguageRequestResponse_thenStatusIsOk()
      throws Exception {
    // Arrange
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
    when(countryService.getByCode(Mockito.<String>any())).thenReturn(country);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    IntegrationModule currentShippingModule = new IntegrationModule();
    currentShippingModule.setAuditSection(audit);
    currentShippingModule.setBinaryImage("Binary Image");
    currentShippingModule.setCode("Code");
    currentShippingModule.setConfigDetails("Config Details");
    currentShippingModule.setConfigurable("Configurable");
    currentShippingModule.setConfiguration("Configuration");
    currentShippingModule.setCustomModule(true);
    currentShippingModule.setDetails(new HashMap<>());
    currentShippingModule.setId(1L);
    currentShippingModule.setImage("Image");
    currentShippingModule.setModule("Module");
    currentShippingModule.setModuleConfigs(new HashMap<>());
    currentShippingModule.setRegions("us-east-2");
    currentShippingModule.setRegionsSet(new HashSet<>());
    currentShippingModule.setType("Type");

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

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(geoZone3);
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country3);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Delivery deliveryAddress = new Delivery();
    deliveryAddress.setAddress("42 Main St");
    deliveryAddress.setCity("Oxford");
    deliveryAddress.setCompany("Company");
    deliveryAddress.setCountry(country2);
    deliveryAddress.setFirstName("Jane");
    deliveryAddress.setLastName("Doe");
    deliveryAddress.setLatitude("Latitude");
    deliveryAddress.setLongitude("Longitude");
    deliveryAddress.setPostalCode("Postal Code");
    deliveryAddress.setState("MD");
    deliveryAddress.setTelephone("6625550144");
    deliveryAddress.setZone(zone);

    ShippingOption selectedShippingOption = new ShippingOption();
    selectedShippingOption.setDescription("The characteristics of someone or something");
    selectedShippingOption.setEstimatedNumberOfDays("42");
    selectedShippingOption.setNote("Note");
    selectedShippingOption.setOptionCode("Option Code");
    selectedShippingOption.setOptionDeliveryDate("2020-03-01");
    selectedShippingOption.setOptionId("42");
    selectedShippingOption.setOptionName("Option Name");
    selectedShippingOption.setOptionPrice(new BigDecimal("2.3"));
    selectedShippingOption.setOptionPriceText("Option Price Text");
    selectedShippingOption.setOptionShippingDate("2020-03-01");
    selectedShippingOption.setShippingModuleCode("Shipping Module Code");
    selectedShippingOption.setShippingQuoteOptionId(1L);

    ShippingQuote shippingQuote = new ShippingQuote();
    shippingQuote.setApplyTaxOnShipping(true);
    shippingQuote.setCurrentShippingModule(currentShippingModule);
    shippingQuote.setDeliveryAddress(deliveryAddress);
    shippingQuote.setFreeShipping(true);
    shippingQuote.setFreeShippingAmount(new BigDecimal("2.3"));
    shippingQuote.setHandlingFees(new BigDecimal("2.3"));
    shippingQuote.setQuoteError("An error occurred");
    shippingQuote.setQuoteInformations(new HashMap<>());
    shippingQuote.setSelectedShippingOption(selectedShippingOption);
    shippingQuote.setShippingModuleCode("Shipping Module Code");
    shippingQuote.setShippingOptions(new ArrayList<>());
    shippingQuote.setShippingReturnCode("Shipping Return Code");
    shippingQuote.setWarnings(new ArrayList<>());

    GeoZone geoZone4 = new GeoZone();
    geoZone4.setCode("Code");
    geoZone4.setCountries(new ArrayList<>());
    geoZone4.setDescriptions(new ArrayList<>());
    geoZone4.setId(1L);
    geoZone4.setName("Name");

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(geoZone4);
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    GeoZone geoZone5 = new GeoZone();
    geoZone5.setCode("Code");
    geoZone5.setCountries(new ArrayList<>());
    geoZone5.setDescriptions(new ArrayList<>());
    geoZone5.setId(1L);
    geoZone5.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone5);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country5);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery deliveryAddress2 = new Delivery();
    deliveryAddress2.setAddress("42 Main St");
    deliveryAddress2.setCity("Oxford");
    deliveryAddress2.setCompany("Company");
    deliveryAddress2.setCountry(country4);
    deliveryAddress2.setFirstName("Jane");
    deliveryAddress2.setLastName("Doe");
    deliveryAddress2.setLatitude("Latitude");
    deliveryAddress2.setLongitude("Longitude");
    deliveryAddress2.setPostalCode("Postal Code");
    deliveryAddress2.setState("MD");
    deliveryAddress2.setTelephone("6625550144");
    deliveryAddress2.setZone(zone2);

    ShippingSummary shippingSummary = new ShippingSummary();
    shippingSummary.setDeliveryAddress(deliveryAddress2);
    shippingSummary.setFreeShipping(true);
    shippingSummary.setHandling(new BigDecimal("2.3"));
    shippingSummary.setShipping(new BigDecimal("2.3"));
    shippingSummary.setShippingModule("Shipping Module");
    shippingSummary.setShippingOption("Shipping Option");
    shippingSummary.setShippingOptionCode("Shipping Option Code");
    shippingSummary.setShippingQuote(true);
    shippingSummary.setTaxOnShipping(true);
    when(orderFacade.getShippingQuote(
            Mockito.<Customer>any(),
            Mockito.<ShoppingCart>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(shippingQuote);
    when(orderFacade.getShippingSummary(
            Mockito.<ShippingQuote>any(), Mockito.<MerchantStore>any(), Mockito.<Language>any()))
        .thenReturn(shippingSummary);
    when(pricingService.getDisplayAmount(Mockito.<BigDecimal>any(), Mockito.<MerchantStore>any()))
        .thenReturn("10");

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    GeoZone geoZone6 = new GeoZone();
    geoZone6.setCode("Code");
    geoZone6.setCountries(new ArrayList<>());
    geoZone6.setDescriptions(new ArrayList<>());
    geoZone6.setId(1L);
    geoZone6.setName("Name");

    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(geoZone6);
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());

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

    AuditSection audit4 = new AuditSection();
    audit4.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit4.setModifiedBy("JaneDoe");

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(geoZone7);
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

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

    AuditSection audit5 = new AuditSection();
    audit5.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit5.setModifiedBy("JaneDoe");

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(new GeoZone());
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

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

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit5);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country8);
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
    parent2.setZone(zone3);

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(new GeoZone());
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country9);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit4);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country7);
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
    parent3.setZone(zone4);

    GeoZone geoZone8 = new GeoZone();
    geoZone8.setCode("Code");
    geoZone8.setCountries(new ArrayList<>());
    geoZone8.setDescriptions(new ArrayList<>());
    geoZone8.setId(1L);
    geoZone8.setName("Name");

    Country country10 = new Country();
    country10.setDescriptions(new HashSet<>());
    country10.setGeoZone(geoZone8);
    country10.setId(1);
    country10.setIsoCode("Iso Code");
    country10.setName("Name");
    country10.setSupported(true);
    country10.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country10);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit3);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country6);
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
    merchantStore.setZone(zone5);

    ShoppingCart shoppingCart = new ShoppingCart();
    shoppingCart.setAuditSection(audit2);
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
    when(shoppingCartFacade.getShoppingCartModel(
            Mockito.<String>any(), Mockito.<MerchantStore>any()))
        .thenReturn(shoppingCart);

    AddressLocation addressLocation = new AddressLocation();
    addressLocation.setCountryCode("GB");
    addressLocation.setPostalCode("Postal Code");
    String content = new ObjectMapper().writeValueAsString(addressLocation);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.post("/api/v1/cart/{code}/shipping", "Code")
            .contentType(MediaType.APPLICATION_JSON)
            .content(content);

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderShippingApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/json"))
        .andExpect(
            MockMvcResultMatchers.content()
                .string(
                    "{\"shipping\":2.3,\"handling\":2.3,\"shippingModule\":\"Shipping Module\",\"shippingOption\":\"Shipping"
                        + " Option\",\"freeShipping\":true,\"taxOnShipping\":true,\"shippingQuote\":true,\"shippingText\":\"10\",\"handlingText"
                        + "\":\"10\",\"delivery\":{\"postalCode\":\"Postal Code\",\"countryCode\":null,\"firstName\":null,\"lastName\":null,"
                        + "\"bilstateOther\":null,\"company\":null,\"phone\":null,\"address\":\"42 Main St\",\"city\":\"Oxford\",\"stateProvince"
                        + "\":\"MD\",\"billingAddress\":false,\"latitude\":\"Latitude\",\"longitude\":\"Longitude\",\"zone\":\"Code\",\"country\":\"Iso"
                        + " Code\",\"countryName\":null,\"provinceName\":null},\"selectedShippingOption\":null,\"shippingOptions\":null,"
                        + "\"quoteInformations\":{}}"));
  }

  /**
   * Test {@link OrderShippingApi#shipping(String, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)} with {@code code}, {@code merchantStore}, {@code language}, {@code
   * request}, {@code response}.
   *
   * <p>Method under test: {@link OrderShippingApi#shipping(String, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.shipping.ReadableShippingSummary OrderShippingApi.shipping(String, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testShippingWithCodeMerchantStoreLanguageRequestResponse() throws Exception {
    // Arrange
    when(customerService.getByNick(Mockito.<String>any())).thenThrow(new RuntimeException());
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/cart/{code}/shipping", "Code");
    requestBuilder.principal(new UserPrincipal("principal"));

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderShippingApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }

  /**
   * Test {@link OrderShippingApi#shipping(String, MerchantStore, Language, HttpServletRequest,
   * HttpServletResponse)} with {@code code}, {@code merchantStore}, {@code language}, {@code
   * request}, {@code response}.
   *
   * <ul>
   *   <li>Given {@link CustomerService}.
   * </ul>
   *
   * <p>Method under test: {@link OrderShippingApi#shipping(String, MerchantStore, Language,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.order.shipping.ReadableShippingSummary OrderShippingApi.shipping(String, MerchantStore, Language, HttpServletRequest, HttpServletResponse)"
  })
  public void testShippingWithCodeMerchantStoreLanguageRequestResponse_givenCustomerService()
      throws Exception {
    // Arrange
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get("/api/v1/auth/cart/{code}/shipping", "Code");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(orderShippingApi)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(503));
  }
}
