package com.salesmanager.core.model.order.orderaccount;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.Billing;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.Order;
import com.salesmanager.core.model.order.OrderChannel;
import com.salesmanager.core.model.order.OrderType;
import com.salesmanager.core.model.order.orderproduct.OrderProduct;
import com.salesmanager.core.model.order.orderstatus.OrderStatus;
import com.salesmanager.core.model.order.payment.CreditCard;
import com.salesmanager.core.model.payments.CreditCardType;
import com.salesmanager.core.model.payments.PaymentType;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderAccountProductDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderAccountProduct}
   *   <li>{@link OrderAccountProduct#setOrderAccount(OrderAccount)}
   *   <li>{@link OrderAccountProduct#setOrderAccountProductId(Long)}
   *   <li>{@link OrderAccountProduct#setOrderAccountProductLastTransactionStatus(Integer)}
   *   <li>{@link OrderAccountProduct#setOrderAccountProductPaymentFrequencyType(Integer)}
   *   <li>{@link OrderAccountProduct#setOrderAccountProductStatus(Integer)}
   *   <li>{@link OrderAccountProduct#setOrderProduct(OrderProduct)}
   *   <li>{@link OrderAccountProduct#getOrderAccount()}
   *   <li>{@link OrderAccountProduct#getOrderAccountProductId()}
   *   <li>{@link OrderAccountProduct#getOrderAccountProductLastTransactionStatus()}
   *   <li>{@link OrderAccountProduct#getOrderAccountProductPaymentFrequencyType()}
   *   <li>{@link OrderAccountProduct#getOrderAccountProductStatus()}
   *   <li>{@link OrderAccountProduct#getOrderProduct()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderAccountProduct.<init>()",
    "OrderAccount OrderAccountProduct.getOrderAccount()",
    "Long OrderAccountProduct.getOrderAccountProductId()",
    "Integer OrderAccountProduct.getOrderAccountProductLastTransactionStatus()",
    "Integer OrderAccountProduct.getOrderAccountProductPaymentFrequencyType()",
    "Integer OrderAccountProduct.getOrderAccountProductStatus()",
    "OrderProduct OrderAccountProduct.getOrderProduct()",
    "void OrderAccountProduct.setOrderAccount(OrderAccount)",
    "void OrderAccountProduct.setOrderAccountProductId(Long)",
    "void OrderAccountProduct.setOrderAccountProductLastTransactionStatus(Integer)",
    "void OrderAccountProduct.setOrderAccountProductPaymentFrequencyType(Integer)",
    "void OrderAccountProduct.setOrderAccountProductStatus(Integer)",
    "void OrderAccountProduct.setOrderProduct(OrderProduct)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderAccountProduct actualOrderAccountProduct = new OrderAccountProduct();
    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(new GeoZone());
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());
    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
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
    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");
    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);
    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(new GeoZone());
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());
    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(new Country());
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");
    Delivery delivery = new Delivery();
    delivery.setAddress("42 Main St");
    delivery.setCity("Oxford");
    delivery.setCompany("Company");
    delivery.setCountry(country2);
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
    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());
    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);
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
    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(new Country());
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");
    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(audit);
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(country3);
    merchant.setCurrency(currency2);
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(defaultLanguage);
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(parent);
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(zone3);
    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Locale.getDefault());
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));
    OrderAccount orderAccount = new OrderAccount();
    orderAccount.setId(1L);
    orderAccount.setOrder(order);
    orderAccount.setOrderAccountBillDay(3);
    orderAccount.setOrderAccountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccount.setOrderAccountProducts(new HashSet<>());
    orderAccount.setOrderAccountStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    actualOrderAccountProduct.setOrderAccount(orderAccount);
    actualOrderAccountProduct.setOrderAccountProductId(1L);
    actualOrderAccountProduct.setOrderAccountProductLastTransactionStatus(3);
    actualOrderAccountProduct.setOrderAccountProductPaymentFrequencyType(3);
    actualOrderAccountProduct.setOrderAccountProductStatus(3);
    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());
    Zone zone4 = new Zone();
    zone4.setCode("Code");
    zone4.setCountry(new Country());
    zone4.setDescriptons(new ArrayList<>());
    zone4.setId(1L);
    zone4.setName("Name");
    Billing billing2 = new Billing();
    billing2.setAddress("42 Main St");
    billing2.setCity("Oxford");
    billing2.setCompany("Company");
    billing2.setCountry(country4);
    billing2.setFirstName("Jane");
    billing2.setLastName("Doe");
    billing2.setLatitude("Latitude");
    billing2.setLongitude("Longitude");
    billing2.setPostalCode("Postal Code");
    billing2.setState("MD");
    billing2.setTelephone("6625550144");
    billing2.setZone(zone4);
    CreditCard creditCard2 = new CreditCard();
    creditCard2.setCardType(CreditCardType.AMEX);
    creditCard2.setCcCvv("Cc Cvv");
    creditCard2.setCcExpires("Cc Expires");
    creditCard2.setCcNumber("42");
    creditCard2.setCcOwner("Cc Owner");
    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);
    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(new GeoZone());
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());
    Zone zone5 = new Zone();
    zone5.setCode("Code");
    zone5.setCountry(new Country());
    zone5.setDescriptons(new ArrayList<>());
    zone5.setId(1L);
    zone5.setName("Name");
    Delivery delivery2 = new Delivery();
    delivery2.setAddress("42 Main St");
    delivery2.setCity("Oxford");
    delivery2.setCompany("Company");
    delivery2.setCountry(country5);
    delivery2.setFirstName("Jane");
    delivery2.setLastName("Doe");
    delivery2.setLatitude("Latitude");
    delivery2.setLongitude("Longitude");
    delivery2.setPostalCode("Postal Code");
    delivery2.setState("MD");
    delivery2.setTelephone("6625550144");
    delivery2.setZone(zone5);
    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");
    Country country6 = new Country();
    country6.setDescriptions(new HashSet<>());
    country6.setGeoZone(new GeoZone());
    country6.setId(1);
    country6.setIsoCode("Iso Code");
    country6.setName("Name");
    country6.setSupported(true);
    country6.setZones(new HashSet<>());
    Currency currency4 = new Currency();
    currency4.setId(1L);
    currency4.setName("Name");
    currency4.setSupported(true);
    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(new AuditSection());
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);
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
    Zone zone6 = new Zone();
    zone6.setCode("Code");
    zone6.setCountry(new Country());
    zone6.setDescriptons(new ArrayList<>());
    zone6.setId(1L);
    zone6.setName("Name");
    MerchantStore merchant2 = new MerchantStore();
    merchant2.setAuditSection(audit2);
    merchant2.setCode("Code");
    merchant2.setContinueshoppingurl("https://example.org/example");
    merchant2.setCountry(country6);
    merchant2.setCurrency(currency4);
    merchant2.setCurrencyFormatNational(true);
    merchant2.setDateBusinessSince("2020-03-01");
    merchant2.setDefaultLanguage(defaultLanguage2);
    merchant2.setDomainName("Domain Name");
    merchant2.setId(1);
    merchant2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant2.setInvoiceTemplate("Invoice Template");
    merchant2.setLanguages(new ArrayList<>());
    merchant2.setParent(parent2);
    merchant2.setRetailer(true);
    merchant2.setSeizeunitcode("42");
    merchant2.setStoreEmailAddress("42 Main St");
    merchant2.setStoreLogo("Store Logo");
    merchant2.setStoreTemplate("Store Template");
    merchant2.setStoreaddress("42 Main St");
    merchant2.setStorecity("Storecity");
    merchant2.setStorename("Storename");
    merchant2.setStorephone("6625550144");
    merchant2.setStorepostalcode("Storepostalcode");
    merchant2.setStores(new HashSet<>());
    merchant2.setStorestateprovince("Storestateprovince");
    merchant2.setUseCache(true);
    merchant2.setWeightunitcode("42");
    merchant2.setZone(zone6);
    Order order2 = new Order();
    order2.setBilling(billing2);
    order2.setChannel(OrderChannel.ONLINE);
    order2.setConfirmedAddress(true);
    order2.setCreditCard(creditCard2);
    order2.setCurrency(currency3);
    order2.setCurrencyValue(new BigDecimal("2.3"));
    order2.setCustomerAgreement(true);
    order2.setCustomerEmailAddress("42 Main St");
    order2.setCustomerId(1L);
    order2.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setDelivery(delivery2);
    order2.setId(1L);
    order2.setIpAddress("42 Main St");
    order2.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setLocale(Locale.getDefault());
    order2.setMerchant(merchant2);
    order2.setOrderAttributes(new HashSet<>());
    order2.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setOrderHistory(new HashSet<>());
    order2.setOrderProducts(new HashSet<>());
    order2.setOrderTotal(new HashSet<>());
    order2.setOrderType(OrderType.ORDER);
    order2.setPaymentModuleCode("Payment Module Code");
    order2.setPaymentType(PaymentType.CREDITCARD);
    order2.setShippingModuleCode("Shipping Module Code");
    order2.setShoppingCartCode("Shopping Cart Code");
    order2.setStatus(OrderStatus.ORDERED);
    order2.setTotal(new BigDecimal("2.3"));
    OrderProduct orderProduct = new OrderProduct();
    orderProduct.setDownloads(new HashSet<>());
    orderProduct.setId(1L);
    orderProduct.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct.setOrder(order2);
    orderProduct.setOrderAttributes(new HashSet<>());
    orderProduct.setPrices(new HashSet<>());
    orderProduct.setProductName("Product Name");
    orderProduct.setProductQuantity(1);
    orderProduct.setSku("Sku");
    actualOrderAccountProduct.setOrderProduct(orderProduct);
    OrderAccount actualOrderAccount = actualOrderAccountProduct.getOrderAccount();
    Long actualOrderAccountProductId = actualOrderAccountProduct.getOrderAccountProductId();
    Integer actualOrderAccountProductLastTransactionStatus =
        actualOrderAccountProduct.getOrderAccountProductLastTransactionStatus();
    Integer actualOrderAccountProductPaymentFrequencyType =
        actualOrderAccountProduct.getOrderAccountProductPaymentFrequencyType();
    Integer actualOrderAccountProductStatus =
        actualOrderAccountProduct.getOrderAccountProductStatus();
    OrderProduct actualOrderProduct = actualOrderAccountProduct.getOrderProduct();

    // Assert
    assertEquals(1L, actualOrderAccountProductId.longValue());
    assertEquals(3, actualOrderAccountProductLastTransactionStatus.intValue());
    assertEquals(3, actualOrderAccountProductPaymentFrequencyType.intValue());
    assertEquals(3, actualOrderAccountProductStatus.intValue());
    assertSame(orderAccount, actualOrderAccount);
    assertSame(orderProduct, actualOrderProduct);
  }

  /**
   * Test {@link OrderAccountProduct#getOrderAccountProductStartDate()}.
   *
   * <ul>
   *   <li>Given {@link OrderAccountProduct} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link OrderAccountProduct#getOrderAccountProductStartDate()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date OrderAccountProduct.getOrderAccountProductStartDate()"})
  public void testGetOrderAccountProductStartDate_givenOrderAccountProduct_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new OrderAccountProduct().getOrderAccountProductStartDate());
  }

  /**
   * Test {@link OrderAccountProduct#setOrderAccountProductStartDate(Date)}.
   *
   * <p>Method under test: {@link OrderAccountProduct#setOrderAccountProductStartDate(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderAccountProduct.setOrderAccountProductStartDate(Date)"})
  public void testSetOrderAccountProductStartDate() {
    // Arrange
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

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(new AuditSection());
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(new Country());
    merchant.setCurrency(new Currency());
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(new Language());
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(new MerchantStore());
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(new Zone());

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Locale.getDefault());
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    OrderAccount orderAccount = new OrderAccount();
    orderAccount.setId(1L);
    orderAccount.setOrder(order);
    orderAccount.setOrderAccountBillDay(3);
    orderAccount.setOrderAccountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccount.setOrderAccountProducts(new HashSet<>());
    orderAccount.setOrderAccountStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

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

    CreditCard creditCard2 = new CreditCard();
    creditCard2.setCardType(CreditCardType.AMEX);
    creditCard2.setCcCvv("Cc Cvv");
    creditCard2.setCcExpires("Cc Expires");
    creditCard2.setCcNumber("42");
    creditCard2.setCcOwner("Cc Owner");

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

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

    MerchantStore merchant2 = new MerchantStore();
    merchant2.setAuditSection(new AuditSection());
    merchant2.setCode("Code");
    merchant2.setContinueshoppingurl("https://example.org/example");
    merchant2.setCountry(new Country());
    merchant2.setCurrency(new Currency());
    merchant2.setCurrencyFormatNational(true);
    merchant2.setDateBusinessSince("2020-03-01");
    merchant2.setDefaultLanguage(new Language());
    merchant2.setDomainName("Domain Name");
    merchant2.setId(1);
    merchant2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant2.setInvoiceTemplate("Invoice Template");
    merchant2.setLanguages(new ArrayList<>());
    merchant2.setParent(new MerchantStore());
    merchant2.setRetailer(true);
    merchant2.setSeizeunitcode("42");
    merchant2.setStoreEmailAddress("42 Main St");
    merchant2.setStoreLogo("Store Logo");
    merchant2.setStoreTemplate("Store Template");
    merchant2.setStoreaddress("42 Main St");
    merchant2.setStorecity("Storecity");
    merchant2.setStorename("Storename");
    merchant2.setStorephone("6625550144");
    merchant2.setStorepostalcode("Storepostalcode");
    merchant2.setStores(new HashSet<>());
    merchant2.setStorestateprovince("Storestateprovince");
    merchant2.setUseCache(true);
    merchant2.setWeightunitcode("42");
    merchant2.setZone(new Zone());

    Order order2 = new Order();
    order2.setBilling(billing2);
    order2.setChannel(OrderChannel.ONLINE);
    order2.setConfirmedAddress(true);
    order2.setCreditCard(creditCard2);
    order2.setCurrency(currency2);
    order2.setCurrencyValue(new BigDecimal("2.3"));
    order2.setCustomerAgreement(true);
    order2.setCustomerEmailAddress("42 Main St");
    order2.setCustomerId(1L);
    order2.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setDelivery(delivery2);
    order2.setId(1L);
    order2.setIpAddress("42 Main St");
    order2.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setLocale(Locale.getDefault());
    order2.setMerchant(merchant2);
    order2.setOrderAttributes(new HashSet<>());
    order2.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setOrderHistory(new HashSet<>());
    order2.setOrderProducts(new HashSet<>());
    order2.setOrderTotal(new HashSet<>());
    order2.setOrderType(OrderType.ORDER);
    order2.setPaymentModuleCode("Payment Module Code");
    order2.setPaymentType(PaymentType.CREDITCARD);
    order2.setShippingModuleCode("Shipping Module Code");
    order2.setShoppingCartCode("Shopping Cart Code");
    order2.setStatus(OrderStatus.ORDERED);
    order2.setTotal(new BigDecimal("2.3"));

    OrderProduct orderProduct = new OrderProduct();
    orderProduct.setDownloads(new HashSet<>());
    orderProduct.setId(1L);
    orderProduct.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct.setOrder(order2);
    orderProduct.setOrderAttributes(new HashSet<>());
    orderProduct.setPrices(new HashSet<>());
    orderProduct.setProductName("Product Name");
    orderProduct.setProductQuantity(1);
    orderProduct.setSku("Sku");

    OrderAccountProduct orderAccountProduct = new OrderAccountProduct();
    orderAccountProduct.setOrderAccount(orderAccount);
    orderAccountProduct.setOrderAccountProductAccountedDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEot(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductId(1L);
    orderAccountProduct.setOrderAccountProductLastStatusDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductLastTransactionStatus(3);
    orderAccountProduct.setOrderAccountProductPaymentFrequencyType(3);
    orderAccountProduct.setOrderAccountProductStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductStatus(3);
    orderAccountProduct.setOrderProduct(orderProduct);

    // Act
    orderAccountProduct.setOrderAccountProductStartDate(null);

    // Assert
    assertNull(orderAccountProduct.getOrderAccountProductStartDate());
  }

  /**
   * Test {@link OrderAccountProduct#getOrderAccountProductEndDate()}.
   *
   * <ul>
   *   <li>Given {@link OrderAccountProduct} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link OrderAccountProduct#getOrderAccountProductEndDate()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date OrderAccountProduct.getOrderAccountProductEndDate()"})
  public void testGetOrderAccountProductEndDate_givenOrderAccountProduct_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new OrderAccountProduct().getOrderAccountProductEndDate());
  }

  /**
   * Test {@link OrderAccountProduct#setOrderAccountProductEndDate(Date)}.
   *
   * <p>Method under test: {@link OrderAccountProduct#setOrderAccountProductEndDate(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderAccountProduct.setOrderAccountProductEndDate(Date)"})
  public void testSetOrderAccountProductEndDate() {
    // Arrange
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

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(new AuditSection());
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(new Country());
    merchant.setCurrency(new Currency());
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(new Language());
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(new MerchantStore());
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(new Zone());

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Locale.getDefault());
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    OrderAccount orderAccount = new OrderAccount();
    orderAccount.setId(1L);
    orderAccount.setOrder(order);
    orderAccount.setOrderAccountBillDay(3);
    orderAccount.setOrderAccountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccount.setOrderAccountProducts(new HashSet<>());
    orderAccount.setOrderAccountStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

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

    CreditCard creditCard2 = new CreditCard();
    creditCard2.setCardType(CreditCardType.AMEX);
    creditCard2.setCcCvv("Cc Cvv");
    creditCard2.setCcExpires("Cc Expires");
    creditCard2.setCcNumber("42");
    creditCard2.setCcOwner("Cc Owner");

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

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

    MerchantStore merchant2 = new MerchantStore();
    merchant2.setAuditSection(new AuditSection());
    merchant2.setCode("Code");
    merchant2.setContinueshoppingurl("https://example.org/example");
    merchant2.setCountry(new Country());
    merchant2.setCurrency(new Currency());
    merchant2.setCurrencyFormatNational(true);
    merchant2.setDateBusinessSince("2020-03-01");
    merchant2.setDefaultLanguage(new Language());
    merchant2.setDomainName("Domain Name");
    merchant2.setId(1);
    merchant2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant2.setInvoiceTemplate("Invoice Template");
    merchant2.setLanguages(new ArrayList<>());
    merchant2.setParent(new MerchantStore());
    merchant2.setRetailer(true);
    merchant2.setSeizeunitcode("42");
    merchant2.setStoreEmailAddress("42 Main St");
    merchant2.setStoreLogo("Store Logo");
    merchant2.setStoreTemplate("Store Template");
    merchant2.setStoreaddress("42 Main St");
    merchant2.setStorecity("Storecity");
    merchant2.setStorename("Storename");
    merchant2.setStorephone("6625550144");
    merchant2.setStorepostalcode("Storepostalcode");
    merchant2.setStores(new HashSet<>());
    merchant2.setStorestateprovince("Storestateprovince");
    merchant2.setUseCache(true);
    merchant2.setWeightunitcode("42");
    merchant2.setZone(new Zone());

    Order order2 = new Order();
    order2.setBilling(billing2);
    order2.setChannel(OrderChannel.ONLINE);
    order2.setConfirmedAddress(true);
    order2.setCreditCard(creditCard2);
    order2.setCurrency(currency2);
    order2.setCurrencyValue(new BigDecimal("2.3"));
    order2.setCustomerAgreement(true);
    order2.setCustomerEmailAddress("42 Main St");
    order2.setCustomerId(1L);
    order2.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setDelivery(delivery2);
    order2.setId(1L);
    order2.setIpAddress("42 Main St");
    order2.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setLocale(Locale.getDefault());
    order2.setMerchant(merchant2);
    order2.setOrderAttributes(new HashSet<>());
    order2.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setOrderHistory(new HashSet<>());
    order2.setOrderProducts(new HashSet<>());
    order2.setOrderTotal(new HashSet<>());
    order2.setOrderType(OrderType.ORDER);
    order2.setPaymentModuleCode("Payment Module Code");
    order2.setPaymentType(PaymentType.CREDITCARD);
    order2.setShippingModuleCode("Shipping Module Code");
    order2.setShoppingCartCode("Shopping Cart Code");
    order2.setStatus(OrderStatus.ORDERED);
    order2.setTotal(new BigDecimal("2.3"));

    OrderProduct orderProduct = new OrderProduct();
    orderProduct.setDownloads(new HashSet<>());
    orderProduct.setId(1L);
    orderProduct.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct.setOrder(order2);
    orderProduct.setOrderAttributes(new HashSet<>());
    orderProduct.setPrices(new HashSet<>());
    orderProduct.setProductName("Product Name");
    orderProduct.setProductQuantity(1);
    orderProduct.setSku("Sku");

    OrderAccountProduct orderAccountProduct = new OrderAccountProduct();
    orderAccountProduct.setOrderAccount(orderAccount);
    orderAccountProduct.setOrderAccountProductAccountedDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEot(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductId(1L);
    orderAccountProduct.setOrderAccountProductLastStatusDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductLastTransactionStatus(3);
    orderAccountProduct.setOrderAccountProductPaymentFrequencyType(3);
    orderAccountProduct.setOrderAccountProductStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductStatus(3);
    orderAccountProduct.setOrderProduct(orderProduct);

    // Act
    orderAccountProduct.setOrderAccountProductEndDate(null);

    // Assert
    assertNull(orderAccountProduct.getOrderAccountProductEndDate());
  }

  /**
   * Test {@link OrderAccountProduct#getOrderAccountProductEot()}.
   *
   * <ul>
   *   <li>Given {@link OrderAccountProduct} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link OrderAccountProduct#getOrderAccountProductEot()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date OrderAccountProduct.getOrderAccountProductEot()"})
  public void testGetOrderAccountProductEot_givenOrderAccountProduct_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new OrderAccountProduct().getOrderAccountProductEot());
  }

  /**
   * Test {@link OrderAccountProduct#setOrderAccountProductEot(Date)}.
   *
   * <p>Method under test: {@link OrderAccountProduct#setOrderAccountProductEot(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderAccountProduct.setOrderAccountProductEot(Date)"})
  public void testSetOrderAccountProductEot() {
    // Arrange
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

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(new AuditSection());
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(new Country());
    merchant.setCurrency(new Currency());
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(new Language());
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(new MerchantStore());
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(new Zone());

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Locale.getDefault());
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    OrderAccount orderAccount = new OrderAccount();
    orderAccount.setId(1L);
    orderAccount.setOrder(order);
    orderAccount.setOrderAccountBillDay(3);
    orderAccount.setOrderAccountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccount.setOrderAccountProducts(new HashSet<>());
    orderAccount.setOrderAccountStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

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

    CreditCard creditCard2 = new CreditCard();
    creditCard2.setCardType(CreditCardType.AMEX);
    creditCard2.setCcCvv("Cc Cvv");
    creditCard2.setCcExpires("Cc Expires");
    creditCard2.setCcNumber("42");
    creditCard2.setCcOwner("Cc Owner");

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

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

    MerchantStore merchant2 = new MerchantStore();
    merchant2.setAuditSection(new AuditSection());
    merchant2.setCode("Code");
    merchant2.setContinueshoppingurl("https://example.org/example");
    merchant2.setCountry(new Country());
    merchant2.setCurrency(new Currency());
    merchant2.setCurrencyFormatNational(true);
    merchant2.setDateBusinessSince("2020-03-01");
    merchant2.setDefaultLanguage(new Language());
    merchant2.setDomainName("Domain Name");
    merchant2.setId(1);
    merchant2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant2.setInvoiceTemplate("Invoice Template");
    merchant2.setLanguages(new ArrayList<>());
    merchant2.setParent(new MerchantStore());
    merchant2.setRetailer(true);
    merchant2.setSeizeunitcode("42");
    merchant2.setStoreEmailAddress("42 Main St");
    merchant2.setStoreLogo("Store Logo");
    merchant2.setStoreTemplate("Store Template");
    merchant2.setStoreaddress("42 Main St");
    merchant2.setStorecity("Storecity");
    merchant2.setStorename("Storename");
    merchant2.setStorephone("6625550144");
    merchant2.setStorepostalcode("Storepostalcode");
    merchant2.setStores(new HashSet<>());
    merchant2.setStorestateprovince("Storestateprovince");
    merchant2.setUseCache(true);
    merchant2.setWeightunitcode("42");
    merchant2.setZone(new Zone());

    Order order2 = new Order();
    order2.setBilling(billing2);
    order2.setChannel(OrderChannel.ONLINE);
    order2.setConfirmedAddress(true);
    order2.setCreditCard(creditCard2);
    order2.setCurrency(currency2);
    order2.setCurrencyValue(new BigDecimal("2.3"));
    order2.setCustomerAgreement(true);
    order2.setCustomerEmailAddress("42 Main St");
    order2.setCustomerId(1L);
    order2.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setDelivery(delivery2);
    order2.setId(1L);
    order2.setIpAddress("42 Main St");
    order2.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setLocale(Locale.getDefault());
    order2.setMerchant(merchant2);
    order2.setOrderAttributes(new HashSet<>());
    order2.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setOrderHistory(new HashSet<>());
    order2.setOrderProducts(new HashSet<>());
    order2.setOrderTotal(new HashSet<>());
    order2.setOrderType(OrderType.ORDER);
    order2.setPaymentModuleCode("Payment Module Code");
    order2.setPaymentType(PaymentType.CREDITCARD);
    order2.setShippingModuleCode("Shipping Module Code");
    order2.setShoppingCartCode("Shopping Cart Code");
    order2.setStatus(OrderStatus.ORDERED);
    order2.setTotal(new BigDecimal("2.3"));

    OrderProduct orderProduct = new OrderProduct();
    orderProduct.setDownloads(new HashSet<>());
    orderProduct.setId(1L);
    orderProduct.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct.setOrder(order2);
    orderProduct.setOrderAttributes(new HashSet<>());
    orderProduct.setPrices(new HashSet<>());
    orderProduct.setProductName("Product Name");
    orderProduct.setProductQuantity(1);
    orderProduct.setSku("Sku");

    OrderAccountProduct orderAccountProduct = new OrderAccountProduct();
    orderAccountProduct.setOrderAccount(orderAccount);
    orderAccountProduct.setOrderAccountProductAccountedDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEot(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductId(1L);
    orderAccountProduct.setOrderAccountProductLastStatusDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductLastTransactionStatus(3);
    orderAccountProduct.setOrderAccountProductPaymentFrequencyType(3);
    orderAccountProduct.setOrderAccountProductStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductStatus(3);
    orderAccountProduct.setOrderProduct(orderProduct);

    // Act
    orderAccountProduct.setOrderAccountProductEot(null);

    // Assert
    assertNull(orderAccountProduct.getOrderAccountProductEot());
  }

  /**
   * Test {@link OrderAccountProduct#getOrderAccountProductAccountedDate()}.
   *
   * <ul>
   *   <li>Given {@link OrderAccountProduct} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link OrderAccountProduct#getOrderAccountProductAccountedDate()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date OrderAccountProduct.getOrderAccountProductAccountedDate()"})
  public void testGetOrderAccountProductAccountedDate_givenOrderAccountProduct_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new OrderAccountProduct().getOrderAccountProductAccountedDate());
  }

  /**
   * Test {@link OrderAccountProduct#setOrderAccountProductAccountedDate(Date)}.
   *
   * <p>Method under test: {@link OrderAccountProduct#setOrderAccountProductAccountedDate(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderAccountProduct.setOrderAccountProductAccountedDate(Date)"})
  public void testSetOrderAccountProductAccountedDate() {
    // Arrange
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

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(new AuditSection());
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(new Country());
    merchant.setCurrency(new Currency());
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(new Language());
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(new MerchantStore());
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(new Zone());

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Locale.getDefault());
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    OrderAccount orderAccount = new OrderAccount();
    orderAccount.setId(1L);
    orderAccount.setOrder(order);
    orderAccount.setOrderAccountBillDay(3);
    orderAccount.setOrderAccountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccount.setOrderAccountProducts(new HashSet<>());
    orderAccount.setOrderAccountStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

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

    CreditCard creditCard2 = new CreditCard();
    creditCard2.setCardType(CreditCardType.AMEX);
    creditCard2.setCcCvv("Cc Cvv");
    creditCard2.setCcExpires("Cc Expires");
    creditCard2.setCcNumber("42");
    creditCard2.setCcOwner("Cc Owner");

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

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

    MerchantStore merchant2 = new MerchantStore();
    merchant2.setAuditSection(new AuditSection());
    merchant2.setCode("Code");
    merchant2.setContinueshoppingurl("https://example.org/example");
    merchant2.setCountry(new Country());
    merchant2.setCurrency(new Currency());
    merchant2.setCurrencyFormatNational(true);
    merchant2.setDateBusinessSince("2020-03-01");
    merchant2.setDefaultLanguage(new Language());
    merchant2.setDomainName("Domain Name");
    merchant2.setId(1);
    merchant2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant2.setInvoiceTemplate("Invoice Template");
    merchant2.setLanguages(new ArrayList<>());
    merchant2.setParent(new MerchantStore());
    merchant2.setRetailer(true);
    merchant2.setSeizeunitcode("42");
    merchant2.setStoreEmailAddress("42 Main St");
    merchant2.setStoreLogo("Store Logo");
    merchant2.setStoreTemplate("Store Template");
    merchant2.setStoreaddress("42 Main St");
    merchant2.setStorecity("Storecity");
    merchant2.setStorename("Storename");
    merchant2.setStorephone("6625550144");
    merchant2.setStorepostalcode("Storepostalcode");
    merchant2.setStores(new HashSet<>());
    merchant2.setStorestateprovince("Storestateprovince");
    merchant2.setUseCache(true);
    merchant2.setWeightunitcode("42");
    merchant2.setZone(new Zone());

    Order order2 = new Order();
    order2.setBilling(billing2);
    order2.setChannel(OrderChannel.ONLINE);
    order2.setConfirmedAddress(true);
    order2.setCreditCard(creditCard2);
    order2.setCurrency(currency2);
    order2.setCurrencyValue(new BigDecimal("2.3"));
    order2.setCustomerAgreement(true);
    order2.setCustomerEmailAddress("42 Main St");
    order2.setCustomerId(1L);
    order2.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setDelivery(delivery2);
    order2.setId(1L);
    order2.setIpAddress("42 Main St");
    order2.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setLocale(Locale.getDefault());
    order2.setMerchant(merchant2);
    order2.setOrderAttributes(new HashSet<>());
    order2.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setOrderHistory(new HashSet<>());
    order2.setOrderProducts(new HashSet<>());
    order2.setOrderTotal(new HashSet<>());
    order2.setOrderType(OrderType.ORDER);
    order2.setPaymentModuleCode("Payment Module Code");
    order2.setPaymentType(PaymentType.CREDITCARD);
    order2.setShippingModuleCode("Shipping Module Code");
    order2.setShoppingCartCode("Shopping Cart Code");
    order2.setStatus(OrderStatus.ORDERED);
    order2.setTotal(new BigDecimal("2.3"));

    OrderProduct orderProduct = new OrderProduct();
    orderProduct.setDownloads(new HashSet<>());
    orderProduct.setId(1L);
    orderProduct.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct.setOrder(order2);
    orderProduct.setOrderAttributes(new HashSet<>());
    orderProduct.setPrices(new HashSet<>());
    orderProduct.setProductName("Product Name");
    orderProduct.setProductQuantity(1);
    orderProduct.setSku("Sku");

    OrderAccountProduct orderAccountProduct = new OrderAccountProduct();
    orderAccountProduct.setOrderAccount(orderAccount);
    orderAccountProduct.setOrderAccountProductAccountedDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEot(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductId(1L);
    orderAccountProduct.setOrderAccountProductLastStatusDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductLastTransactionStatus(3);
    orderAccountProduct.setOrderAccountProductPaymentFrequencyType(3);
    orderAccountProduct.setOrderAccountProductStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductStatus(3);
    orderAccountProduct.setOrderProduct(orderProduct);

    // Act
    orderAccountProduct.setOrderAccountProductAccountedDate(null);

    // Assert
    assertNull(orderAccountProduct.getOrderAccountProductAccountedDate());
  }

  /**
   * Test {@link OrderAccountProduct#getOrderAccountProductLastStatusDate()}.
   *
   * <ul>
   *   <li>Given {@link OrderAccountProduct} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link OrderAccountProduct#getOrderAccountProductLastStatusDate()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date OrderAccountProduct.getOrderAccountProductLastStatusDate()"})
  public void testGetOrderAccountProductLastStatusDate_givenOrderAccountProduct_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new OrderAccountProduct().getOrderAccountProductLastStatusDate());
  }

  /**
   * Test {@link OrderAccountProduct#setOrderAccountProductLastStatusDate(Date)}.
   *
   * <p>Method under test: {@link OrderAccountProduct#setOrderAccountProductLastStatusDate(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderAccountProduct.setOrderAccountProductLastStatusDate(Date)"})
  public void testSetOrderAccountProductLastStatusDate() {
    // Arrange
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

    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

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

    MerchantStore merchant = new MerchantStore();
    merchant.setAuditSection(new AuditSection());
    merchant.setCode("Code");
    merchant.setContinueshoppingurl("https://example.org/example");
    merchant.setCountry(new Country());
    merchant.setCurrency(new Currency());
    merchant.setCurrencyFormatNational(true);
    merchant.setDateBusinessSince("2020-03-01");
    merchant.setDefaultLanguage(new Language());
    merchant.setDomainName("Domain Name");
    merchant.setId(1);
    merchant.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant.setInvoiceTemplate("Invoice Template");
    merchant.setLanguages(new ArrayList<>());
    merchant.setParent(new MerchantStore());
    merchant.setRetailer(true);
    merchant.setSeizeunitcode("42");
    merchant.setStoreEmailAddress("42 Main St");
    merchant.setStoreLogo("Store Logo");
    merchant.setStoreTemplate("Store Template");
    merchant.setStoreaddress("42 Main St");
    merchant.setStorecity("Storecity");
    merchant.setStorename("Storename");
    merchant.setStorephone("6625550144");
    merchant.setStorepostalcode("Storepostalcode");
    merchant.setStores(new HashSet<>());
    merchant.setStorestateprovince("Storestateprovince");
    merchant.setUseCache(true);
    merchant.setWeightunitcode("42");
    merchant.setZone(new Zone());

    Order order = new Order();
    order.setBilling(billing);
    order.setChannel(OrderChannel.ONLINE);
    order.setConfirmedAddress(true);
    order.setCreditCard(creditCard);
    order.setCurrency(currency);
    order.setCurrencyValue(new BigDecimal("2.3"));
    order.setCustomerAgreement(true);
    order.setCustomerEmailAddress("42 Main St");
    order.setCustomerId(1L);
    order.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setDelivery(delivery);
    order.setId(1L);
    order.setIpAddress("42 Main St");
    order.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setLocale(Locale.getDefault());
    order.setMerchant(merchant);
    order.setOrderAttributes(new HashSet<>());
    order.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order.setOrderHistory(new HashSet<>());
    order.setOrderProducts(new HashSet<>());
    order.setOrderTotal(new HashSet<>());
    order.setOrderType(OrderType.ORDER);
    order.setPaymentModuleCode("Payment Module Code");
    order.setPaymentType(PaymentType.CREDITCARD);
    order.setShippingModuleCode("Shipping Module Code");
    order.setShoppingCartCode("Shopping Cart Code");
    order.setStatus(OrderStatus.ORDERED);
    order.setTotal(new BigDecimal("2.3"));

    OrderAccount orderAccount = new OrderAccount();
    orderAccount.setId(1L);
    orderAccount.setOrder(order);
    orderAccount.setOrderAccountBillDay(3);
    orderAccount.setOrderAccountEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccount.setOrderAccountProducts(new HashSet<>());
    orderAccount.setOrderAccountStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));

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

    CreditCard creditCard2 = new CreditCard();
    creditCard2.setCardType(CreditCardType.AMEX);
    creditCard2.setCcCvv("Cc Cvv");
    creditCard2.setCcExpires("Cc Expires");
    creditCard2.setCcNumber("42");
    creditCard2.setCcOwner("Cc Owner");

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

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

    MerchantStore merchant2 = new MerchantStore();
    merchant2.setAuditSection(new AuditSection());
    merchant2.setCode("Code");
    merchant2.setContinueshoppingurl("https://example.org/example");
    merchant2.setCountry(new Country());
    merchant2.setCurrency(new Currency());
    merchant2.setCurrencyFormatNational(true);
    merchant2.setDateBusinessSince("2020-03-01");
    merchant2.setDefaultLanguage(new Language());
    merchant2.setDomainName("Domain Name");
    merchant2.setId(1);
    merchant2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    merchant2.setInvoiceTemplate("Invoice Template");
    merchant2.setLanguages(new ArrayList<>());
    merchant2.setParent(new MerchantStore());
    merchant2.setRetailer(true);
    merchant2.setSeizeunitcode("42");
    merchant2.setStoreEmailAddress("42 Main St");
    merchant2.setStoreLogo("Store Logo");
    merchant2.setStoreTemplate("Store Template");
    merchant2.setStoreaddress("42 Main St");
    merchant2.setStorecity("Storecity");
    merchant2.setStorename("Storename");
    merchant2.setStorephone("6625550144");
    merchant2.setStorepostalcode("Storepostalcode");
    merchant2.setStores(new HashSet<>());
    merchant2.setStorestateprovince("Storestateprovince");
    merchant2.setUseCache(true);
    merchant2.setWeightunitcode("42");
    merchant2.setZone(new Zone());

    Order order2 = new Order();
    order2.setBilling(billing2);
    order2.setChannel(OrderChannel.ONLINE);
    order2.setConfirmedAddress(true);
    order2.setCreditCard(creditCard2);
    order2.setCurrency(currency2);
    order2.setCurrencyValue(new BigDecimal("2.3"));
    order2.setCustomerAgreement(true);
    order2.setCustomerEmailAddress("42 Main St");
    order2.setCustomerId(1L);
    order2.setDatePurchased(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setDelivery(delivery2);
    order2.setId(1L);
    order2.setIpAddress("42 Main St");
    order2.setLastModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setLocale(Locale.getDefault());
    order2.setMerchant(merchant2);
    order2.setOrderAttributes(new HashSet<>());
    order2.setOrderDateFinished(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    order2.setOrderHistory(new HashSet<>());
    order2.setOrderProducts(new HashSet<>());
    order2.setOrderTotal(new HashSet<>());
    order2.setOrderType(OrderType.ORDER);
    order2.setPaymentModuleCode("Payment Module Code");
    order2.setPaymentType(PaymentType.CREDITCARD);
    order2.setShippingModuleCode("Shipping Module Code");
    order2.setShoppingCartCode("Shopping Cart Code");
    order2.setStatus(OrderStatus.ORDERED);
    order2.setTotal(new BigDecimal("2.3"));

    OrderProduct orderProduct = new OrderProduct();
    orderProduct.setDownloads(new HashSet<>());
    orderProduct.setId(1L);
    orderProduct.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct.setOrder(order2);
    orderProduct.setOrderAttributes(new HashSet<>());
    orderProduct.setPrices(new HashSet<>());
    orderProduct.setProductName("Product Name");
    orderProduct.setProductQuantity(1);
    orderProduct.setSku("Sku");

    OrderAccountProduct orderAccountProduct = new OrderAccountProduct();
    orderAccountProduct.setOrderAccount(orderAccount);
    orderAccountProduct.setOrderAccountProductAccountedDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEndDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductEot(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductId(1L);
    orderAccountProduct.setOrderAccountProductLastStatusDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductLastTransactionStatus(3);
    orderAccountProduct.setOrderAccountProductPaymentFrequencyType(3);
    orderAccountProduct.setOrderAccountProductStartDate(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    orderAccountProduct.setOrderAccountProductStatus(3);
    orderAccountProduct.setOrderProduct(orderProduct);

    // Act
    orderAccountProduct.setOrderAccountProductLastStatusDate(null);

    // Assert
    assertNull(orderAccountProduct.getOrderAccountProductLastStatusDate());
  }
}
