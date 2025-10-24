package com.salesmanager.shop.store.facade.product;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.availability.ProductAvailabilityService;
import com.salesmanager.core.business.services.catalog.product.variant.ProductVariantService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.shop.mapper.inventory.PersistableInventoryMapper;
import com.salesmanager.shop.mapper.inventory.ReadableInventoryMapper;
import com.salesmanager.shop.model.catalog.product.inventory.ReadableInventory;
import com.salesmanager.shop.model.entity.ReadableEntityList;
import com.salesmanager.shop.store.api.exception.ResourceNotFoundException;
import java.util.ArrayList;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ProductInventoryFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductInventoryFacadeImplDiffblueTest {
  @MockBean private PersistableInventoryMapper persistableInventoryMapper;

  @MockBean private ProductAvailabilityService productAvailabilityService;

  @Autowired private ProductInventoryFacadeImpl productInventoryFacadeImpl;

  @MockBean private ProductService productService;

  @MockBean private ProductVariantService productVariantService;

  @MockBean private ReadableInventoryMapper readableInventoryMapper;

  /**
   * Test {@link ProductInventoryFacadeImpl#get(Long, MerchantStore, Language, int, int)} with
   * {@code productId}, {@code store}, {@code language}, {@code page}, {@code count}.
   *
   * <ul>
   *   <li>Then return Number is zero.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryFacadeImpl#get(Long, MerchantStore, Language, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductInventoryFacadeImpl.get(Long, MerchantStore, Language, int, int)"
  })
  public void testGetWithProductIdStoreLanguagePageCount_thenReturnNumberIsZero() {
    // Arrange
    when(productAvailabilityService.listByProduct(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), anyInt(), anyInt()))
        .thenReturn(new PageImpl<>(new ArrayList<>()));

    // Act
    ReadableEntityList<ReadableInventory> actualGetResult =
        productInventoryFacadeImpl.get(2L, new MerchantStore(), null, 1, 3);

    // Assert
    verify(productAvailabilityService)
        .listByProduct(eq(2L), isA(MerchantStore.class), eq(1), eq(3));
    assertEquals(0, actualGetResult.getNumber());
    assertEquals(0, actualGetResult.getRecordsFiltered());
    assertEquals(0L, actualGetResult.getRecordsTotal());
    assertEquals(1, actualGetResult.getTotalPages());
    assertTrue(actualGetResult.getItems().isEmpty());
  }

  /**
   * Test {@link ProductInventoryFacadeImpl#get(Long, MerchantStore, Language, int, int)} with
   * {@code productId}, {@code store}, {@code language}, {@code page}, {@code count}.
   *
   * <ul>
   *   <li>Then throw {@link ResourceNotFoundException}.
   * </ul>
   *
   * <p>Method under test: {@link ProductInventoryFacadeImpl#get(Long, MerchantStore, Language, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ReadableEntityList ProductInventoryFacadeImpl.get(Long, MerchantStore, Language, int, int)"
  })
  public void testGetWithProductIdStoreLanguagePageCount_thenThrowResourceNotFoundException() {
    // Arrange
    when(productAvailabilityService.listByProduct(
            Mockito.<Long>any(), Mockito.<MerchantStore>any(), anyInt(), anyInt()))
        .thenThrow(new ResourceNotFoundException("An error occurred"));

    // Act and Assert
    assertThrows(
        ResourceNotFoundException.class,
        () -> productInventoryFacadeImpl.get(2L, new MerchantStore(), null, 1, 3));
    verify(productAvailabilityService)
        .listByProduct(eq(2L), isA(MerchantStore.class), eq(1), eq(3));
  }
}
