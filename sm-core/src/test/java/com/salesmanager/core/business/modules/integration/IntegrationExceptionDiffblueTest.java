package com.salesmanager.core.business.modules.integration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class IntegrationExceptionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When {@code An error occurred}.
   *   <li>Then return MessageCode is {@code An error occurred}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link IntegrationException#IntegrationException(String)}
   *   <li>{@link IntegrationException#setErrorCode(int)}
   *   <li>{@link IntegrationException#setErrorFields(List)}
   *   <li>{@link IntegrationException#getErrorCode()}
   *   <li>{@link IntegrationException#getErrorFields()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IntegrationException.<init>(int)",
    "void IntegrationException.<init>(int, String)",
    "void IntegrationException.<init>(String)",
    "void IntegrationException.<init>(String, Exception)",
    "int IntegrationException.getErrorCode()",
    "List IntegrationException.getErrorFields()",
    "void IntegrationException.setErrorCode(int)",
    "void IntegrationException.setErrorFields(List)"
  })
  public void testGettersAndSetters_whenAnErrorOccurred_thenReturnMessageCodeIsAnErrorOccurred() {
    // Arrange and Act
    IntegrationException actualIntegrationException = new IntegrationException("An error occurred");
    actualIntegrationException.setErrorCode(-1);
    ArrayList<String> errorFields = new ArrayList<>();
    actualIntegrationException.setErrorFields(errorFields);
    int actualErrorCode = actualIntegrationException.getErrorCode();
    List<String> actualErrorFields = actualIntegrationException.getErrorFields();

    // Assert
    assertEquals("An error occurred", actualIntegrationException.getMessageCode());
    assertNull(actualIntegrationException.getMessage());
    assertNull(actualIntegrationException.getCause());
    assertEquals(-1, actualErrorCode);
    assertEquals(0, actualIntegrationException.getExceptionType());
    assertEquals(0, actualIntegrationException.getSuppressed().length);
    assertTrue(actualErrorFields.isEmpty());
    assertSame(errorFields, actualErrorFields);
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When {@link Exception#Exception()}.
   *   <li>Then return Message is {@code An error occurred}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link IntegrationException#IntegrationException(String, Exception)}
   *   <li>{@link IntegrationException#setErrorCode(int)}
   *   <li>{@link IntegrationException#setErrorFields(List)}
   *   <li>{@link IntegrationException#getErrorCode()}
   *   <li>{@link IntegrationException#getErrorFields()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IntegrationException.<init>(int)",
    "void IntegrationException.<init>(int, String)",
    "void IntegrationException.<init>(String)",
    "void IntegrationException.<init>(String, Exception)",
    "int IntegrationException.getErrorCode()",
    "List IntegrationException.getErrorFields()",
    "void IntegrationException.setErrorCode(int)",
    "void IntegrationException.setErrorFields(List)"
  })
  public void testGettersAndSetters_whenException_thenReturnMessageIsAnErrorOccurred() {
    // Arrange
    Exception e = new Exception();

    // Act
    IntegrationException actualIntegrationException =
        new IntegrationException("An error occurred", e);
    actualIntegrationException.setErrorCode(-1);
    ArrayList<String> errorFields = new ArrayList<>();
    actualIntegrationException.setErrorFields(errorFields);
    int actualErrorCode = actualIntegrationException.getErrorCode();
    List<String> actualErrorFields = actualIntegrationException.getErrorFields();

    // Assert
    assertEquals("An error occurred", actualIntegrationException.getMessage());
    assertNull(actualIntegrationException.getMessageCode());
    assertEquals(-1, actualErrorCode);
    assertEquals(0, actualIntegrationException.getExceptionType());
    assertEquals(0, actualIntegrationException.getSuppressed().length);
    assertTrue(actualErrorFields.isEmpty());
    assertSame(e, actualIntegrationException.getCause());
    assertSame(errorFields, actualErrorFields);
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then return MessageCode is {@code An error occurred}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link IntegrationException#IntegrationException(int, String)}
   *   <li>{@link IntegrationException#setErrorCode(int)}
   *   <li>{@link IntegrationException#setErrorFields(List)}
   *   <li>{@link IntegrationException#getErrorCode()}
   *   <li>{@link IntegrationException#getErrorFields()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IntegrationException.<init>(int)",
    "void IntegrationException.<init>(int, String)",
    "void IntegrationException.<init>(String)",
    "void IntegrationException.<init>(String, Exception)",
    "int IntegrationException.getErrorCode()",
    "List IntegrationException.getErrorFields()",
    "void IntegrationException.setErrorCode(int)",
    "void IntegrationException.setErrorFields(List)"
  })
  public void testGettersAndSetters_whenOne_thenReturnMessageCodeIsAnErrorOccurred() {
    // Arrange and Act
    IntegrationException actualIntegrationException =
        new IntegrationException(1, "An error occurred");
    actualIntegrationException.setErrorCode(-1);
    ArrayList<String> errorFields = new ArrayList<>();
    actualIntegrationException.setErrorFields(errorFields);
    int actualErrorCode = actualIntegrationException.getErrorCode();
    List<String> actualErrorFields = actualIntegrationException.getErrorFields();

    // Assert
    assertEquals("An error occurred", actualIntegrationException.getMessageCode());
    assertNull(actualIntegrationException.getMessage());
    assertNull(actualIntegrationException.getCause());
    assertEquals(-1, actualErrorCode);
    assertEquals(0, actualIntegrationException.getExceptionType());
    assertEquals(0, actualIntegrationException.getSuppressed().length);
    assertTrue(actualErrorFields.isEmpty());
    assertSame(errorFields, actualErrorFields);
  }

  /**
   * Test getters and setters.
   *
   * <ul>
   *   <li>When one.
   *   <li>Then return MessageCode is {@code null}.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link IntegrationException#IntegrationException(int)}
   *   <li>{@link IntegrationException#setErrorCode(int)}
   *   <li>{@link IntegrationException#setErrorFields(List)}
   *   <li>{@link IntegrationException#getErrorCode()}
   *   <li>{@link IntegrationException#getErrorFields()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void IntegrationException.<init>(int)",
    "void IntegrationException.<init>(int, String)",
    "void IntegrationException.<init>(String)",
    "void IntegrationException.<init>(String, Exception)",
    "int IntegrationException.getErrorCode()",
    "List IntegrationException.getErrorFields()",
    "void IntegrationException.setErrorCode(int)",
    "void IntegrationException.setErrorFields(List)"
  })
  public void testGettersAndSetters_whenOne_thenReturnMessageCodeIsNull() {
    // Arrange and Act
    IntegrationException actualIntegrationException = new IntegrationException(1);
    actualIntegrationException.setErrorCode(-1);
    ArrayList<String> errorFields = new ArrayList<>();
    actualIntegrationException.setErrorFields(errorFields);
    int actualErrorCode = actualIntegrationException.getErrorCode();
    List<String> actualErrorFields = actualIntegrationException.getErrorFields();

    // Assert
    assertNull(actualIntegrationException.getMessageCode());
    assertNull(actualIntegrationException.getMessage());
    assertNull(actualIntegrationException.getCause());
    assertEquals(-1, actualErrorCode);
    assertEquals(0, actualIntegrationException.getExceptionType());
    assertEquals(0, actualIntegrationException.getSuppressed().length);
    assertTrue(actualErrorFields.isEmpty());
    assertSame(errorFields, actualErrorFields);
  }

  /**
   * Test {@link IntegrationException#IntegrationException(Exception)}.
   *
   * <p>Method under test: {@link IntegrationException#IntegrationException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void IntegrationException.<init>(Exception)"})
  public void testNewIntegrationException() {
    // Arrange
    Exception e = new Exception();

    // Act
    IntegrationException actualIntegrationException = new IntegrationException(e);

    // Assert
    assertNull(actualIntegrationException.getMessageCode());
    assertNull(actualIntegrationException.getLocalizedMessage());
    assertNull(actualIntegrationException.getMessage());
    assertNull(actualIntegrationException.getErrorFields());
    assertEquals(0, actualIntegrationException.getExceptionType());
    assertEquals(0, actualIntegrationException.getErrorCode());
    assertEquals(0, actualIntegrationException.getSuppressed().length);
    assertSame(e, actualIntegrationException.getCause());
  }
}
