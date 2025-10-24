package com.salesmanager.shop.model.customer.optin;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerOptinDiffblueTest {
  /**
   * Test new {@link PersistableCustomerOptin} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PersistableCustomerOptin}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableCustomerOptin.<init>()"})
  public void testNewPersistableCustomerOptin() {
    // Arrange and Act
    PersistableCustomerOptin actualPersistableCustomerOptin = new PersistableCustomerOptin();

    // Assert
    assertNull(actualPersistableCustomerOptin.getEmail());
    assertNull(actualPersistableCustomerOptin.getFirstName());
    assertNull(actualPersistableCustomerOptin.getLastName());
    assertEquals(0L, actualPersistableCustomerOptin.getId().longValue());
  }
}
