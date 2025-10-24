package com.salesmanager.shop.model.customer.optin;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CustomerOptinEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CustomerOptinEntity}
   *   <li>{@link CustomerOptinEntity#setEmail(String)}
   *   <li>{@link CustomerOptinEntity#setFirstName(String)}
   *   <li>{@link CustomerOptinEntity#setLastName(String)}
   *   <li>{@link CustomerOptinEntity#getEmail()}
   *   <li>{@link CustomerOptinEntity#getFirstName()}
   *   <li>{@link CustomerOptinEntity#getLastName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CustomerOptinEntity.<init>()",
    "String CustomerOptinEntity.getEmail()",
    "String CustomerOptinEntity.getFirstName()",
    "String CustomerOptinEntity.getLastName()",
    "void CustomerOptinEntity.setEmail(String)",
    "void CustomerOptinEntity.setFirstName(String)",
    "void CustomerOptinEntity.setLastName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CustomerOptinEntity actualCustomerOptinEntity = new CustomerOptinEntity();
    actualCustomerOptinEntity.setEmail("jane.doe@example.org");
    actualCustomerOptinEntity.setFirstName("Jane");
    actualCustomerOptinEntity.setLastName("Doe");
    String actualEmail = actualCustomerOptinEntity.getEmail();
    String actualFirstName = actualCustomerOptinEntity.getFirstName();

    // Assert
    assertEquals("Doe", actualCustomerOptinEntity.getLastName());
    assertEquals("Jane", actualFirstName);
    assertEquals("jane.doe@example.org", actualEmail);
    assertEquals(0L, actualCustomerOptinEntity.getId().longValue());
  }
}
