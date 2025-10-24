package com.salesmanager.shop.model.user;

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

public class ReadableUserListDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableUserList}
   *   <li>{@link ReadableUserList#setData(List)}
   *   <li>{@link ReadableUserList#getData()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableUserList.<init>()",
    "List ReadableUserList.getData()",
    "void ReadableUserList.setData(List)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableUserList actualReadableUserList = new ReadableUserList();
    ArrayList<ReadableUser> data = new ArrayList<>();
    actualReadableUserList.setData(data);
    List<ReadableUser> actualData = actualReadableUserList.getData();

    // Assert
    assertEquals(0, actualReadableUserList.getNumber());
    assertEquals(0, actualReadableUserList.getRecordsFiltered());
    assertEquals(0, actualReadableUserList.getTotalPages());
    assertEquals(0L, actualReadableUserList.getRecordsTotal());
    assertTrue(actualData.isEmpty());
    assertSame(data, actualData);
  }
}
