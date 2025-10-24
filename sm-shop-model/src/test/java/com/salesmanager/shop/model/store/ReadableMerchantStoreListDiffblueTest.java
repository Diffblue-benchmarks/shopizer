package com.salesmanager.shop.model.store;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableMerchantStoreListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableMerchantStoreList}
   *   <li>{@link ReadableMerchantStoreList#setData(List)}
   *   <li>{@link ReadableMerchantStoreList#getData()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableMerchantStoreList.<init>()",
    "List ReadableMerchantStoreList.getData()",
    "void ReadableMerchantStoreList.setData(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableMerchantStoreList actualReadableMerchantStoreList = new ReadableMerchantStoreList();
    ArrayList<ReadableMerchantStore> data = new ArrayList<>();
    actualReadableMerchantStoreList.setData(data);
    List<ReadableMerchantStore> actualData = actualReadableMerchantStoreList.getData();

    // Assert
    assertEquals(0, actualReadableMerchantStoreList.getNumber());
    assertEquals(0, actualReadableMerchantStoreList.getRecordsFiltered());
    assertEquals(0, actualReadableMerchantStoreList.getTotalPages());
    assertEquals(0L, actualReadableMerchantStoreList.getRecordsTotal());
    assertTrue(actualData.isEmpty());
    assertSame(data, actualData);
  }
}
