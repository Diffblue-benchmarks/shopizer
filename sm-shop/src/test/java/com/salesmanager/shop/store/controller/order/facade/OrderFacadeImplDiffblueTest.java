package com.salesmanager.shop.store.controller.order.facade;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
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
import com.salesmanager.core.business.services.order.OrderService;
import com.salesmanager.core.model.common.Billing;
import com.salesmanager.core.model.common.CredentialsReset;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.customer.Customer;
import com.salesmanager.core.model.customer.CustomerGender;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.OrderSummary;
import com.salesmanager.core.model.order.OrderTotalSummary;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import com.salesmanager.core.model.shipping.ShippingSummary;
import com.salesmanager.shop.model.customer.PersistableCustomer;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.model.order.ShopOrder;
import com.salesmanager.shop.model.order.total.OrderTotal;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.store.controller.customer.facade.CustomerFacade;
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
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class OrderFacadeImplDiffblueTest {
  @Mock private CustomerFacade customerFacade;

  @InjectMocks private OrderFacadeImpl orderFacadeImpl;

  @Mock private OrderService orderService;

  /**
   * Test {@link OrderFacadeImpl#calculateOrderTotal(MerchantStore, ShopOrder, Language)} with
   * {@code MerchantStore}, {@code ShopOrder}, {@code Language}.
   *
   * <p>Method under test: {@link OrderFacadeImpl#calculateOrderTotal(MerchantStore, ShopOrder,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary OrderFacadeImpl.calculateOrderTotal(MerchantStore, ShopOrder, Language)"
  })
  public void testCalculateOrderTotalWithMerchantStoreShopOrderLanguage() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    when(customerFacade.getCustomerModel(
            Mockito.<PersistableCustomer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenThrow(new ServiceException());
    MerchantStore store = mock(MerchantStore.class);

    Address billing = new Address();
    billing.setAddress("42 Main St");
    billing.setBillingAddress(true);
    billing.setBilstateOther("Bilstate Other");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry("GB");
    billing.setCountryCode("GB");
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPhone("6625550144");
    billing.setPostalCode("Postal Code");
    billing.setStateProvince("MD");
    billing.setZone("Zone");

    Address delivery = new Address();
    delivery.setAddress("42 Main St");
    delivery.setBillingAddress(true);
    delivery.setBilstateOther("Bilstate Other");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry("GB");
    delivery.setCountryCode("GB");
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPhone("6625550144");
    delivery.setPostalCode("Postal Code");
    delivery.setStateProvince("MD");
    delivery.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing);
    persistableCustomer.setDelivery(delivery);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");

    ShopOrder order = mock(ShopOrder.class);
    when(order.getCustomer()).thenReturn(persistableCustomer);

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> orderFacadeImpl.calculateOrderTotal(store, order, mock(Language.class)));
    verify(order).getCustomer();
    verify(customerFacade)
        .getCustomerModel(
            isA(PersistableCustomer.class), isA(MerchantStore.class), isA(Language.class));
  }

  /**
   * Test {@link OrderFacadeImpl#calculateOrderTotal(MerchantStore, ShopOrder, Language)} with
   * {@code MerchantStore}, {@code ShopOrder}, {@code Language}.
   *
   * <p>Method under test: {@link OrderFacadeImpl#calculateOrderTotal(MerchantStore, ShopOrder,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary OrderFacadeImpl.calculateOrderTotal(MerchantStore, ShopOrder, Language)"
  })
  public void testCalculateOrderTotalWithMerchantStoreShopOrderLanguage2() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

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

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country3);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country7);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage4);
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

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(new GeoZone());
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country8);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country6);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage3);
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

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(geoZone7);
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country9);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country5);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage2);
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

    Customer customer = new Customer();
    customer.setAnonymous(true);
    customer.setAttributes(new HashSet<>());
    customer.setAuditSection(auditSection);
    customer.setBilling(billing);
    customer.setCompany("Company");
    customer.setCredentialsResetRequest(credentialsResetRequest);
    customer.setCustomerReviewAvg(new BigDecimal("2.3"));
    customer.setCustomerReviewCount(3);
    customer.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    customer.setDefaultLanguage(defaultLanguage);
    customer.setDelivery(delivery);
    customer.setEmailAddress("42 Main St");
    customer.setGender(CustomerGender.M);
    customer.setGroups(new ArrayList<>());
    customer.setId(1L);
    customer.setMerchantStore(merchantStore);
    customer.setNick("Nick");
    customer.setPassword("iloveyou");
    customer.setProvider("Provider");
    customer.setReviews(new ArrayList<>());
    customer.setShowBillingStateList("Show Billing State List");
    customer.setShowCustomerStateList("Show Customer State List");
    customer.setShowDeliveryStateList("Show Delivery State List");
    when(customerFacade.getCustomerModel(
            Mockito.<PersistableCustomer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(customer);

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(orderService.caculateOrderTotal(
            Mockito.<OrderSummary>any(),
            Mockito.<Customer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);
    MerchantStore store = mock(MerchantStore.class);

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

    GeoZone geoZone9 = new GeoZone();
    geoZone9.setCode("Code");
    geoZone9.setCountries(new ArrayList<>());
    geoZone9.setDescriptions(new ArrayList<>());
    geoZone9.setId(1L);
    geoZone9.setName("Name");

    Country country11 = new Country();
    country11.setDescriptions(new HashSet<>());
    country11.setGeoZone(geoZone9);
    country11.setId(1);
    country11.setIsoCode("Iso Code");
    country11.setName("Name");
    country11.setSupported(true);
    country11.setZones(new HashSet<>());

    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(country11);
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");

    Delivery deliveryAddress = new Delivery();
    deliveryAddress.setAddress("42 Main St");
    deliveryAddress.setCity("Oxford");
    deliveryAddress.setCompany("Company");
    deliveryAddress.setCountry(country10);
    deliveryAddress.setFirstName("Jane");
    deliveryAddress.setLastName("Doe");
    deliveryAddress.setLatitude("Latitude");
    deliveryAddress.setLongitude("Longitude");
    deliveryAddress.setPostalCode("Postal Code");
    deliveryAddress.setState("MD");
    deliveryAddress.setTelephone("6625550144");
    deliveryAddress.setZone(zone6);

    ShippingSummary shippingSummary = new ShippingSummary();
    shippingSummary.setDeliveryAddress(deliveryAddress);
    shippingSummary.setFreeShipping(true);
    shippingSummary.setHandling(new BigDecimal("2.3"));
    shippingSummary.setShipping(new BigDecimal("2.3"));
    shippingSummary.setShippingModule("Shipping Module");
    shippingSummary.setShippingOption("Shipping Option");
    shippingSummary.setShippingOptionCode("Shipping Option Code");
    shippingSummary.setShippingQuote(true);
    shippingSummary.setTaxOnShipping(true);

    Address billing2 = new Address();
    billing2.setAddress("42 Main St");
    billing2.setBillingAddress(true);
    billing2.setBilstateOther("Bilstate Other");
    billing2.setCity("Oxford");
    billing2.setCompany("Company");
    billing2.setCountry("GB");
    billing2.setCountryCode("GB");
    billing2.setFirstName("Jane");
    billing2.setLastName("Doe");
    billing2.setLatitude("Latitude");
    billing2.setLongitude("Longitude");
    billing2.setPhone("6625550144");
    billing2.setPostalCode("Postal Code");
    billing2.setStateProvince("MD");
    billing2.setZone("Zone");

    Address delivery2 = new Address();
    delivery2.setAddress("42 Main St");
    delivery2.setBillingAddress(true);
    delivery2.setBilstateOther("Bilstate Other");
    delivery2.setCity("Oxford");
    delivery2.setCompany("Company");
    delivery2.setCountry("GB");
    delivery2.setCountryCode("GB");
    delivery2.setFirstName("Jane");
    delivery2.setLastName("Doe");
    delivery2.setLatitude("Latitude");
    delivery2.setLongitude("Longitude");
    delivery2.setPhone("6625550144");
    delivery2.setPostalCode("Postal Code");
    delivery2.setStateProvince("MD");
    delivery2.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing2);
    persistableCustomer.setDelivery(delivery2);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");

    ShopOrder order = mock(ShopOrder.class);
    doNothing().when(order).setTotals(Mockito.<List<OrderTotal>>any());
    when(order.getCartCode()).thenReturn(" ");
    when(order.getShippingSummary()).thenReturn(shippingSummary);
    when(order.getCustomer()).thenReturn(persistableCustomer);
    when(order.getShoppingCartItems()).thenReturn(new ArrayList<>());

    // Act
    OrderTotalSummary actualCalculateOrderTotalResult =
        orderFacadeImpl.calculateOrderTotal(store, order, mock(Language.class));

    // Assert
    verify(orderService)
        .caculateOrderTotal(
            isA(OrderSummary.class),
            isA(Customer.class),
            isA(MerchantStore.class),
            isA(Language.class));
    verify(order).setTotals(isA(List.class));
    verify(order).getCartCode();
    verify(order, atLeast(1)).getShippingSummary();
    verify(order).getShoppingCartItems();
    verify(order).getCustomer();
    verify(customerFacade)
        .getCustomerModel(
            isA(PersistableCustomer.class), isA(MerchantStore.class), isA(Language.class));
    assertSame(orderTotalSummary, actualCalculateOrderTotalResult);
  }

  /**
   * Test {@link OrderFacadeImpl#calculateOrderTotal(MerchantStore, ShopOrder, Language)} with
   * {@code MerchantStore}, {@code ShopOrder}, {@code Language}.
   *
   * <p>Method under test: {@link OrderFacadeImpl#calculateOrderTotal(MerchantStore, ShopOrder,
   * Language)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "OrderTotalSummary OrderFacadeImpl.calculateOrderTotal(MerchantStore, ShopOrder, Language)"
  })
  public void testCalculateOrderTotalWithMerchantStoreShopOrderLanguage3() throws Exception {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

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

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(country2);
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    Billing billing = new Billing();
    billing.setAddress("42 Main St");
    billing.setCity("Oxford");
    billing.setCompany("Company");
    billing.setCountry(country);
    billing.setFirstName("Jane");
    billing.setLastName("Doe");
    billing.setLatitude("Latitude");
    billing.setLongitude("Longitude");
    billing.setPostalCode("Postal Code");
    billing.setState("MD");
    billing.setTelephone("6625550144");
    billing.setZone(zone);

    CredentialsReset credentialsResetRequest = new CredentialsReset();
    credentialsResetRequest.setCredentialsRequest("Credentials Request");
    credentialsResetRequest.setCredentialsRequestExpiry(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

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

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country3);
    delivery.setFirstName("Jane");
    delivery.setLastName("Doe");
    delivery.setLatitude("Latitude");
    delivery.setLongitude("Longitude");
    delivery.setPostalCode("Postal Code");
    delivery.setState("MD");
    delivery.setTelephone("6625550144");
    delivery.setZone(zone2);

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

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

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection3);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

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

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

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

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country7 = new Country();
    country7.setDescriptions(new HashSet<>());
    country7.setGeoZone(new GeoZone());
    country7.setId(1);
    country7.setIsoCode("Iso Code");
    country7.setName("Name");
    country7.setSupported(true);
    country7.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage4 = new Language();
    defaultLanguage4.setAuditSection(new AuditSection());
    defaultLanguage4.setCode("Code");
    defaultLanguage4.setId(1);
    defaultLanguage4.setSortOrder(1);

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
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country7);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage4);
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

    Country country8 = new Country();
    country8.setDescriptions(new HashSet<>());
    country8.setGeoZone(new GeoZone());
    country8.setId(1);
    country8.setIsoCode("Iso Code");
    country8.setName("Name");
    country8.setSupported(true);
    country8.setZones(new HashSet<>());

    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(country8);
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country6);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage3);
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

    GeoZone geoZone7 = new GeoZone();
    geoZone7.setCode("Code");
    geoZone7.setCountries(new ArrayList<>());
    geoZone7.setDescriptions(new ArrayList<>());
    geoZone7.setId(1L);
    geoZone7.setName("Name");

    Country country9 = new Country();
    country9.setDescriptions(new HashSet<>());
    country9.setGeoZone(geoZone7);
    country9.setId(1);
    country9.setIsoCode("Iso Code");
    country9.setName("Name");
    country9.setSupported(true);
    country9.setZones(new HashSet<>());

    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(country9);
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");

    MerchantStore merchantStore = new MerchantStore();
    merchantStore.setAuditSection(audit);
    merchantStore.setCode("Code");
    merchantStore.setContinueshoppingurl("https://example.org/example");
    merchantStore.setCountry(country5);
    merchantStore.setCurrency(currency);
    merchantStore.setCurrencyFormatNational(true);
    merchantStore.setDateBusinessSince("2020-03-01");
    merchantStore.setDefaultLanguage(defaultLanguage2);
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

    Customer customer = new Customer();
    customer.setAnonymous(true);
    customer.setAttributes(new HashSet<>());
    customer.setAuditSection(auditSection);
    customer.setBilling(billing);
    customer.setCompany("Company");
    customer.setCredentialsResetRequest(credentialsResetRequest);
    customer.setCustomerReviewAvg(new BigDecimal("2.3"));
    customer.setCustomerReviewCount(3);
    customer.setDateOfBirth(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    customer.setDefaultLanguage(defaultLanguage);
    customer.setDelivery(delivery);
    customer.setEmailAddress("42 Main St");
    customer.setGender(CustomerGender.M);
    customer.setGroups(new ArrayList<>());
    customer.setId(1L);
    customer.setMerchantStore(merchantStore);
    customer.setNick("Nick");
    customer.setPassword("iloveyou");
    customer.setProvider("Provider");
    customer.setReviews(new ArrayList<>());
    customer.setShowBillingStateList("Show Billing State List");
    customer.setShowCustomerStateList("Show Customer State List");
    customer.setShowDeliveryStateList("Show Delivery State List");
    when(customerFacade.getCustomerModel(
            Mockito.<PersistableCustomer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(customer);

    OrderTotalSummary orderTotalSummary = new OrderTotalSummary();
    orderTotalSummary.setSubTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTaxTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotal(new BigDecimal("2.3"));
    orderTotalSummary.setTotals(new ArrayList<>());
    when(orderService.caculateOrderTotal(
            Mockito.<OrderSummary>any(),
            Mockito.<Customer>any(),
            Mockito.<MerchantStore>any(),
            Mockito.<Language>any()))
        .thenReturn(orderTotalSummary);
    MerchantStore store = mock(MerchantStore.class);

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

    GeoZone geoZone9 = new GeoZone();
    geoZone9.setCode("Code");
    geoZone9.setCountries(new ArrayList<>());
    geoZone9.setDescriptions(new ArrayList<>());
    geoZone9.setId(1L);
    geoZone9.setName("Name");

    Country country11 = new Country();
    country11.setDescriptions(new HashSet<>());
    country11.setGeoZone(geoZone9);
    country11.setId(1);
    country11.setIsoCode("Iso Code");
    country11.setName("Name");
    country11.setSupported(true);
    country11.setZones(new HashSet<>());

    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(country11);
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");

    Delivery deliveryAddress = new Delivery();
    deliveryAddress.setAddress("42 Main St");
    deliveryAddress.setCity("Oxford");
    deliveryAddress.setCompany("Company");
    deliveryAddress.setCountry(country10);
    deliveryAddress.setFirstName("Jane");
    deliveryAddress.setLastName("Doe");
    deliveryAddress.setLatitude("Latitude");
    deliveryAddress.setLongitude("Longitude");
    deliveryAddress.setPostalCode("Postal Code");
    deliveryAddress.setState("MD");
    deliveryAddress.setTelephone("6625550144");
    deliveryAddress.setZone(zone6);

    ShippingSummary shippingSummary = new ShippingSummary();
    shippingSummary.setDeliveryAddress(deliveryAddress);
    shippingSummary.setFreeShipping(true);
    shippingSummary.setHandling(new BigDecimal("2.3"));
    shippingSummary.setShipping(new BigDecimal("2.3"));
    shippingSummary.setShippingModule("Shipping Module");
    shippingSummary.setShippingOption("Shipping Option");
    shippingSummary.setShippingOptionCode("Shipping Option Code");
    shippingSummary.setShippingQuote(true);
    shippingSummary.setTaxOnShipping(true);

    Address billing2 = new Address();
    billing2.setAddress("42 Main St");
    billing2.setBillingAddress(true);
    billing2.setBilstateOther("Bilstate Other");
    billing2.setCity("Oxford");
    billing2.setCompany("Company");
    billing2.setCountry("GB");
    billing2.setCountryCode("GB");
    billing2.setFirstName("Jane");
    billing2.setLastName("Doe");
    billing2.setLatitude("Latitude");
    billing2.setLongitude("Longitude");
    billing2.setPhone("6625550144");
    billing2.setPostalCode("Postal Code");
    billing2.setStateProvince("MD");
    billing2.setZone("Zone");

    Address delivery2 = new Address();
    delivery2.setAddress("42 Main St");
    delivery2.setBillingAddress(true);
    delivery2.setBilstateOther("Bilstate Other");
    delivery2.setCity("Oxford");
    delivery2.setCompany("Company");
    delivery2.setCountry("GB");
    delivery2.setCountryCode("GB");
    delivery2.setFirstName("Jane");
    delivery2.setLastName("Doe");
    delivery2.setLatitude("Latitude");
    delivery2.setLongitude("Longitude");
    delivery2.setPhone("6625550144");
    delivery2.setPostalCode("Postal Code");
    delivery2.setStateProvince("MD");
    delivery2.setZone("Zone");

    PersistableCustomer persistableCustomer = new PersistableCustomer();
    persistableCustomer.setAttributes(new ArrayList<>());
    persistableCustomer.setBilling(billing2);
    persistableCustomer.setDelivery(delivery2);
    persistableCustomer.setEmailAddress("42 Main St");
    persistableCustomer.setFirstName("Jane");
    persistableCustomer.setGender("Gender");
    persistableCustomer.setGroups(new ArrayList<>());
    persistableCustomer.setId(1L);
    persistableCustomer.setLanguage("en");
    persistableCustomer.setLastName("Doe");
    persistableCustomer.setPassword("iloveyou");
    persistableCustomer.setProvider("Provider");
    persistableCustomer.setRating(10.0d);
    persistableCustomer.setRatingCount(3);
    persistableCustomer.setRepeatPassword("iloveyou");
    persistableCustomer.setStoreCode("Store Code");
    persistableCustomer.setUserName("janedoe");

    ShopOrder order = mock(ShopOrder.class);
    doThrow(new ServiceRuntimeException("An error occurred"))
        .when(order)
        .setTotals(Mockito.<List<OrderTotal>>any());
    when(order.getCartCode()).thenReturn(" ");
    when(order.getShippingSummary()).thenReturn(shippingSummary);
    when(order.getCustomer()).thenReturn(persistableCustomer);
    when(order.getShoppingCartItems()).thenReturn(new ArrayList<>());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> orderFacadeImpl.calculateOrderTotal(store, order, mock(Language.class)));
    verify(orderService)
        .caculateOrderTotal(
            isA(OrderSummary.class),
            isA(Customer.class),
            isA(MerchantStore.class),
            isA(Language.class));
    verify(order).setTotals(isA(List.class));
    verify(order).getCartCode();
    verify(order, atLeast(1)).getShippingSummary();
    verify(order).getShoppingCartItems();
    verify(order).getCustomer();
    verify(customerFacade)
        .getCustomerModel(
            isA(PersistableCustomer.class), isA(MerchantStore.class), isA(Language.class));
  }
}
