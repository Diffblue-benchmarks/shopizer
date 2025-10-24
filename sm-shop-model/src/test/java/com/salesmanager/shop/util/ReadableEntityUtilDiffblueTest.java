package com.salesmanager.shop.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.entity.ReadableEntityList;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

public class ReadableEntityUtilDiffblueTest {
  /**
   * Test {@link ReadableEntityUtil#createReadableList(Page, List)}.
   *
   * <ul>
   *   <li>Given {@code 42}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code 42}.
   *   <li>Then return Number is one.
   * </ul>
   *
   * <p>Method under test: {@link ReadableEntityUtil#createReadableList(Page, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList ReadableEntityUtil.createReadableList(Page, List)"})
  public void testCreateReadableList_given42_whenArrayListAdd42_thenReturnNumberIsOne() {
    // Arrange
    PageImpl<Object> entityList = new PageImpl<>(new ArrayList<>());

    ArrayList<Object> items = new ArrayList<>();
    items.add("42");

    // Act
    ReadableEntityList<Object> actualCreateReadableListResult =
        ReadableEntityUtil.createReadableList(entityList, items);

    // Assert
    assertEquals(0, actualCreateReadableListResult.getRecordsFiltered());
    assertEquals(0L, actualCreateReadableListResult.getRecordsTotal());
    assertEquals(1, actualCreateReadableListResult.getNumber());
    assertEquals(1, actualCreateReadableListResult.getTotalPages());
    assertSame(items, actualCreateReadableListResult.getItems());
  }

  /**
   * Test {@link ReadableEntityUtil#createReadableList(Page, List)}.
   *
   * <ul>
   *   <li>Given {@code 42}.
   *   <li>When {@link ArrayList#ArrayList()} add {@code 42}.
   *   <li>Then return Number is two.
   * </ul>
   *
   * <p>Method under test: {@link ReadableEntityUtil#createReadableList(Page, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList ReadableEntityUtil.createReadableList(Page, List)"})
  public void testCreateReadableList_given42_whenArrayListAdd42_thenReturnNumberIsTwo() {
    // Arrange
    PageImpl<Object> entityList = new PageImpl<>(new ArrayList<>());

    ArrayList<Object> items = new ArrayList<>();
    items.add("42");
    items.add("42");

    // Act
    ReadableEntityList<Object> actualCreateReadableListResult =
        ReadableEntityUtil.createReadableList(entityList, items);

    // Assert
    assertEquals(0, actualCreateReadableListResult.getRecordsFiltered());
    assertEquals(0L, actualCreateReadableListResult.getRecordsTotal());
    assertEquals(1, actualCreateReadableListResult.getTotalPages());
    assertEquals(2, actualCreateReadableListResult.getNumber());
    assertSame(items, actualCreateReadableListResult.getItems());
  }

  /**
   * Test {@link ReadableEntityUtil#createReadableList(Page, List)}.
   *
   * <ul>
   *   <li>When {@link ArrayList#ArrayList()}.
   *   <li>Then return Number is zero.
   * </ul>
   *
   * <p>Method under test: {@link ReadableEntityUtil#createReadableList(Page, List)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ReadableEntityList ReadableEntityUtil.createReadableList(Page, List)"})
  public void testCreateReadableList_whenArrayList_thenReturnNumberIsZero() {
    // Arrange
    PageImpl<Object> entityList = new PageImpl<>(new ArrayList<>());

    // Act
    ReadableEntityList<Object> actualCreateReadableListResult =
        ReadableEntityUtil.createReadableList(entityList, new ArrayList<>());

    // Assert
    assertEquals(0, actualCreateReadableListResult.getNumber());
    assertEquals(0, actualCreateReadableListResult.getRecordsFiltered());
    assertEquals(0L, actualCreateReadableListResult.getRecordsTotal());
    assertEquals(1, actualCreateReadableListResult.getTotalPages());
    assertTrue(actualCreateReadableListResult.getItems().isEmpty());
  }
}
