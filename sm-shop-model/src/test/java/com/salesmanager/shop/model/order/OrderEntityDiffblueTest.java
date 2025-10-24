package com.salesmanager.shop.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.order.orderstatus.OrderStatus;
import com.salesmanager.core.model.order.payment.CreditCard;
import com.salesmanager.core.model.payments.CreditCardType;
import com.salesmanager.core.model.payments.PaymentType;
import com.salesmanager.shop.model.order.total.OrderTotal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderEntity}
   *   <li>{@link OrderEntity#setAttributes(List)}
   *   <li>{@link OrderEntity#setComments(String)}
   *   <li>{@link OrderEntity#setConfirmedAddress(boolean)}
   *   <li>{@link OrderEntity#setCreditCard(CreditCard)}
   *   <li>{@link OrderEntity#setCurrency(String)}
   *   <li>{@link OrderEntity#setCustomerAgreed(boolean)}
   *   <li>{@link OrderEntity#setDatePurchased(Date)}
   *   <li>{@link OrderEntity#setOrderStatus(OrderStatus)}
   *   <li>{@link OrderEntity#setPaymentModule(String)}
   *   <li>{@link OrderEntity#setPaymentType(PaymentType)}
   *   <li>{@link OrderEntity#setPreviousOrderStatus(List)}
   *   <li>{@link OrderEntity#setShippingModule(String)}
   *   <li>{@link OrderEntity#setTotals(List)}
   *   <li>{@link OrderEntity#getAttributes()}
   *   <li>{@link OrderEntity#getComments()}
   *   <li>{@link OrderEntity#getCreditCard()}
   *   <li>{@link OrderEntity#getCurrency()}
   *   <li>{@link OrderEntity#getDatePurchased()}
   *   <li>{@link OrderEntity#getOrderStatus()}
   *   <li>{@link OrderEntity#getPaymentModule()}
   *   <li>{@link OrderEntity#getPaymentType()}
   *   <li>{@link OrderEntity#getPreviousOrderStatus()}
   *   <li>{@link OrderEntity#getShippingModule()}
   *   <li>{@link OrderEntity#getTotals()}
   *   <li>{@link OrderEntity#isConfirmedAddress()}
   *   <li>{@link OrderEntity#isCustomerAgreed()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderEntity.<init>()",
    "List OrderEntity.getAttributes()",
    "String OrderEntity.getComments()",
    "CreditCard OrderEntity.getCreditCard()",
    "String OrderEntity.getCurrency()",
    "Date OrderEntity.getDatePurchased()",
    "OrderStatus OrderEntity.getOrderStatus()",
    "String OrderEntity.getPaymentModule()",
    "PaymentType OrderEntity.getPaymentType()",
    "List OrderEntity.getPreviousOrderStatus()",
    "String OrderEntity.getShippingModule()",
    "List OrderEntity.getTotals()",
    "boolean OrderEntity.isConfirmedAddress()",
    "boolean OrderEntity.isCustomerAgreed()",
    "void OrderEntity.setAttributes(List)",
    "void OrderEntity.setComments(String)",
    "void OrderEntity.setConfirmedAddress(boolean)",
    "void OrderEntity.setCreditCard(CreditCard)",
    "void OrderEntity.setCurrency(String)",
    "void OrderEntity.setCustomerAgreed(boolean)",
    "void OrderEntity.setDatePurchased(Date)",
    "void OrderEntity.setOrderStatus(OrderStatus)",
    "void OrderEntity.setPaymentModule(String)",
    "void OrderEntity.setPaymentType(PaymentType)",
    "void OrderEntity.setPreviousOrderStatus(List)",
    "void OrderEntity.setShippingModule(String)",
    "void OrderEntity.setTotals(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderEntity actualOrderEntity = new OrderEntity();
    ArrayList<OrderAttribute> attributes = new ArrayList<>();
    actualOrderEntity.setAttributes(attributes);
    actualOrderEntity.setComments("Comments");
    actualOrderEntity.setConfirmedAddress(true);
    CreditCard creditCard = new CreditCard();
    creditCard.setCardType(CreditCardType.AMEX);
    creditCard.setCcCvv("Cc Cvv");
    creditCard.setCcExpires("Cc Expires");
    creditCard.setCcNumber("42");
    creditCard.setCcOwner("Cc Owner");
    actualOrderEntity.setCreditCard(creditCard);
    actualOrderEntity.setCurrency("GBP");
    actualOrderEntity.setCustomerAgreed(true);
    Date datePurchased =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualOrderEntity.setDatePurchased(datePurchased);
    actualOrderEntity.setOrderStatus(OrderStatus.ORDERED);
    actualOrderEntity.setPaymentModule("Payment Module");
    actualOrderEntity.setPaymentType(PaymentType.CREDITCARD);
    ArrayList<OrderStatus> previousOrderStatus = new ArrayList<>();
    actualOrderEntity.setPreviousOrderStatus(previousOrderStatus);
    actualOrderEntity.setShippingModule("Shipping Module");
    ArrayList<OrderTotal> totals = new ArrayList<>();
    actualOrderEntity.setTotals(totals);
    List<OrderAttribute> actualAttributes = actualOrderEntity.getAttributes();
    String actualComments = actualOrderEntity.getComments();
    CreditCard actualCreditCard = actualOrderEntity.getCreditCard();
    String actualCurrency = actualOrderEntity.getCurrency();
    Date actualDatePurchased = actualOrderEntity.getDatePurchased();
    OrderStatus actualOrderStatus = actualOrderEntity.getOrderStatus();
    String actualPaymentModule = actualOrderEntity.getPaymentModule();
    PaymentType actualPaymentType = actualOrderEntity.getPaymentType();
    List<OrderStatus> actualPreviousOrderStatus = actualOrderEntity.getPreviousOrderStatus();
    String actualShippingModule = actualOrderEntity.getShippingModule();
    List<OrderTotal> actualTotals = actualOrderEntity.getTotals();
    boolean actualIsConfirmedAddressResult = actualOrderEntity.isConfirmedAddress();
    boolean actualIsCustomerAgreedResult = actualOrderEntity.isCustomerAgreed();

    // Assert
    assertEquals("Comments", actualComments);
    assertEquals("GBP", actualCurrency);
    assertEquals("Payment Module", actualPaymentModule);
    assertEquals("Shipping Module", actualShippingModule);
    assertEquals(0L, actualOrderEntity.getId().longValue());
    assertEquals(OrderStatus.ORDERED, actualOrderStatus);
    assertEquals(PaymentType.CREDITCARD, actualPaymentType);
    assertTrue(actualIsConfirmedAddressResult);
    assertTrue(actualIsCustomerAgreedResult);
    assertTrue(actualAttributes.isEmpty());
    assertTrue(actualPreviousOrderStatus.isEmpty());
    assertTrue(actualTotals.isEmpty());
    assertSame(creditCard, actualCreditCard);
    assertSame(attributes, actualAttributes);
    assertSame(previousOrderStatus, actualPreviousOrderStatus);
    assertSame(totals, actualTotals);
    assertSame(datePurchased, actualDatePurchased);
  }
}
