package com.salesmanager.core.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerList}
   *   <li>{@link CustomerList#setCustomers(List)}
   *   <li>{@link CustomerList#getCustomers()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerList.<init>()",
    "List CustomerList.getCustomers()",
    "void CustomerList.setCustomers(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerList actualCustomerList = new CustomerList();
    ArrayList<Customer> customers = new ArrayList<>();
    actualCustomerList.setCustomers(customers);
    List<Customer> actualCustomers = actualCustomerList.getCustomers();

    // Assert
    assertEquals(0L, actualCustomerList.getTotalCount());
    assertTrue(actualCustomers.isEmpty());
    assertSame(customers, actualCustomers);
  }
}
