package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerPasswordDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerPassword}
   *   <li>{@link CustomerPassword#setCheckPassword(String)}
   *   <li>{@link CustomerPassword#setCurrentPassword(String)}
   *   <li>{@link CustomerPassword#setPassword(String)}
   *   <li>{@link CustomerPassword#getCheckPassword()}
   *   <li>{@link CustomerPassword#getCurrentPassword()}
   *   <li>{@link CustomerPassword#getPassword()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerPassword.<init>()",
    "String CustomerPassword.getCheckPassword()",
    "String CustomerPassword.getCurrentPassword()",
    "String CustomerPassword.getPassword()",
    "void CustomerPassword.setCheckPassword(String)",
    "void CustomerPassword.setCurrentPassword(String)",
    "void CustomerPassword.setPassword(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerPassword actualCustomerPassword = new CustomerPassword();
    actualCustomerPassword.setCheckPassword("iloveyou");
    actualCustomerPassword.setCurrentPassword("iloveyou");
    actualCustomerPassword.setPassword("iloveyou");
    String actualCheckPassword = actualCustomerPassword.getCheckPassword();
    String actualCurrentPassword = actualCustomerPassword.getCurrentPassword();

    // Assert
    assertEquals("iloveyou", actualCheckPassword);
    assertEquals("iloveyou", actualCurrentPassword);
    assertEquals("iloveyou", actualCustomerPassword.getPassword());
  }
}
