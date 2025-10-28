package com.salesmanager.shop.model.security;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableGroupDiffblueTest {
  /**
   * Test {@link PersistableGroup#PersistableGroup()}.
   *
   * <ul>
   *   <li>Then return Name is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link PersistableGroup#PersistableGroup()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableGroup.<init>()", "void PersistableGroup.<init>(String)"})
  public void testNewPersistableGroup_thenReturnNameIsNull() {
    // Arrange and Act
    PersistableGroup actualPersistableGroup = new PersistableGroup();

    // Assert
    assertNull(actualPersistableGroup.getName());
    assertNull(actualPersistableGroup.getType());
  }

  /**
   * Test {@link PersistableGroup#PersistableGroup(String)}.
   *
   * <ul>
   *   <li>When {@code Name}.
   *   <li>Then return {@code Name}.
   * </ul>
   *
   * <p>Method under test: {@link PersistableGroup#PersistableGroup(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableGroup.<init>()", "void PersistableGroup.<init>(String)"})
  public void testNewPersistableGroup_whenName_thenReturnName() {
    // Arrange and Act
    PersistableGroup actualPersistableGroup = new PersistableGroup("Name");

    // Assert
    assertEquals("Name", actualPersistableGroup.getName());
    assertNull(actualPersistableGroup.getType());
  }
}
