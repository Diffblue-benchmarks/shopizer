package com.salesmanager.shop.store.facade.items;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.catalog.pricing.PricingService;
import com.salesmanager.core.business.services.catalog.product.ProductService;
import com.salesmanager.core.business.services.catalog.product.relationship.ProductRelationshipService;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.shop.model.catalog.product.group.ProductGroup;
import com.salesmanager.shop.store.api.exception.ServiceRuntimeException;
import com.salesmanager.shop.utils.ImageFilePath;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ProductItemsFacadeImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ProductItemsFacadeImplDiffblueTest {
  @MockBean(name = "img")
  private ImageFilePath imageFilePath;

  @MockBean private PricingService pricingService;

  @Autowired private ProductItemsFacadeImpl productItemsFacadeImpl;

  @MockBean private ProductRelationshipService productRelationshipService;

  @MockBean private ProductService productService;

  /**
   * Test {@link ProductItemsFacadeImpl#deleteGroup(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ProductItemsFacadeImpl#deleteGroup(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductItemsFacadeImpl.deleteGroup(String, MerchantStore)"})
  public void testDeleteGroup() throws ServiceException {
    // Arrange
    doThrow(new ServiceException(1))
        .when(productRelationshipService)
        .deleteGroup(Mockito.<MerchantStore>any(), Mockito.<String>any());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> productItemsFacadeImpl.deleteGroup("Group cannot be null", new MerchantStore()));
    verify(productRelationshipService)
        .deleteGroup(isA(MerchantStore.class), eq("Group cannot be null"));
  }

  /**
   * Test {@link ProductItemsFacadeImpl#deleteGroup(String, MerchantStore)}.
   *
   * <p>Method under test: {@link ProductItemsFacadeImpl#deleteGroup(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductItemsFacadeImpl.deleteGroup(String, MerchantStore)"})
  public void testDeleteGroup2() throws ServiceException {
    // Arrange
    doThrow(new ServiceRuntimeException("An error occurred"))
        .when(productRelationshipService)
        .deleteGroup(Mockito.<MerchantStore>any(), Mockito.<String>any());

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> productItemsFacadeImpl.deleteGroup("Group cannot be null", new MerchantStore()));
    verify(productRelationshipService)
        .deleteGroup(isA(MerchantStore.class), eq("Group cannot be null"));
  }

  /**
   * Test {@link ProductItemsFacadeImpl#deleteGroup(String, MerchantStore)}.
   *
   * <ul>
   *   <li>Given {@link ProductRelationshipService} {@link
   *       ProductRelationshipService#deleteGroup(MerchantStore, String)} does nothing.
   * </ul>
   *
   * <p>Method under test: {@link ProductItemsFacadeImpl#deleteGroup(String, MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductItemsFacadeImpl.deleteGroup(String, MerchantStore)"})
  public void testDeleteGroup_givenProductRelationshipServiceDeleteGroupDoesNothing()
      throws ServiceException {
    // Arrange
    doNothing()
        .when(productRelationshipService)
        .deleteGroup(Mockito.<MerchantStore>any(), Mockito.<String>any());

    // Act
    productItemsFacadeImpl.deleteGroup("Group cannot be null", new MerchantStore());

    // Assert
    verify(productRelationshipService)
        .deleteGroup(isA(MerchantStore.class), eq("Group cannot be null"));
  }

  /**
   * Test {@link ProductItemsFacadeImpl#createProductGroup(ProductGroup, MerchantStore)}.
   *
   * <p>Method under test: {@link ProductItemsFacadeImpl#createProductGroup(ProductGroup,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductGroup ProductItemsFacadeImpl.createProductGroup(ProductGroup, MerchantStore)"
  })
  public void testCreateProductGroup() throws ServiceException {
    // Arrange
    doThrow(new ServiceException(1))
        .when(productRelationshipService)
        .addGroup(Mockito.<MerchantStore>any(), Mockito.<String>any());

    ProductGroup group = new ProductGroup();
    group.setActive(true);
    group.setCode("Code");
    group.setId(1L);

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> productItemsFacadeImpl.createProductGroup(group, new MerchantStore()));
    verify(productRelationshipService).addGroup(isA(MerchantStore.class), eq("Code"));
  }

  /**
   * Test {@link ProductItemsFacadeImpl#createProductGroup(ProductGroup, MerchantStore)}.
   *
   * <p>Method under test: {@link ProductItemsFacadeImpl#createProductGroup(ProductGroup,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductGroup ProductItemsFacadeImpl.createProductGroup(ProductGroup, MerchantStore)"
  })
  public void testCreateProductGroup2() throws ServiceException {
    // Arrange
    doThrow(new ServiceRuntimeException("An error occurred"))
        .when(productRelationshipService)
        .addGroup(Mockito.<MerchantStore>any(), Mockito.<String>any());

    ProductGroup group = new ProductGroup();
    group.setActive(true);
    group.setCode("Code");
    group.setId(1L);

    // Act and Assert
    assertThrows(
        ServiceRuntimeException.class,
        () -> productItemsFacadeImpl.createProductGroup(group, new MerchantStore()));
    verify(productRelationshipService).addGroup(isA(MerchantStore.class), eq("Code"));
  }

  /**
   * Test {@link ProductItemsFacadeImpl#createProductGroup(ProductGroup, MerchantStore)}.
   *
   * <ul>
   *   <li>Then return {@link ProductGroup} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link ProductItemsFacadeImpl#createProductGroup(ProductGroup,
   * MerchantStore)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ProductGroup ProductItemsFacadeImpl.createProductGroup(ProductGroup, MerchantStore)"
  })
  public void testCreateProductGroup_thenReturnProductGroup() throws ServiceException {
    // Arrange
    doNothing()
        .when(productRelationshipService)
        .addGroup(Mockito.<MerchantStore>any(), Mockito.<String>any());

    ProductGroup group = new ProductGroup();
    group.setActive(true);
    group.setCode("Code");
    group.setId(1L);

    // Act
    ProductGroup actualCreateProductGroupResult =
        productItemsFacadeImpl.createProductGroup(group, new MerchantStore());

    // Assert
    verify(productRelationshipService).addGroup(isA(MerchantStore.class), eq("Code"));
    assertSame(group, actualCreateProductGroupResult);
  }
}
