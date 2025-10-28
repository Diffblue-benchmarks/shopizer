package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.mock.web.MockHttpServletRequest;

public class DateUtilDiffblueTest {
  /**
   * Test {@link DateUtil#formatYear(Date)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link DateUtil#formatYear(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DateUtil.formatYear(Date)"})
  public void testFormatYear_whenNull_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(DateUtil.formatYear(null));
  }

  /**
   * Test {@link DateUtil#formatLongDate(Date)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link DateUtil#formatLongDate(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DateUtil.formatLongDate(Date)"})
  public void testFormatLongDate_whenNull_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(DateUtil.formatLongDate(null));
  }

  /**
   * Test {@link DateUtil#formatDateMonthString(Date)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link DateUtil#formatDateMonthString(Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String DateUtil.formatDateMonthString(Date)"})
  public void testFormatDateMonthString_whenNull_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(DateUtil.formatDateMonthString(null));
  }

  /**
   * Test {@link DateUtil#getDate(String)} with {@code String}.
   *
   * <ul>
   *   <li>Then return {@link SimpleDateFormat#SimpleDateFormat(String)} with {@code yyyy-MM-dd}
   *       format is {@code 2020-03-01}.
   * </ul>
   *
   * <p>Method under test: {@link DateUtil#getDate(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Date DateUtil.getDate(String)"})
  public void testGetDateWithString_thenReturnSimpleDateFormatWithYyyyMmDdFormatIs20200301()
      throws Exception {
    // Arrange and Act
    Date actualDate = DateUtil.getDate("2020-03-01");

    // Assert
    assertEquals("2020-03-01", new SimpleDateFormat("yyyy-MM-dd").format(actualDate));
  }

  /**
   * Test {@link DateUtil#dateBeforeEqualsDate(Date, Date)}.
   *
   * <p>Method under test: {@link DateUtil#dateBeforeEqualsDate(Date, Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean DateUtil.dateBeforeEqualsDate(Date, Date)"})
  public void testDateBeforeEqualsDate() {
    // Arrange
    LocalDate ofYearDayResult = LocalDate.ofYearDay(1, 1);
    Date firstDate = Date.from(ofYearDayResult.atStartOfDay().atZone(ZoneOffset.UTC).toInstant());

    // Act and Assert
    assertTrue(
        DateUtil.dateBeforeEqualsDate(
            firstDate,
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant())));
  }

  /**
   * Test {@link DateUtil#dateBeforeEqualsDate(Date, Date)}.
   *
   * <ul>
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link DateUtil#dateBeforeEqualsDate(Date, Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean DateUtil.dateBeforeEqualsDate(Date, Date)"})
  public void testDateBeforeEqualsDate_thenReturnTrue() {
    // Arrange
    Date firstDate =
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant());

    // Act and Assert
    assertTrue(
        DateUtil.dateBeforeEqualsDate(
            firstDate,
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant())));
  }

  /**
   * Test {@link DateUtil#dateBeforeEqualsDate(Date, Date)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link DateUtil#dateBeforeEqualsDate(Date, Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean DateUtil.dateBeforeEqualsDate(Date, Date)"})
  public void testDateBeforeEqualsDate_whenNull_thenReturnTrue() {
    // Arrange, Act and Assert
    assertTrue(
        DateUtil.dateBeforeEqualsDate(
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()),
            null));
  }

  /**
   * Test {@link DateUtil#dateBeforeEqualsDate(Date, Date)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link DateUtil#dateBeforeEqualsDate(Date, Date)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean DateUtil.dateBeforeEqualsDate(Date, Date)"})
  public void testDateBeforeEqualsDate_whenNull_thenReturnTrue2() {
    // Arrange, Act and Assert
    assertTrue(
        DateUtil.dateBeforeEqualsDate(
            null,
            Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant())));
  }

  /**
   * Test {@link DateUtil#processPostedDates(HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequest#MockHttpServletRequest()}.
   *   <li>Then {@link DateUtil} (default constructor) EndDate is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link DateUtil#processPostedDates(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void DateUtil.processPostedDates(HttpServletRequest)"})
  public void testProcessPostedDates_whenMockHttpServletRequest_thenDateUtilEndDateIsNull() {
    // Arrange
    DateUtil dateUtil = new DateUtil();

    // Act
    dateUtil.processPostedDates(new MockHttpServletRequest());

    // Assert
    assertNull(dateUtil.getEndDate());
    assertNull(dateUtil.getStartDate());
  }
}
