package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ResourceNotFoundExceptionDiffblueTest {
  /**
   * Test {@link ResourceNotFoundException#ResourceNotFoundException(String)}.
   *
   * <p>Method under test: {@link ResourceNotFoundException#ResourceNotFoundException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ResourceNotFoundException.<init>(String)"})
  public void testNewResourceNotFoundException() {
    // Arrange and Act
    ResourceNotFoundException actualResourceNotFoundException =
        new ResourceNotFoundException("An error occurred");

    // Assert
    assertEquals("404", actualResourceNotFoundException.getErrorCode());
    assertEquals("An error occurred", actualResourceNotFoundException.getErrorMessage());
    assertNull(actualResourceNotFoundException.getLocalizedMessage());
    assertNull(actualResourceNotFoundException.getMessage());
    assertNull(actualResourceNotFoundException.getCause());
    assertEquals(0, actualResourceNotFoundException.getSuppressed().length);
  }

  /**
   * Test {@link ResourceNotFoundException#ResourceNotFoundException(String, String)}.
   *
   * <ul>
   *   <li>Then return ErrorCode is {@code An error occurred}.
   * </ul>
   *
   * <p>Method under test: {@link ResourceNotFoundException#ResourceNotFoundException(String,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ResourceNotFoundException.<init>(String, String)"})
  public void testNewResourceNotFoundException_thenReturnErrorCodeIsAnErrorOccurred() {
    // Arrange and Act
    ResourceNotFoundException actualResourceNotFoundException =
        new ResourceNotFoundException("An error occurred", "An error occurred");

    // Assert
    assertEquals("An error occurred", actualResourceNotFoundException.getErrorCode());
    assertEquals("An error occurred", actualResourceNotFoundException.getErrorMessage());
    assertNull(actualResourceNotFoundException.getLocalizedMessage());
    assertNull(actualResourceNotFoundException.getMessage());
    assertNull(actualResourceNotFoundException.getCause());
    assertEquals(0, actualResourceNotFoundException.getSuppressed().length);
  }

  /**
   * Test {@link ResourceNotFoundException#ResourceNotFoundException(String, String)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then return ErrorCode is {@code 404}.
   * </ul>
   *
   * <p>Method under test: {@link ResourceNotFoundException#ResourceNotFoundException(String,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ResourceNotFoundException.<init>(String, String)"})
  public void testNewResourceNotFoundException_whenEmptyString_thenReturnErrorCodeIs404() {
    // Arrange and Act
    ResourceNotFoundException actualResourceNotFoundException =
        new ResourceNotFoundException("", "An error occurred");

    // Assert
    assertEquals("404", actualResourceNotFoundException.getErrorCode());
    assertEquals("An error occurred", actualResourceNotFoundException.getErrorMessage());
    assertNull(actualResourceNotFoundException.getLocalizedMessage());
    assertNull(actualResourceNotFoundException.getMessage());
    assertNull(actualResourceNotFoundException.getCause());
    assertEquals(0, actualResourceNotFoundException.getSuppressed().length);
  }

  /**
   * Test {@link ResourceNotFoundException#ResourceNotFoundException(String, String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return ErrorCode is {@code 404}.
   * </ul>
   *
   * <p>Method under test: {@link ResourceNotFoundException#ResourceNotFoundException(String,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ResourceNotFoundException.<init>(String, String)"})
  public void testNewResourceNotFoundException_whenNull_thenReturnErrorCodeIs404() {
    // Arrange and Act
    ResourceNotFoundException actualResourceNotFoundException =
        new ResourceNotFoundException(null, "An error occurred");

    // Assert
    assertEquals("404", actualResourceNotFoundException.getErrorCode());
    assertEquals("An error occurred", actualResourceNotFoundException.getErrorMessage());
    assertNull(actualResourceNotFoundException.getLocalizedMessage());
    assertNull(actualResourceNotFoundException.getMessage());
    assertNull(actualResourceNotFoundException.getCause());
    assertEquals(0, actualResourceNotFoundException.getSuppressed().length);
  }

  /**
   * Test {@link ResourceNotFoundException#ResourceNotFoundException(String, String)}.
   *
   * <ul>
   *   <li>When space.
   *   <li>Then return ErrorCode is {@code 404}.
   * </ul>
   *
   * <p>Method under test: {@link ResourceNotFoundException#ResourceNotFoundException(String,
   * String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void ResourceNotFoundException.<init>(String, String)"})
  public void testNewResourceNotFoundException_whenSpace_thenReturnErrorCodeIs404() {
    // Arrange and Act
    ResourceNotFoundException actualResourceNotFoundException =
        new ResourceNotFoundException(" ", "An error occurred");

    // Assert
    assertEquals("404", actualResourceNotFoundException.getErrorCode());
    assertEquals("An error occurred", actualResourceNotFoundException.getErrorMessage());
    assertNull(actualResourceNotFoundException.getLocalizedMessage());
    assertNull(actualResourceNotFoundException.getMessage());
    assertNull(actualResourceNotFoundException.getCause());
    assertEquals(0, actualResourceNotFoundException.getSuppressed().length);
  }
}
