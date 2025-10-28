package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.HttpResponseException.Builder;
import java.io.IOException;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {RestErrorHandler.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class RestErrorHandlerDiffblueTest {
  @Autowired private RestErrorHandler restErrorHandler;

  /**
   * Test {@link RestErrorHandler#handleServiceException(ConversionRuntimeException)} with {@code
   * ConversionRuntimeException}.
   *
   * <p>Method under test: {@link
   * RestErrorHandler#handleServiceException(ConversionRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ConversionRuntimeException)"
  })
  public void testHandleServiceExceptionWithConversionRuntimeException() {
    // Arrange and Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(
            new ConversionRuntimeException("An error occurred"));

    // Assert
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getMessage());
    assertNull(actualHandleServiceExceptionResult.getErrorCode());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ConversionRuntimeException)} with {@code
   * ConversionRuntimeException}.
   *
   * <p>Method under test: {@link
   * RestErrorHandler#handleServiceException(ConversionRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ConversionRuntimeException)"
  })
  public void testHandleServiceExceptionWithConversionRuntimeException2() {
    // Arrange
    ConversionRuntimeException exception = new ConversionRuntimeException("An error occurred");
    exception.setErrorMessage(null);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    assertNull(actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ConversionRuntimeException)} with {@code
   * ConversionRuntimeException}.
   *
   * <p>Method under test: {@link
   * RestErrorHandler#handleServiceException(ConversionRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ConversionRuntimeException)"
  })
  public void testHandleServiceExceptionWithConversionRuntimeException3() {
    // Arrange
    ConversionRuntimeException exception = mock(ConversionRuntimeException.class);
    when(exception.getErrorCode()).thenReturn("An error occurred");
    when(exception.getErrorMessage()).thenReturn("An error occurred");
    when(exception.getLocalizedMessage()).thenReturn("Localized Message");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    verify(exception).getErrorCode();
    verify(exception, atLeast(1)).getErrorMessage();
    verify(exception).getLocalizedMessage();
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals(
        "An error occurred, Localized Message", actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ConversionRuntimeException)} with {@code
   * ConversionRuntimeException}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link
   * RestErrorHandler#handleServiceException(ConversionRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ConversionRuntimeException)"
  })
  public void testHandleServiceExceptionWithConversionRuntimeException_givenEmptyString() {
    // Arrange
    ConversionRuntimeException exception = mock(ConversionRuntimeException.class);
    when(exception.getErrorCode()).thenReturn("An error occurred");
    when(exception.getErrorMessage()).thenReturn(null);
    when(exception.getLocalizedMessage()).thenReturn("");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    verify(exception).getErrorCode();
    verify(exception, atLeast(1)).getErrorMessage();
    verify(exception).getLocalizedMessage();
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(Exception)} with {@code Exception}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(Exception)"})
  public void testHandleServiceExceptionWithException() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException httpResponseException =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("https://example.org/example")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    IOException exception = new IOException("An error occurred", httpResponseException);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    assertEquals("500", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals(
        "An error occurred, https://example.org/example",
        actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(Exception)} with {@code Exception}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(Exception)"})
  public void testHandleServiceExceptionWithException2() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException httpResponseException =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("https://example.org/example")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    IOException exception = new IOException(null, httpResponseException);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    assertEquals("500", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals("https://example.org/example", actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(Exception)} with {@code Exception}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(Exception)"})
  public void testHandleServiceExceptionWithException3() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException httpResponseException =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage(null)
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    IOException exception = new IOException(null, httpResponseException);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    assertEquals("500", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(Exception)} with {@code Exception}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(Exception)"})
  public void testHandleServiceExceptionWithException4() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException httpResponseException =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    IOException exception = new IOException(null, httpResponseException);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    assertEquals("500", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(Exception)} with {@code Exception}.
   *
   * <ul>
   *   <li>Then return Message is {@code An error occurred}.
   * </ul>
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(Exception)"})
  public void testHandleServiceExceptionWithException_thenReturnMessageIsAnErrorOccurred() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException httpResponseException =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage(null)
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    IOException exception = new IOException("An error occurred", httpResponseException);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    assertEquals("500", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ResourceNotFoundException)} with {@code
   * ResourceNotFoundException}.
   *
   * <p>Method under test: {@link
   * RestErrorHandler#handleServiceException(ResourceNotFoundException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ResourceNotFoundException)"
  })
  public void testHandleServiceExceptionWithResourceNotFoundException() {
    // Arrange and Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(new ResourceNotFoundException("An error occurred"));

    // Assert
    assertEquals("404", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ResourceNotFoundException)} with {@code
   * ResourceNotFoundException}.
   *
   * <p>Method under test: {@link
   * RestErrorHandler#handleServiceException(ResourceNotFoundException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ResourceNotFoundException)"
  })
  public void testHandleServiceExceptionWithResourceNotFoundException2() {
    // Arrange
    ResourceNotFoundException exception = new ResourceNotFoundException("An error occurred");
    exception.setErrorMessage(null);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    assertEquals("404", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ResourceNotFoundException)} with {@code
   * ResourceNotFoundException}.
   *
   * <p>Method under test: {@link
   * RestErrorHandler#handleServiceException(ResourceNotFoundException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ResourceNotFoundException)"
  })
  public void testHandleServiceExceptionWithResourceNotFoundException3() {
    // Arrange
    ResourceNotFoundException exception = mock(ResourceNotFoundException.class);
    when(exception.getErrorCode()).thenReturn("An error occurred");
    when(exception.getErrorMessage()).thenReturn("An error occurred");
    when(exception.getLocalizedMessage()).thenReturn("Localized Message");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    verify(exception).getErrorCode();
    verify(exception, atLeast(1)).getErrorMessage();
    verify(exception).getLocalizedMessage();
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals(
        "An error occurred, Localized Message", actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ResourceNotFoundException)} with {@code
   * ResourceNotFoundException}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link
   * RestErrorHandler#handleServiceException(ResourceNotFoundException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ResourceNotFoundException)"
  })
  public void testHandleServiceExceptionWithResourceNotFoundException_givenEmptyString() {
    // Arrange
    ResourceNotFoundException exception = mock(ResourceNotFoundException.class);
    when(exception.getErrorCode()).thenReturn("An error occurred");
    when(exception.getErrorMessage()).thenReturn(null);
    when(exception.getLocalizedMessage()).thenReturn("");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    verify(exception).getErrorCode();
    verify(exception, atLeast(1)).getErrorMessage();
    verify(exception).getLocalizedMessage();
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)} with {@code
   * ServiceRuntimeException}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ServiceRuntimeException)"
  })
  public void testHandleServiceExceptionWithServiceRuntimeException() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException exception =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("https://example.org/example")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();

    ServiceRuntimeException exception2 =
        new ServiceRuntimeException("An error occurred", exception);
    exception2.setErrorCode("An error occurred");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception2);

    // Assert
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals(
        "An error occurred, https://example.org/example",
        actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)} with {@code
   * ServiceRuntimeException}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ServiceRuntimeException)"
  })
  public void testHandleServiceExceptionWithServiceRuntimeException2() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException exception =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("https://example.org/example")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();

    ServiceRuntimeException exception2 = new ServiceRuntimeException(null, exception);
    exception2.setErrorCode("An error occurred");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception2);

    // Assert
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals("https://example.org/example", actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)} with {@code
   * ServiceRuntimeException}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ServiceRuntimeException)"
  })
  public void testHandleServiceExceptionWithServiceRuntimeException3() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException exception =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();

    ServiceRuntimeException exception2 = new ServiceRuntimeException(null, exception);
    exception2.setErrorCode("An error occurred");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception2);

    // Assert
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)} with {@code
   * ServiceRuntimeException}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ServiceRuntimeException)"
  })
  public void testHandleServiceExceptionWithServiceRuntimeException4() {
    // Arrange
    RestErrorHandler restErrorHandler = new RestErrorHandler();

    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException exception =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage(null)
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();

    ServiceRuntimeException exception2 = new ServiceRuntimeException(null, exception);
    exception2.setErrorMessage("An error occurred");
    exception2.setErrorCode("An error occurred");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception2);

    // Assert
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)} with {@code
   * ServiceRuntimeException}.
   *
   * <ul>
   *   <li>Then return ErrorCode is {@code 500}.
   * </ul>
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ServiceRuntimeException)"
  })
  public void testHandleServiceExceptionWithServiceRuntimeException_thenReturnErrorCodeIs500() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException exception =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage("https://example.org/example")
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();
    ServiceRuntimeException exception2 =
        new ServiceRuntimeException("An error occurred", exception);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception2);

    // Assert
    assertEquals("500", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals(
        "An error occurred, https://example.org/example",
        actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)} with {@code
   * ServiceRuntimeException}.
   *
   * <ul>
   *   <li>Then return Message is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(ServiceRuntimeException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "ErrorEntity RestErrorHandler.handleServiceException(ServiceRuntimeException)"
  })
  public void testHandleServiceExceptionWithServiceRuntimeException_thenReturnMessageIsNull() {
    // Arrange
    Builder builder = new Builder(1, "https://example.org/example", new HttpHeaders());

    Builder setContentResult = builder.setContent("https://example.org/example");
    HttpResponseException exception =
        setContentResult
            .setHeaders(new HttpHeaders())
            .setMessage(null)
            .setStatusCode(1)
            .setStatusMessage("https://example.org/example")
            .build();

    ServiceRuntimeException exception2 = new ServiceRuntimeException(null, exception);
    exception2.setErrorCode("An error occurred");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception2);

    // Assert
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(UnauthorizedException)} with {@code
   * UnauthorizedException}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(UnauthorizedException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(UnauthorizedException)"})
  public void testHandleServiceExceptionWithUnauthorizedException() {
    // Arrange and Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(new UnauthorizedException());

    // Assert
    assertEquals("Not authorized", actualHandleServiceExceptionResult.getMessage());
    assertNull(actualHandleServiceExceptionResult.getErrorCode());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(UnauthorizedException)} with {@code
   * UnauthorizedException}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(UnauthorizedException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(UnauthorizedException)"})
  public void testHandleServiceExceptionWithUnauthorizedException2() {
    // Arrange
    UnauthorizedException exception = mock(UnauthorizedException.class);
    when(exception.getErrorCode()).thenReturn("An error occurred");
    when(exception.getErrorMessage()).thenReturn("An error occurred");
    when(exception.getLocalizedMessage()).thenReturn("Localized Message");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    verify(exception).getErrorCode();
    verify(exception, atLeast(1)).getErrorMessage();
    verify(exception).getLocalizedMessage();
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertEquals(
        "An error occurred, Localized Message", actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(UnauthorizedException)} with {@code
   * UnauthorizedException}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(UnauthorizedException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(UnauthorizedException)"})
  public void testHandleServiceExceptionWithUnauthorizedException_givenEmptyString() {
    // Arrange
    UnauthorizedException exception = mock(UnauthorizedException.class);
    when(exception.getErrorCode()).thenReturn("An error occurred");
    when(exception.getErrorMessage()).thenReturn(null);
    when(exception.getLocalizedMessage()).thenReturn("");

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    verify(exception).getErrorCode();
    verify(exception, atLeast(1)).getErrorMessage();
    verify(exception).getLocalizedMessage();
    assertEquals("An error occurred", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleServiceException(UnauthorizedException)} with {@code
   * UnauthorizedException}.
   *
   * <ul>
   *   <li>Then return ErrorCode is {@code 401}.
   * </ul>
   *
   * <p>Method under test: {@link RestErrorHandler#handleServiceException(UnauthorizedException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleServiceException(UnauthorizedException)"})
  public void testHandleServiceExceptionWithUnauthorizedException_thenReturnErrorCodeIs401() {
    // Arrange
    UnauthorizedException exception = new UnauthorizedException("An error occurred");
    exception.setErrorMessage(null);

    // Act
    ErrorEntity actualHandleServiceExceptionResult =
        restErrorHandler.handleServiceException(exception);

    // Assert
    assertEquals("401", actualHandleServiceExceptionResult.getErrorCode());
    assertNull(actualHandleServiceExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleRestApiException(RestApiException)}.
   *
   * <p>Method under test: {@link RestErrorHandler#handleRestApiException(RestApiException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleRestApiException(RestApiException)"})
  public void testHandleRestApiException() {
    // Arrange
    RestApiException exception = new RestApiException("An error occurred");
    exception.setErrorMessage(null);

    // Act
    ErrorEntity actualHandleRestApiExceptionResult =
        restErrorHandler.handleRestApiException(exception);

    // Assert
    assertNull(actualHandleRestApiExceptionResult.getErrorCode());
    assertNull(actualHandleRestApiExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleRestApiException(RestApiException)}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link RestErrorHandler#handleRestApiException(RestApiException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleRestApiException(RestApiException)"})
  public void testHandleRestApiException_givenEmptyString() {
    // Arrange
    RestApiException exception = mock(RestApiException.class);
    when(exception.getErrorCode()).thenReturn("An error occurred");
    when(exception.getErrorMessage()).thenReturn(null);
    when(exception.getLocalizedMessage()).thenReturn("");

    // Act
    ErrorEntity actualHandleRestApiExceptionResult =
        restErrorHandler.handleRestApiException(exception);

    // Assert
    verify(exception).getErrorCode();
    verify(exception, atLeast(1)).getErrorMessage();
    verify(exception).getLocalizedMessage();
    assertEquals("An error occurred", actualHandleRestApiExceptionResult.getErrorCode());
    assertNull(actualHandleRestApiExceptionResult.getMessage());
  }

  /**
   * Test {@link RestErrorHandler#handleRestApiException(RestApiException)}.
   *
   * <ul>
   *   <li>Then return Message is {@code An error occurred}.
   * </ul>
   *
   * <p>Method under test: {@link RestErrorHandler#handleRestApiException(RestApiException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleRestApiException(RestApiException)"})
  public void testHandleRestApiException_thenReturnMessageIsAnErrorOccurred() {
    // Arrange and Act
    ErrorEntity actualHandleRestApiExceptionResult =
        restErrorHandler.handleRestApiException(new RestApiException("An error occurred"));

    // Assert
    assertEquals("An error occurred", actualHandleRestApiExceptionResult.getMessage());
    assertNull(actualHandleRestApiExceptionResult.getErrorCode());
  }

  /**
   * Test {@link RestErrorHandler#handleRestApiException(RestApiException)}.
   *
   * <ul>
   *   <li>Then return Message is {@code An error occurred, Localized Message}.
   * </ul>
   *
   * <p>Method under test: {@link RestErrorHandler#handleRestApiException(RestApiException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ErrorEntity RestErrorHandler.handleRestApiException(RestApiException)"})
  public void testHandleRestApiException_thenReturnMessageIsAnErrorOccurredLocalizedMessage() {
    // Arrange
    RestApiException exception = mock(RestApiException.class);
    when(exception.getErrorCode()).thenReturn("An error occurred");
    when(exception.getErrorMessage()).thenReturn("An error occurred");
    when(exception.getLocalizedMessage()).thenReturn("Localized Message");

    // Act
    ErrorEntity actualHandleRestApiExceptionResult =
        restErrorHandler.handleRestApiException(exception);

    // Assert
    verify(exception).getErrorCode();
    verify(exception, atLeast(1)).getErrorMessage();
    verify(exception).getLocalizedMessage();
    assertEquals("An error occurred", actualHandleRestApiExceptionResult.getErrorCode());
    assertEquals(
        "An error occurred, Localized Message", actualHandleRestApiExceptionResult.getMessage());
  }
}
