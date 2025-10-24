package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.customer.attribute.PersistableCustomerAttribute;
import com.salesmanager.shop.model.security.PersistableGroup;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PersistableCustomer}
   *   <li>{@link PersistableCustomer#setAttributes(List)}
   *   <li>{@link PersistableCustomer#setGroups(List)}
   *   <li>{@link PersistableCustomer#setPassword(String)}
   *   <li>{@link PersistableCustomer#setRepeatPassword(String)}
   *   <li>{@link PersistableCustomer#getAttributes()}
   *   <li>{@link PersistableCustomer#getGroups()}
   *   <li>{@link PersistableCustomer#getPassword()}
   *   <li>{@link PersistableCustomer#getRepeatPassword()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PersistableCustomer.<init>()",
    "List PersistableCustomer.getAttributes()",
    "List PersistableCustomer.getGroups()",
    "String PersistableCustomer.getPassword()",
    "String PersistableCustomer.getRepeatPassword()",
    "void PersistableCustomer.setAttributes(List)",
    "void PersistableCustomer.setGroups(List)",
    "void PersistableCustomer.setPassword(String)",
    "void PersistableCustomer.setRepeatPassword(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PersistableCustomer actualPersistableCustomer = new PersistableCustomer();
    ArrayList<PersistableCustomerAttribute> attributes = new ArrayList<>();
    actualPersistableCustomer.setAttributes(attributes);
    ArrayList<PersistableGroup> groups = new ArrayList<>();
    actualPersistableCustomer.setGroups(groups);
    actualPersistableCustomer.setPassword("iloveyou");
    actualPersistableCustomer.setRepeatPassword("iloveyou");
    List<PersistableCustomerAttribute> actualAttributes = actualPersistableCustomer.getAttributes();
    List<PersistableGroup> actualGroups = actualPersistableCustomer.getGroups();
    String actualPassword = actualPersistableCustomer.getPassword();

    // Assert
    assertEquals("iloveyou", actualPassword);
    assertEquals("iloveyou", actualPersistableCustomer.getRepeatPassword());
    assertNull(actualPersistableCustomer.getBilling());
    assertNull(actualPersistableCustomer.getDelivery());
    assertNull(actualPersistableCustomer.getEmailAddress());
    assertNull(actualPersistableCustomer.getFirstName());
    assertNull(actualPersistableCustomer.getGender());
    assertNull(actualPersistableCustomer.getLanguage());
    assertNull(actualPersistableCustomer.getLastName());
    assertNull(actualPersistableCustomer.getProvider());
    assertNull(actualPersistableCustomer.getStoreCode());
    assertNull(actualPersistableCustomer.getUserName());
    assertEquals(0, actualPersistableCustomer.getRatingCount());
    assertEquals(0.0d, actualPersistableCustomer.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualPersistableCustomer.getId().longValue());
    assertTrue(actualAttributes.isEmpty());
    assertTrue(actualGroups.isEmpty());
    assertSame(attributes, actualAttributes);
    assertSame(groups, actualGroups);
  }
}
