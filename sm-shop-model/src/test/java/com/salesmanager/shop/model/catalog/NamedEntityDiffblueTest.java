package com.salesmanager.shop.model.catalog;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.category.CategoryDescription;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class NamedEntityDiffblueTest {
  /**
   * Test {@link NamedEntity#getName()}.
   *
   * <p>Method under test: {@link NamedEntity#getName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String NamedEntity.getName()"})
  public void testGetName() {
    // Arrange, Act and Assert
    assertNull(new CategoryDescription().getName());
  }

  /**
   * Test {@link NamedEntity#setName(String)}.
   *
   * <p>Method under test: {@link NamedEntity#setName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void NamedEntity.setName(String)"})
  public void testSetName() {
    // Arrange
    CategoryDescription categoryDescription = new CategoryDescription();

    // Act
    categoryDescription.setName("Name");

    // Assert
    assertEquals("Name", categoryDescription.getName());
  }

  /**
   * Test {@link NamedEntity#getDescription()}.
   *
   * <p>Method under test: {@link NamedEntity#getDescription()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String NamedEntity.getDescription()"})
  public void testGetDescription() {
    // Arrange, Act and Assert
    assertNull(new CategoryDescription().getDescription());
  }

  /**
   * Test {@link NamedEntity#setDescription(String)}.
   *
   * <p>Method under test: {@link NamedEntity#setDescription(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void NamedEntity.setDescription(String)"})
  public void testSetDescription() {
    // Arrange
    CategoryDescription categoryDescription = new CategoryDescription();

    // Act
    categoryDescription.setDescription("The characteristics of someone or something");

    // Assert
    assertEquals(
        "The characteristics of someone or something", categoryDescription.getDescription());
  }

  /**
   * Test {@link NamedEntity#getFriendlyUrl()}.
   *
   * <p>Method under test: {@link NamedEntity#getFriendlyUrl()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String NamedEntity.getFriendlyUrl()"})
  public void testGetFriendlyUrl() {
    // Arrange, Act and Assert
    assertNull(new CategoryDescription().getFriendlyUrl());
  }

  /**
   * Test {@link NamedEntity#setFriendlyUrl(String)}.
   *
   * <p>Method under test: {@link NamedEntity#setFriendlyUrl(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void NamedEntity.setFriendlyUrl(String)"})
  public void testSetFriendlyUrl() {
    // Arrange
    CategoryDescription categoryDescription = new CategoryDescription();

    // Act
    categoryDescription.setFriendlyUrl("https://example.org/example");

    // Assert
    assertEquals("https://example.org/example", categoryDescription.getFriendlyUrl());
  }

  /**
   * Test {@link NamedEntity#getKeyWords()}.
   *
   * <p>Method under test: {@link NamedEntity#getKeyWords()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String NamedEntity.getKeyWords()"})
  public void testGetKeyWords() {
    // Arrange, Act and Assert
    assertNull(new CategoryDescription().getKeyWords());
  }

  /**
   * Test {@link NamedEntity#setKeyWords(String)}.
   *
   * <p>Method under test: {@link NamedEntity#setKeyWords(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void NamedEntity.setKeyWords(String)"})
  public void testSetKeyWords() {
    // Arrange
    CategoryDescription categoryDescription = new CategoryDescription();

    // Act
    categoryDescription.setKeyWords("Key Words");

    // Assert
    assertEquals("Key Words", categoryDescription.getKeyWords());
  }

  /**
   * Test {@link NamedEntity#getHighlights()}.
   *
   * <p>Method under test: {@link NamedEntity#getHighlights()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String NamedEntity.getHighlights()"})
  public void testGetHighlights() {
    // Arrange, Act and Assert
    assertNull(new CategoryDescription().getHighlights());
  }

  /**
   * Test {@link NamedEntity#setHighlights(String)}.
   *
   * <p>Method under test: {@link NamedEntity#setHighlights(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void NamedEntity.setHighlights(String)"})
  public void testSetHighlights() {
    // Arrange
    CategoryDescription categoryDescription = new CategoryDescription();

    // Act
    categoryDescription.setHighlights("Highlights");

    // Assert
    assertEquals("Highlights", categoryDescription.getHighlights());
  }

  /**
   * Test {@link NamedEntity#getMetaDescription()}.
   *
   * <p>Method under test: {@link NamedEntity#getMetaDescription()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String NamedEntity.getMetaDescription()"})
  public void testGetMetaDescription() {
    // Arrange, Act and Assert
    assertNull(new CategoryDescription().getMetaDescription());
  }

  /**
   * Test {@link NamedEntity#setMetaDescription(String)}.
   *
   * <p>Method under test: {@link NamedEntity#setMetaDescription(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void NamedEntity.setMetaDescription(String)"})
  public void testSetMetaDescription() {
    // Arrange
    CategoryDescription categoryDescription = new CategoryDescription();

    // Act
    categoryDescription.setMetaDescription("Meta Description");

    // Assert
    assertEquals("Meta Description", categoryDescription.getMetaDescription());
  }

  /**
   * Test {@link NamedEntity#getTitle()}.
   *
   * <p>Method under test: {@link NamedEntity#getTitle()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String NamedEntity.getTitle()"})
  public void testGetTitle() {
    // Arrange, Act and Assert
    assertNull(new CategoryDescription().getTitle());
  }

  /**
   * Test {@link NamedEntity#setTitle(String)}.
   *
   * <p>Method under test: {@link NamedEntity#setTitle(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void NamedEntity.setTitle(String)"})
  public void testSetTitle() {
    // Arrange
    CategoryDescription categoryDescription = new CategoryDescription();

    // Act
    categoryDescription.setTitle("Dr");

    // Assert
    assertEquals("Dr", categoryDescription.getTitle());
  }
}
