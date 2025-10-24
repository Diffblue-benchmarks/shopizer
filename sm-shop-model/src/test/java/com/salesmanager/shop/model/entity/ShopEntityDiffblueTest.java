package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.model.catalog.category.CategoryDescription;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ShopEntityDiffblueTest {
  /**
   * Test {@link ShopEntity#setLanguage(String)}.
   *
   * <p>Method under test: {@link ShopEntity#setLanguage(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ShopEntity.setLanguage(String)"})
  public void testSetLanguage() {
    // Arrange
    CategoryDescription categoryDescription = new CategoryDescription();

    // Act
    categoryDescription.setLanguage("en");

    // Assert
    assertEquals("en", categoryDescription.getLanguage());
  }

  /**
   * Test {@link ShopEntity#getLanguage()}.
   *
   * <p>Method under test: {@link ShopEntity#getLanguage()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String ShopEntity.getLanguage()"})
  public void testGetLanguage() {
    // Arrange, Act and Assert
    assertNull(new CategoryDescription().getLanguage());
  }
}
