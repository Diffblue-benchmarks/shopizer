package com.salesmanager.core.model.common.description;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.reference.language.Language;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class DescriptionDiffblueTest {
  /**
   * Test {@link Description#Description()}.
   *
   * <p>Method under test: {@link Description#Description()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Description.<init>()"})
  public void testNewDescription() {
    // Arrange and Act
    Description actualDescription = new Description();

    // Assert
    assertNull(actualDescription.getLanguage());
    assertNull(actualDescription.getId());
    AuditSection auditSection = actualDescription.getAuditSection();
    assertNull(auditSection.getModifiedBy());
    assertNull(actualDescription.getDescription());
    assertNull(actualDescription.getName());
    assertNull(actualDescription.getTitle());
    assertNull(auditSection.getDateCreated());
    assertNull(auditSection.getDateModified());
  }

  /**
   * Test {@link Description#Description(Language, String)}.
   *
   * <p>Method under test: {@link Description#Description(Language, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void Description.<init>(Language, String)"})
  public void testNewDescription2() {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language language = new Language();
    language.setAuditSection(auditSection);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);

    // Act
    Description actualDescription = new Description(language, "Name");

    // Assert
    assertEquals("Name", actualDescription.getName());
    assertNull(actualDescription.getId());
    AuditSection auditSection2 = actualDescription.getAuditSection();
    assertNull(auditSection2.getModifiedBy());
    assertNull(actualDescription.getDescription());
    assertNull(actualDescription.getTitle());
    assertNull(auditSection2.getDateCreated());
    assertNull(auditSection2.getDateModified());
    assertSame(language, actualDescription.getLanguage());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link Description#setAuditSection(AuditSection)}
   *   <li>{@link Description#setDescription(String)}
   *   <li>{@link Description#setId(Long)}
   *   <li>{@link Description#setLanguage(Language)}
   *   <li>{@link Description#setName(String)}
   *   <li>{@link Description#setTitle(String)}
   *   <li>{@link Description#getAuditSection()}
   *   <li>{@link Description#getDescription()}
   *   <li>{@link Description#getId()}
   *   <li>{@link Description#getLanguage()}
   *   <li>{@link Description#getName()}
   *   <li>{@link Description#getTitle()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "AuditSection Description.getAuditSection()",
    "String Description.getDescription()",
    "Long Description.getId()",
    "Language Description.getLanguage()",
    "String Description.getName()",
    "String Description.getTitle()",
    "void Description.setAuditSection(AuditSection)",
    "void Description.setDescription(String)",
    "void Description.setId(Long)",
    "void Description.setLanguage(Language)",
    "void Description.setName(String)",
    "void Description.setTitle(String)"
  })
  public void testGettersAndSetters() {
    // Arrange
    Description description = new Description();

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    // Act
    description.setAuditSection(auditSection);
    description.setDescription("The characteristics of someone or something");
    description.setId(1L);
    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");
    Language language = new Language();
    language.setAuditSection(auditSection2);
    language.setCode("Code");
    language.setId(1);
    language.setSortOrder(1);
    description.setLanguage(language);
    description.setName("Name");
    description.setTitle("Dr");
    AuditSection actualAuditSection = description.getAuditSection();
    String actualDescription = description.getDescription();
    Long actualId = description.getId();
    Language actualLanguage = description.getLanguage();
    String actualName = description.getName();

    // Assert
    assertEquals("Dr", description.getTitle());
    assertEquals("Name", actualName);
    assertEquals("The characteristics of someone or something", actualDescription);
    assertEquals(1L, actualId.longValue());
    assertSame(auditSection, actualAuditSection);
    assertSame(language, actualLanguage);
  }
}
