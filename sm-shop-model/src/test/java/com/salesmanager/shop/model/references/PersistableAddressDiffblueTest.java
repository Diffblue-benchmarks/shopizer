package com.salesmanager.shop.model.references;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableAddressDiffblueTest {
  /**
   * Test new {@link PersistableAddress} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PersistableAddress}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableAddress.<init>()"})
  public void testNewPersistableAddress() {
    // Arrange and Act
    PersistableAddress actualPersistableAddress = new PersistableAddress();

    // Assert
    assertNull(actualPersistableAddress.getAddress());
    assertNull(actualPersistableAddress.getCity());
    assertNull(actualPersistableAddress.getCountry());
    assertNull(actualPersistableAddress.getPostalCode());
    assertNull(actualPersistableAddress.getStateProvince());
    assertTrue(actualPersistableAddress.isActive());
  }
}
