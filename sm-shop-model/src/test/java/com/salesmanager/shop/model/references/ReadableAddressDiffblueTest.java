package com.salesmanager.shop.model.references;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableAddressDiffblueTest {
  /**
   * Test new {@link ReadableAddress} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableAddress}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableAddress.<init>()"})
  public void testNewReadableAddress() {
    // Arrange and Act
    ReadableAddress actualReadableAddress = new ReadableAddress();

    // Assert
    assertNull(actualReadableAddress.getAddress());
    assertNull(actualReadableAddress.getCity());
    assertNull(actualReadableAddress.getCountry());
    assertNull(actualReadableAddress.getPostalCode());
    assertNull(actualReadableAddress.getStateProvince());
    assertTrue(actualReadableAddress.isActive());
  }
}
