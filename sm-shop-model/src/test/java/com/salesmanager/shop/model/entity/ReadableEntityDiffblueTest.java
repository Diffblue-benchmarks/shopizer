package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableEntityDiffblueTest {
  /**
   * Test new {@link ReadableEntity} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link ReadableEntity}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableEntity.<init>()"})
  public void testNewReadableEntity() {
    // Arrange, Act and Assert
    assertEquals(0L, new ReadableEntity().getId().longValue());
  }
}
