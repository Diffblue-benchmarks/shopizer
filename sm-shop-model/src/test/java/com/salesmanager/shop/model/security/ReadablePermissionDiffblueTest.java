package com.salesmanager.shop.model.security;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadablePermissionDiffblueTest {
  /**
   * Test new {@link ReadablePermission} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadablePermission}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadablePermission.<init>()"})
  public void testNewReadablePermission() {
    // Arrange and Act
    ReadablePermission actualReadablePermission = new ReadablePermission();

    // Assert
    assertNull(actualReadablePermission.getId());
    assertNull(actualReadablePermission.getName());
  }
}
