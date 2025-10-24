package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SecuredCustomerDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link SecuredCustomer}
   *   <li>{@link SecuredCustomer#setCheckPassword(String)}
   *   <li>{@link SecuredCustomer#setPassword(String)}
   *   <li>{@link SecuredCustomer#getCheckPassword()}
   *   <li>{@link SecuredCustomer#getPassword()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void SecuredCustomer.<init>()",
    "String SecuredCustomer.getCheckPassword()",
    "String SecuredCustomer.getPassword()",
    "void SecuredCustomer.setCheckPassword(String)",
    "void SecuredCustomer.setPassword(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    SecuredCustomer actualSecuredCustomer = new SecuredCustomer();
    actualSecuredCustomer.setCheckPassword("iloveyou");
    actualSecuredCustomer.setPassword("iloveyou");
    String actualCheckPassword = actualSecuredCustomer.getCheckPassword();

    // Assert
    assertEquals("iloveyou", actualCheckPassword);
    assertEquals("iloveyou", actualSecuredCustomer.getPassword());
    assertNull(actualSecuredCustomer.getBilling());
    assertNull(actualSecuredCustomer.getDelivery());
    assertNull(actualSecuredCustomer.getEmailAddress());
    assertNull(actualSecuredCustomer.getFirstName());
    assertNull(actualSecuredCustomer.getGender());
    assertNull(actualSecuredCustomer.getLanguage());
    assertNull(actualSecuredCustomer.getLastName());
    assertNull(actualSecuredCustomer.getProvider());
    assertNull(actualSecuredCustomer.getStoreCode());
    assertNull(actualSecuredCustomer.getUserName());
    assertNull(actualSecuredCustomer.getRepeatPassword());
    assertNull(actualSecuredCustomer.getAttributes());
    assertNull(actualSecuredCustomer.getGroups());
    assertEquals(0, actualSecuredCustomer.getRatingCount());
    assertEquals(0.0d, actualSecuredCustomer.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualSecuredCustomer.getId().longValue());
  }
}
