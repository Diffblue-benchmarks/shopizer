package com.salesmanager.core.model.merchant;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.CriteriaOrderBy;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class MerchantStoreCriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link MerchantStoreCriteria#setRetailers(boolean)}
   *   <li>{@link MerchantStoreCriteria#setStores(boolean)}
   *   <li>{@link MerchantStoreCriteria#isRetailers()}
   *   <li>{@link MerchantStoreCriteria#isStores()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean MerchantStoreCriteria.isRetailers()",
    "boolean MerchantStoreCriteria.isStores()",
    "void MerchantStoreCriteria.setRetailers(boolean)",
    "void MerchantStoreCriteria.setStores(boolean)"
  })
  public void testGettersAndSetters() {
    // Arrange
    MerchantStoreCriteria merchantStoreCriteria = new MerchantStoreCriteria();

    // Act
    merchantStoreCriteria.setRetailers(true);
    merchantStoreCriteria.setStores(true);
    boolean actualIsRetailersResult = merchantStoreCriteria.isRetailers();

    // Assert
    assertTrue(actualIsRetailersResult);
    assertTrue(merchantStoreCriteria.isStores());
  }

  /**
   * Test new {@link MerchantStoreCriteria} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link MerchantStoreCriteria}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void MerchantStoreCriteria.<init>()"})
  public void testNewMerchantStoreCriteria() {
    // Arrange and Act
    MerchantStoreCriteria actualMerchantStoreCriteria = new MerchantStoreCriteria();

    // Assert
    assertNull(actualMerchantStoreCriteria.getCode());
    assertNull(actualMerchantStoreCriteria.getCriteriaOrderByField());
    assertNull(actualMerchantStoreCriteria.getLanguage());
    assertNull(actualMerchantStoreCriteria.getName());
    assertNull(actualMerchantStoreCriteria.getSearch());
    assertNull(actualMerchantStoreCriteria.getStoreCode());
    assertNull(actualMerchantStoreCriteria.getUser());
    assertNull(actualMerchantStoreCriteria.getStoreIds());
    assertEquals(0, actualMerchantStoreCriteria.getMaxCount());
    assertEquals(0, actualMerchantStoreCriteria.getStartIndex());
    assertEquals(0, actualMerchantStoreCriteria.getStartPage());
    assertEquals(10, actualMerchantStoreCriteria.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualMerchantStoreCriteria.getOrderBy());
    assertFalse(actualMerchantStoreCriteria.isRetailers());
    assertFalse(actualMerchantStoreCriteria.isStores());
    assertTrue(actualMerchantStoreCriteria.isLegacyPagination());
  }
}
