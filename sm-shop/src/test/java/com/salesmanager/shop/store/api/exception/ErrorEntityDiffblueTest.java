package com.salesmanager.shop.store.api.exception;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ErrorEntityDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ErrorEntity}
   *   <li>{@link ErrorEntity#setErrorCode(String)}
   *   <li>{@link ErrorEntity#setMessage(String)}
   *   <li>{@link ErrorEntity#getErrorCode()}
   *   <li>{@link ErrorEntity#getMessage()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ErrorEntity.<init>()",
    "String ErrorEntity.getErrorCode()",
    "String ErrorEntity.getMessage()",
    "void ErrorEntity.setErrorCode(String)",
    "void ErrorEntity.setMessage(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ErrorEntity actualErrorEntity = new ErrorEntity();
    actualErrorEntity.setErrorCode("An error occurred");
    actualErrorEntity.setMessage("Not all who wander are lost");
    String actualErrorCode = actualErrorEntity.getErrorCode();

    // Assert
    assertEquals("An error occurred", actualErrorCode);
    assertEquals("Not all who wander are lost", actualErrorEntity.getMessage());
  }
}
