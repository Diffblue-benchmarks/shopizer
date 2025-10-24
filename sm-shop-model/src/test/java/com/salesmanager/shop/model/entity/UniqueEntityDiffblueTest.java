package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class UniqueEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link UniqueEntity}
   *   <li>{@link UniqueEntity#setMerchant(String)}
   *   <li>{@link UniqueEntity#setUnique(String)}
   *   <li>{@link UniqueEntity#getMerchant()}
   *   <li>{@link UniqueEntity#getUnique()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void UniqueEntity.<init>()",
    "String UniqueEntity.getMerchant()",
    "String UniqueEntity.getUnique()",
    "void UniqueEntity.setMerchant(String)",
    "void UniqueEntity.setUnique(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    UniqueEntity actualUniqueEntity = new UniqueEntity();
    actualUniqueEntity.setMerchant("Merchant");
    actualUniqueEntity.setUnique("Unique");
    String actualMerchant = actualUniqueEntity.getMerchant();

    // Assert
    assertEquals("Merchant", actualMerchant);
    assertEquals("Unique", actualUniqueEntity.getUnique());
  }
}
