package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.attribute.ReadableCustomerAttribute;
import com.salesmanager.shop.model.security.ReadableGroup;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableCustomerDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableCustomer}
   *   <li>{@link ReadableCustomer#setAttributes(List)}
   *   <li>{@link ReadableCustomer#setGroups(List)}
   *   <li>{@link ReadableCustomer#getAttributes()}
   *   <li>{@link ReadableCustomer#getGroups()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableCustomer.<init>()",
    "List ReadableCustomer.getAttributes()",
    "List ReadableCustomer.getGroups()",
    "void ReadableCustomer.setAttributes(List)",
    "void ReadableCustomer.setGroups(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableCustomer actualReadableCustomer = new ReadableCustomer();
    ArrayList<ReadableCustomerAttribute> attributes = new ArrayList<>();
    actualReadableCustomer.setAttributes(attributes);
    ArrayList<ReadableGroup> groups = new ArrayList<>();
    actualReadableCustomer.setGroups(groups);
    List<ReadableCustomerAttribute> actualAttributes = actualReadableCustomer.getAttributes();
    List<ReadableGroup> actualGroups = actualReadableCustomer.getGroups();

    // Assert
    assertNull(actualReadableCustomer.getBilling());
    assertNull(actualReadableCustomer.getDelivery());
    assertNull(actualReadableCustomer.getEmailAddress());
    assertNull(actualReadableCustomer.getFirstName());
    assertNull(actualReadableCustomer.getGender());
    assertNull(actualReadableCustomer.getLanguage());
    assertNull(actualReadableCustomer.getLastName());
    assertNull(actualReadableCustomer.getProvider());
    assertNull(actualReadableCustomer.getStoreCode());
    assertNull(actualReadableCustomer.getUserName());
    assertEquals(0, actualReadableCustomer.getRatingCount());
    assertEquals(0.0d, actualReadableCustomer.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualReadableCustomer.getId().longValue());
    assertTrue(actualAttributes.isEmpty());
    assertTrue(actualGroups.isEmpty());
    assertSame(attributes, actualAttributes);
    assertSame(groups, actualGroups);
  }
}
