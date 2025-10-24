package com.salesmanager.core.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerCriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link CustomerCriteria#setCountry(String)}
   *   <li>{@link CustomerCriteria#setEmail(String)}
   *   <li>{@link CustomerCriteria#setFirstName(String)}
   *   <li>{@link CustomerCriteria#setLastName(String)}
   *   <li>{@link CustomerCriteria#setName(String)}
   *   <li>{@link CustomerCriteria#getCountry()}
   *   <li>{@link CustomerCriteria#getEmail()}
   *   <li>{@link CustomerCriteria#getFirstName()}
   *   <li>{@link CustomerCriteria#getLastName()}
   *   <li>{@link CustomerCriteria#getName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String CustomerCriteria.getCountry()",
    "String CustomerCriteria.getEmail()",
    "String CustomerCriteria.getFirstName()",
    "String CustomerCriteria.getLastName()",
    "String CustomerCriteria.getName()",
    "void CustomerCriteria.setCountry(String)",
    "void CustomerCriteria.setEmail(String)",
    "void CustomerCriteria.setFirstName(String)",
    "void CustomerCriteria.setLastName(String)",
    "void CustomerCriteria.setName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    CustomerCriteria customerCriteria = new CustomerCriteria();

    // Act
    customerCriteria.setCountry("GB");
    customerCriteria.setEmail("jane.doe@example.org");
    customerCriteria.setFirstName("Jane");
    customerCriteria.setLastName("Doe");
    customerCriteria.setName("Name");
    String actualCountry = customerCriteria.getCountry();
    String actualEmail = customerCriteria.getEmail();
    String actualFirstName = customerCriteria.getFirstName();
    String actualLastName = customerCriteria.getLastName();

    // Assert
    assertEquals("Doe", actualLastName);
    assertEquals("GB", actualCountry);
    assertEquals("Jane", actualFirstName);
    assertEquals("Name", customerCriteria.getName());
    assertEquals("jane.doe@example.org", actualEmail);
  }

  /**
   * Test new {@link CustomerCriteria} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link CustomerCriteria}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomerCriteria.<init>()"})
  public void testNewCustomerCriteria() {
    // Arrange and Act
    CustomerCriteria actualCustomerCriteria = new CustomerCriteria();

    // Assert
    assertNull(actualCustomerCriteria.getCode());
    assertNull(actualCustomerCriteria.getCriteriaOrderByField());
    assertNull(actualCustomerCriteria.getLanguage());
    assertNull(actualCustomerCriteria.getSearch());
    assertNull(actualCustomerCriteria.getStoreCode());
    assertNull(actualCustomerCriteria.getUser());
    assertNull(actualCustomerCriteria.getCountry());
    assertNull(actualCustomerCriteria.getEmail());
    assertNull(actualCustomerCriteria.getFirstName());
    assertNull(actualCustomerCriteria.getLastName());
    assertNull(actualCustomerCriteria.getName());
    assertNull(actualCustomerCriteria.getStoreIds());
    assertEquals(0, actualCustomerCriteria.getMaxCount());
    assertEquals(0, actualCustomerCriteria.getStartIndex());
    assertEquals(0, actualCustomerCriteria.getStartPage());
    assertEquals(10, actualCustomerCriteria.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualCustomerCriteria.getOrderBy());
    assertTrue(actualCustomerCriteria.isLegacyPagination());
  }
}
