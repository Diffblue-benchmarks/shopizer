package com.salesmanager.core.business.utils;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.constants.Constants;
import com.salesmanager.core.model.common.Billing;
import com.salesmanager.core.model.common.Delivery;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.order.Order;
import com.salesmanager.core.model.order.OrderChannel;
import com.salesmanager.core.model.order.OrderType;
import com.salesmanager.core.model.order.orderproduct.OrderProduct;
import com.salesmanager.core.model.order.orderproduct.OrderProductAttribute;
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
import java.util.LinkedHashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductUtilsDiffblueTest {
  /**
   * Test {@link ProductUtils#buildOrderProductDisplayName(OrderProduct)}.
   *
   * <p>Method under test: {@link ProductUtils#buildOrderProductDisplayName(OrderProduct)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ProductUtils.buildOrderProductDisplayName(OrderProduct)"})
  public void testBuildOrderProductDisplayName() {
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
    order.setLocale(Constants.DEFAULT_LOCALE);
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

    OrderProduct orderProduct = new OrderProduct();
    orderProduct.setDownloads(new HashSet<>());
    orderProduct.setId(1L);
    orderProduct.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct.setOrder(order);
    orderProduct.setOrderAttributes(new HashSet<>());
    orderProduct.setPrices(new HashSet<>());
    orderProduct.setProductName("Product Name");
    orderProduct.setProductQuantity(1);
    orderProduct.setSku("Sku");

    OrderProductAttribute orderProductAttribute = new OrderProductAttribute();
    orderProductAttribute.setId(1L);
    orderProductAttribute.setOrderProduct(orderProduct);
    orderProductAttribute.setProductAttributeIsFree(true);
    orderProductAttribute.setProductAttributeName("Product Attribute Name");
    orderProductAttribute.setProductAttributePrice(new BigDecimal("2.3"));
    orderProductAttribute.setProductAttributeValueName("42");
    orderProductAttribute.setProductAttributeWeight(new BigDecimal("2.3"));
    orderProductAttribute.setProductOptionId(1L);
    orderProductAttribute.setProductOptionValueId(1L);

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
    order2.setLocale(Constants.DEFAULT_LOCALE);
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

    OrderProduct orderProduct2 = new OrderProduct();
    orderProduct2.setDownloads(new HashSet<>());
    orderProduct2.setId(1L);
    orderProduct2.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct2.setOrder(order2);
    orderProduct2.setOrderAttributes(new HashSet<>());
    orderProduct2.setPrices(new HashSet<>());
    orderProduct2.setProductName("Product Name");
    orderProduct2.setProductQuantity(1);
    orderProduct2.setSku("Sku");

    OrderProductAttribute orderProductAttribute2 = new OrderProductAttribute();
    orderProductAttribute2.setId(1L);
    orderProductAttribute2.setOrderProduct(orderProduct2);
    orderProductAttribute2.setProductAttributeIsFree(true);
    orderProductAttribute2.setProductAttributeName("Product Attribute Name");
    orderProductAttribute2.setProductAttributePrice(new BigDecimal("2.3"));
    orderProductAttribute2.setProductAttributeValueName("42");
    orderProductAttribute2.setProductAttributeWeight(new BigDecimal("2.3"));
    orderProductAttribute2.setProductOptionId(1L);
    orderProductAttribute2.setProductOptionValueId(1L);

    LinkedHashSet<OrderProductAttribute> orderProductAttributeSet = new LinkedHashSet<>();
    orderProductAttributeSet.add(orderProductAttribute2);
    orderProductAttributeSet.add(orderProductAttribute);

    OrderProduct orderProduct3 = mock(OrderProduct.class);
    when(orderProduct3.getOrderAttributes()).thenReturn(orderProductAttributeSet);
    when(orderProduct3.getProductName()).thenReturn("Product Name");

    // Act
    String actualBuildOrderProductDisplayNameResult =
        ProductUtils.buildOrderProductDisplayName(orderProduct3);

    // Assert
    verify(orderProduct3).getOrderAttributes();
    verify(orderProduct3).getProductName();
    assertEquals(
        "Product Name [Product Attribute Name: 42, Product Attribute Name: 42]",
        actualBuildOrderProductDisplayNameResult);
  }

  /**
   * Test {@link ProductUtils#buildOrderProductDisplayName(OrderProduct)}.
   *
   * <ul>
   *   <li>Then return {@code Product Name}.
   * </ul>
   *
   * <p>Method under test: {@link ProductUtils#buildOrderProductDisplayName(OrderProduct)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ProductUtils.buildOrderProductDisplayName(OrderProduct)"})
  public void testBuildOrderProductDisplayName_thenReturnProductName() {
    // Arrange
    OrderProduct orderProduct = mock(OrderProduct.class);
    when(orderProduct.getProductName()).thenReturn("Product Name");
    when(orderProduct.getOrderAttributes()).thenReturn(new HashSet<>());

    // Act
    String actualBuildOrderProductDisplayNameResult =
        ProductUtils.buildOrderProductDisplayName(orderProduct);

    // Assert
    verify(orderProduct).getOrderAttributes();
    verify(orderProduct).getProductName();
    assertEquals("Product Name", actualBuildOrderProductDisplayNameResult);
  }

  /**
   * Test {@link ProductUtils#buildOrderProductDisplayName(OrderProduct)}.
   *
   * <ul>
   *   <li>Then return {@code Product Name [Product Attribute Name: 42]}.
   * </ul>
   *
   * <p>Method under test: {@link ProductUtils#buildOrderProductDisplayName(OrderProduct)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ProductUtils.buildOrderProductDisplayName(OrderProduct)"})
  public void testBuildOrderProductDisplayName_thenReturnProductNameProductAttributeName42() {
    // Arrange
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
    order.setLocale(Constants.DEFAULT_LOCALE);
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

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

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
    order2.setLocale(Constants.DEFAULT_LOCALE);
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

    OrderProductAttribute orderProductAttribute = new OrderProductAttribute();
    orderProductAttribute.setId(1L);
    orderProductAttribute.setOrderProduct(orderProduct);
    orderProductAttribute.setProductAttributeIsFree(true);
    orderProductAttribute.setProductAttributeName("Product Attribute Name");
    orderProductAttribute.setProductAttributePrice(new BigDecimal("2.3"));
    orderProductAttribute.setProductAttributeValueName("42");
    orderProductAttribute.setProductAttributeWeight(new BigDecimal("2.3"));
    orderProductAttribute.setProductOptionId(1L);
    orderProductAttribute.setProductOptionValueId(1L);

    LinkedHashSet<OrderProductAttribute> orderAttributes = new LinkedHashSet<>();
    orderAttributes.add(orderProductAttribute);

    OrderProduct orderProduct2 = new OrderProduct();
    orderProduct2.setDownloads(new HashSet<>());
    orderProduct2.setId(1L);
    orderProduct2.setOneTimeCharge(new BigDecimal("2.3"));
    orderProduct2.setOrder(order);
    orderProduct2.setPrices(new HashSet<>());
    orderProduct2.setProductName("Product Name");
    orderProduct2.setProductQuantity(1);
    orderProduct2.setSku("Sku");
    orderProduct2.setOrderAttributes(orderAttributes);

    // Act and Assert
    assertEquals(
        "Product Name [Product Attribute Name: 42]",
        ProductUtils.buildOrderProductDisplayName(orderProduct2));
  }
}
