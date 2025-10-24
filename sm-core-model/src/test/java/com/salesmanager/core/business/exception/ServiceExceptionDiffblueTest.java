package com.salesmanager.core.business.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ServiceExceptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>Then return Message is {@code null}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ServiceException#ServiceException()}
   *   <li>{@link ServiceException#setExceptionType(int)}
   *   <li>{@link ServiceException#setMessageCode(String)}
   *   <li>{@link ServiceException#getExceptionType()}
   *   <li>{@link ServiceException#getMessageCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ServiceException.<init>()",
    "void ServiceException.<init>(int)",
    "void ServiceException.<init>(int, String)",
    "void ServiceException.<init>(int, String, String)",
    "void ServiceException.<init>(String)",
    "void ServiceException.<init>(String, Throwable)",
    "int ServiceException.getExceptionType()",
    "String ServiceException.getMessageCode()",
    "void ServiceException.setExceptionType(int)",
    "void ServiceException.setMessageCode(String)"
  })
  public void testGettersAndSetters_thenReturnMessageIsNull() {
    // Arrange and Act
    ServiceException actualServiceException = new ServiceException();
    actualServiceException.setExceptionType(1);
    actualServiceException.setMessageCode("An error occurred");
    int actualExceptionType = actualServiceException.getExceptionType();

    // Assert
    assertEquals("An error occurred", actualServiceException.getMessageCode());
    assertNull(actualServiceException.getMessage());
    assertNull(actualServiceException.getCause());
    assertEquals(0, actualServiceException.getSuppressed().length);
    assertEquals(1, actualExceptionType);
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When {@code An error occurred}.
   *   <li>Then return Message is {@code null}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ServiceException#ServiceException(String)}
   *   <li>{@link ServiceException#setExceptionType(int)}
   *   <li>{@link ServiceException#setMessageCode(String)}
   *   <li>{@link ServiceException#getExceptionType()}
   *   <li>{@link ServiceException#getMessageCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ServiceException.<init>()",
    "void ServiceException.<init>(int)",
    "void ServiceException.<init>(int, String)",
    "void ServiceException.<init>(int, String, String)",
    "void ServiceException.<init>(String)",
    "void ServiceException.<init>(String, Throwable)",
    "int ServiceException.getExceptionType()",
    "String ServiceException.getMessageCode()",
    "void ServiceException.setExceptionType(int)",
    "void ServiceException.setMessageCode(String)"
  })
  public void testGettersAndSetters_whenAnErrorOccurred_thenReturnMessageIsNull() {
    // Arrange and Act
    ServiceException actualServiceException = new ServiceException("An error occurred");
    actualServiceException.setExceptionType(1);
    actualServiceException.setMessageCode("An error occurred");
    int actualExceptionType = actualServiceException.getExceptionType();

    // Assert
    assertEquals("An error occurred", actualServiceException.getMessageCode());
    assertNull(actualServiceException.getMessage());
    assertNull(actualServiceException.getCause());
    assertEquals(0, actualServiceException.getSuppressed().length);
    assertEquals(1, actualExceptionType);
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then return Message is {@code An error occurred}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ServiceException#ServiceException(int, String)}
   *   <li>{@link ServiceException#setExceptionType(int)}
   *   <li>{@link ServiceException#setMessageCode(String)}
   *   <li>{@link ServiceException#getExceptionType()}
   *   <li>{@link ServiceException#getMessageCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ServiceException.<init>()",
    "void ServiceException.<init>(int)",
    "void ServiceException.<init>(int, String)",
    "void ServiceException.<init>(int, String, String)",
    "void ServiceException.<init>(String)",
    "void ServiceException.<init>(String, Throwable)",
    "int ServiceException.getExceptionType()",
    "String ServiceException.getMessageCode()",
    "void ServiceException.setExceptionType(int)",
    "void ServiceException.setMessageCode(String)"
  })
  public void testGettersAndSetters_whenOne_thenReturnMessageIsAnErrorOccurred() {
    // Arrange and Act
    ServiceException actualServiceException = new ServiceException(1, "An error occurred");
    actualServiceException.setExceptionType(1);
    actualServiceException.setMessageCode("An error occurred");
    int actualExceptionType = actualServiceException.getExceptionType();

    // Assert
    assertEquals("An error occurred", actualServiceException.getMessageCode());
    assertEquals("An error occurred", actualServiceException.getMessage());
    assertNull(actualServiceException.getCause());
    assertEquals(0, actualServiceException.getSuppressed().length);
    assertEquals(1, actualExceptionType);
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then return Message is {@code An error occurred}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ServiceException#ServiceException(int, String, String)}
   *   <li>{@link ServiceException#setExceptionType(int)}
   *   <li>{@link ServiceException#setMessageCode(String)}
   *   <li>{@link ServiceException#getExceptionType()}
   *   <li>{@link ServiceException#getMessageCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ServiceException.<init>()",
    "void ServiceException.<init>(int)",
    "void ServiceException.<init>(int, String)",
    "void ServiceException.<init>(int, String, String)",
    "void ServiceException.<init>(String)",
    "void ServiceException.<init>(String, Throwable)",
    "int ServiceException.getExceptionType()",
    "String ServiceException.getMessageCode()",
    "void ServiceException.setExceptionType(int)",
    "void ServiceException.setMessageCode(String)"
  })
  public void testGettersAndSetters_whenOne_thenReturnMessageIsAnErrorOccurred2() {
    // Arrange and Act
    ServiceException actualServiceException =
        new ServiceException(1, "An error occurred", "An error occurred");
    actualServiceException.setExceptionType(1);
    actualServiceException.setMessageCode("An error occurred");
    int actualExceptionType = actualServiceException.getExceptionType();

    // Assert
    assertEquals("An error occurred", actualServiceException.getMessageCode());
    assertEquals("An error occurred", actualServiceException.getMessage());
    assertNull(actualServiceException.getCause());
    assertEquals(0, actualServiceException.getSuppressed().length);
    assertEquals(1, actualExceptionType);
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then return Message is {@code null}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ServiceException#ServiceException(int)}
   *   <li>{@link ServiceException#setExceptionType(int)}
   *   <li>{@link ServiceException#setMessageCode(String)}
   *   <li>{@link ServiceException#getExceptionType()}
   *   <li>{@link ServiceException#getMessageCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ServiceException.<init>()",
    "void ServiceException.<init>(int)",
    "void ServiceException.<init>(int, String)",
    "void ServiceException.<init>(int, String, String)",
    "void ServiceException.<init>(String)",
    "void ServiceException.<init>(String, Throwable)",
    "int ServiceException.getExceptionType()",
    "String ServiceException.getMessageCode()",
    "void ServiceException.setExceptionType(int)",
    "void ServiceException.setMessageCode(String)"
  })
  public void testGettersAndSetters_whenOne_thenReturnMessageIsNull() {
    // Arrange and Act
    ServiceException actualServiceException = new ServiceException(1);
    actualServiceException.setExceptionType(1);
    actualServiceException.setMessageCode("An error occurred");
    int actualExceptionType = actualServiceException.getExceptionType();

    // Assert
    assertEquals("An error occurred", actualServiceException.getMessageCode());
    assertNull(actualServiceException.getMessage());
    assertNull(actualServiceException.getCause());
    assertEquals(0, actualServiceException.getSuppressed().length);
    assertEquals(1, actualExceptionType);
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When {@link Throwable#Throwable()}.
   *   <li>Then return Cause is {@link Throwable#Throwable()}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ServiceException#ServiceException(String, Throwable)}
   *   <li>{@link ServiceException#setExceptionType(int)}
   *   <li>{@link ServiceException#setMessageCode(String)}
   *   <li>{@link ServiceException#getExceptionType()}
   *   <li>{@link ServiceException#getMessageCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ServiceException.<init>()",
    "void ServiceException.<init>(int)",
    "void ServiceException.<init>(int, String)",
    "void ServiceException.<init>(int, String, String)",
    "void ServiceException.<init>(String)",
    "void ServiceException.<init>(String, Throwable)",
    "int ServiceException.getExceptionType()",
    "String ServiceException.getMessageCode()",
    "void ServiceException.setExceptionType(int)",
    "void ServiceException.setMessageCode(String)"
  })
  public void testGettersAndSetters_whenThrowable_thenReturnCauseIsThrowable() {
    // Arrange
    Throwable cause = new Throwable();

    // Act
    ServiceException actualServiceException = new ServiceException("An error occurred", cause);
    actualServiceException.setExceptionType(1);
    actualServiceException.setMessageCode("An error occurred");
    int actualExceptionType = actualServiceException.getExceptionType();

    // Assert
    assertEquals("An error occurred", actualServiceException.getMessageCode());
    assertEquals("An error occurred", actualServiceException.getMessage());
    assertEquals(0, actualServiceException.getSuppressed().length);
    assertEquals(1, actualExceptionType);
    assertSame(cause, actualServiceException.getCause());
  }

  /**
   * Test {@link ServiceException#ServiceException(Throwable)}.
   *
   * <p>Method under test: {@link ServiceException#ServiceException(Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ServiceException.<init>(Throwable)"})
  public void testNewServiceException() {
    // Arrange
    Throwable cause = new Throwable();

    // Act
    ServiceException actualServiceException = new ServiceException(cause);

    // Assert
    assertNull(actualServiceException.getMessageCode());
    assertNull(actualServiceException.getLocalizedMessage());
    assertNull(actualServiceException.getMessage());
    assertEquals(0, actualServiceException.getExceptionType());
    assertEquals(0, actualServiceException.getSuppressed().length);
    assertSame(cause, actualServiceException.getCause());
  }
}
