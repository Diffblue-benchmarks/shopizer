package com.salesmanager.shop.model.system;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableOptinDiffblueTest {
  /**
   * Test new {@link PersistableOptin} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PersistableOptin}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableOptin.<init>()"})
  public void testNewPersistableOptin() {
    // Arrange and Act
    PersistableOptin actualPersistableOptin = new PersistableOptin();

    // Assert
    assertNull(actualPersistableOptin.getCode());
    assertNull(actualPersistableOptin.getDescription());
    assertNull(actualPersistableOptin.getOptinType());
    assertNull(actualPersistableOptin.getStore());
    assertNull(actualPersistableOptin.getEndDate());
    assertNull(actualPersistableOptin.getStartDate());
    assertEquals(0L, actualPersistableOptin.getId().longValue());
  }
}
