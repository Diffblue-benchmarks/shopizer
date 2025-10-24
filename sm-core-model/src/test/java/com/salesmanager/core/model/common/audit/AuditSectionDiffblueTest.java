package com.salesmanager.core.model.common.audit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AuditSectionDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link AuditSection}
   *   <li>{@link AuditSection#getModifiedBy()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuditSection.<init>()", "String AuditSection.getModifiedBy()"})
  public void testGettersAndSetters() {
    // Arrange, Act and Assert
    assertNull(new AuditSection().getModifiedBy());
  }

  /**
   * Test {@link AuditSection#getDateCreated()}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#getDateCreated()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date AuditSection.getDateCreated()"})
  public void testGetDateCreated_givenAuditSection_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new AuditSection().getDateCreated());
  }

  /**
   * Test {@link AuditSection#setDateCreated(Date)}.
   *
   * <ul>
   *   <li>Then {@link AuditSection} (default constructor) DateCreated is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#setDateCreated(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuditSection.setDateCreated(Date)"})
  public void testSetDateCreated_thenAuditSectionDateCreatedIsNull() {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    // Act
    auditSection.setDateCreated(null);

    // Assert
    assertNull(auditSection.getDateCreated());
  }

  /**
   * Test {@link AuditSection#getDateModified()}.
   *
   * <ul>
   *   <li>Given {@link AuditSection} (default constructor).
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#getDateModified()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date AuditSection.getDateModified()"})
  public void testGetDateModified_givenAuditSection_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(new AuditSection().getDateModified());
  }

  /**
   * Test {@link AuditSection#setDateModified(Date)}.
   *
   * <ul>
   *   <li>Then {@link AuditSection} (default constructor) DateModified is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#setDateModified(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuditSection.setDateModified(Date)"})
  public void testSetDateModified_thenAuditSectionDateModifiedIsNull() {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    // Act
    auditSection.setDateModified(null);

    // Assert
    assertNull(auditSection.getDateModified());
  }

  /**
   * Test {@link AuditSection#setModifiedBy(String)}.
   *
   * <ul>
   *   <li>Then {@link AuditSection} (default constructor) ModifiedBy is {@code Jan 1, 2020 9:00am
   *       G}.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#setModifiedBy(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuditSection.setModifiedBy(String)"})
  public void testSetModifiedBy_thenAuditSectionModifiedByIsJan12020900amG() {
    // Arrange
    AuditSection auditSection = new AuditSection();

    // Act
    auditSection.setModifiedBy("Jan 1, 2020 9:00am GMT+0100");

    // Assert
    assertEquals("Jan 1, 2020 9:00am G", auditSection.getModifiedBy());
  }

  /**
   * Test {@link AuditSection#setModifiedBy(String)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then {@link AuditSection} (default constructor) ModifiedBy is empty string.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#setModifiedBy(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuditSection.setModifiedBy(String)"})
  public void testSetModifiedBy_whenEmptyString_thenAuditSectionModifiedByIsEmptyString() {
    // Arrange
    AuditSection auditSection = new AuditSection();

    // Act
    auditSection.setModifiedBy("");

    // Assert
    assertEquals("", auditSection.getModifiedBy());
  }

  /**
   * Test {@link AuditSection#setModifiedBy(String)}.
   *
   * <ul>
   *   <li>When {@code JaneDoe}.
   *   <li>Then {@link AuditSection} (default constructor) ModifiedBy is {@code JaneDoe}.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#setModifiedBy(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuditSection.setModifiedBy(String)"})
  public void testSetModifiedBy_whenJaneDoe_thenAuditSectionModifiedByIsJaneDoe() {
    // Arrange
    AuditSection auditSection = new AuditSection();

    // Act
    auditSection.setModifiedBy("JaneDoe");

    // Assert
    assertEquals("JaneDoe", auditSection.getModifiedBy());
  }

  /**
   * Test {@link AuditSection#setModifiedBy(String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then {@link AuditSection} (default constructor) ModifiedBy is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#setModifiedBy(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuditSection.setModifiedBy(String)"})
  public void testSetModifiedBy_whenNull_thenAuditSectionModifiedByIsNull() {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    // Act
    auditSection.setModifiedBy(null);

    // Assert
    assertNull(auditSection.getModifiedBy());
  }

  /**
   * Test {@link AuditSection#setModifiedBy(String)}.
   *
   * <ul>
   *   <li>When space.
   *   <li>Then {@link AuditSection} (default constructor) ModifiedBy is space.
   * </ul>
   *
   * <p>Method under test: {@link AuditSection#setModifiedBy(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AuditSection.setModifiedBy(String)"})
  public void testSetModifiedBy_whenSpace_thenAuditSectionModifiedByIsSpace() {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    // Act
    auditSection.setModifiedBy(" ");

    // Assert
    assertEquals(" ", auditSection.getModifiedBy());
  }
}
