package com.salesmanager.core.model.order.orderproduct;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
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

public class OrderProductAttributeDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderProductAttribute}
   *   <li>{@link OrderProductAttribute#setId(Long)}
   *   <li>{@link OrderProductAttribute#setOrderProduct(OrderProduct)}
   *   <li>{@link OrderProductAttribute#setProductAttributeIsFree(boolean)}
   *   <li>{@link OrderProductAttribute#setProductAttributeName(String)}
   *   <li>{@link OrderProductAttribute#setProductAttributePrice(BigDecimal)}
   *   <li>{@link OrderProductAttribute#setProductAttributeValueName(String)}
   *   <li>{@link OrderProductAttribute#setProductAttributeWeight(BigDecimal)}
   *   <li>{@link OrderProductAttribute#setProductOptionId(Long)}
   *   <li>{@link OrderProductAttribute#setProductOptionValueId(Long)}
   *   <li>{@link OrderProductAttribute#getId()}
   *   <li>{@link OrderProductAttribute#getOrderProduct()}
   *   <li>{@link OrderProductAttribute#getProductAttributeName()}
   *   <li>{@link OrderProductAttribute#getProductAttributePrice()}
   *   <li>{@link OrderProductAttribute#getProductAttributeValueName()}
   *   <li>{@link OrderProductAttribute#getProductAttributeWeight()}
   *   <li>{@link OrderProductAttribute#getProductOptionId()}
   *   <li>{@link OrderProductAttribute#getProductOptionValueId()}
   *   <li>{@link OrderProductAttribute#isProductAttributeIsFree()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderProductAttribute.<init>()",
    "Long OrderProductAttribute.getId()",
    "OrderProduct OrderProductAttribute.getOrderProduct()",
    "String OrderProductAttribute.getProductAttributeName()",
    "BigDecimal OrderProductAttribute.getProductAttributePrice()",
    "String OrderProductAttribute.getProductAttributeValueName()",
    "BigDecimal OrderProductAttribute.getProductAttributeWeight()",
    "Long OrderProductAttribute.getProductOptionId()",
    "Long OrderProductAttribute.getProductOptionValueId()",
    "boolean OrderProductAttribute.isProductAttributeIsFree()",
    "void OrderProductAttribute.setId(Long)",
    "void OrderProductAttribute.setOrderProduct(OrderProduct)",
    "void OrderProductAttribute.setProductAttributeIsFree(boolean)",
    "void OrderProductAttribute.setProductAttributeName(String)",
    "void OrderProductAttribute.setProductAttributePrice(BigDecimal)",
    "void OrderProductAttribute.setProductAttributeValueName(String)",
    "void OrderProductAttribute.setProductAttributeWeight(BigDecimal)",
    "void OrderProductAttribute.setProductOptionId(Long)",
    "void OrderProductAttribute.setProductOptionValueId(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderProductAttribute actualOrderProductAttribute = new OrderProductAttribute();
    actualOrderProductAttribute.setId(1L);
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
    actualOrderProductAttribute.setOrderProduct(orderProduct);
    actualOrderProductAttribute.setProductAttributeIsFree(true);
    actualOrderProductAttribute.setProductAttributeName("Product Attribute Name");
    BigDecimal productAttributePrice = new BigDecimal("2.3");
    actualOrderProductAttribute.setProductAttributePrice(productAttributePrice);
    actualOrderProductAttribute.setProductAttributeValueName("42");
    BigDecimal productAttributeWeight = new BigDecimal("2.3");
    actualOrderProductAttribute.setProductAttributeWeight(productAttributeWeight);
    actualOrderProductAttribute.setProductOptionId(1L);
    actualOrderProductAttribute.setProductOptionValueId(1L);
    Long actualId = actualOrderProductAttribute.getId();
    OrderProduct actualOrderProduct = actualOrderProductAttribute.getOrderProduct();
    String actualProductAttributeName = actualOrderProductAttribute.getProductAttributeName();
    BigDecimal actualProductAttributePrice = actualOrderProductAttribute.getProductAttributePrice();
    String actualProductAttributeValueName =
        actualOrderProductAttribute.getProductAttributeValueName();
    BigDecimal actualProductAttributeWeight =
        actualOrderProductAttribute.getProductAttributeWeight();
    Long actualProductOptionId = actualOrderProductAttribute.getProductOptionId();
    Long actualProductOptionValueId = actualOrderProductAttribute.getProductOptionValueId();
    boolean actualIsProductAttributeIsFreeResult =
        actualOrderProductAttribute.isProductAttributeIsFree();

    // Assert
    assertEquals("42", actualProductAttributeValueName);
    assertEquals("Product Attribute Name", actualProductAttributeName);
    assertEquals(1L, actualId.longValue());
    assertEquals(1L, actualProductOptionId.longValue());
    assertEquals(1L, actualProductOptionValueId.longValue());
    assertTrue(actualIsProductAttributeIsFreeResult);
    assertEquals(new BigDecimal("2.3"), actualProductAttributePrice);
    assertEquals(new BigDecimal("2.3"), actualProductAttributeWeight);
    assertSame(orderProduct, actualOrderProduct);
    assertSame(productAttributePrice, actualProductAttributePrice);
    assertSame(productAttributeWeight, actualProductAttributeWeight);
  }
}
