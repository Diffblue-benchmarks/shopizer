package com.salesmanager.core.model.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CredentialsResetDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link CredentialsReset}
   *   <li>{@link CredentialsReset#setCredentialsRequest(String)}
   *   <li>{@link CredentialsReset#setCredentialsRequestExpiry(Date)}
   *   <li>{@link CredentialsReset#getCredentialsRequest()}
   *   <li>{@link CredentialsReset#getCredentialsRequestExpiry()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CredentialsReset.<init>()",
    "String CredentialsReset.getCredentialsRequest()",
    "Date CredentialsReset.getCredentialsRequestExpiry()",
    "void CredentialsReset.setCredentialsRequest(String)",
    "void CredentialsReset.setCredentialsRequestExpiry(Date)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    CredentialsReset actualCredentialsReset = new CredentialsReset();
    actualCredentialsReset.setCredentialsRequest("Credentials Request");
    Date credentialsRequestExpiry =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());
    actualCredentialsReset.setCredentialsRequestExpiry(credentialsRequestExpiry);
    String actualCredentialsRequest = actualCredentialsReset.getCredentialsRequest();

    // Assert
    assertEquals("Credentials Request", actualCredentialsRequest);
    assertSame(credentialsRequestExpiry, actualCredentialsReset.getCredentialsRequestExpiry());
  }
}
