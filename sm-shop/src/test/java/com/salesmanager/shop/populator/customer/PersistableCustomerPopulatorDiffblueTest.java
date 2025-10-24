package com.salesmanager.shop.populator.customer;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableCustomerPopulatorDiffblueTest {
  /**
   * Test {@link PersistableCustomerPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableCustomerPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.shop.model.customer.PersistableCustomer PersistableCustomerPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(new PersistableCustomerPopulator().createTarget());
  }

  /**
   * Test new {@link PersistableCustomerPopulator} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link
   * PersistableCustomerPopulator}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableCustomerPopulator.<init>()"})
  public void testNewPersistableCustomerPopulator() {
    // Arrange, Act and Assert
    assertNull(new PersistableCustomerPopulator().getLocale());
  }
}
