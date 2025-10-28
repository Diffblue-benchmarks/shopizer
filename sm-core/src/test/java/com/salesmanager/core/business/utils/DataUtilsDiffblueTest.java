package com.salesmanager.core.business.utils;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.merchant.MerchantStore;
import com.salesmanager.core.model.reference.country.Country;
import com.salesmanager.core.model.reference.currency.Currency;
import com.salesmanager.core.model.reference.geozone.GeoZone;
import com.salesmanager.core.model.reference.language.Language;
import com.salesmanager.core.model.reference.zone.Zone;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class DataUtilsDiffblueTest {
  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>Then return {@code azAZ09PostalCodePostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_thenReturnAzAZ09PostalCodePostalCode() {
    // Arrange, Act and Assert
    assertEquals(
        "azAZ09PostalCodePostalCode",
        DataUtils.trimPostalCode("[^a-zA-Z0-9]Postal CodePostal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>Then return {@code PostalCodePostalCodePostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_thenReturnPostalCodePostalCodePostalCode() {
    // Arrange, Act and Assert
    assertEquals(
        "PostalCodePostalCodePostalCode",
        DataUtils.trimPostalCode("Postal CodePostal CodePostal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>Then return {@code PostalCodePostalCodeazAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_thenReturnPostalCodePostalCodeazAZ09() {
    // Arrange, Act and Assert
    assertEquals(
        "PostalCodePostalCodeazAZ09",
        DataUtils.trimPostalCode("Postal CodePostal Code[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>Then return {@code PostalCodeazAZ09PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_thenReturnPostalCodeazAZ09PostalCode() {
    // Arrange, Act and Assert
    assertEquals(
        "PostalCodeazAZ09PostalCode",
        DataUtils.trimPostalCode("Postal Code[^a-zA-Z0-9]Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42[^a-zA-Z0-9][^a-zA-Z0-9]}.
   *   <li>Then return {@code 42azAZ09azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42AZAZ09AZAZ09_thenReturn42azAZ09azAZ09() {
    // Arrange, Act and Assert
    assertEquals("42azAZ09azAZ09", DataUtils.trimPostalCode("42[^a-zA-Z0-9][^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42[^a-zA-Z0-9]Postal Code}.
   *   <li>Then return {@code 42azAZ09PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42AZAZ09PostalCode_thenReturn42azAZ09PostalCode() {
    // Arrange, Act and Assert
    assertEquals("42azAZ09PostalCode", DataUtils.trimPostalCode("42[^a-zA-Z0-9]Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42[^a-zA-Z0-9]}.
   *   <li>Then return {@code 42azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42AZAZ09_thenReturn42azAZ09() {
    // Arrange, Act and Assert
    assertEquals("42azAZ09", DataUtils.trimPostalCode("42[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42[^a-zA-Z0-9]}.
   *   <li>Then return {@code 42azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42AZAZ09_thenReturn42azAZ092() {
    // Arrange, Act and Assert
    assertEquals("42azAZ09", DataUtils.trimPostalCode(" 42[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42 [^a-zA-Z0-9]}.
   *   <li>Then return {@code 42azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42AZAZ09_thenReturn42azAZ093() {
    // Arrange, Act and Assert
    assertEquals("42azAZ09", DataUtils.trimPostalCode("42 [^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42[^a-zA-Z0-9]}.
   *   <li>Then return {@code 42azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42AZAZ09_thenReturn42azAZ094() {
    // Arrange, Act and Assert
    assertEquals("42azAZ09", DataUtils.trimPostalCode("42[^a-zA-Z0-9] "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42[^a-zA-Z0-9]42}.
   *   <li>Then return {@code 42azAZ0942}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42AZAZ0942_thenReturn42azAZ0942() {
    // Arrange, Act and Assert
    assertEquals("42azAZ0942", DataUtils.trimPostalCode("42[^a-zA-Z0-9]42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42Postal Code42}.
   *   <li>Then return {@code 42PostalCode42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42PostalCode42_thenReturn42PostalCode42() {
    // Arrange, Act and Assert
    assertEquals("42PostalCode42", DataUtils.trimPostalCode("42Postal Code42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42Postal Code[^a-zA-Z0-9]}.
   *   <li>Then return {@code 42PostalCodeazAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42PostalCodeAZAZ09_thenReturn42PostalCodeazAZ09() {
    // Arrange, Act and Assert
    assertEquals("42PostalCodeazAZ09", DataUtils.trimPostalCode("42Postal Code[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42Postal CodePostal Code}.
   *   <li>Then return {@code 42PostalCodePostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42PostalCodePostalCode_thenReturn42PostalCodePostalCode() {
    // Arrange, Act and Assert
    assertEquals("42PostalCodePostalCode", DataUtils.trimPostalCode("42Postal CodePostal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42Postal Code}.
   *   <li>Then return {@code 42PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42PostalCode_thenReturn42PostalCode() {
    // Arrange, Act and Assert
    assertEquals("42PostalCode", DataUtils.trimPostalCode("42Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42Postal Code}.
   *   <li>Then return {@code 42PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42PostalCode_thenReturn42PostalCode2() {
    // Arrange, Act and Assert
    assertEquals("42PostalCode", DataUtils.trimPostalCode(" 42Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42 Postal Code}.
   *   <li>Then return {@code 42PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42PostalCode_thenReturn42PostalCode3() {
    // Arrange, Act and Assert
    assertEquals("42PostalCode", DataUtils.trimPostalCode("42 Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42Postal Code}.
   *   <li>Then return {@code 42PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42PostalCode_thenReturn42PostalCode4() {
    // Arrange, Act and Assert
    assertEquals("42PostalCode", DataUtils.trimPostalCode("42Postal Code "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42_thenReturn42() {
    // Arrange, Act and Assert
    assertEquals("42", DataUtils.trimPostalCode(" 42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42_thenReturn422() {
    // Arrange, Act and Assert
    assertEquals("42", DataUtils.trimPostalCode("42 "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42_thenReturn423() {
    // Arrange, Act and Assert
    assertEquals("42", DataUtils.trimPostalCode("  42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42_thenReturn424() {
    // Arrange, Act and Assert
    assertEquals("42", DataUtils.trimPostalCode(" 42 "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42}.
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when42_thenReturn425() {
    // Arrange, Act and Assert
    assertEquals("42", DataUtils.trimPostalCode("42  "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 4242[^a-zA-Z0-9]}.
   *   <li>Then return {@code 4242azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when4242AZAZ09_thenReturn4242azAZ09() {
    // Arrange, Act and Assert
    assertEquals("4242azAZ09", DataUtils.trimPostalCode("4242[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 4242Postal Code}.
   *   <li>Then return {@code 4242PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when4242PostalCode_thenReturn4242PostalCode() {
    // Arrange, Act and Assert
    assertEquals("4242PostalCode", DataUtils.trimPostalCode("4242Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 4242}.
   *   <li>Then return {@code 4242}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when4242_thenReturn4242() {
    // Arrange, Act and Assert
    assertEquals("4242", DataUtils.trimPostalCode(" 4242"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 42 42}.
   *   <li>Then return {@code 4242}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when4242_thenReturn42422() {
    // Arrange, Act and Assert
    assertEquals("4242", DataUtils.trimPostalCode("42 42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code 4242}.
   *   <li>Then return {@code 4242}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_when4242_thenReturn42423() {
    // Arrange, Act and Assert
    assertEquals("4242", DataUtils.trimPostalCode("4242 "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9][^a-zA-Z0-9][^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09azAZ09azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09AZAZ09AZAZ09_thenReturnAzAZ09azAZ09azAZ09() {
    // Arrange, Act and Assert
    assertEquals(
        "azAZ09azAZ09azAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9][^a-zA-Z0-9][^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9][^a-zA-Z0-9]Postal Code}.
   *   <li>Then return {@code azAZ09azAZ09PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09AZAZ09PostalCode_thenReturnAzAZ09azAZ09PostalCode() {
    // Arrange, Act and Assert
    assertEquals(
        "azAZ09azAZ09PostalCode", DataUtils.trimPostalCode("[^a-zA-Z0-9][^a-zA-Z0-9]Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9][^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09AZAZ09_thenReturnAzAZ09azAZ09() {
    // Arrange, Act and Assert
    assertEquals("azAZ09azAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9][^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9][^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09AZAZ09_thenReturnAzAZ09azAZ092() {
    // Arrange, Act and Assert
    assertEquals("azAZ09azAZ09", DataUtils.trimPostalCode(" [^a-zA-Z0-9][^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9] [^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09AZAZ09_thenReturnAzAZ09azAZ093() {
    // Arrange, Act and Assert
    assertEquals("azAZ09azAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9] [^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9][^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09AZAZ09_thenReturnAzAZ09azAZ094() {
    // Arrange, Act and Assert
    assertEquals("azAZ09azAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9][^a-zA-Z0-9] "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9][^a-zA-Z0-9]42}.
   *   <li>Then return {@code azAZ09azAZ0942}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09AZAZ0942_thenReturnAzAZ09azAZ0942() {
    // Arrange, Act and Assert
    assertEquals("azAZ09azAZ0942", DataUtils.trimPostalCode("[^a-zA-Z0-9][^a-zA-Z0-9]42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]Postal Code42}.
   *   <li>Then return {@code azAZ09PostalCode42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09PostalCode42_thenReturnAzAZ09PostalCode42() {
    // Arrange, Act and Assert
    assertEquals("azAZ09PostalCode42", DataUtils.trimPostalCode("[^a-zA-Z0-9]Postal Code42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]Postal Code[^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09PostalCodeazAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09PostalCodeAZAZ09_thenReturnAzAZ09PostalCodeazAZ09() {
    // Arrange, Act and Assert
    assertEquals(
        "azAZ09PostalCodeazAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9]Postal Code[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]Postal Code}.
   *   <li>Then return {@code azAZ09PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09PostalCode_thenReturnAzAZ09PostalCode() {
    // Arrange, Act and Assert
    assertEquals("azAZ09PostalCode", DataUtils.trimPostalCode("[^a-zA-Z0-9]Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]Postal Code}.
   *   <li>Then return {@code azAZ09PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09PostalCode_thenReturnAzAZ09PostalCode2() {
    // Arrange, Act and Assert
    assertEquals("azAZ09PostalCode", DataUtils.trimPostalCode(" [^a-zA-Z0-9]Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9] Postal Code}.
   *   <li>Then return {@code azAZ09PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09PostalCode_thenReturnAzAZ09PostalCode3() {
    // Arrange, Act and Assert
    assertEquals("azAZ09PostalCode", DataUtils.trimPostalCode("[^a-zA-Z0-9] Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]Postal Code}.
   *   <li>Then return {@code azAZ09PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09PostalCode_thenReturnAzAZ09PostalCode4() {
    // Arrange, Act and Assert
    assertEquals("azAZ09PostalCode", DataUtils.trimPostalCode("[^a-zA-Z0-9]Postal Code "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09_thenReturnAzAZ09() {
    // Arrange, Act and Assert
    assertEquals("azAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09_thenReturnAzAZ092() {
    // Arrange, Act and Assert
    assertEquals("azAZ09", DataUtils.trimPostalCode(" [^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09_thenReturnAzAZ093() {
    // Arrange, Act and Assert
    assertEquals("azAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9] "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09_thenReturnAzAZ094() {
    // Arrange, Act and Assert
    assertEquals("azAZ09", DataUtils.trimPostalCode("  [^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09_thenReturnAzAZ095() {
    // Arrange, Act and Assert
    assertEquals("azAZ09", DataUtils.trimPostalCode(" [^a-zA-Z0-9] "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ09_thenReturnAzAZ096() {
    // Arrange, Act and Assert
    assertEquals("azAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9]  "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]42[^a-zA-Z0-9]}.
   *   <li>Then return {@code azAZ0942azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ0942AZAZ09_thenReturnAzAZ0942azAZ09() {
    // Arrange, Act and Assert
    assertEquals("azAZ0942azAZ09", DataUtils.trimPostalCode("[^a-zA-Z0-9]42[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]42Postal Code}.
   *   <li>Then return {@code azAZ0942PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ0942PostalCode_thenReturnAzAZ0942PostalCode() {
    // Arrange, Act and Assert
    assertEquals("azAZ0942PostalCode", DataUtils.trimPostalCode("[^a-zA-Z0-9]42Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]42}.
   *   <li>Then return {@code azAZ0942}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ0942_thenReturnAzAZ0942() {
    // Arrange, Act and Assert
    assertEquals("azAZ0942", DataUtils.trimPostalCode("[^a-zA-Z0-9]42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]42}.
   *   <li>Then return {@code azAZ0942}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ0942_thenReturnAzAZ09422() {
    // Arrange, Act and Assert
    assertEquals("azAZ0942", DataUtils.trimPostalCode(" [^a-zA-Z0-9]42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9] 42}.
   *   <li>Then return {@code azAZ0942}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ0942_thenReturnAzAZ09423() {
    // Arrange, Act and Assert
    assertEquals("azAZ0942", DataUtils.trimPostalCode("[^a-zA-Z0-9] 42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]42}.
   *   <li>Then return {@code azAZ0942}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ0942_thenReturnAzAZ09424() {
    // Arrange, Act and Assert
    assertEquals("azAZ0942", DataUtils.trimPostalCode("[^a-zA-Z0-9]42 "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code [^a-zA-Z0-9]4242}.
   *   <li>Then return {@code azAZ094242}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenAZAZ094242_thenReturnAzAZ094242() {
    // Arrange, Act and Assert
    assertEquals("azAZ094242", DataUtils.trimPostalCode("[^a-zA-Z0-9]4242"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then return empty string.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenEmptyString_thenReturnEmptyString() {
    // Arrange, Act and Assert
    assertEquals("", DataUtils.trimPostalCode(""));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code42[^a-zA-Z0-9]}.
   *   <li>Then return {@code PostalCode42azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode42AZAZ09_thenReturnPostalCode42azAZ09() {
    // Arrange, Act and Assert
    assertEquals("PostalCode42azAZ09", DataUtils.trimPostalCode("Postal Code42[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code42Postal Code}.
   *   <li>Then return {@code PostalCode42PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode42PostalCode_thenReturnPostalCode42PostalCode() {
    // Arrange, Act and Assert
    assertEquals("PostalCode42PostalCode", DataUtils.trimPostalCode("Postal Code42Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code42}.
   *   <li>Then return {@code PostalCode42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode42_thenReturnPostalCode42() {
    // Arrange, Act and Assert
    assertEquals("PostalCode42", DataUtils.trimPostalCode("Postal Code42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code42}.
   *   <li>Then return {@code PostalCode42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode42_thenReturnPostalCode422() {
    // Arrange, Act and Assert
    assertEquals("PostalCode42", DataUtils.trimPostalCode(" Postal Code42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code 42}.
   *   <li>Then return {@code PostalCode42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode42_thenReturnPostalCode423() {
    // Arrange, Act and Assert
    assertEquals("PostalCode42", DataUtils.trimPostalCode("Postal Code 42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code42}.
   *   <li>Then return {@code PostalCode42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode42_thenReturnPostalCode424() {
    // Arrange, Act and Assert
    assertEquals("PostalCode42", DataUtils.trimPostalCode("Postal Code42 "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code4242}.
   *   <li>Then return {@code PostalCode4242}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode4242_thenReturnPostalCode4242() {
    // Arrange, Act and Assert
    assertEquals("PostalCode4242", DataUtils.trimPostalCode("Postal Code4242"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code[^a-zA-Z0-9][^a-zA-Z0-9]}.
   *   <li>Then return {@code PostalCodeazAZ09azAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodeAZAZ09AZAZ09_thenReturnPostalCodeazAZ09azAZ09() {
    // Arrange, Act and Assert
    assertEquals(
        "PostalCodeazAZ09azAZ09", DataUtils.trimPostalCode("Postal Code[^a-zA-Z0-9][^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code[^a-zA-Z0-9]}.
   *   <li>Then return {@code PostalCodeazAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodeAZAZ09_thenReturnPostalCodeazAZ09() {
    // Arrange, Act and Assert
    assertEquals("PostalCodeazAZ09", DataUtils.trimPostalCode("Postal Code[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code[^a-zA-Z0-9]}.
   *   <li>Then return {@code PostalCodeazAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodeAZAZ09_thenReturnPostalCodeazAZ092() {
    // Arrange, Act and Assert
    assertEquals("PostalCodeazAZ09", DataUtils.trimPostalCode(" Postal Code[^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code [^a-zA-Z0-9]}.
   *   <li>Then return {@code PostalCodeazAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodeAZAZ09_thenReturnPostalCodeazAZ093() {
    // Arrange, Act and Assert
    assertEquals("PostalCodeazAZ09", DataUtils.trimPostalCode("Postal Code [^a-zA-Z0-9]"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code[^a-zA-Z0-9]}.
   *   <li>Then return {@code PostalCodeazAZ09}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodeAZAZ09_thenReturnPostalCodeazAZ094() {
    // Arrange, Act and Assert
    assertEquals("PostalCodeazAZ09", DataUtils.trimPostalCode("Postal Code[^a-zA-Z0-9] "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code[^a-zA-Z0-9]42}.
   *   <li>Then return {@code PostalCodeazAZ0942}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodeAZAZ0942_thenReturnPostalCodeazAZ0942() {
    // Arrange, Act and Assert
    assertEquals("PostalCodeazAZ0942", DataUtils.trimPostalCode("Postal Code[^a-zA-Z0-9]42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal CodePostal Code42}.
   *   <li>Then return {@code PostalCodePostalCode42}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodePostalCode42_thenReturnPostalCodePostalCode42() {
    // Arrange, Act and Assert
    assertEquals("PostalCodePostalCode42", DataUtils.trimPostalCode("Postal CodePostal Code42"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal CodePostal Code}.
   *   <li>Then return {@code PostalCodePostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodePostalCode_thenReturnPostalCodePostalCode() {
    // Arrange, Act and Assert
    assertEquals("PostalCodePostalCode", DataUtils.trimPostalCode("Postal CodePostal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal CodePostal Code}.
   *   <li>Then return {@code PostalCodePostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodePostalCode_thenReturnPostalCodePostalCode2() {
    // Arrange, Act and Assert
    assertEquals("PostalCodePostalCode", DataUtils.trimPostalCode(" Postal CodePostal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code Postal Code}.
   *   <li>Then return {@code PostalCodePostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodePostalCode_thenReturnPostalCodePostalCode3() {
    // Arrange, Act and Assert
    assertEquals("PostalCodePostalCode", DataUtils.trimPostalCode("Postal Code Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal CodePostal Code}.
   *   <li>Then return {@code PostalCodePostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCodePostalCode_thenReturnPostalCodePostalCode4() {
    // Arrange, Act and Assert
    assertEquals("PostalCodePostalCode", DataUtils.trimPostalCode("Postal CodePostal Code "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code}.
   *   <li>Then return {@code PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode_thenReturnPostalCode() {
    // Arrange, Act and Assert
    assertEquals("PostalCode", DataUtils.trimPostalCode("Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code}.
   *   <li>Then return {@code PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode_thenReturnPostalCode2() {
    // Arrange, Act and Assert
    assertEquals("PostalCode", DataUtils.trimPostalCode(" Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code}.
   *   <li>Then return {@code PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode_thenReturnPostalCode3() {
    // Arrange, Act and Assert
    assertEquals("PostalCode", DataUtils.trimPostalCode("Postal Code "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code}.
   *   <li>Then return {@code PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode_thenReturnPostalCode4() {
    // Arrange, Act and Assert
    assertEquals("PostalCode", DataUtils.trimPostalCode("  Postal Code"));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code}.
   *   <li>Then return {@code PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode_thenReturnPostalCode5() {
    // Arrange, Act and Assert
    assertEquals("PostalCode", DataUtils.trimPostalCode(" Postal Code "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When {@code Postal Code}.
   *   <li>Then return {@code PostalCode}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenPostalCode_thenReturnPostalCode6() {
    // Arrange, Act and Assert
    assertEquals("PostalCode", DataUtils.trimPostalCode("Postal Code  "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When space space space.
   *   <li>Then return empty string.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenSpaceSpaceSpace_thenReturnEmptyString() {
    // Arrange, Act and Assert
    assertEquals("", DataUtils.trimPostalCode("   "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When space space.
   *   <li>Then return empty string.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenSpaceSpace_thenReturnEmptyString() {
    // Arrange, Act and Assert
    assertEquals("", DataUtils.trimPostalCode("  "));
  }

  /**
   * Test {@link DataUtils#trimPostalCode(String)}.
   *
   * <ul>
   *   <li>When space.
   *   <li>Then return empty string.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#trimPostalCode(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DataUtils.trimPostalCode(String)"})
  public void testTrimPostalCode_whenSpace_thenReturnEmptyString() {
    // Arrange, Act and Assert
    assertEquals("", DataUtils.trimPostalCode(" "));
  }

  /**
   * Test {@link DataUtils#getWeight(double, MerchantStore, String)}.
   *
   * <ul>
   *   <li>Given {@code KG}.
   *   <li>When {@link MerchantStore} {@link MerchantStore#getWeightunitcode()} return {@code KG}.
   *   <li>Then return {@code 2.2}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#getWeight(double, MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"double DataUtils.getWeight(double, MerchantStore, String)"})
  public void testGetWeight_givenKg_whenMerchantStoreGetWeightunitcodeReturnKg_thenReturn22() {
    // Arrange
    MerchantStore store = mock(MerchantStore.class);
    when(store.getWeightunitcode()).thenReturn("KG");

    // Act
    double actualWeight = DataUtils.getWeight(2.2d, store, "Base");

    // Assert
    verify(store).getWeightunitcode();
    assertEquals(2.2d, actualWeight, 0.0);
  }

  /**
   * Test {@link DataUtils#getWeight(double, MerchantStore, String)}.
   *
   * <ul>
   *   <li>Given {@code LB}.
   *   <li>When {@link MerchantStore} {@link MerchantStore#getWeightunitcode()} return {@code LB}.
   *   <li>Then return {@code 2.2}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#getWeight(double, MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"double DataUtils.getWeight(double, MerchantStore, String)"})
  public void testGetWeight_givenLb_whenMerchantStoreGetWeightunitcodeReturnLb_thenReturn22() {
    // Arrange
    MerchantStore store = mock(MerchantStore.class);
    when(store.getWeightunitcode()).thenReturn("LB");

    // Act
    double actualWeight = DataUtils.getWeight(2.2d, store, "LB");

    // Assert
    verify(store).getWeightunitcode();
    assertEquals(2.2d, actualWeight, 0.0);
  }

  /**
   * Test {@link DataUtils#getWeight(double, MerchantStore, String)}.
   *
   * <ul>
   *   <li>Given {@code Weightunitcode}.
   *   <li>When {@code 2.2}.
   *   <li>Then return {@code 4.84}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#getWeight(double, MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"double DataUtils.getWeight(double, MerchantStore, String)"})
  public void testGetWeight_givenWeightunitcode_when22_thenReturn484() {
    // Arrange
    MerchantStore store = mock(MerchantStore.class);
    when(store.getWeightunitcode()).thenReturn("Weightunitcode");

    // Act
    double actualWeight = DataUtils.getWeight(2.2d, store, "LB");

    // Assert
    verify(store).getWeightunitcode();
    assertEquals(4.84d, actualWeight, 0.0);
  }

  /**
   * Test {@link DataUtils#getWeight(double, MerchantStore, String)}.
   *
   * <ul>
   *   <li>Then return {@code 4.55}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#getWeight(double, MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"double DataUtils.getWeight(double, MerchantStore, String)"})
  public void testGetWeight_thenReturn455() {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone);

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(parent2);
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Store Logo");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Storecity");
    parent3.setStorename("Storename");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Storestateprovince");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(zone2);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone3);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country5);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country);
    store.setCurrency(currency);
    store.setCurrencyFormatNational(true);
    store.setDateBusinessSince("2020-03-01");
    store.setDefaultLanguage(defaultLanguage);
    store.setDomainName("Domain Name");
    store.setId(1);
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setParent(parent3);
    store.setRetailer(true);
    store.setSeizeunitcode("42");
    store.setStoreEmailAddress("42 Main St");
    store.setStoreLogo("Store Logo");
    store.setStoreTemplate("Store Template");
    store.setStoreaddress("42 Main St");
    store.setStorecity("Storecity");
    store.setStorename("Storename");
    store.setStorephone("6625550144");
    store.setStorepostalcode("Storepostalcode");
    store.setStores(new HashSet<>());
    store.setStorestateprovince("Storestateprovince");
    store.setUseCache(true);
    store.setWeightunitcode("42");
    store.setZone(zone3);

    // Act
    double actualWeight = DataUtils.getWeight(10.0d, store, "Base");

    // Assert
    assertEquals(4.55d, actualWeight, 0.0);
  }

  /**
   * Test {@link DataUtils#getMeasure(double, MerchantStore, String)}.
   *
   * <ul>
   *   <li>Given {@code CM}.
   *   <li>When ten.
   *   <li>Then return ten.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#getMeasure(double, MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"double DataUtils.getMeasure(double, MerchantStore, String)"})
  public void testGetMeasure_givenCm_whenTen_thenReturnTen() {
    // Arrange
    MerchantStore store = mock(MerchantStore.class);
    when(store.getSeizeunitcode()).thenReturn("CM");

    // Act
    double actualMeasure = DataUtils.getMeasure(10.0d, store, "Base");

    // Assert
    verify(store).getSeizeunitcode();
    assertEquals(10.0d, actualMeasure, 0.0);
  }

  /**
   * Test {@link DataUtils#getMeasure(double, MerchantStore, String)}.
   *
   * <ul>
   *   <li>Given {@code IN}.
   *   <li>When {@code 2.54}.
   *   <li>Then return {@code 2.54}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#getMeasure(double, MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"double DataUtils.getMeasure(double, MerchantStore, String)"})
  public void testGetMeasure_givenIn_when254_thenReturn254() {
    // Arrange
    MerchantStore store = mock(MerchantStore.class);
    when(store.getSeizeunitcode()).thenReturn("IN");

    // Act
    double actualMeasure = DataUtils.getMeasure(2.54d, store, "IN");

    // Assert
    verify(store).getSeizeunitcode();
    assertEquals(2.54d, actualMeasure, 0.0);
  }

  /**
   * Test {@link DataUtils#getMeasure(double, MerchantStore, String)}.
   *
   * <ul>
   *   <li>Given {@code Seizeunitcode}.
   *   <li>When {@code 2.54}.
   *   <li>Then return {@code 6.45}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#getMeasure(double, MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"double DataUtils.getMeasure(double, MerchantStore, String)"})
  public void testGetMeasure_givenSeizeunitcode_when254_thenReturn645() {
    // Arrange
    MerchantStore store = mock(MerchantStore.class);
    when(store.getSeizeunitcode()).thenReturn("Seizeunitcode");

    // Act
    double actualMeasure = DataUtils.getMeasure(2.54d, store, "IN");

    // Assert
    verify(store).getSeizeunitcode();
    assertEquals(6.45d, actualMeasure, 0.0);
  }

  /**
   * Test {@link DataUtils#getMeasure(double, MerchantStore, String)}.
   *
   * <ul>
   *   <li>Then return {@code 3.9}.
   * </ul>
   *
   * <p>Method under test: {@link DataUtils#getMeasure(double, MerchantStore, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"double DataUtils.getMeasure(double, MerchantStore, String)"})
  public void testGetMeasure_thenReturn39() {
    // Arrange
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");

    GeoZone geoZone = new GeoZone();
    geoZone.setCode("Code");
    geoZone.setCountries(new ArrayList<>());
    geoZone.setDescriptions(new ArrayList<>());
    geoZone.setId(1L);
    geoZone.setName("Name");

    Country country = new Country();
    country.setDescriptions(new HashSet<>());
    country.setGeoZone(geoZone);
    country.setId(1);
    country.setIsoCode("Iso Code");
    country.setName("Name");
    country.setSupported(true);
    country.setZones(new HashSet<>());

    Currency currency = new Currency();
    currency.setId(1L);
    currency.setName("Name");
    currency.setSupported(true);

    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    Language defaultLanguage = new Language();
    defaultLanguage.setAuditSection(auditSection);
    defaultLanguage.setCode("Code");
    defaultLanguage.setId(1);
    defaultLanguage.setSortOrder(1);

    AuditSection audit2 = new AuditSection();
    audit2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit2.setModifiedBy("JaneDoe");

    GeoZone geoZone2 = new GeoZone();
    geoZone2.setCode("Code");
    geoZone2.setCountries(new ArrayList<>());
    geoZone2.setDescriptions(new ArrayList<>());
    geoZone2.setId(1L);
    geoZone2.setName("Name");

    Country country2 = new Country();
    country2.setDescriptions(new HashSet<>());
    country2.setGeoZone(geoZone2);
    country2.setId(1);
    country2.setIsoCode("Iso Code");
    country2.setName("Name");
    country2.setSupported(true);
    country2.setZones(new HashSet<>());

    Currency currency2 = new Currency();
    currency2.setId(1L);
    currency2.setName("Name");
    currency2.setSupported(true);

    AuditSection auditSection2 = new AuditSection();
    auditSection2.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection2.setModifiedBy("JaneDoe");

    Language defaultLanguage2 = new Language();
    defaultLanguage2.setAuditSection(auditSection2);
    defaultLanguage2.setCode("Code");
    defaultLanguage2.setId(1);
    defaultLanguage2.setSortOrder(1);

    AuditSection audit3 = new AuditSection();
    audit3.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit3.setModifiedBy("JaneDoe");

    Country country3 = new Country();
    country3.setDescriptions(new HashSet<>());
    country3.setGeoZone(new GeoZone());
    country3.setId(1);
    country3.setIsoCode("Iso Code");
    country3.setName("Name");
    country3.setSupported(true);
    country3.setZones(new HashSet<>());

    Currency currency3 = new Currency();
    currency3.setId(1L);
    currency3.setName("Name");
    currency3.setSupported(true);

    Language defaultLanguage3 = new Language();
    defaultLanguage3.setAuditSection(new AuditSection());
    defaultLanguage3.setCode("Code");
    defaultLanguage3.setId(1);
    defaultLanguage3.setSortOrder(1);

    MerchantStore parent = new MerchantStore();
    parent.setAuditSection(new AuditSection());
    parent.setCode("Code");
    parent.setContinueshoppingurl("https://example.org/example");
    parent.setCountry(new Country());
    parent.setCurrency(new Currency());
    parent.setCurrencyFormatNational(true);
    parent.setDateBusinessSince("2020-03-01");
    parent.setDefaultLanguage(new Language());
    parent.setDomainName("Domain Name");
    parent.setId(1);
    parent.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent.setInvoiceTemplate("Invoice Template");
    parent.setLanguages(new ArrayList<>());
    parent.setParent(new MerchantStore());
    parent.setRetailer(true);
    parent.setSeizeunitcode("42");
    parent.setStoreEmailAddress("42 Main St");
    parent.setStoreLogo("Store Logo");
    parent.setStoreTemplate("Store Template");
    parent.setStoreaddress("42 Main St");
    parent.setStorecity("Storecity");
    parent.setStorename("Storename");
    parent.setStorephone("6625550144");
    parent.setStorepostalcode("Storepostalcode");
    parent.setStores(new HashSet<>());
    parent.setStorestateprovince("Storestateprovince");
    parent.setUseCache(true);
    parent.setWeightunitcode("42");
    parent.setZone(new Zone());

    Zone zone = new Zone();
    zone.setCode("Code");
    zone.setCountry(new Country());
    zone.setDescriptons(new ArrayList<>());
    zone.setId(1L);
    zone.setName("Name");

    MerchantStore parent2 = new MerchantStore();
    parent2.setAuditSection(audit3);
    parent2.setCode("Code");
    parent2.setContinueshoppingurl("https://example.org/example");
    parent2.setCountry(country3);
    parent2.setCurrency(currency3);
    parent2.setCurrencyFormatNational(true);
    parent2.setDateBusinessSince("2020-03-01");
    parent2.setDefaultLanguage(defaultLanguage3);
    parent2.setDomainName("Domain Name");
    parent2.setId(1);
    parent2.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent2.setInvoiceTemplate("Invoice Template");
    parent2.setLanguages(new ArrayList<>());
    parent2.setParent(parent);
    parent2.setRetailer(true);
    parent2.setSeizeunitcode("42");
    parent2.setStoreEmailAddress("42 Main St");
    parent2.setStoreLogo("Store Logo");
    parent2.setStoreTemplate("Store Template");
    parent2.setStoreaddress("42 Main St");
    parent2.setStorecity("Storecity");
    parent2.setStorename("Storename");
    parent2.setStorephone("6625550144");
    parent2.setStorepostalcode("Storepostalcode");
    parent2.setStores(new HashSet<>());
    parent2.setStorestateprovince("Storestateprovince");
    parent2.setUseCache(true);
    parent2.setWeightunitcode("42");
    parent2.setZone(zone);

    Country country4 = new Country();
    country4.setDescriptions(new HashSet<>());
    country4.setGeoZone(new GeoZone());
    country4.setId(1);
    country4.setIsoCode("Iso Code");
    country4.setName("Name");
    country4.setSupported(true);
    country4.setZones(new HashSet<>());

    Zone zone2 = new Zone();
    zone2.setCode("Code");
    zone2.setCountry(country4);
    zone2.setDescriptons(new ArrayList<>());
    zone2.setId(1L);
    zone2.setName("Name");

    MerchantStore parent3 = new MerchantStore();
    parent3.setAuditSection(audit2);
    parent3.setCode("Code");
    parent3.setContinueshoppingurl("https://example.org/example");
    parent3.setCountry(country2);
    parent3.setCurrency(currency2);
    parent3.setCurrencyFormatNational(true);
    parent3.setDateBusinessSince("2020-03-01");
    parent3.setDefaultLanguage(defaultLanguage2);
    parent3.setDomainName("Domain Name");
    parent3.setId(1);
    parent3.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    parent3.setInvoiceTemplate("Invoice Template");
    parent3.setLanguages(new ArrayList<>());
    parent3.setParent(parent2);
    parent3.setRetailer(true);
    parent3.setSeizeunitcode("42");
    parent3.setStoreEmailAddress("42 Main St");
    parent3.setStoreLogo("Store Logo");
    parent3.setStoreTemplate("Store Template");
    parent3.setStoreaddress("42 Main St");
    parent3.setStorecity("Storecity");
    parent3.setStorename("Storename");
    parent3.setStorephone("6625550144");
    parent3.setStorepostalcode("Storepostalcode");
    parent3.setStores(new HashSet<>());
    parent3.setStorestateprovince("Storestateprovince");
    parent3.setUseCache(true);
    parent3.setWeightunitcode("42");
    parent3.setZone(zone2);

    GeoZone geoZone3 = new GeoZone();
    geoZone3.setCode("Code");
    geoZone3.setCountries(new ArrayList<>());
    geoZone3.setDescriptions(new ArrayList<>());
    geoZone3.setId(1L);
    geoZone3.setName("Name");

    Country country5 = new Country();
    country5.setDescriptions(new HashSet<>());
    country5.setGeoZone(geoZone3);
    country5.setId(1);
    country5.setIsoCode("Iso Code");
    country5.setName("Name");
    country5.setSupported(true);
    country5.setZones(new HashSet<>());

    Zone zone3 = new Zone();
    zone3.setCode("Code");
    zone3.setCountry(country5);
    zone3.setDescriptons(new ArrayList<>());
    zone3.setId(1L);
    zone3.setName("Name");

    MerchantStore store = new MerchantStore();
    store.setAuditSection(audit);
    store.setCode("Code");
    store.setContinueshoppingurl("https://example.org/example");
    store.setCountry(country);
    store.setCurrency(currency);
    store.setCurrencyFormatNational(true);
    store.setDateBusinessSince("2020-03-01");
    store.setDefaultLanguage(defaultLanguage);
    store.setDomainName("Domain Name");
    store.setId(1);
    store.setInBusinessSince(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    store.setInvoiceTemplate("Invoice Template");
    store.setLanguages(new ArrayList<>());
    store.setParent(parent3);
    store.setRetailer(true);
    store.setSeizeunitcode("42");
    store.setStoreEmailAddress("42 Main St");
    store.setStoreLogo("Store Logo");
    store.setStoreTemplate("Store Template");
    store.setStoreaddress("42 Main St");
    store.setStorecity("Storecity");
    store.setStorename("Storename");
    store.setStorephone("6625550144");
    store.setStorepostalcode("Storepostalcode");
    store.setStores(new HashSet<>());
    store.setStorestateprovince("Storestateprovince");
    store.setUseCache(true);
    store.setWeightunitcode("42");
    store.setZone(zone3);

    // Act
    double actualMeasure = DataUtils.getMeasure(10.0d, store, "Base");

    // Assert
    assertEquals(3.9d, actualMeasure, 0.0);
  }
}
