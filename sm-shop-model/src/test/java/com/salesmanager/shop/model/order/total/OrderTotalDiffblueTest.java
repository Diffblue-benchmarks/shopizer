package com.salesmanager.shop.model.order.total;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.math.BigDecimal;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderTotalDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link OrderTotal}
   *   <li>{@link OrderTotal#setCode(String)}
   *   <li>{@link OrderTotal#setModule(String)}
   *   <li>{@link OrderTotal#setOrder(int)}
   *   <li>{@link OrderTotal#setText(String)}
   *   <li>{@link OrderTotal#setTitle(String)}
   *   <li>{@link OrderTotal#setValue(BigDecimal)}
   *   <li>{@link OrderTotal#getCode()}
   *   <li>{@link OrderTotal#getModule()}
   *   <li>{@link OrderTotal#getOrder()}
   *   <li>{@link OrderTotal#getText()}
   *   <li>{@link OrderTotal#getTitle()}
   *   <li>{@link OrderTotal#getValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void OrderTotal.<init>()",
    "String OrderTotal.getCode()",
    "String OrderTotal.getModule()",
    "int OrderTotal.getOrder()",
    "String OrderTotal.getText()",
    "String OrderTotal.getTitle()",
    "BigDecimal OrderTotal.getValue()",
    "void OrderTotal.setCode(String)",
    "void OrderTotal.setModule(String)",
    "void OrderTotal.setOrder(int)",
    "void OrderTotal.setText(String)",
    "void OrderTotal.setTitle(String)",
    "void OrderTotal.setValue(BigDecimal)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    OrderTotal actualOrderTotal = new OrderTotal();
    actualOrderTotal.setCode("Code");
    actualOrderTotal.setModule("Module");
    actualOrderTotal.setOrder(1);
    actualOrderTotal.setText("Text");
    actualOrderTotal.setTitle("Dr");
    BigDecimal value = new BigDecimal("2.3");
    actualOrderTotal.setValue(value);
    String actualCode = actualOrderTotal.getCode();
    String actualModule = actualOrderTotal.getModule();
    int actualOrder = actualOrderTotal.getOrder();
    String actualText = actualOrderTotal.getText();
    String actualTitle = actualOrderTotal.getTitle();
    BigDecimal actualValue = actualOrderTotal.getValue();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Dr", actualTitle);
    assertEquals("Module", actualModule);
    assertEquals("Text", actualText);
    assertEquals(0L, actualOrderTotal.getId().longValue());
    assertEquals(1, actualOrder);
    assertEquals(new BigDecimal("2.3"), actualValue);
    assertSame(value, actualValue);
  }
}
