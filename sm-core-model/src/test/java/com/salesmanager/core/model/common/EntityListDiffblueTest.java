package com.salesmanager.core.model.common;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class EntityListDiffblueTest {
  /**
   * Test {@link EntityList#getTotalPages()}.
   *
   * <ul>
   *   <li>Given {@link EntityList} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link EntityList#getTotalPages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int EntityList.getTotalPages()"})
  public void testGetTotalPages_givenEntityList() {
    // Arrange, Act and Assert
    assertEquals(1, new EntityList().getTotalPages());
  }

  /**
   * Test {@link EntityList#getTotalPages()}.
   *
   * <ul>
   *   <li>Given {@link GenericEntityList} (default constructor) List is {@link
   *       ArrayList#ArrayList()}.
   * </ul>
   *
   * <p>Method under test: {@link EntityList#getTotalPages()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int EntityList.getTotalPages()"})
  public void testGetTotalPages_givenGenericEntityListListIsArrayList() {
    // Arrange
    GenericEntityList<Object> genericEntityList = new GenericEntityList<>();
    genericEntityList.setList(new ArrayList<>());
    genericEntityList.setTotalCount(3L);
    genericEntityList.setTotalPages(1);

    // Act and Assert
    assertEquals(1, genericEntityList.getTotalPages());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link EntityList}
   *   <li>{@link EntityList#setTotalCount(long)}
   *   <li>{@link EntityList#setTotalPages(int)}
   *   <li>{@link EntityList#getTotalCount()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void EntityList.<init>()",
    "long EntityList.getTotalCount()",
    "void EntityList.setTotalCount(long)",
    "void EntityList.setTotalPages(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    EntityList actualEntityList = new EntityList();
    actualEntityList.setTotalCount(3L);
    actualEntityList.setTotalPages(1);

    // Assert
    assertEquals(3L, actualEntityList.getTotalCount());
  }
}
