package com.salesmanager.core.business.services.catalog.product.variant;

import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.repositories.catalog.product.variant.ProductVariantImageRepository;
import com.salesmanager.core.model.catalog.product.variant.ProductVariantImage;
import com.salesmanager.core.model.merchant.MerchantStore;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ProductVariantImageServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductVariantImageServiceImplDiffblueTest {
  @MockBean private ProductVariantImageRepository productVariantImageRepository;

  @Autowired private ProductVariantImageServiceImpl productVariantImageServiceImpl;

  /**
   * Test {@link ProductVariantImageServiceImpl#list(Long, MerchantStore)} with {@code Long}, {@code
   * MerchantStore}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantImageServiceImpl#list(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductVariantImageServiceImpl.list(Long, MerchantStore)"})
  public void testListWithLongMerchantStore_thenReturnEmpty() {
    // Arrange
    when(productVariantImageRepository.finByProductVariant(
            Mockito.<Long>any(), Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<ProductVariantImage> actualListResult =
        productVariantImageServiceImpl.list(1L, new MerchantStore());

    // Assert
    verify(productVariantImageRepository).finByProductVariant(1L, null);
    assertTrue(actualListResult.isEmpty());
  }

  /**
   * Test {@link ProductVariantImageServiceImpl#listByProduct(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantImageServiceImpl#listByProduct(Long, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"List ProductVariantImageServiceImpl.listByProduct(Long, MerchantStore)"})
  public void testListByProduct_thenReturnEmpty() {
    // Arrange
    when(productVariantImageRepository.finByProduct(Mockito.<Long>any(), Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<ProductVariantImage> actualListByProductResult =
        productVariantImageServiceImpl.listByProduct(1L, new MerchantStore());

    // Assert
    verify(productVariantImageRepository).finByProduct(1L, null);
    assertTrue(actualListByProductResult.isEmpty());
  }

  /**
   * Test {@link ProductVariantImageServiceImpl#listByProductVariantGroup(Long, MerchantStore)}.
   *
   * <ul>
   *   <li>Then return Empty.
   * </ul>
   *
   * <p>Method under test: {@link ProductVariantImageServiceImpl#listByProductVariantGroup(Long,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "List ProductVariantImageServiceImpl.listByProductVariantGroup(Long, MerchantStore)"
  })
  public void testListByProductVariantGroup_thenReturnEmpty() {
    // Arrange
    when(productVariantImageRepository.finByProductVariantGroup(
            Mockito.<Long>any(), Mockito.<String>any()))
        .thenReturn(new ArrayList<>());

    // Act
    List<ProductVariantImage> actualListByProductVariantGroupResult =
        productVariantImageServiceImpl.listByProductVariantGroup(1L, new MerchantStore());

    // Assert
    verify(productVariantImageRepository).finByProductVariantGroup(1L, null);
    assertTrue(actualListByProductVariantGroupResult.isEmpty());
  }
}
