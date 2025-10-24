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
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class GroupDiffblueTest {
  /**
   * Test {@link Group#Group()}.
   *
   * <p>Method under test: {@link Group#Group()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Group.<init>()"})
  public void testNewGroup() {
    // Arrange and Act
    Group actualGroup = new Group();

    // Assert
    assertNull(actualGroup.getGroupType());
    assertNull(actualGroup.getId());
    AuditSection auditSection = actualGroup.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(actualGroup.getGroupName());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualGroup.isNew());
    assertTrue(actualGroup.getPermissions().isEmpty());
  }

  /**
   * Test {@link Group#Group(String)}.
   *
   * <p>Method under test: {@link Group#Group(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Group.<init>(String)"})
  public void testNewGroup2() {
    // Arrange and Act
    Group actualGroup = new Group("Group Name");

    // Assert
    assertEquals("Group Name", actualGroup.getGroupName());
    assertNull(actualGroup.getGroupType());
    assertNull(actualGroup.getId());
    AuditSection auditSection = actualGroup.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualGroup.isNew());
    assertTrue(actualGroup.getPermissions().isEmpty());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Group#setAuditSection(AuditSection)}
   *   <li>{@link Group#setGroupName(String)}
   *   <li>{@link Group#setGroupType(GroupType)}
   *   <li>{@link Group#setId(Integer)}
   *   <li>{@link Group#setPermissions(Set)}
   *   <li>{@link Group#getAuditSection()}
   *   <li>{@link Group#getGroupName()}
   *   <li>{@link Group#getGroupType()}
   *   <li>{@link Group#getPermissions()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "AuditSection Group.getAuditSection()",
    "String Group.getGroupName()",
    "GroupType Group.getGroupType()",
    "Set Group.getPermissions()",
    "void Group.setAuditSection(AuditSection)",
    "void Group.setGroupName(String)",
    "void Group.setGroupType(GroupType)",
    "void Group.setId(Integer)",
    "void Group.setPermissions(Set)"
  })
  public void testGettersAndSetters() {
    // Arrange
    Group group = new Group();

    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    // Act
    group.setAuditSection(audit);
    group.setGroupName("Group Name");
    group.setGroupType(GroupType.ADMIN);
    group.setId(1);
    HashSet<Permission> permissions = new HashSet<>();
    group.setPermissions(permissions);
    AuditSection actualAuditSection = group.getAuditSection();
    String actualGroupName = group.getGroupName();
    GroupType actualGroupType = group.getGroupType();
    Set<Permission> actualPermissions = group.getPermissions();

    // Assert
    assertEquals("Group Name", actualGroupName);
    assertEquals(GroupType.ADMIN, actualGroupType);
    assertTrue(actualPermissions.isEmpty());
    assertSame(audit, actualAuditSection);
    assertSame(permissions, actualPermissions);
  }

  /**
   * Test {@link Group#getId()}.
   *
   * <p>Method under test: {@link Group#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Integer Group.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new Group().getId());
  }
}
