package com.salesmanager.core.business.modules.integration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class IntegrationExceptionDiffblueTest {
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
