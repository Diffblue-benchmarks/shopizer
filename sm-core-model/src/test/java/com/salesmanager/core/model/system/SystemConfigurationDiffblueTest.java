package com.salesmanager.core.model.system;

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
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class SystemConfigurationDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link SystemConfiguration#setAuditSection(AuditSection)}
   *   <li>{@link SystemConfiguration#setId(Long)}
   *   <li>{@link SystemConfiguration#setKey(String)}
   *   <li>{@link SystemConfiguration#setValue(String)}
   *   <li>{@link SystemConfiguration#getAuditSection()}
   *   <li>{@link SystemConfiguration#getKey()}
   *   <li>{@link SystemConfiguration#getValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "AuditSection SystemConfiguration.getAuditSection()",
    "String SystemConfiguration.getKey()",
    "String SystemConfiguration.getValue()",
    "void SystemConfiguration.setAuditSection(AuditSection)",
    "void SystemConfiguration.setId(Long)",
    "void SystemConfiguration.setKey(String)",
    "void SystemConfiguration.setValue(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    SystemConfiguration systemConfiguration = new SystemConfiguration();

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    // Act
    systemConfiguration.setAuditSection(auditSection);
    systemConfiguration.setId(1L);
    systemConfiguration.setKey("Key");
    systemConfiguration.setValue("42");
    AuditSection actualAuditSection = systemConfiguration.getAuditSection();
    String actualKey = systemConfiguration.getKey();

    // Assert
    assertEquals("42", systemConfiguration.getValue());
    assertEquals("Key", actualKey);
    assertSame(auditSection, actualAuditSection);
  }

  /**
   * Test {@link SystemConfiguration#getId()}.
   *
   * <p>Method under test: {@link SystemConfiguration#getId()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Long SystemConfiguration.getId()"})
  public void testGetId() {
    // Arrange, Act and Assert
    assertNull(new SystemConfiguration().getId());
  }

  /**
   * Test new {@link SystemConfiguration} (default constructor).
   *
   * <p>Method under test: default or parameterless constructor of {@link SystemConfiguration}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SystemConfiguration.<init>()"})
  public void testNewSystemConfiguration() {
    // Arrange and Act
    SystemConfiguration actualSystemConfiguration = new SystemConfiguration();

    // Assert
    assertNull(actualSystemConfiguration.getId());
    AuditSection auditSection = actualSystemConfiguration.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(actualSystemConfiguration.getKey());
    assertNull(actualSystemConfiguration.getValue());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
    assertTrue(actualSystemConfiguration.isNew());
  }
}
