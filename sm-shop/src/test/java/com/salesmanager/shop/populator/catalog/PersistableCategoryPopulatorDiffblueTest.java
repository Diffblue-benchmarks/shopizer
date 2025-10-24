package com.salesmanager.shop.populator.catalog;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.catalog.category.CategoryRepository;
import com.salesmanager.core.business.repositories.reference.language.LanguageRepository;
import com.salesmanager.core.business.services.catalog.category.CategoryService;
import com.salesmanager.core.business.services.catalog.category.CategoryServiceImpl;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.reference.language.LanguageServiceImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {PersistableCategoryPopulator.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class PersistableCategoryPopulatorDiffblueTest {
  @MockBean private CategoryService categoryService;

  @MockBean private LanguageService languageService;

  @Autowired private PersistableCategoryPopulator persistableCategoryPopulator;

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link PersistableCategoryPopulator#setCategoryService(CategoryService)}
   *   <li>{@link PersistableCategoryPopulator#setLanguageService(LanguageService)}
   *   <li>{@link PersistableCategoryPopulator#getCategoryService()}
   *   <li>{@link PersistableCategoryPopulator#getLanguageService()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "CategoryService PersistableCategoryPopulator.getCategoryService()",
    "LanguageService PersistableCategoryPopulator.getLanguageService()",
    "void PersistableCategoryPopulator.setCategoryService(CategoryService)",
    "void PersistableCategoryPopulator.setLanguageService(LanguageService)"
  })
  public void testGettersAndSetters() {
    // Arrange
    PersistableCategoryPopulator persistableCategoryPopulator = new PersistableCategoryPopulator();
    CategoryServiceImpl categoryService = new CategoryServiceImpl(mock(CategoryRepository.class));

    // Act
    persistableCategoryPopulator.setCategoryService(categoryService);
    LanguageServiceImpl languageService = new LanguageServiceImpl(mock(LanguageRepository.class));
    persistableCategoryPopulator.setLanguageService(languageService);
    CategoryService actualCategoryService = persistableCategoryPopulator.getCategoryService();
    LanguageService actualLanguageService = persistableCategoryPopulator.getLanguageService();

    // Assert
    assertTrue(actualCategoryService instanceof CategoryServiceImpl);
    assertTrue(actualLanguageService instanceof LanguageServiceImpl);
    assertSame(categoryService, actualCategoryService);
    assertSame(languageService, actualLanguageService);
  }

  /**
   * Test {@link PersistableCategoryPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableCategoryPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.catalog.category.Category PersistableCategoryPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(persistableCategoryPopulator.createTarget());
  }
}
