package com.salesmanager.core.business.modules.cms.product;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.modules.cms.product.local.CmsImageFileManagerImpl;
import com.salesmanager.core.business.utils.CoreConfiguration;
import com.salesmanager.core.model.catalog.product.Product;
import com.salesmanager.core.model.catalog.product.file.ProductImageSize;
import com.salesmanager.core.model.catalog.product.image.ProductImage;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.content.ImageContentFile;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class ProductFileManagerImplDiffblueTest {
  /**
   * Test {@link ProductFileManagerImpl#addProductImage(ProductImage, ImageContentFile)}.
   *
   * <p>Method under test: {@link ProductFileManagerImpl#addProductImage(ProductImage,
   * ImageContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductFileManagerImpl.addProductImage(ProductImage, ImageContentFile)"})
  public void testAddProductImage() throws ServiceException, UnsupportedEncodingException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();

    ProductImage productImage = mock(ProductImage.class);
    when(productImage.getImage())
        .thenReturn(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));

    ImageContentFile contentImage = mock(ImageContentFile.class);
    when(contentImage.getFile()).thenReturn(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> productFileManagerImpl.addProductImage(productImage, contentImage));
    verify(productImage).getImage();
    verify(contentImage, atLeast(1)).getFile();
  }

  /**
   * Test {@link ProductFileManagerImpl#addProductImage(ProductImage, ImageContentFile)}.
   *
   * <ul>
   *   <li>Given {@code null}.
   *   <li>When {@link ProductImage} {@link ProductImage#getImage()} return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#addProductImage(ProductImage,
   * ImageContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductFileManagerImpl.addProductImage(ProductImage, ImageContentFile)"})
  public void testAddProductImage_givenNull_whenProductImageGetImageReturnNull()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();

    ProductImage productImage = mock(ProductImage.class);
    when(productImage.getImage()).thenReturn(null);

    ImageContentFile contentImage = mock(ImageContentFile.class);
    when(contentImage.getFile()).thenReturn(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> productFileManagerImpl.addProductImage(productImage, contentImage));
    verify(productImage).getImage();
    verify(contentImage, atLeast(1)).getFile();
  }

  /**
   * Test {@link ProductFileManagerImpl#addProductImage(ProductImage, ImageContentFile)}.
   *
   * <ul>
   *   <li>When {@link ImageContentFile} {@link ImageContentFile#getFile()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#addProductImage(ProductImage,
   * ImageContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductFileManagerImpl.addProductImage(ProductImage, ImageContentFile)"})
  public void testAddProductImage_whenImageContentFileGetFileThrowRuntimeException()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();

    ProductImage productImage = mock(ProductImage.class);
    when(productImage.getImage())
        .thenReturn(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));

    ImageContentFile contentImage = mock(ImageContentFile.class);
    when(contentImage.getFile()).thenThrow(new RuntimeException());

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> productFileManagerImpl.addProductImage(productImage, contentImage));
    verify(productImage).getImage();
    verify(contentImage).getFile();
  }

  /**
   * Test {@link ProductFileManagerImpl#addProductImage(ProductImage, ImageContentFile)}.
   *
   * <ul>
   *   <li>When {@link ProductImage} {@link ProductImage#getImage()} throw {@link
   *       RuntimeException#RuntimeException()}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#addProductImage(ProductImage,
   * ImageContentFile)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductFileManagerImpl.addProductImage(ProductImage, ImageContentFile)"})
  public void testAddProductImage_whenProductImageGetImageThrowRuntimeException()
      throws ServiceException, UnsupportedEncodingException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();

    ProductImage productImage = mock(ProductImage.class);
    when(productImage.getImage()).thenThrow(new RuntimeException());

    ImageContentFile contentImage = mock(ImageContentFile.class);
    when(contentImage.getFile()).thenReturn(new ByteArrayInputStream("AXAXAXAX".getBytes("UTF-8")));

    // Act and Assert
    assertThrows(
        ServiceException.class,
        () -> productFileManagerImpl.addProductImage(productImage, contentImage));
    verify(productImage).getImage();
    verify(contentImage, atLeast(1)).getFile();
  }

  /**
   * Test {@link ProductFileManagerImpl#getProductImage(String, String, String, ProductImageSize)}
   * with {@code merchantStoreCode}, {@code productCode}, {@code imageName}, {@code size}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getProductImage(String, String, String,
   * ProductImageSize)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile ProductFileManagerImpl.getProductImage(String, String, String, ProductImageSize)"
  })
  public void testGetProductImageWithMerchantStoreCodeProductCodeImageNameSize_thenReturnNull()
      throws ServiceException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(CmsImageFileManagerImpl.getInstance());

    // Act and Assert
    assertNull(
        productFileManagerImpl.getProductImage(
            "Merchant Store Code", "Product Code", "Image Name", ProductImageSize.LARGE));
  }

  /**
   * Test {@link ProductFileManagerImpl#getProductImage(String, String, String)} with {@code
   * merchantStoreCode}, {@code productCode}, {@code imageName}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getProductImage(String, String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile ProductFileManagerImpl.getProductImage(String, String, String)"
  })
  public void testGetProductImageWithMerchantStoreCodeProductCodeImageName_thenReturnNull()
      throws ServiceException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(CmsImageFileManagerImpl.getInstance());

    // Act and Assert
    assertNull(
        productFileManagerImpl.getProductImage(
            "Merchant Store Code", "Product Code", "Image Name"));
  }

  /**
   * Test {@link ProductFileManagerImpl#getProductImage(String, String, String)} with {@code
   * merchantStoreCode}, {@code productCode}, {@code imageName}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getProductImage(String, String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile ProductFileManagerImpl.getProductImage(String, String, String)"
  })
  public void testGetProductImageWithMerchantStoreCodeProductCodeImageName_thenReturnNull2()
      throws ServiceException {
    // Arrange
    ProductFileManagerImpl getImage = new ProductFileManagerImpl();
    getImage.setGetImage(CmsImageFileManagerImpl.getInstance());

    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(getImage);

    // Act and Assert
    assertNull(
        productFileManagerImpl.getProductImage(
            "Merchant Store Code", "Product Code", "Image Name"));
  }

  /**
   * Test {@link ProductFileManagerImpl#getProductImage(ProductImage)} with {@code productImage}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getProductImage(ProductImage)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile ProductFileManagerImpl.getProductImage(ProductImage)"
  })
  public void testGetProductImageWithProductImage_thenReturnNull() throws ServiceException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(CmsImageFileManagerImpl.getInstance());

    // Act and Assert
    assertNull(productFileManagerImpl.getProductImage(mock(ProductImage.class)));
  }

  /**
   * Test {@link ProductFileManagerImpl#getProductImage(ProductImage)} with {@code productImage}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getProductImage(ProductImage)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.content.OutputContentFile ProductFileManagerImpl.getProductImage(ProductImage)"
  })
  public void testGetProductImageWithProductImage_thenReturnNull2() throws ServiceException {
    // Arrange
    ProductFileManagerImpl getImage = new ProductFileManagerImpl();
    getImage.setGetImage(CmsImageFileManagerImpl.getInstance());

    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(getImage);

    // Act and Assert
    assertNull(productFileManagerImpl.getProductImage(mock(ProductImage.class)));
  }

  /**
   * Test {@link ProductFileManagerImpl#getImages(String, FileContentType)} with {@code
   * merchantStoreCode}, {@code imageContentType}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getImages(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductFileManagerImpl.getImages(String, FileContentType)"})
  public void testGetImagesWithMerchantStoreCodeImageContentType_thenReturnNull()
      throws ServiceException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(CmsImageFileManagerImpl.getInstance());

    // Act and Assert
    assertNull(
        productFileManagerImpl.getImages("Merchant Store Code", FileContentType.STATIC_FILE));
  }

  /**
   * Test {@link ProductFileManagerImpl#getImages(String, FileContentType)} with {@code
   * merchantStoreCode}, {@code imageContentType}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getImages(String, FileContentType)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductFileManagerImpl.getImages(String, FileContentType)"})
  public void testGetImagesWithMerchantStoreCodeImageContentType_thenReturnNull2()
      throws ServiceException {
    // Arrange
    ProductFileManagerImpl getImage = new ProductFileManagerImpl();
    getImage.setGetImage(CmsImageFileManagerImpl.getInstance());

    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(getImage);

    // Act and Assert
    assertNull(
        productFileManagerImpl.getImages("Merchant Store Code", FileContentType.STATIC_FILE));
  }

  /**
   * Test {@link ProductFileManagerImpl#getImages(Product)} with {@code product}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getImages(Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductFileManagerImpl.getImages(Product)"})
  public void testGetImagesWithProduct_thenReturnNull() throws ServiceException {
    // Arrange
    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(CmsImageFileManagerImpl.getInstance());

    // Act and Assert
    assertNull(productFileManagerImpl.getImages(mock(Product.class)));
  }

  /**
   * Test {@link ProductFileManagerImpl#getImages(Product)} with {@code product}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#getImages(Product)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"java.util.List ProductFileManagerImpl.getImages(Product)"})
  public void testGetImagesWithProduct_thenReturnNull2() throws ServiceException {
    // Arrange
    ProductFileManagerImpl getImage = new ProductFileManagerImpl();
    getImage.setGetImage(CmsImageFileManagerImpl.getInstance());

    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setGetImage(getImage);

    // Act and Assert
    assertNull(productFileManagerImpl.getImages(mock(Product.class)));
  }

  /**
   * Test {@link ProductFileManagerImpl#removeImages(String)}.
   *
   * <ul>
   *   <li>Then calls {@link
   *       com.salesmanager.core.business.modules.cms.product.infinispan.CmsImageFileManagerImpl#removeImages(String)}.
   * </ul>
   *
   * <p>Method under test: {@link ProductFileManagerImpl#removeImages(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ProductFileManagerImpl.removeImages(String)"})
  public void testRemoveImages_thenCallsRemoveImages() throws ServiceException {
    // Arrange
    com.salesmanager.core.business.modules.cms.product.infinispan.CmsImageFileManagerImpl
        removeImage =
            mock(
                com.salesmanager.core.business.modules.cms.product.infinispan
                    .CmsImageFileManagerImpl.class);
    doNothing().when(removeImage).removeImages(Mockito.<String>any());

    ProductFileManagerImpl productFileManagerImpl = new ProductFileManagerImpl();
    productFileManagerImpl.setRemoveImage(removeImage);

    // Act
    productFileManagerImpl.removeImages("Merchant Store Code");

    // Assert
    verify(removeImage).removeImages("Merchant Store Code");
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ProductFileManagerImpl}
   *   <li>{@link ProductFileManagerImpl#setConfiguration(CoreConfiguration)}
   *   <li>{@link ProductFileManagerImpl#setGetImage(ProductImageGet)}
   *   <li>{@link ProductFileManagerImpl#setRemoveImage(ProductImageRemove)}
   *   <li>{@link ProductFileManagerImpl#setUploadImage(ProductImagePut)}
   *   <li>{@link ProductFileManagerImpl#getConfiguration()}
   *   <li>{@link ProductFileManagerImpl#getGetImage()}
   *   <li>{@link ProductFileManagerImpl#getRemoveImage()}
   *   <li>{@link ProductFileManagerImpl#getUploadImage()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ProductFileManagerImpl.<init>()",
    "CoreConfiguration ProductFileManagerImpl.getConfiguration()",
    "ProductImageGet ProductFileManagerImpl.getGetImage()",
    "ProductImageRemove ProductFileManagerImpl.getRemoveImage()",
    "ProductImagePut ProductFileManagerImpl.getUploadImage()",
    "void ProductFileManagerImpl.setConfiguration(CoreConfiguration)",
    "void ProductFileManagerImpl.setGetImage(ProductImageGet)",
    "void ProductFileManagerImpl.setRemoveImage(ProductImageRemove)",
    "void ProductFileManagerImpl.setUploadImage(ProductImagePut)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ProductFileManagerImpl actualProductFileManagerImpl = new ProductFileManagerImpl();
    CoreConfiguration configuration = new CoreConfiguration();
    actualProductFileManagerImpl.setConfiguration(configuration);
    ProductFileManagerImpl getImage = new ProductFileManagerImpl();
    actualProductFileManagerImpl.setGetImage(getImage);
    ProductFileManagerImpl removeImage = new ProductFileManagerImpl();
    actualProductFileManagerImpl.setRemoveImage(removeImage);
    ProductImagePut uploadImage = mock(ProductImagePut.class);
    actualProductFileManagerImpl.setUploadImage(uploadImage);
    CoreConfiguration actualConfiguration = actualProductFileManagerImpl.getConfiguration();
    ProductImageGet actualGetImage = actualProductFileManagerImpl.getGetImage();
    ProductImageRemove actualRemoveImage = actualProductFileManagerImpl.getRemoveImage();

    // Assert
    assertTrue(actualGetImage instanceof ProductFileManagerImpl);
    assertTrue(actualRemoveImage instanceof ProductFileManagerImpl);
    assertSame(getImage, actualGetImage);
    assertSame(removeImage, actualRemoveImage);
    assertSame(configuration, actualConfiguration);
    assertSame(uploadImage, actualProductFileManagerImpl.getUploadImage());
  }
}
