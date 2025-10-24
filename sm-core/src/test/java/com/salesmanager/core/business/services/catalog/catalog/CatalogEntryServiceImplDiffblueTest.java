package com.salesmanager.core.business.services.catalog.catalog;

import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.catalog.catalog.CatalogEntryRepository;
import com.salesmanager.core.model.catalog.catalog.CatalogCategoryEntry;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class CatalogEntryServiceImplDiffblueTest {
  /**
   * Test {@link CatalogEntryServiceImpl#remove(CatalogCategoryEntry)}.
   *
   * <p>Method under test: {@link CatalogEntryServiceImpl#remove(CatalogCategoryEntry)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CatalogEntryServiceImpl.remove(CatalogCategoryEntry)"})
  public void testRemove() throws ServiceException {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    CatalogEntryRepository repository = mock(CatalogEntryRepository.class);
    doNothing().when(repository).delete(Mockito.<CatalogCategoryEntry>any());

    // Act
    new CatalogEntryServiceImpl(repository).remove(mock(CatalogCategoryEntry.class));

    // Assert
    verify(repository).delete(isA(CatalogCategoryEntry.class));
  }
}
