package com.salesmanager.shop.model.order.v0;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.PersistableCustomer;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.model.order.PersistableOrderProduct;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableOrderDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableOrder}
   *   <li>{@link PersistableOrder#setCustomer(PersistableCustomer)}
   *   <li>{@link PersistableOrder#setOrderProductItems(List)}
   *   <li>{@link PersistableOrder#setShipToBillingAdress(boolean)}
   *   <li>{@link PersistableOrder#setShipToDeliveryAddress(boolean)}
   *   <li>{@link PersistableOrder#getCustomer()}
   *   <li>{@link PersistableOrder#getOrderProductItems()}
   *   <li>{@link PersistableOrder#isShipToBillingAdress()}
   *   <li>{@link PersistableOrder#isShipToDeliveryAddress()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableOrder.<init>()",
    "PersistableCustomer PersistableOrder.getCustomer()",
    "List PersistableOrder.getOrderProductItems()",
    "boolean PersistableOrder.isShipToBillingAdress()",
    "boolean PersistableOrder.isShipToDeliveryAddress()",
    "void PersistableOrder.setCustomer(PersistableCustomer)",
    "void PersistableOrder.setOrderProductItems(List)",
    "void PersistableOrder.setShipToBillingAdress(boolean)",
    "void PersistableOrder.setShipToDeliveryAddress(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableOrder actualPersistableOrder = new PersistableOrder();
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
    PersistableCustomer customer = new PersistableCustomer();
    customer.setAttributes(new ArrayList<>());
    customer.setBilling(billing);
    customer.setDelivery(delivery);
    customer.setEmailAddress("42 Main St");
    customer.setFirstName("Jane");
    customer.setGender("Gender");
    customer.setGroups(new ArrayList<>());
    customer.setId(1L);
    customer.setLanguage("en");
    customer.setLastName("Doe");
    customer.setPassword("iloveyou");
    customer.setProvider("Provider");
    customer.setRating(10.0d);
    customer.setRatingCount(3);
    customer.setRepeatPassword("iloveyou");
    customer.setStoreCode("Store Code");
    customer.setUserName("janedoe");
    actualPersistableOrder.setCustomer(customer);
    ArrayList<PersistableOrderProduct> orderProductItems = new ArrayList<>();
    actualPersistableOrder.setOrderProductItems(orderProductItems);
    actualPersistableOrder.setShipToBillingAdress(true);
    actualPersistableOrder.setShipToDeliveryAddress(true);
    PersistableCustomer actualCustomer = actualPersistableOrder.getCustomer();
    List<PersistableOrderProduct> actualOrderProductItems =
        actualPersistableOrder.getOrderProductItems();
    boolean actualIsShipToBillingAdressResult = actualPersistableOrder.isShipToBillingAdress();
    boolean actualIsShipToDeliveryAddressResult = actualPersistableOrder.isShipToDeliveryAddress();

    // Assert
    assertNull(actualPersistableOrder.getOrderStatus());
    assertNull(actualPersistableOrder.getCreditCard());
    assertNull(actualPersistableOrder.getPaymentType());
    assertNull(actualPersistableOrder.getComments());
    assertNull(actualPersistableOrder.getCurrency());
    assertNull(actualPersistableOrder.getPaymentModule());
    assertNull(actualPersistableOrder.getShippingModule());
    assertNull(actualPersistableOrder.getDatePurchased());
    assertNull(actualPersistableOrder.getPreviousOrderStatus());
    assertNull(actualPersistableOrder.getTotals());
    assertEquals(0L, actualPersistableOrder.getId().longValue());
    assertFalse(actualPersistableOrder.isConfirmedAddress());
    assertFalse(actualPersistableOrder.isCustomerAgreed());
    assertTrue(actualIsShipToBillingAdressResult);
    assertTrue(actualIsShipToDeliveryAddressResult);
    assertTrue(actualPersistableOrder.getAttributes().isEmpty());
    assertTrue(actualOrderProductItems.isEmpty());
    assertSame(customer, actualCustomer);
    assertSame(orderProductItems, actualOrderProductItems);
  }
}
