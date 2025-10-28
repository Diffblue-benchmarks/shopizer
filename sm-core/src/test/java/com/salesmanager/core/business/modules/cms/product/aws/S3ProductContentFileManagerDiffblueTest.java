package com.salesmanager.core.business.modules.cms.product.aws;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.impl.CMSManager;
import com.salesmanager.core.business.modules.cms.impl.GCPCacheManagerImpl;
import com.salesmanager.core.business.modules.cms.impl.LocalCacheManagerImpl;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.file.ProductImageSize;
import com.salesmanager.core.model.catalog.product.image.ProductImage;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class S3ProductContentFileManagerDiffblueTest {
  /**
   * Test {@link S3ProductContentFileManager#getImages(Product)} with {@code product}.
   *
   * <p>Method under test: {@link S3ProductContentFileManager#getImages(Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List S3ProductContentFileManager.getImages(Product)"})
  public void testGetImagesWithProduct() throws ServiceException {
    // Arrange, Act and Assert
    assertNull(S3ProductContentFileManager.getInstance().getImages(mock(Product.class)));
  }

  /**
   * Test {@link S3ProductContentFileManager#removeProductImage(ProductImage)}.
   *
   * <p>Method under test: {@link S3ProductContentFileManager#removeProductImage(ProductImage)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void S3ProductContentFileManager.removeProductImage(ProductImage)"})
  public void testRemoveProductImage() throws ServiceException {
    // Arrange
    S3ProductContentFileManager instance = S3ProductContentFileManager.getInstance();
    instance.setCmsManager(new LocalCacheManagerImpl("U.s3.amazonaws.com"));

    ProductImage productImage = mock(ProductImage.class);
    when(productImage.getProduct()).thenThrow(new AmazonS3Exception("An error occurred"));

    // Act and Assert
    assertThrows(ServiceException.class, () -> instance.removeProductImage(productImage));
    verify(productImage).getProduct();
  }

  /**
   * Test {@link S3ProductContentFileManager#removeProductImage(ProductImage)}.
   *
   * <ul>
   *   <li>Given Instance CmsManager is {@link GCPCacheManagerImpl} (default constructor).
   * </ul>
   *
   * <p>Method under test: {@link S3ProductContentFileManager#removeProductImage(ProductImage)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void S3ProductContentFileManager.removeProductImage(ProductImage)"})
  public void testRemoveProductImage_givenInstanceCmsManagerIsGCPCacheManagerImpl()
      throws ServiceException {
    // Arrange
    S3ProductContentFileManager instance = S3ProductContentFileManager.getInstance();
    instance.setCmsManager(new GCPCacheManagerImpl());

    ProductImage productImage = mock(ProductImage.class);
    when(productImage.getProduct()).thenThrow(new AmazonS3Exception("An error occurred"));

    // Act and Assert
    assertThrows(ServiceException.class, () -> instance.removeProductImage(productImage));
    verify(productImage).getProduct();
  }

  /**
   * Test {@link S3ProductContentFileManager#removeProductImage(ProductImage)}.
   *
   * <ul>
   *   <li>Given Instance.
   *   <li>When {@link ProductImage}.
   *   <li>Then throw {@link ServiceException}.
   * </ul>
   *
   * <p>Method under test: {@link S3ProductContentFileManager#removeProductImage(ProductImage)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void S3ProductContentFileManager.removeProductImage(ProductImage)"})
  public void testRemoveProductImage_givenInstance_whenProductImage_thenThrowServiceException()
      throws ServiceException {
    // Arrange, Act and Assert
    assertThrows(
        ServiceException.class,
        () ->
            S3ProductContentFileManager.getInstance().removeProductImage(mock(ProductImage.class)));
  }

  /**
   * Test {@link S3ProductContentFileManager#getProductImage(String, String, String)} with {@code
   * merchantStoreCode}, {@code productCode}, {@code imageName}.
   *
   * <p>Method under test: {@link S3ProductContentFileManager#getProductImage(String, String,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile S3ProductContentFileManager.getProductImage(String, String, String)"
  })
  public void testGetProductImageWithMerchantStoreCodeProductCodeImageName()
      throws ServiceException {
    // Arrange, Act and Assert
    assertNull(
        S3ProductContentFileManager.getInstance()
            .getProductImage("Merchant Store Code", "Product Code", "Image Name"));
  }

  /**
   * Test {@link S3ProductContentFileManager#getProductImage(String, String, String,
   * ProductImageSize)} with {@code merchantStoreCode}, {@code productCode}, {@code imageName},
   * {@code size}.
   *
   * <p>Method under test: {@link S3ProductContentFileManager#getProductImage(String, String,
   * String, ProductImageSize)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile S3ProductContentFileManager.getProductImage(String, String, String, ProductImageSize)"
  })
  public void testGetProductImageWithMerchantStoreCodeProductCodeImageNameSize()
      throws ServiceException {
    // Arrange, Act and Assert
    assertNull(
        S3ProductContentFileManager.getInstance()
            .getProductImage(
                "Merchant Store Code", "Product Code", "Image Name", ProductImageSize.LARGE));
  }

  /**
   * Test {@link S3ProductContentFileManager#getProductImage(ProductImage)} with {@code
   * productImage}.
   *
   * <p>Method under test: {@link S3ProductContentFileManager#getProductImage(ProductImage)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile S3ProductContentFileManager.getProductImage(ProductImage)"
  })
  public void testGetProductImageWithProductImage() throws ServiceException {
    // Arrange, Act and Assert
    assertNull(S3ProductContentFileManager.getInstance().getProductImage(mock(ProductImage.class)));
  }

  /**
   * Test {@link S3ProductContentFileManager#getName(String)}.
   *
   * <ul>
   *   <li>When {@code foo.txt}.
   *   <li>Then return {@code foo.txt}.
   * </ul>
   *
   * <p>Method under test: {@link S3ProductContentFileManager#getName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String S3ProductContentFileManager.getName(String)"})
  public void testGetName_whenFooTxt_thenReturnFooTxt() {
    // Arrange, Act and Assert
    assertEquals("foo.txt", S3ProductContentFileManager.getName("foo.txt"));
  }

  /**
   * Test {@link S3ProductContentFileManager#getName(String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link S3ProductContentFileManager#getName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String S3ProductContentFileManager.getName(String)"})
  public void testGetName_whenNull_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(S3ProductContentFileManager.getName(null));
  }

  /**
   * Test {@link S3ProductContentFileManager#indexOfLastSeparator(String)}.
   *
   * <ul>
   *   <li>When {@code foo.txt}.
   * </ul>
   *
   * <p>Method under test: {@link S3ProductContentFileManager#indexOfLastSeparator(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int S3ProductContentFileManager.indexOfLastSeparator(String)"})
  public void testIndexOfLastSeparator_whenFooTxt() {
    // Arrange, Act and Assert
    assertEquals(-1, S3ProductContentFileManager.indexOfLastSeparator("foo.txt"));
  }

  /**
   * Test {@link S3ProductContentFileManager#indexOfLastSeparator(String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link S3ProductContentFileManager#indexOfLastSeparator(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int S3ProductContentFileManager.indexOfLastSeparator(String)"})
  public void testIndexOfLastSeparator_whenNull() {
    // Arrange, Act and Assert
    assertEquals(-1, S3ProductContentFileManager.indexOfLastSeparator(null));
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link S3ProductContentFileManager}
   *   <li>{@link S3ProductContentFileManager#setCmsManager(CMSManager)}
   *   <li>{@link S3ProductContentFileManager#getCmsManager()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void S3ProductContentFileManager.<init>()",
    "CMSManager S3ProductContentFileManager.getCmsManager()",
    "void S3ProductContentFileManager.setCmsManager(CMSManager)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    S3ProductContentFileManager actualS3ProductContentFileManager =
        new S3ProductContentFileManager();
    GCPCacheManagerImpl cmsManager = new GCPCacheManagerImpl();
    actualS3ProductContentFileManager.setCmsManager(cmsManager);

    // Assert
    assertSame(cmsManager, actualS3ProductContentFileManager.getCmsManager());
  }
}
