package com.salesmanager.shop.controller;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.services.catalog.product.image.ProductImageService;
import com.salesmanager.core.business.services.content.ContentService;
import com.salesmanager.core.model.catalog.product.file.ProductImageSize;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.content.OutputContentFile;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import java.io.ByteArrayOutputStream;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      ImagesController.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class ImagesControllerDiffblueTest {
  @MockBean private ContentService contentService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private ImagesController imagesController;

  @MockBean private ProductImageService productImageService;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ImagesController#printImage(String, String, String, String)} with {@code
   * storeCode}, {@code imageType}, {@code imageName}, {@code extension}.
   *
   * <p>Method under test: {@link ImagesController#printImage(String, String, String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"byte[] ImagesController.printImage(String, String, String, String)"})
  public void testPrintImageWithStoreCodeImageTypeImageNameExtension() throws Exception {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("Mime Type");
    when(contentService.getContentFile(
            Mockito.<String>any(), Mockito.<FileContentType>any(), Mockito.<String>any()))
        .thenReturn(outputContentFile);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/static/files/{storeCode}/{imageType}/{imageName}.{extension}",
            "Store Code",
            "Image Type",
            "Image Name",
            "Extension");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(imagesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/octet-stream"))
        .andExpect(MockMvcResultMatchers.content().string(""));
  }

  /**
   * Test {@link ImagesController#printImage(String, String, String, String, HttpServletRequest)}
   * with {@code storeCode}, {@code productCode}, {@code imageName}, {@code extension}, {@code
   * request}.
   *
   * <p>Method under test: {@link ImagesController#printImage(String, String, String, String,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "byte[] ImagesController.printImage(String, String, String, String, HttpServletRequest)"
  })
  public void testPrintImageWithStoreCodeProductCodeImageNameExtensionRequest() throws Exception {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("Mime Type");
    when(productImageService.getProductImage(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<ProductImageSize>any()))
        .thenReturn(outputContentFile);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/static/products/{storeCode}/{productCode}/{imageName}.{extension}",
            "Store Code",
            "Product Code",
            "Image Name",
            "Extension");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(imagesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("image/gif"))
        .andExpect(MockMvcResultMatchers.content().string(""));
  }

  /**
   * Test {@link ImagesController#printImage(String, String, String, String, HttpServletRequest)}
   * with {@code storeCode}, {@code productCode}, {@code imageName}, {@code extension}, {@code
   * request}.
   *
   * <p>Method under test: {@link ImagesController#printImage(String, String, String, String,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "byte[] ImagesController.printImage(String, String, String, String, HttpServletRequest)"
  })
  public void testPrintImageWithStoreCodeProductCodeImageNameExtensionRequest2() throws Exception {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("Mime Type");
    when(productImageService.getProductImage(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<ProductImageSize>any()))
        .thenReturn(outputContentFile);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/static/products/{storeCode}/{productCode}/{imageName}.{extension}",
            "Store Code",
            "Product Code",
            "Image Name",
            "Extension");
    requestBuilder.accept("https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(imagesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(406));
  }

  /**
   * Test {@link ImagesController#printImage(String, String, String, String, HttpServletRequest)}
   * with {@code storeCode}, {@code productCode}, {@code imageName}, {@code extension}, {@code
   * request}.
   *
   * <p>Method under test: {@link ImagesController#printImage(String, String, String, String,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "byte[] ImagesController.printImage(String, String, String, String, HttpServletRequest)"
  })
  public void testPrintImageWithStoreCodeProductCodeImageNameExtensionRequest3() throws Exception {
    // Arrange
    when(productImageService.getProductImage(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<ProductImageSize>any()))
        .thenThrow(new ServiceException(1));
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/static/products/{storeCode}/{productCode}/{imageName}.{extension}",
            "Store Code",
            "Product Code",
            "Image Name",
            "Extension");
    requestBuilder.accept("https://example.org/example");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(imagesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().is(406));
  }

  /**
   * Test {@link ImagesController#printImage(String, String, String, String, String,
   * HttpServletRequest)} with {@code storeCode}, {@code productCode}, {@code imageSize}, {@code
   * imageName}, {@code extension}, {@code request}.
   *
   * <p>Method under test: {@link ImagesController#printImage(String, String, String, String,
   * String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "byte[] ImagesController.printImage(String, String, String, String, String, HttpServletRequest)"
  })
  public void testPrintImageWithStoreCodeProductCodeImageSizeImageNameExtensionRequest()
      throws Exception {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("Mime Type");
    when(productImageService.getProductImage(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<ProductImageSize>any()))
        .thenReturn(outputContentFile);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/static/products/{storeCode}/{productCode}/{imageSize}/{imageName}.{extension}",
            "Store Code",
            "Product Code",
            "Image Size",
            "Image Name",
            "Extension");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(imagesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("image/gif"))
        .andExpect(MockMvcResultMatchers.content().string(""));
  }

  /**
   * Test {@link ImagesController#printImage(String, String, String, String, String,
   * HttpServletRequest)} with {@code storeCode}, {@code productCode}, {@code imageSize}, {@code
   * imageName}, {@code extension}, {@code request}.
   *
   * <p>Method under test: {@link ImagesController#printImage(String, String, String, String,
   * String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "byte[] ImagesController.printImage(String, String, String, String, String, HttpServletRequest)"
  })
  public void testPrintImageWithStoreCodeProductCodeImageSizeImageNameExtensionRequest2()
      throws Exception {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("Mime Type");
    when(productImageService.getProductImage(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<ProductImageSize>any()))
        .thenReturn(outputContentFile);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/static/products/{storeCode}/{productCode}/{imageSize}/{imageName}.{extension}",
            "",
            "Product Code",
            "Image Size",
            "Image Name",
            "Extension");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(imagesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("image/gif"))
        .andExpect(MockMvcResultMatchers.content().string(""));
  }

  /**
   * Test {@link ImagesController#printImage(String, String, String, String, String)} with {@code
   * storeCode}, {@code productCode}, {@code imageType}, {@code imageName}, {@code extension}.
   *
   * <p>Method under test: {@link ImagesController#printImage(String, String, String, String,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"byte[] ImagesController.printImage(String, String, String, String, String)"})
  public void testPrintImageWithStoreCodeProductCodeImageTypeImageNameExtension() throws Exception {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("Mime Type");
    when(productImageService.getProductImage(
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<String>any(),
            Mockito.<ProductImageSize>any()))
        .thenReturn(outputContentFile);
    MockHttpServletRequestBuilder requestBuilder =
        MockMvcRequestBuilders.get(
            "/static/{storeCode}/{imageType}/{productCode}/{imageName}.{extension}",
            "Store Code",
            "Image Type",
            "Product Code",
            "Image Name",
            "Extension");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(imagesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/octet-stream"))
        .andExpect(MockMvcResultMatchers.content().string(""));
  }
}
