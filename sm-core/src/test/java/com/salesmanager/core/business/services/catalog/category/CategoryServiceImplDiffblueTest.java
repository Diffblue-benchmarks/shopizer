package com.salesmanager.core.business.services.catalog.category;

import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.catalog.category.CategoryRepository;
import com.salesmanager.core.model.catalog.category.Category;
import com.salesmanager.core.model.catalog.category.CategoryDescription;
import java.util.HashSet;
import org.junit.Test;
import org.mockito.Mockito;

public class CategoryServiceImplDiffblueTest {
  /**
   * Test {@link CategoryServiceImpl#addCategoryDescription(Category, CategoryDescription)}.
   *
   * <p>Method under test: {@link CategoryServiceImpl#addCategoryDescription(Category,
   * CategoryDescription)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CategoryServiceImpl.addCategoryDescription(Category, CategoryDescription)"
  })
  public void testAddCategoryDescription() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CategoryServiceImpl categoryServiceImpl =
        new CategoryServiceImpl(mock(CategoryRepository.class));
    Category category = mock(Category.class);
    when(category.getDescriptions()).thenReturn(new HashSet<>());
    CategoryDescription description = mock(CategoryDescription.class);
    doThrow(new RuntimeException()).when(description).setCategory(Mockito.<Category>any());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> categoryServiceImpl.addCategoryDescription(category, description));
    verify(category).getDescriptions();
    verify(description).setCategory(isA(Category.class));
  }

  /**
   * Test {@link CategoryServiceImpl#addCategoryDescription(Category, CategoryDescription)}.
   *
   * <ul>
   *   <li>Then calls {@link CategoryRepository#saveAndFlush(Object)}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryServiceImpl#addCategoryDescription(Category,
   * CategoryDescription)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CategoryServiceImpl.addCategoryDescription(Category, CategoryDescription)"
  })
  public void testAddCategoryDescription_thenCallsSaveAndFlush() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CategoryRepository categoryRepository = mock(CategoryRepository.class);
    when(categoryRepository.saveAndFlush(Mockito.<Category>any()))
        .thenThrow(new RuntimeException());
    CategoryServiceImpl categoryServiceImpl = new CategoryServiceImpl(categoryRepository);
    Category category = mock(Category.class);
    when(category.getDescriptions()).thenReturn(new HashSet<>());
    CategoryDescription description = mock(CategoryDescription.class);
    doNothing().when(description).setCategory(Mockito.<Category>any());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> categoryServiceImpl.addCategoryDescription(category, description));
    verify(category).getDescriptions();
    verify(description).setCategory(isA(Category.class));
    verify(categoryRepository).saveAndFlush(isA(Category.class));
  }

  /**
   * Test {@link CategoryServiceImpl#addCategoryDescription(Category, CategoryDescription)}.
   *
   * <ul>
   *   <li>When {@link Category} {@link Category#getDescriptions()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link CategoryServiceImpl#addCategoryDescription(Category,
   * CategoryDescription)}
   */
  @Test
  @org.junit.experimental.categories.Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CategoryServiceImpl.addCategoryDescription(Category, CategoryDescription)"
  })
  public void testAddCategoryDescription_whenCategoryGetDescriptionsThrowRuntimeException()
      throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CategoryServiceImpl categoryServiceImpl =
        new CategoryServiceImpl(mock(CategoryRepository.class));
    Category category = mock(Category.class);
    when(category.getDescriptions()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            categoryServiceImpl.addCategoryDescription(category, mock(CategoryDescription.class)));
    verify(category).getDescriptions();
  }
}
