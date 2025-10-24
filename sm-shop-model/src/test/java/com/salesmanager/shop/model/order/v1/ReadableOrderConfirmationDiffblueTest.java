package com.salesmanager.shop.model.order.v1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.address.Address;
import com.salesmanager.shop.model.order.ReadableOrderProduct;
import com.salesmanager.shop.model.order.total.ReadableTotal;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOrderConfirmationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableOrderConfirmation}
   *   <li>{@link ReadableOrderConfirmation#setBilling(Address)}
   *   <li>{@link ReadableOrderConfirmation#setDelivery(Address)}
   *   <li>{@link ReadableOrderConfirmation#setPayment(String)}
   *   <li>{@link ReadableOrderConfirmation#setProducts(List)}
   *   <li>{@link ReadableOrderConfirmation#setShipping(String)}
   *   <li>{@link ReadableOrderConfirmation#setTotal(ReadableTotal)}
   *   <li>{@link ReadableOrderConfirmation#getBilling()}
   *   <li>{@link ReadableOrderConfirmation#getDelivery()}
   *   <li>{@link ReadableOrderConfirmation#getPayment()}
   *   <li>{@link ReadableOrderConfirmation#getProducts()}
   *   <li>{@link ReadableOrderConfirmation#getShipping()}
   *   <li>{@link ReadableOrderConfirmation#getTotal()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrderConfirmation.<init>()",
    "Address ReadableOrderConfirmation.getBilling()",
    "Address ReadableOrderConfirmation.getDelivery()",
    "String ReadableOrderConfirmation.getPayment()",
    "List ReadableOrderConfirmation.getProducts()",
    "String ReadableOrderConfirmation.getShipping()",
    "ReadableTotal ReadableOrderConfirmation.getTotal()",
    "void ReadableOrderConfirmation.setBilling(Address)",
    "void ReadableOrderConfirmation.setDelivery(Address)",
    "void ReadableOrderConfirmation.setPayment(String)",
    "void ReadableOrderConfirmation.setProducts(List)",
    "void ReadableOrderConfirmation.setShipping(String)",
    "void ReadableOrderConfirmation.setTotal(ReadableTotal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrderConfirmation actualReadableOrderConfirmation = new ReadableOrderConfirmation();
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
    actualReadableOrderConfirmation.setBilling(billing);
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
    actualReadableOrderConfirmation.setDelivery(delivery);
    actualReadableOrderConfirmation.setPayment("Payment");
    ArrayList<ReadableOrderProduct> products = new ArrayList<>();
    actualReadableOrderConfirmation.setProducts(products);
    actualReadableOrderConfirmation.setShipping("Shipping");
    ReadableTotal total = new ReadableTotal();
    total.setGrandTotal("Grand Total");
    total.setTotals(new ArrayList<>());
    actualReadableOrderConfirmation.setTotal(total);
    Address actualBilling = actualReadableOrderConfirmation.getBilling();
    Address actualDelivery = actualReadableOrderConfirmation.getDelivery();
    String actualPayment = actualReadableOrderConfirmation.getPayment();
    List<ReadableOrderProduct> actualProducts = actualReadableOrderConfirmation.getProducts();
    String actualShipping = actualReadableOrderConfirmation.getShipping();
    ReadableTotal actualTotal = actualReadableOrderConfirmation.getTotal();

    // Assert
    assertEquals("Payment", actualPayment);
    assertEquals("Shipping", actualShipping);
    assertEquals(0L, actualReadableOrderConfirmation.getId().longValue());
    assertTrue(actualProducts.isEmpty());
    assertSame(billing, actualBilling);
    assertSame(delivery, actualDelivery);
    assertSame(total, actualTotal);
    assertSame(products, actualProducts);
  }
}
