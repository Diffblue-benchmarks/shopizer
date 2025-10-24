package com.salesmanager.shop.model.entity;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableAuditDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableAudit}
   *   <li>{@link ReadableAudit#setCreated(String)}
   *   <li>{@link ReadableAudit#setModified(String)}
   *   <li>{@link ReadableAudit#setUser(String)}
   *   <li>{@link ReadableAudit#getCreated()}
   *   <li>{@link ReadableAudit#getModified()}
   *   <li>{@link ReadableAudit#getUser()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableAudit.<init>()",
    "String ReadableAudit.getCreated()",
    "String ReadableAudit.getModified()",
    "String ReadableAudit.getUser()",
    "void ReadableAudit.setCreated(String)",
    "void ReadableAudit.setModified(String)",
    "void ReadableAudit.setUser(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableAudit actualReadableAudit = new ReadableAudit();
    actualReadableAudit.setCreated("Jan 1, 2020 8:00am GMT+0100");
    actualReadableAudit.setModified("Jan 1, 2020 9:00am GMT+0100");
    actualReadableAudit.setUser("User");
    String actualCreated = actualReadableAudit.getCreated();
    String actualModified = actualReadableAudit.getModified();

    // Assert
    assertEquals("Jan 1, 2020 8:00am GMT+0100", actualCreated);
    assertEquals("Jan 1, 2020 9:00am GMT+0100", actualModified);
    assertEquals("User", actualReadableAudit.getUser());
  }
}
