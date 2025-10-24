package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.ReadableCustomer;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCustomerList}
   *   <li>{@link ReadableCustomerList#setCustomers(List)}
   *   <li>{@link ReadableCustomerList#getCustomers()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCustomerList.<init>()",
    "List ReadableCustomerList.getCustomers()",
    "void ReadableCustomerList.setCustomers(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCustomerList actualReadableCustomerList = new ReadableCustomerList();
    ArrayList<ReadableCustomer> customers = new ArrayList<>();
    actualReadableCustomerList.setCustomers(customers);
    List<ReadableCustomer> actualCustomers = actualReadableCustomerList.getCustomers();

    // Assert
    assertEquals(0, actualReadableCustomerList.getNumber());
    assertEquals(0, actualReadableCustomerList.getRecordsFiltered());
    assertEquals(0, actualReadableCustomerList.getTotalPages());
    assertEquals(0L, actualReadableCustomerList.getRecordsTotal());
    assertTrue(actualCustomers.isEmpty());
    assertSame(customers, actualCustomers);
  }
}
