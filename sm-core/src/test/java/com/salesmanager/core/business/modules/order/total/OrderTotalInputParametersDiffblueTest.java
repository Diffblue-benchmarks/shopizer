package com.salesmanager.core.business.modules.order.total;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderTotalInputParametersDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderTotalInputParameters}
   *   <li>{@link OrderTotalInputParameters#setDate(Date)}
   *   <li>{@link OrderTotalInputParameters#setDiscount(Double)}
   *   <li>{@link OrderTotalInputParameters#setItemCategoryCode(String)}
   *   <li>{@link OrderTotalInputParameters#setItemManufacturerCode(String)}
   *   <li>{@link OrderTotalInputParameters#setProductId(long)}
   *   <li>{@link OrderTotalInputParameters#setPromoCode(String)}
   *   <li>{@link OrderTotalInputParameters#setShippingMethod(String)}
   *   <li>{@link OrderTotalInputParameters#setTotalCode(String)}
   *   <li>{@link OrderTotalInputParameters#getDate()}
   *   <li>{@link OrderTotalInputParameters#getDiscount()}
   *   <li>{@link OrderTotalInputParameters#getItemCategoryCode()}
   *   <li>{@link OrderTotalInputParameters#getItemManufacturerCode()}
   *   <li>{@link OrderTotalInputParameters#getProductId()}
   *   <li>{@link OrderTotalInputParameters#getPromoCode()}
   *   <li>{@link OrderTotalInputParameters#getShippingMethod()}
   *   <li>{@link OrderTotalInputParameters#getTotalCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderTotalInputParameters.<init>()",
    "Date OrderTotalInputParameters.getDate()",
    "Double OrderTotalInputParameters.getDiscount()",
    "String OrderTotalInputParameters.getItemCategoryCode()",
    "String OrderTotalInputParameters.getItemManufacturerCode()",
    "long OrderTotalInputParameters.getProductId()",
    "String OrderTotalInputParameters.getPromoCode()",
    "String OrderTotalInputParameters.getShippingMethod()",
    "String OrderTotalInputParameters.getTotalCode()",
    "void OrderTotalInputParameters.setDate(Date)",
    "void OrderTotalInputParameters.setDiscount(Double)",
    "void OrderTotalInputParameters.setItemCategoryCode(String)",
    "void OrderTotalInputParameters.setItemManufacturerCode(String)",
    "void OrderTotalInputParameters.setProductId(long)",
    "void OrderTotalInputParameters.setPromoCode(String)",
    "void OrderTotalInputParameters.setShippingMethod(String)",
    "void OrderTotalInputParameters.setTotalCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderTotalInputParameters actualOrderTotalInputParameters = new OrderTotalInputParameters();
    Date date =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualOrderTotalInputParameters.setDate(date);
    actualOrderTotalInputParameters.setDiscount(10.0d);
    actualOrderTotalInputParameters.setItemCategoryCode("Item Category Code");
    actualOrderTotalInputParameters.setItemManufacturerCode("Item Manufacturer Code");
    actualOrderTotalInputParameters.setProductId(1L);
    actualOrderTotalInputParameters.setPromoCode("Promo Code");
    actualOrderTotalInputParameters.setShippingMethod("Shipping Method");
    actualOrderTotalInputParameters.setTotalCode("Total Code");
    Date actualDate = actualOrderTotalInputParameters.getDate();
    Double actualDiscount = actualOrderTotalInputParameters.getDiscount();
    String actualItemCategoryCode = actualOrderTotalInputParameters.getItemCategoryCode();
    String actualItemManufacturerCode = actualOrderTotalInputParameters.getItemManufacturerCode();
    long actualProductId = actualOrderTotalInputParameters.getProductId();
    String actualPromoCode = actualOrderTotalInputParameters.getPromoCode();
    String actualShippingMethod = actualOrderTotalInputParameters.getShippingMethod();

    // Assert
    assertEquals("Item Category Code", actualItemCategoryCode);
    assertEquals("Item Manufacturer Code", actualItemManufacturerCode);
    assertEquals("Promo Code", actualPromoCode);
    assertEquals("Shipping Method", actualShippingMethod);
    assertEquals("Total Code", actualOrderTotalInputParameters.getTotalCode());
    assertEquals(10.0d, actualDiscount.doubleValue(), 0.0);
    assertEquals(1L, actualProductId);
    assertSame(date, actualDate);
  }
}
