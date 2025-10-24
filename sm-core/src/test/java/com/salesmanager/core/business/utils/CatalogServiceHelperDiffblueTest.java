package com.salesmanager.core.business.utils;

import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.constants.Constants;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.availability.ProductAvailability;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class CatalogServiceHelperDiffblueTest {
  /**
   * Test {@link CatalogServiceHelper#setToAvailability(Product, Locale)}.
   *
   * <ul>
   *   <li>Then calls {@link Product#getAvailabilities()}.
   * </ul>
   *
   * <p>Method under test: {@link CatalogServiceHelper#setToAvailability(Product, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CatalogServiceHelper.setToAvailability(Product, Locale)"})
  public void testSetToAvailability_thenCallsGetAvailabilities() {
    // Arrange
    Product product = mock(Product.class);
    when(product.getAvailabilities()).thenReturn(new HashSet<>());
    doNothing().when(product).setAvailabilities(Mockito.<Set<ProductAvailability>>any());

    // Act
    CatalogServiceHelper.setToAvailability(product, Constants.DEFAULT_LOCALE);

    // Assert
    verify(product).getAvailabilities();
    verify(product).setAvailabilities(isA(Set.class));
  }
}
