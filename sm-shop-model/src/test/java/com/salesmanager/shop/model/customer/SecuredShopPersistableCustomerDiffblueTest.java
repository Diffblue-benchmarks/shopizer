package com.salesmanager.shop.model.customer;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SecuredShopPersistableCustomerDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link SecuredShopPersistableCustomer}
   *   <li>{@link SecuredShopPersistableCustomer#setCheckPassword(String)}
   *   <li>{@link SecuredShopPersistableCustomer#getCheckPassword()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void SecuredShopPersistableCustomer.<init>()",
    "String SecuredShopPersistableCustomer.getCheckPassword()",
    "void SecuredShopPersistableCustomer.setCheckPassword(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    SecuredShopPersistableCustomer actualSecuredShopPersistableCustomer =
        new SecuredShopPersistableCustomer();
    actualSecuredShopPersistableCustomer.setCheckPassword("iloveyou");

    // Assert
    assertEquals("iloveyou", actualSecuredShopPersistableCustomer.getCheckPassword());
    assertNull(actualSecuredShopPersistableCustomer.getBilling());
    assertNull(actualSecuredShopPersistableCustomer.getDelivery());
    assertNull(actualSecuredShopPersistableCustomer.getEmailAddress());
    assertNull(actualSecuredShopPersistableCustomer.getFirstName());
    assertNull(actualSecuredShopPersistableCustomer.getGender());
    assertNull(actualSecuredShopPersistableCustomer.getLanguage());
    assertNull(actualSecuredShopPersistableCustomer.getLastName());
    assertNull(actualSecuredShopPersistableCustomer.getProvider());
    assertNull(actualSecuredShopPersistableCustomer.getStoreCode());
    assertNull(actualSecuredShopPersistableCustomer.getUserName());
    assertNull(actualSecuredShopPersistableCustomer.getRepeatPassword());
    assertNull(actualSecuredShopPersistableCustomer.getPassword());
    assertNull(actualSecuredShopPersistableCustomer.getAttributes());
    assertNull(actualSecuredShopPersistableCustomer.getGroups());
    assertEquals(0, actualSecuredShopPersistableCustomer.getRatingCount());
    assertEquals(0.0d, actualSecuredShopPersistableCustomer.getRating().doubleValue(), 0.0);
    assertEquals(0L, actualSecuredShopPersistableCustomer.getId().longValue());
  }
}
