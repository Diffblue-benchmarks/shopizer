package com.salesmanager.core.model.user;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PermissionDiffblueTest {
  /**
   * Test {@link Permission#Permission()}.
   *
   * <p>Method under test: {@link Permission#Permission()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Permission.<init>()"})
  public void testNewPermission() {
    // Arrange and Act
    Permission actualPermission = new Permission();

    // Assert
    assertNull(actualPermission.getId());
    AuditSection auditSection = actualPermission.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(actualPermission.getPermissionName());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualPermission.isNew());
    assertTrue(actualPermission.getGroups().isEmpty());
  }

  /**
   * Test {@link Permission#Permission(String)}.
   *
   * <p>Method under test: {@link Permission#Permission(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Permission.<init>(String)"})
  public void testNewPermission2() {
    // Arrange and Act
    Permission actualPermission = new Permission("Permission Name");

    // Assert
    assertEquals("Permission Name", actualPermission.getPermissionName());
    assertNull(actualPermission.getId());
    AuditSection auditSection = actualPermission.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualPermission.isNew());
    assertTrue(actualPermission.getGroups().isEmpty());
  }

  /**
   * Test {@link Permission#getId()}.
   *
   * <p>Method under test: {@link Permission#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Integer Permission.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new Permission().getId());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Permission#setAuditSection(AuditSection)}
   *   <li>{@link Permission#setGroups(List)}
   *   <li>{@link Permission#setId(Integer)}
   *   <li>{@link Permission#setPermissionName(String)}
   *   <li>{@link Permission#getAuditSection()}
   *   <li>{@link Permission#getGroups()}
   *   <li>{@link Permission#getPermissionName()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "AuditSection Permission.getAuditSection()",
    "List Permission.getGroups()",
    "String Permission.getPermissionName()",
    "void Permission.setAuditSection(AuditSection)",
    "void Permission.setGroups(List)",
    "void Permission.setId(Integer)",
    "void Permission.setPermissionName(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    Permission permission = new Permission();

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    // Act
    permission.setAuditSection(audit);
    ArrayList<Group> groups = new ArrayList<>();
    permission.setGroups(groups);
    permission.setId(1);
    permission.setPermissionName("Permission Name");
    AuditSection actualAuditSection = permission.getAuditSection();
    List<Group> actualGroups = permission.getGroups();

    // Assert
    assertEquals("Permission Name", permission.getPermissionName());
    assertTrue(actualGroups.isEmpty());
    assertSame(audit, actualAuditSection);
    assertSame(groups, actualGroups);
  }
}
