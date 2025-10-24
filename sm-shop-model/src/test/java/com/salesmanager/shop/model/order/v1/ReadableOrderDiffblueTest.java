package com.salesmanager.shop.model.order.v1;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.payments.PaymentType;
import com.salesmanager.core.model.payments.TransactionType;
import com.salesmanager.core.model.shipping.ShippingOption;
import com.salesmanager.shop.model.customer.ReadableBilling;
import com.salesmanager.shop.model.customer.ReadableDelivery;
import com.salesmanager.shop.model.order.ReadableOrderProduct;
import com.salesmanager.shop.model.order.total.ReadableTotal;
import com.salesmanager.shop.model.order.transaction.ReadablePayment;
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
   *   <li>{@link ReadableOrder#setDelivery(ReadableDelivery)}
   *   <li>{@link ReadableOrder#setPayment(ReadablePayment)}
   *   <li>{@link ReadableOrder#setProducts(List)}
   *   <li>{@link ReadableOrder#setShippingOption(ShippingOption)}
   *   <li>{@link ReadableOrder#setTotal(ReadableTotal)}
   *   <li>{@link ReadableOrder#getBilling()}
   *   <li>{@link ReadableOrder#getDelivery()}
   *   <li>{@link ReadableOrder#getPayment()}
   *   <li>{@link ReadableOrder#getProducts()}
   *   <li>{@link ReadableOrder#getShippingOption()}
   *   <li>{@link ReadableOrder#getTotal()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableOrder.<init>()",
    "ReadableBilling ReadableOrder.getBilling()",
    "ReadableDelivery ReadableOrder.getDelivery()",
    "ReadablePayment ReadableOrder.getPayment()",
    "List ReadableOrder.getProducts()",
    "ShippingOption ReadableOrder.getShippingOption()",
    "ReadableTotal ReadableOrder.getTotal()",
    "void ReadableOrder.setBilling(ReadableBilling)",
    "void ReadableOrder.setDelivery(ReadableDelivery)",
    "void ReadableOrder.setPayment(ReadablePayment)",
    "void ReadableOrder.setProducts(List)",
    "void ReadableOrder.setShippingOption(ShippingOption)",
    "void ReadableOrder.setTotal(ReadableTotal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableOrder actualReadableOrder = new ReadableOrder();
    ReadableBilling billing = new ReadableBilling();
    actualReadableOrder.setBilling(billing);
    ReadableDelivery delivery = new ReadableDelivery();
    actualReadableOrder.setDelivery(delivery);
    ReadablePayment payment = new ReadablePayment();
    payment.setAmount("10");
    payment.setPaymentModule("Payment Module");
    payment.setPaymentType(PaymentType.CREDITCARD);
    payment.setTransactionType(TransactionType.INIT);
    actualReadableOrder.setPayment(payment);
    ArrayList<ReadableOrderProduct> products = new ArrayList<>();
    actualReadableOrder.setProducts(products);
    ShippingOption shippingOption = new ShippingOption();
    shippingOption.setDescription("The characteristics of someone or something");
    shippingOption.setEstimatedNumberOfDays("42");
    shippingOption.setNote("Note");
    shippingOption.setOptionCode("Option Code");
    shippingOption.setOptionDeliveryDate("2020-03-01");
    shippingOption.setOptionId("42");
    shippingOption.setOptionName("Option Name");
    shippingOption.setOptionPrice(new BigDecimal("2.3"));
    shippingOption.setOptionPriceText("Option Price Text");
    shippingOption.setOptionShippingDate("2020-03-01");
    shippingOption.setShippingModuleCode("Shipping Module Code");
    shippingOption.setShippingQuoteOptionId(1L);
    actualReadableOrder.setShippingOption(shippingOption);
    ReadableTotal total = new ReadableTotal();
    total.setGrandTotal("Grand Total");
    total.setTotals(new ArrayList<>());
    actualReadableOrder.setTotal(total);
    ReadableBilling actualBilling = actualReadableOrder.getBilling();
    ReadableDelivery actualDelivery = actualReadableOrder.getDelivery();
    ReadablePayment actualPayment = actualReadableOrder.getPayment();
    List<ReadableOrderProduct> actualProducts = actualReadableOrder.getProducts();
    ShippingOption actualShippingOption = actualReadableOrder.getShippingOption();
    ReadableTotal actualTotal = actualReadableOrder.getTotal();

    // Assert
    assertNull(actualReadableOrder.getComments());
    assertNull(actualReadableOrder.getCurrency());
    assertEquals(0L, actualReadableOrder.getId().longValue());
    assertFalse(actualReadableOrder.isCustomerAgreement());
    assertTrue(actualReadableOrder.getAttributes().isEmpty());
    assertTrue(actualProducts.isEmpty());
    assertSame(shippingOption, actualShippingOption);
    assertSame(billing, actualBilling);
    assertSame(delivery, actualDelivery);
    assertSame(total, actualTotal);
    assertSame(payment, actualPayment);
    assertSame(products, actualProducts);
  }
}
