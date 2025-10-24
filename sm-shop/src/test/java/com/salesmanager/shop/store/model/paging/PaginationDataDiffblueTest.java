package com.salesmanager.shop.store.model.paging;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PaginationDataDiffblueTest {
  /**
   * Test {@link PaginationData#PaginationData(int, int)}.
   *
   * <ul>
   *   <li>When three.
   *   <li>Then return CountByPage is zero.
   * </ul>
   *
   * <p>Method under test: {@link PaginationData#PaginationData(int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaginationData.<init>(int, int)"})
  public void testNewPaginationData_whenThree_thenReturnCountByPageIsZero() {
    // Arrange and Act
    PaginationData actualPaginationData = new PaginationData(3, 1);

    // Assert
    assertEquals(0, actualPaginationData.getCountByPage());
    PaginationData next = actualPaginationData.getNext();
    assertEquals(0, next.getCountByPage());
    assertEquals(0, actualPaginationData.getTotalCount());
    assertEquals(0, next.getTotalCount());
    assertEquals(0, actualPaginationData.getTotalPages());
    assertEquals(0, next.getTotalPages());
    assertEquals(1, actualPaginationData.getCurrentPage());
    assertEquals(1, actualPaginationData.getOffset());
    assertEquals(1, actualPaginationData.getPageNumber());
    assertEquals(1, next.getPageNumber());
    assertEquals(3, next.getCurrentPage());
    assertEquals(3, actualPaginationData.getPageSize());
    assertEquals(3, next.getPageSize());
    assertEquals(7, next.getOffset());
  }

  /**
   * Test {@link PaginationData#PaginationData(int, int)}.
   *
   * <ul>
   *   <li>When zero.
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link PaginationData#PaginationData(int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void PaginationData.<init>(int, int)"})
  public void testNewPaginationData_whenZero_thenThrowIllegalArgumentException() {
    // Arrange, Act and Assert
    assertThrows(IllegalArgumentException.class, () -> new PaginationData(0, 1));
  }

  /**
   * Test {@link PaginationData#getPageNumber()}.
   *
   * <ul>
   *   <li>Given {@link PaginationData#PaginationData(int, int)} with pageSize is minus one and
   *       currentPage is one.
   * </ul>
   *
   * <p>Method under test: {@link PaginationData#getPageNumber()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int PaginationData.getPageNumber()"})
  public void testGetPageNumber_givenPaginationDataWithPageSizeIsMinusOneAndCurrentPageIsOne() {
    // Arrange, Act and Assert
    assertEquals(1, new PaginationData(-1, 1).getPageNumber());
  }

  /**
   * Test {@link PaginationData#getPageNumber()}.
   *
   * <ul>
   *   <li>Given {@link PaginationData#PaginationData(int, int)} with pageSize is three and
   *       currentPage is one.
   * </ul>
   *
   * <p>Method under test: {@link PaginationData#getPageNumber()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int PaginationData.getPageNumber()"})
  public void testGetPageNumber_givenPaginationDataWithPageSizeIsThreeAndCurrentPageIsOne() {
    // Arrange, Act and Assert
    assertEquals(1, new PaginationData(3, 1).getPageNumber());
  }

  /**
   * Test {@link PaginationData#getOffset()}.
   *
   * <p>Method under test: {@link PaginationData#getOffset()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int PaginationData.getOffset()"})
  public void testGetOffset() {
    // Arrange, Act and Assert
    assertEquals(1, new PaginationData(3, 1).getOffset());
  }

  /**
   * Test {@link PaginationData#getNext()}.
   *
   * <p>Method under test: {@link PaginationData#getNext()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaginationData PaginationData.getNext()"})
  public void testGetNext() {
    // Arrange and Act
    PaginationData actualNext = new PaginationData(3, 1).getNext();

    // Assert
    assertEquals(0, actualNext.getCountByPage());
    assertEquals(0, actualNext.getTotalCount());
    assertEquals(0, actualNext.getTotalPages());
    assertEquals(1, actualNext.getPageNumber());
    assertEquals(3, actualNext.getCurrentPage());
    assertEquals(3, actualNext.getPageSize());
    assertEquals(7, actualNext.getOffset());
  }

  /**
   * Test {@link PaginationData#getPrevious()}.
   *
   * <ul>
   *   <li>Then return CurrentPage is minus one.
   * </ul>
   *
   * <p>Method under test: {@link PaginationData#getPrevious()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaginationData PaginationData.getPrevious()"})
  public void testGetPrevious_thenReturnCurrentPageIsMinusOne() {
    // Arrange and Act
    PaginationData actualPrevious = new PaginationData(-1, 1).getPrevious();

    // Assert
    assertEquals(-1, actualPrevious.getCurrentPage());
    assertEquals(-1, actualPrevious.getOffset());
    PaginationData next = actualPrevious.getNext();
    assertEquals(0, next.getCountByPage());
    assertEquals(0, actualPrevious.getCountByPage());
    assertEquals(0, next.getTotalCount());
    assertEquals(0, actualPrevious.getTotalCount());
    assertEquals(0, next.getTotalPages());
    assertEquals(0, actualPrevious.getTotalPages());
    assertEquals(1, next.getCurrentPage());
    assertEquals(1, next.getOffset());
    assertEquals(1, next.getPageNumber());
    assertEquals(1, actualPrevious.getPageNumber());
    assertEquals(1, next.getPageSize());
    assertEquals(1, actualPrevious.getPageSize());
  }

  /**
   * Test {@link PaginationData#getPrevious()}.
   *
   * <ul>
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link PaginationData#getPrevious()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaginationData PaginationData.getPrevious()"})
  public void testGetPrevious_thenThrowIllegalArgumentException() {
    // Arrange, Act and Assert
    assertThrows(IllegalArgumentException.class, () -> new PaginationData(3, 1).getPrevious());
  }

  /**
   * Test {@link PaginationData#getTotalPages()}.
   *
   * <p>Method under test: {@link PaginationData#getTotalPages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int PaginationData.getTotalPages()"})
  public void testGetTotalPages() {
    // Arrange, Act and Assert
    assertEquals(0, new PaginationData(3, 1).getTotalPages());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link PaginationData#setCountByPage(int)}
   *   <li>{@link PaginationData#setCurrentPage(int)}
   *   <li>{@link PaginationData#setTotalCount(int)}
   *   <li>{@link PaginationData#setTotalPages(int)}
   *   <li>{@link PaginationData#getCountByPage()}
   *   <li>{@link PaginationData#getCurrentPage()}
   *   <li>{@link PaginationData#getPageSize()}
   *   <li>{@link PaginationData#getTotalCount()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "int PaginationData.getCountByPage()",
    "int PaginationData.getCurrentPage()",
    "int PaginationData.getPageSize()",
    "int PaginationData.getTotalCount()",
    "void PaginationData.setCountByPage(int)",
    "void PaginationData.setCurrentPage(int)",
    "void PaginationData.setTotalCount(int)",
    "void PaginationData.setTotalPages(int)"
  })
  public void testGettersAndSetters() {
    // Arrange
    PaginationData paginationData = new PaginationData(3, 1);

    // Act
    paginationData.setCountByPage(3);
    paginationData.setCurrentPage(1);
    paginationData.setTotalCount(3);
    paginationData.setTotalPages(1);
    int actualCountByPage = paginationData.getCountByPage();
    int actualCurrentPage = paginationData.getCurrentPage();
    int actualPageSize = paginationData.getPageSize();

    // Assert
    assertEquals(1, actualCurrentPage);
    assertEquals(3, actualCountByPage);
    assertEquals(3, actualPageSize);
    assertEquals(3, paginationData.getTotalCount());
  }
}
