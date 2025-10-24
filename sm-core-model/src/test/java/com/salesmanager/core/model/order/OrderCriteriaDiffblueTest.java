package com.salesmanager.core.model.order;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OrderCriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link OrderCriteria#setCustomerId(Long)}
   *   <li>{@link OrderCriteria#setCustomerName(String)}
   *   <li>{@link OrderCriteria#setCustomerPhone(String)}
   *   <li>{@link OrderCriteria#setEmail(String)}
   *   <li>{@link OrderCriteria#setId(Long)}
   *   <li>{@link OrderCriteria#setPaymentMethod(String)}
   *   <li>{@link OrderCriteria#setStatus(String)}
   *   <li>{@link OrderCriteria#getCustomerId()}
   *   <li>{@link OrderCriteria#getCustomerName()}
   *   <li>{@link OrderCriteria#getCustomerPhone()}
   *   <li>{@link OrderCriteria#getEmail()}
   *   <li>{@link OrderCriteria#getId()}
   *   <li>{@link OrderCriteria#getPaymentMethod()}
   *   <li>{@link OrderCriteria#getStatus()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Long OrderCriteria.getCustomerId()",
    "String OrderCriteria.getCustomerName()",
    "String OrderCriteria.getCustomerPhone()",
    "String OrderCriteria.getEmail()",
    "Long OrderCriteria.getId()",
    "String OrderCriteria.getPaymentMethod()",
    "String OrderCriteria.getStatus()",
    "void OrderCriteria.setCustomerId(Long)",
    "void OrderCriteria.setCustomerName(String)",
    "void OrderCriteria.setCustomerPhone(String)",
    "void OrderCriteria.setEmail(String)",
    "void OrderCriteria.setId(Long)",
    "void OrderCriteria.setPaymentMethod(String)",
    "void OrderCriteria.setStatus(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    OrderCriteria orderCriteria = new OrderCriteria();

    // Act
    orderCriteria.setCustomerId(1L);
    orderCriteria.setCustomerName("Customer Name");
    orderCriteria.setCustomerPhone("6625550144");
    orderCriteria.setEmail("jane.doe@example.org");
    orderCriteria.setId(1L);
    orderCriteria.setPaymentMethod("Payment Method");
    orderCriteria.setStatus("Status");
    Long actualCustomerId = orderCriteria.getCustomerId();
    String actualCustomerName = orderCriteria.getCustomerName();
    String actualCustomerPhone = orderCriteria.getCustomerPhone();
    String actualEmail = orderCriteria.getEmail();
    Long actualId = orderCriteria.getId();
    String actualPaymentMethod = orderCriteria.getPaymentMethod();

    // Assert
    assertEquals("6625550144", actualCustomerPhone);
    assertEquals("Customer Name", actualCustomerName);
    assertEquals("Payment Method", actualPaymentMethod);
    assertEquals("Status", orderCriteria.getStatus());
    assertEquals("jane.doe@example.org", actualEmail);
    assertEquals(1L, actualCustomerId.longValue());
    assertEquals(1L, actualId.longValue());
  }

  /**
   * Test new {@link OrderCriteria} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link OrderCriteria}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OrderCriteria.<init>()"})
  public void testNewOrderCriteria() {
    // Arrange and Act
    OrderCriteria actualOrderCriteria = new OrderCriteria();

    // Assert
    assertNull(actualOrderCriteria.getCustomerId());
    assertNull(actualOrderCriteria.getId());
    assertNull(actualOrderCriteria.getCode());
    assertNull(actualOrderCriteria.getCriteriaOrderByField());
    assertNull(actualOrderCriteria.getLanguage());
    assertNull(actualOrderCriteria.getName());
    assertNull(actualOrderCriteria.getSearch());
    assertNull(actualOrderCriteria.getStoreCode());
    assertNull(actualOrderCriteria.getUser());
    assertNull(actualOrderCriteria.getCustomerName());
    assertNull(actualOrderCriteria.getCustomerPhone());
    assertNull(actualOrderCriteria.getEmail());
    assertNull(actualOrderCriteria.getPaymentMethod());
    assertNull(actualOrderCriteria.getStatus());
    assertNull(actualOrderCriteria.getStoreIds());
    assertEquals(0, actualOrderCriteria.getMaxCount());
    assertEquals(0, actualOrderCriteria.getStartIndex());
    assertEquals(0, actualOrderCriteria.getStartPage());
    assertEquals(10, actualOrderCriteria.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualOrderCriteria.getOrderBy());
    assertTrue(actualOrderCriteria.isLegacyPagination());
  }
}
