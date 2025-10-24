package com.salesmanager.shop.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableOptinDiffblueTest {
  /**
   * Test new {@link ReadableOptin} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableOptin}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableOptin.<init>()"})
  public void testNewReadableOptin() {
    // Arrange and Act
    ReadableOptin actualReadableOptin = new ReadableOptin();

    // Assert
    assertNull(actualReadableOptin.getCode());
    assertNull(actualReadableOptin.getDescription());
    assertNull(actualReadableOptin.getOptinType());
    assertNull(actualReadableOptin.getStore());
    assertNull(actualReadableOptin.getEndDate());
    assertNull(actualReadableOptin.getStartDate());
    assertEquals(0L, actualReadableOptin.getId().longValue());
  }
}
