package com.salesmanager.core.business.repositories.catalog.product;

import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.merchant.MerchantStore;
import javax.persistence.NoResultException;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ProductRepositoryImplDiffblueTest {
  /**
   * Test {@link ProductRepositoryImpl#getById(Long, MerchantStore)} with {@code productId}, {@code
   * store}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductRepositoryImpl#getById(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Product ProductRepositoryImpl.getById(Long, MerchantStore)"})
  public void testGetByIdWithProductIdStore_thenReturnNull() {
    // Arrange
    ProductRepositoryImpl productRepositoryImpl = new ProductRepositoryImpl();
    MerchantStore store = mock(MerchantStore.class);
    when(store.getId()).thenThrow(new NoResultException("An error occurred"));

    // Act
    Product actualById = productRepositoryImpl.getById(1L, store);

    // Assert
    verify(store).getId();
    assertNull(actualById);
  }
}
