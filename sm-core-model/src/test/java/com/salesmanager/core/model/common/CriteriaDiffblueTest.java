package com.salesmanager.core.model.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CriteriaDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Criteria#setCode(String)}
   *   <li>{@link Criteria#setCriteriaOrderByField(String)}
   *   <li>{@link Criteria#setLanguage(String)}
   *   <li>{@link Criteria#setLegacyPagination(boolean)}
   *   <li>{@link Criteria#setMaxCount(int)}
   *   <li>{@link Criteria#setName(String)}
   *   <li>{@link Criteria#setOrderBy(CriteriaOrderBy)}
   *   <li>{@link Criteria#setPageSize(int)}
   *   <li>{@link Criteria#setSearch(String)}
   *   <li>{@link Criteria#setStartIndex(int)}
   *   <li>{@link Criteria#setStartPage(int)}
   *   <li>{@link Criteria#setStoreCode(String)}
   *   <li>{@link Criteria#setStoreIds(List)}
   *   <li>{@link Criteria#setUser(String)}
   *   <li>{@link Criteria#getCode()}
   *   <li>{@link Criteria#getCriteriaOrderByField()}
   *   <li>{@link Criteria#getLanguage()}
   *   <li>{@link Criteria#getMaxCount()}
   *   <li>{@link Criteria#getName()}
   *   <li>{@link Criteria#getOrderBy()}
   *   <li>{@link Criteria#getPageSize()}
   *   <li>{@link Criteria#getSearch()}
   *   <li>{@link Criteria#getStartIndex()}
   *   <li>{@link Criteria#getStartPage()}
   *   <li>{@link Criteria#getStoreCode()}
   *   <li>{@link Criteria#getStoreIds()}
   *   <li>{@link Criteria#getUser()}
   *   <li>{@link Criteria#isLegacyPagination()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "String Criteria.getCode()",
    "String Criteria.getCriteriaOrderByField()",
    "String Criteria.getLanguage()",
    "int Criteria.getMaxCount()",
    "String Criteria.getName()",
    "CriteriaOrderBy Criteria.getOrderBy()",
    "int Criteria.getPageSize()",
    "String Criteria.getSearch()",
    "int Criteria.getStartIndex()",
    "int Criteria.getStartPage()",
    "String Criteria.getStoreCode()",
    "List Criteria.getStoreIds()",
    "String Criteria.getUser()",
    "boolean Criteria.isLegacyPagination()",
    "void Criteria.setCode(String)",
    "void Criteria.setCriteriaOrderByField(String)",
    "void Criteria.setLanguage(String)",
    "void Criteria.setLegacyPagination(boolean)",
    "void Criteria.setMaxCount(int)",
    "void Criteria.setName(String)",
    "void Criteria.setOrderBy(CriteriaOrderBy)",
    "void Criteria.setPageSize(int)",
    "void Criteria.setSearch(String)",
    "void Criteria.setStartIndex(int)",
    "void Criteria.setStartPage(int)",
    "void Criteria.setStoreCode(String)",
    "void Criteria.setStoreIds(List)",
    "void Criteria.setUser(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    Criteria criteria = new Criteria();

    // Act
    criteria.setCode("Code");
    criteria.setCriteriaOrderByField("Criteria Order By Field");
    criteria.setLanguage("en");
    criteria.setLegacyPagination(true);
    criteria.setMaxCount(3);
    criteria.setName("Name");
    criteria.setOrderBy(CriteriaOrderBy.ASC);
    criteria.setPageSize(3);
    criteria.setSearch("Search");
    criteria.setStartIndex(1);
    criteria.setStartPage(1);
    criteria.setStoreCode("Store Code");
    ArrayList<Integer> storeIds = new ArrayList<>();
    criteria.setStoreIds(storeIds);
    criteria.setUser("User");
    String actualCode = criteria.getCode();
    String actualCriteriaOrderByField = criteria.getCriteriaOrderByField();
    String actualLanguage = criteria.getLanguage();
    int actualMaxCount = criteria.getMaxCount();
    String actualName = criteria.getName();
    CriteriaOrderBy actualOrderBy = criteria.getOrderBy();
    int actualPageSize = criteria.getPageSize();
    String actualSearch = criteria.getSearch();
    int actualStartIndex = criteria.getStartIndex();
    int actualStartPage = criteria.getStartPage();
    String actualStoreCode = criteria.getStoreCode();
    List<Integer> actualStoreIds = criteria.getStoreIds();
    String actualUser = criteria.getUser();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Criteria Order By Field", actualCriteriaOrderByField);
    assertEquals("Name", actualName);
    assertEquals("Search", actualSearch);
    assertEquals("Store Code", actualStoreCode);
    assertEquals("User", actualUser);
    assertEquals("en", actualLanguage);
    assertEquals(1, actualStartIndex);
    assertEquals(1, actualStartPage);
    assertEquals(3, actualMaxCount);
    assertEquals(3, actualPageSize);
    assertEquals(CriteriaOrderBy.ASC, actualOrderBy);
    assertTrue(criteria.isLegacyPagination());
    assertTrue(actualStoreIds.isEmpty());
    assertSame(storeIds, actualStoreIds);
  }

  /**
   * Test new {@link Criteria} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link Criteria}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Criteria.<init>()"})
  public void testNewCriteria() {
    // Arrange and Act
    Criteria actualCriteria = new Criteria();

    // Assert
    assertNull(actualCriteria.getCode());
    assertNull(actualCriteria.getCriteriaOrderByField());
    assertNull(actualCriteria.getLanguage());
    assertNull(actualCriteria.getName());
    assertNull(actualCriteria.getSearch());
    assertNull(actualCriteria.getStoreCode());
    assertNull(actualCriteria.getUser());
    assertNull(actualCriteria.getStoreIds());
    assertEquals(0, actualCriteria.getMaxCount());
    assertEquals(0, actualCriteria.getStartIndex());
    assertEquals(0, actualCriteria.getStartPage());
    assertEquals(10, actualCriteria.getPageSize());
    assertEquals(CriteriaOrderBy.DESC, actualCriteria.getOrderBy());
    assertTrue(actualCriteria.isLegacyPagination());
  }
}
