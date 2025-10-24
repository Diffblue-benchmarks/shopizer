package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class OperationNotAllowedExceptionDiffblueTest {
  /**
   * Test {@link OperationNotAllowedException#OperationNotAllowedException(String)}.
   *
   * <p>Method under test: {@link OperationNotAllowedException#OperationNotAllowedException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void OperationNotAllowedException.<init>(String)"})
  public void testNewOperationNotAllowedException() {
    // Arrange and Act
    OperationNotAllowedException actualOperationNotAllowedException =
        new OperationNotAllowedException("An error occurred");

    // Assert
    assertEquals("304", actualOperationNotAllowedException.getErrorCode());
    assertEquals("An error occurred", actualOperationNotAllowedException.getErrorMessage());
    assertNull(actualOperationNotAllowedException.getLocalizedMessage());
    assertNull(actualOperationNotAllowedException.getMessage());
    assertNull(actualOperationNotAllowedException.getCause());
    assertEquals(0, actualOperationNotAllowedException.getSuppressed().length);
  }
}
