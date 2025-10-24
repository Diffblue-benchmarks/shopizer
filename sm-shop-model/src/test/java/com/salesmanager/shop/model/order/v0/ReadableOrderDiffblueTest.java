package com.salesmanager.shop.model.order.v0;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.shop.model.content.ReadableImage;
import com.salesmanager.shop.model.customer.ReadableBilling;
import com.salesmanager.shop.model.customer.ReadableCustomer;
import com.salesmanager.shop.model.customer.ReadableDelivery;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.model.entity.ReadableAudit;
import com.salesmanager.shop.model.order.ReadableOrderProduct;
import com.salesmanager.shop.model.order.total.OrderTotal;
import com.salesmanager.shop.model.references.MeasureUnit;
import com.salesmanager.shop.model.references.ReadableAddress;
import com.salesmanager.shop.model.references.WeightUnit;
import com.salesmanager.shop.model.store.ReadableMerchantStore;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOrderDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrder}
   *   <li>{@link ReadableOrder#setBilling(ReadableBilling)}
   *   <li>{@link ReadableOrder#setCurrencyModel(Currency)}
   *   <li>{@link ReadableOrder#setCustomer(ReadableCustomer)}
   *   <li>{@link ReadableOrder#setDelivery(ReadableDelivery)}
   *   <li>{@link ReadableOrder#setProducts(List)}
   *   <li>{@link ReadableOrder#setShipping(OrderTotal)}
   *   <li>{@link ReadableOrder#setStore(ReadableMerchantStore)}
   *   <li>{@link ReadableOrder#setTax(OrderTotal)}
   *   <li>{@link ReadableOrder#setTotal(OrderTotal)}
   *   <li>{@link ReadableOrder#getBilling()}
   *   <li>{@link ReadableOrder#getCustomer()}
   *   <li>{@link ReadableOrder#getDelivery()}
   *   <li>{@link ReadableOrder#getProducts()}
   *   <li>{@link ReadableOrder#getShipping()}
   *   <li>{@link ReadableOrder#getStore()}
   *   <li>{@link ReadableOrder#getTax()}
   *   <li>{@link ReadableOrder#getTotal()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrder.<init>()",
    "ReadableBilling ReadableOrder.getBilling()",
    "ReadableCustomer ReadableOrder.getCustomer()",
    "Address ReadableOrder.getDelivery()",
    "List ReadableOrder.getProducts()",
    "OrderTotal ReadableOrder.getShipping()",
    "ReadableMerchantStore ReadableOrder.getStore()",
    "OrderTotal ReadableOrder.getTax()",
    "OrderTotal ReadableOrder.getTotal()",
    "void ReadableOrder.setBilling(ReadableBilling)",
    "void ReadableOrder.setCurrencyModel(Currency)",
    "void ReadableOrder.setCustomer(ReadableCustomer)",
    "void ReadableOrder.setDelivery(ReadableDelivery)",
    "void ReadableOrder.setProducts(List)",
    "void ReadableOrder.setShipping(OrderTotal)",
    "void ReadableOrder.setStore(ReadableMerchantStore)",
    "void ReadableOrder.setTax(OrderTotal)",
    "void ReadableOrder.setTotal(OrderTotal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrder actualReadableOrder = new ReadableOrder();
    ReadableBilling billing = new ReadableBilling();
    actualReadableOrder.setBilling(billing);
    Currency currencyModel = new Currency();
    currencyModel.setId(1L);
    currencyModel.setName("Name");
    currencyModel.setSupported(true);
    actualReadableOrder.setCurrencyModel(currencyModel);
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
    ReadableCustomer customer = new ReadableCustomer();
    customer.setAttributes(new ArrayList<>());
    customer.setBilling(billing2);
    customer.setDelivery(delivery);
    customer.setEmailAddress("42 Main St");
    customer.setFirstName("Jane");
    customer.setGender("Gender");
    customer.setGroups(new ArrayList<>());
    customer.setId(1L);
    customer.setLanguage("en");
    customer.setLastName("Doe");
    customer.setProvider("Provider");
    customer.setRating(10.0d);
    customer.setRatingCount(3);
    customer.setStoreCode("Store Code");
    customer.setUserName("janedoe");
    actualReadableOrder.setCustomer(customer);
    ReadableDelivery delivery2 = new ReadableDelivery();
    actualReadableOrder.setDelivery(delivery2);
    ArrayList<ReadableOrderProduct> products = new ArrayList<>();
    actualReadableOrder.setProducts(products);
    OrderTotal shipping = new OrderTotal();
    shipping.setCode("Code");
    shipping.setId(1L);
    shipping.setModule("Module");
    shipping.setOrder(1);
    shipping.setText("Text");
    shipping.setTitle("Dr");
    shipping.setValue(new BigDecimal("2.3"));
    actualReadableOrder.setShipping(shipping);
    ReadableImage logo = new ReadableImage();
    logo.setName("Name");
    logo.setPath("Path");
    ReadableImage logo2 = new ReadableImage();
    logo2.setName("Name");
    logo2.setPath("Path");
    ReadableImage logo3 = new ReadableImage();
    logo3.setName("Name");
    logo3.setPath("Path");
    ReadableMerchantStore parent = new ReadableMerchantStore();
    parent.setAddress(new ReadableAddress());
    parent.setCode("Code");
    parent.setCurrency("GBP");
    parent.setCurrencyFormatNational(true);
    parent.setCurrentUserLanguage("en");
    parent.setDefaultLanguage("en");
    parent.setDimension(MeasureUnit.CM);
    parent.setEmail("jane.doe@example.org");
    parent.setId(1);
    parent.setInBusinessSince("In Business Since");
    parent.setLogo(new ReadableImage());
    parent.setName("Name");
    parent.setParent(new ReadableMerchantStore());
    parent.setPhone("6625550144");
    parent.setReadableAudit(new ReadableAudit());
    parent.setRetailer(true);
    parent.setSupportedLanguages(new ArrayList<>());
    parent.setTemplate("Template");
    parent.setUseCache(true);
    parent.setWeight(WeightUnit.LB);
    ReadableAudit audit = new ReadableAudit();
    audit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit.setUser("User");
    ReadableMerchantStore parent2 = new ReadableMerchantStore();
    parent2.setAddress(new ReadableAddress());
    parent2.setCode("Code");
    parent2.setCurrency("GBP");
    parent2.setCurrencyFormatNational(true);
    parent2.setCurrentUserLanguage("en");
    parent2.setDefaultLanguage("en");
    parent2.setDimension(MeasureUnit.CM);
    parent2.setEmail("jane.doe@example.org");
    parent2.setId(1);
    parent2.setInBusinessSince("In Business Since");
    parent2.setLogo(logo3);
    parent2.setName("Name");
    parent2.setParent(parent);
    parent2.setPhone("6625550144");
    parent2.setReadableAudit(audit);
    parent2.setRetailer(true);
    parent2.setSupportedLanguages(new ArrayList<>());
    parent2.setTemplate("Template");
    parent2.setUseCache(true);
    parent2.setWeight(WeightUnit.LB);
    ReadableAudit audit2 = new ReadableAudit();
    audit2.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit2.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit2.setUser("User");
    ReadableMerchantStore parent3 = new ReadableMerchantStore();
    parent3.setAddress(new ReadableAddress());
    parent3.setCode("Code");
    parent3.setCurrency("GBP");
    parent3.setCurrencyFormatNational(true);
    parent3.setCurrentUserLanguage("en");
    parent3.setDefaultLanguage("en");
    parent3.setDimension(MeasureUnit.CM);
    parent3.setEmail("jane.doe@example.org");
    parent3.setId(1);
    parent3.setInBusinessSince("In Business Since");
    parent3.setLogo(logo2);
    parent3.setName("Name");
    parent3.setParent(parent2);
    parent3.setPhone("6625550144");
    parent3.setReadableAudit(audit2);
    parent3.setRetailer(true);
    parent3.setSupportedLanguages(new ArrayList<>());
    parent3.setTemplate("Template");
    parent3.setUseCache(true);
    parent3.setWeight(WeightUnit.LB);
    ReadableAudit audit3 = new ReadableAudit();
    audit3.setCreated("Jan 1, 2020 8:00am GMT+0100");
    audit3.setModified("Jan 1, 2020 9:00am GMT+0100");
    audit3.setUser("User");
    ReadableMerchantStore store = new ReadableMerchantStore();
    store.setAddress(new ReadableAddress());
    store.setCode("Code");
    store.setCurrency("GBP");
    store.setCurrencyFormatNational(true);
    store.setCurrentUserLanguage("en");
    store.setDefaultLanguage("en");
    store.setDimension(MeasureUnit.CM);
    store.setEmail("jane.doe@example.org");
    store.setId(1);
    store.setInBusinessSince("In Business Since");
    store.setLogo(logo);
    store.setName("Name");
    store.setParent(parent3);
    store.setPhone("6625550144");
    store.setReadableAudit(audit3);
    store.setRetailer(true);
    store.setSupportedLanguages(new ArrayList<>());
    store.setTemplate("Template");
    store.setUseCache(true);
    store.setWeight(WeightUnit.LB);
    actualReadableOrder.setStore(store);
    OrderTotal tax = new OrderTotal();
    tax.setCode("Code");
    tax.setId(1L);
    tax.setModule("Module");
    tax.setOrder(1);
    tax.setText("Text");
    tax.setTitle("Dr");
    tax.setValue(new BigDecimal("2.3"));
    actualReadableOrder.setTax(tax);
    OrderTotal total = new OrderTotal();
    total.setCode("Code");
    total.setId(1L);
    total.setModule("Module");
    total.setOrder(1);
    total.setText("Text");
    total.setTitle("Dr");
    total.setValue(new BigDecimal("2.3"));
    actualReadableOrder.setTotal(total);
    ReadableBilling actualBilling = actualReadableOrder.getBilling();
    ReadableCustomer actualCustomer = actualReadableOrder.getCustomer();
    Address actualDelivery = actualReadableOrder.getDelivery();
    List<ReadableOrderProduct> actualProducts = actualReadableOrder.getProducts();
    OrderTotal actualShipping = actualReadableOrder.getShipping();
    ReadableMerchantStore actualStore = actualReadableOrder.getStore();
    OrderTotal actualTax = actualReadableOrder.getTax();
    OrderTotal actualTotal = actualReadableOrder.getTotal();

    // Assert
    assertNull(actualReadableOrder.getOrderStatus());
    assertNull(actualReadableOrder.getCreditCard());
    assertNull(actualReadableOrder.getPaymentType());
    assertNull(actualReadableOrder.getComments());
    assertNull(actualReadableOrder.getCurrency());
    assertNull(actualReadableOrder.getPaymentModule());
    assertNull(actualReadableOrder.getShippingModule());
    assertNull(actualReadableOrder.getDatePurchased());
    assertNull(actualReadableOrder.getPreviousOrderStatus());
    assertNull(actualReadableOrder.getTotals());
    assertEquals(0L, actualReadableOrder.getId().longValue());
    assertFalse(actualReadableOrder.isConfirmedAddress());
    assertFalse(actualReadableOrder.isCustomerAgreed());
    assertTrue(actualReadableOrder.getAttributes().isEmpty());
    assertTrue(actualProducts.isEmpty());
    assertSame(billing, actualBilling);
    assertSame(customer, actualCustomer);
    assertSame(delivery2, actualDelivery);
    assertSame(shipping, actualShipping);
    assertSame(tax, actualTax);
    assertSame(total, actualTotal);
    assertSame(store, actualStore);
    assertSame(products, actualProducts);
  }
}
