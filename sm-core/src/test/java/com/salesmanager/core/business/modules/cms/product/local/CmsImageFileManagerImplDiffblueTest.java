package com.salesmanager.core.business.modules.cms.product.local;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.mock;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.impl.LocalCacheManagerImpl;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.file.ProductImageSize;
import com.salesmanager.core.model.catalog.product.image.ProductImage;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.content.ImageContentFile;
import com.salesmanager.core.model.merchant.MerchantStore;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CmsImageFileManagerImplDiffblueTest {
  /**
   * Test {@link CmsImageFileManagerImpl#getInstance()}.
   *
   * <p>Method under test: {@link CmsImageFileManagerImpl#getInstance()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"CmsImageFileManagerImpl CmsImageFileManagerImpl.getInstance()"})
  public void testGetInstance() {
    // Arrange and Act
    CmsImageFileManagerImpl actualInstance = CmsImageFileManagerImpl.getInstance();

    // Assert
    LocalCacheManagerImpl cacheManager = actualInstance.getCacheManager();
    assertEquals("", cacheManager.getLocation());
    assertEquals("Root Name", cacheManager.getRootName());
    assertEquals("Root Name", actualInstance.getRootName());
  }

  /**
   * Test {@link CmsImageFileManagerImpl#addProductImage(ProductImage, ImageContentFile)}.
   *
   * <p>Method under test: {@link CmsImageFileManagerImpl#addProductImage(ProductImage,
   * ImageContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CmsImageFileManagerImpl.addProductImage(ProductImage, ImageContentFile)"
  })
  public void testAddProductImage() throws ServiceException {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            CmsImageFileManagerImpl.getInstance()
                .addProductImage(mock(ProductImage.class), mock(ImageContentFile.class)));
  }

  /**
   * Test {@link CmsImageFileManagerImpl#getProductImage(ProductImage)} with {@code ProductImage}.
   *
   * <p>Method under test: {@link CmsImageFileManagerImpl#getProductImage(ProductImage)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile CmsImageFileManagerImpl.getProductImage(ProductImage)"
  })
  public void testGetProductImageWithProductImage() throws ServiceException {
    // Arrange, Act and Assert
    assertNull(CmsImageFileManagerImpl.getInstance().getProductImage(mock(ProductImage.class)));
  }

  /**
   * Test {@link CmsImageFileManagerImpl#getProductImage(String, String, String)} with {@code
   * String}, {@code String}, {@code String}.
   *
   * <p>Method under test: {@link CmsImageFileManagerImpl#getProductImage(String, String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile CmsImageFileManagerImpl.getProductImage(String, String, String)"
  })
  public void testGetProductImageWithStringStringString() throws ServiceException {
    // Arrange, Act and Assert
    assertNull(
        CmsImageFileManagerImpl.getInstance()
            .getProductImage("Merchant Store Code", "Product Code", "Image Name"));
  }

  /**
   * Test {@link CmsImageFileManagerImpl#getProductImage(String, String, String, ProductImageSize)}
   * with {@code String}, {@code String}, {@code String}, {@code ProductImageSize}.
   *
   * <p>Method under test: {@link CmsImageFileManagerImpl#getProductImage(String, String, String,
   * ProductImageSize)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile CmsImageFileManagerImpl.getProductImage(String, String, String, ProductImageSize)"
  })
  public void testGetProductImageWithStringStringStringProductImageSize() throws ServiceException {
    // Arrange, Act and Assert
    assertNull(
        CmsImageFileManagerImpl.getInstance()
            .getProductImage(
                "Merchant Store Code", "Product Code", "Image Name", ProductImageSize.LARGE));
  }

  /**
   * Test {@link CmsImageFileManagerImpl#getImages(String, FileContentType)} with {@code
   * merchantStoreCode}, {@code imageContentType}.
   *
   * <p>Method under test: {@link CmsImageFileManagerImpl#getImages(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List CmsImageFileManagerImpl.getImages(String, FileContentType)"})
  public void testGetImagesWithMerchantStoreCodeImageContentType() throws ServiceException {
    // Arrange, Act and Assert
    assertNull(
        CmsImageFileManagerImpl.getInstance()
            .getImages("Merchant Store Code", FileContentType.STATIC_FILE));
  }

  /**
   * Test {@link CmsImageFileManagerImpl#getImages(Product)} with {@code product}.
   *
   * <p>Method under test: {@link CmsImageFileManagerImpl#getImages(Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List CmsImageFileManagerImpl.getImages(Product)"})
  public void testGetImagesWithProduct() throws ServiceException {
    // Arrange, Act and Assert
    assertNull(CmsImageFileManagerImpl.getInstance().getImages(mock(Product.class)));
  }

  /**
   * Test {@link CmsImageFileManagerImpl#getImages(MerchantStore, FileContentType)} with {@code
   * store}, {@code imageContentType}.
   *
   * <p>Method under test: {@link CmsImageFileManagerImpl#getImages(MerchantStore, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.util.List CmsImageFileManagerImpl.getImages(MerchantStore, FileContentType)"
  })
  public void testGetImagesWithStoreImageContentType() throws ServiceException {
    // Arrange, Act and Assert
    assertNull(
        CmsImageFileManagerImpl.getInstance()
            .getImages(mock(MerchantStore.class), FileContentType.STATIC_FILE));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link CmsImageFileManagerImpl#setCacheManager(LocalCacheManagerImpl)}
   *   <li>{@link CmsImageFileManagerImpl#setRootName(String)}
   *   <li>{@link CmsImageFileManagerImpl#getCacheManager()}
   *   <li>{@link CmsImageFileManagerImpl#getRootName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "LocalCacheManagerImpl CmsImageFileManagerImpl.getCacheManager()",
    "String CmsImageFileManagerImpl.getRootName()",
    "void CmsImageFileManagerImpl.setCacheManager(LocalCacheManagerImpl)",
    "void CmsImageFileManagerImpl.setRootName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    CmsImageFileManagerImpl instance = CmsImageFileManagerImpl.getInstance();
    LocalCacheManagerImpl cacheManager = new LocalCacheManagerImpl("Root Name");

    // Act
    instance.setCacheManager(cacheManager);
    instance.setRootName("Root Name");
    LocalCacheManagerImpl actualCacheManager = instance.getCacheManager();

    // Assert
    assertEquals("Root Name", instance.getRootName());
    assertSame(cacheManager, actualCacheManager);
  }
}
