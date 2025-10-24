package com.salesmanager.shop.controller;

import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.content.ContentService;
import com.salesmanager.core.model.content.FileContentType;
import com.salesmanager.core.model.content.OutputContentFile;
import com.salesmanager.shop.store.api.exception.FileUploadExceptionAdvice;
import com.salesmanager.shop.store.api.exception.RestErrorHandler;
import com.salesmanager.shop.store.controller.error.ShopErrorController;
import java.io.ByteArrayOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.FormLoginRequestBuilder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.result.StatusResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

@ContextConfiguration(
    classes = {
      FilesController.class,
      FileUploadExceptionAdvice.class,
      RestErrorHandler.class,
      ShopErrorController.class
    })
@RunWith(SpringJUnit4ClassRunner.class)
public class FilesControllerDiffblueTest {
  @MockBean private ContentService contentService;

  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  @Autowired private FilesController filesController;

  @Autowired private RestErrorHandler restErrorHandler;

  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link FilesController#downloadFile(String, String, String, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Given {@code /static/files/{storeCode}/{fileName}.{extension}}.
   *   <li>Then status {@link StatusResultMatchers#isNotFound()}.
   * </ul>
   *
   * <p>Method under test: {@link FilesController#downloadFile(String, String, String,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "byte[] FilesController.downloadFile(String, String, String, HttpServletRequest, HttpServletResponse)"
  })
  public void testDownloadFile_givenStaticFilesStoreCodeFileNameExtension_thenStatusIsNotFound()
      throws Exception {
    // Arrange
    OutputContentFile outputContentFile = new OutputContentFile();
    outputContentFile.setFile(new ByteArrayOutputStream());
    outputContentFile.setFileContentType(FileContentType.STATIC_FILE);
    outputContentFile.setFileName("foo.txt");
    outputContentFile.setMimeType("Mime Type");
    when(contentService.getContentFile(
            Mockito.<String>any(), Mockito.<FileContentType>any(), Mockito.<String>any()))
        .thenReturn(outputContentFile);
    FormLoginRequestBuilder requestBuilder = SecurityMockMvcRequestBuilders.formLogin();

    // Act and Assert
    MockMvcBuilders.standaloneSetup(filesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isNotFound());
  }

  /**
   * Test {@link FilesController#downloadFile(String, String, String, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <ul>
   *   <li>Then status {@link StatusResultMatchers#isOk()}.
   * </ul>
   *
   * <p>Method under test: {@link FilesController#downloadFile(String, String, String,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "byte[] FilesController.downloadFile(String, String, String, HttpServletRequest, HttpServletResponse)"
  })
  public void testDownloadFile_thenStatusIsOk() throws Exception {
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
            "/static/files/{storeCode}/{fileName}.{extension}",
            "Store Code",
            "foo.txt",
            "Extension");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(filesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/octet-stream"))
        .andExpect(MockMvcResultMatchers.content().string(""));
  }

  /**
   * Test {@link FilesController#downloadProduct(String, String, String, HttpServletRequest,
   * HttpServletResponse)}.
   *
   * <p>Method under test: {@link FilesController#downloadProduct(String, String, String,
   * HttpServletRequest, HttpServletResponse)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "byte[] FilesController.downloadProduct(String, String, String, HttpServletRequest, HttpServletResponse)"
  })
  public void testDownloadProduct() throws Exception {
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
            "/admin/files/downloads/{storeCode}/{fileName}.{extension}",
            "Store Code",
            "foo.txt",
            "Extension");

    // Act and Assert
    MockMvcBuilders.standaloneSetup(filesController)
        .setControllerAdvice(fileUploadExceptionAdvice, restErrorHandler, shopErrorController)
        .build()
        .perform(requestBuilder)
        .andExpect(MockMvcResultMatchers.status().isOk())
        .andExpect(MockMvcResultMatchers.content().contentType("application/octet-stream"))
        .andExpect(MockMvcResultMatchers.content().string(""));
  }
}
