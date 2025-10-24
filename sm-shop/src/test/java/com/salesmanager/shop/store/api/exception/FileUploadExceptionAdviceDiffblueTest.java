package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.io.IOException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {FileUploadExceptionAdvice.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class FileUploadExceptionAdviceDiffblueTest {
  @Autowired private FileUploadExceptionAdvice fileUploadExceptionAdvice;

  /**
   * Test {@link FileUploadExceptionAdvice#handleFileException(Exception)}.
   *
   * <ul>
   *   <li>When {@link Exception#Exception()}.
   *   <li>Then return Message is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link FileUploadExceptionAdvice#handleFileException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity FileUploadExceptionAdvice.handleFileException(Exception)"})
  public void testHandleFileException_whenException_thenReturnMessageIsNull() {
    // Arrange and Act
    ErrorEntity actualHandleFileExceptionResult =
        fileUploadExceptionAdvice.handleFileException(new Exception());

    // Assert
    assertNull(actualHandleFileExceptionResult.getErrorCode());
    assertNull(actualHandleFileExceptionResult.getMessage());
  }

  /**
   * Test {@link FileUploadExceptionAdvice#handleFileException(Exception)}.
   *
   * <ul>
   *   <li>When {@link IOException#IOException(String)} with {@code foo}.
   *   <li>Then return Message is {@code foo}.
   * </ul>
   *
   * <p>Method under test: {@link FileUploadExceptionAdvice#handleFileException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity FileUploadExceptionAdvice.handleFileException(Exception)"})
  public void testHandleFileException_whenIOExceptionWithFoo_thenReturnMessageIsFoo() {
    // Arrange and Act
    ErrorEntity actualHandleFileExceptionResult =
        fileUploadExceptionAdvice.handleFileException(new IOException("foo"));

    // Assert
    assertEquals("foo", actualHandleFileExceptionResult.getMessage());
    assertNull(actualHandleFileExceptionResult.getErrorCode());
  }
}
