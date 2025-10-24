package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.catalog.ReadableCatalogList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableListDiffblueTest {
  /**
   * Test {@link ReadableList#getTotalPages()}.
   *
   * <p>Method under test: {@link ReadableList#getTotalPages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int ReadableList.getTotalPages()"})
  public void testGetTotalPages() {
    // Arrange, Act and Assert
    assertEquals(0, new ReadableCatalogList().getTotalPages());
  }

  /**
   * Test {@link ReadableList#setTotalPages(int)}.
   *
   * <p>Method under test: {@link ReadableList#setTotalPages(int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableList.setTotalPages(int)"})
  public void testSetTotalPages() {
    // Arrange
    ReadableCatalogList readableCatalogList = new ReadableCatalogList();

    // Act
    readableCatalogList.setTotalPages(3);

    // Assert
    assertEquals(3, readableCatalogList.getTotalPages());
  }

  /**
   * Test {@link ReadableList#getRecordsTotal()}.
   *
   * <p>Method under test: {@link ReadableList#getRecordsTotal()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"long ReadableList.getRecordsTotal()"})
  public void testGetRecordsTotal() {
    // Arrange, Act and Assert
    assertEquals(0L, new ReadableCatalogList().getRecordsTotal());
  }

  /**
   * Test {@link ReadableList#setRecordsTotal(long)}.
   *
   * <p>Method under test: {@link ReadableList#setRecordsTotal(long)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableList.setRecordsTotal(long)"})
  public void testSetRecordsTotal() {
    // Arrange
    ReadableCatalogList readableCatalogList = new ReadableCatalogList();

    // Act
    readableCatalogList.setRecordsTotal(1L);

    // Assert
    assertEquals(1L, readableCatalogList.getRecordsTotal());
  }

  /**
   * Test {@link ReadableList#getRecordsFiltered()}.
   *
   * <p>Method under test: {@link ReadableList#getRecordsFiltered()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int ReadableList.getRecordsFiltered()"})
  public void testGetRecordsFiltered() {
    // Arrange, Act and Assert
    assertEquals(0, new ReadableCatalogList().getRecordsFiltered());
  }

  /**
   * Test {@link ReadableList#setRecordsFiltered(int)}.
   *
   * <p>Method under test: {@link ReadableList#setRecordsFiltered(int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableList.setRecordsFiltered(int)"})
  public void testSetRecordsFiltered() {
    // Arrange
    ReadableCatalogList readableCatalogList = new ReadableCatalogList();

    // Act
    readableCatalogList.setRecordsFiltered(1);

    // Assert
    assertEquals(1, readableCatalogList.getRecordsFiltered());
  }

  /**
   * Test {@link ReadableList#getNumber()}.
   *
   * <p>Method under test: {@link ReadableList#getNumber()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int ReadableList.getNumber()"})
  public void testGetNumber() {
    // Arrange, Act and Assert
    assertEquals(0, new ReadableCatalogList().getNumber());
  }

  /**
   * Test {@link ReadableList#setNumber(int)}.
   *
   * <p>Method under test: {@link ReadableList#setNumber(int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ReadableList.setNumber(int)"})
  public void testSetNumber() {
    // Arrange
    ReadableCatalogList readableCatalogList = new ReadableCatalogList();

    // Act
    readableCatalogList.setNumber(10);

    // Assert
    assertEquals(10, readableCatalogList.getNumber());
  }
}
