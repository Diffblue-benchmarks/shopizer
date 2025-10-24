package com.salesmanager.shop.model.store;

import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PersistableBrandDiffblueTest {
  /**
   * Test new {@link PersistableBrand} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link PersistableBrand}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PersistableBrand.<init>()"})
  public void testNewPersistableBrand() {
    // Arrange, Act and Assert
    assertTrue(new PersistableBrand().getSocialNetworks().isEmpty());
  }
}
