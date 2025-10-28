package com.salesmanager.shop.filter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.mock.web.MockHttpServletRequest;

public class XssHttpServletRequestWrapperDiffblueTest {
  /**
   * Test {@link XssHttpServletRequestWrapper#XssHttpServletRequestWrapper(HttpServletRequest)}.
   *
   * <p>Method under test: {@link
   * XssHttpServletRequestWrapper#XssHttpServletRequestWrapper(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void XssHttpServletRequestWrapper.<init>(HttpServletRequest)"})
  public void testNewXssHttpServletRequestWrapper() {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();

    // Act and Assert
    ServletRequest request2 = new XssHttpServletRequestWrapper(request).getRequest();
    assertTrue(request2 instanceof MockHttpServletRequest);
    assertSame(request, request2);
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getHeader(String)}.
   *
   * <ul>
   *   <li>Given {@link MockHttpServletRequest#MockHttpServletRequest()} addHeader {@code Name} and
   *       {@code Value}.
   *   <li>Then return {@code Value}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getHeader(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getHeader(String)"})
  public void testGetHeader_givenMockHttpServletRequestAddHeaderNameAndValue_thenReturnValue() {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addHeader("Name", "Value");

    // Act and Assert
    assertEquals("Value", new XssHttpServletRequestWrapper(request).getHeader("Name"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getHeader(String)}.
   *
   * <ul>
   *   <li>Given {@link MockHttpServletRequest#MockHttpServletRequest()} addParameter {@code &lt;}
   *       and {@code &gt;}.
   *   <li>Then return {@code Value}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getHeader(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getHeader(String)"})
  public void testGetHeader_givenMockHttpServletRequestAddParameterLtAndGt_thenReturnValue() {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("&lt;", "&gt;");
    request.addHeader("Name", "Value");

    // Act and Assert
    assertEquals("Value", new XssHttpServletRequestWrapper(request).getHeader("Name"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getHeader(String)}.
   *
   * <ul>
   *   <li>When {@code https://example.org/example}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getHeader(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getHeader(String)"})
  public void testGetHeader_whenHttpsExampleOrgExample_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(new MockHttpServletRequest())
            .getHeader("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getParameterValues(String)}.
   *
   * <ul>
   *   <li>When {@code https://example.org/example}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getParameterValues(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String[] XssHttpServletRequestWrapper.getParameterValues(String)"})
  public void testGetParameterValues_whenHttpsExampleOrgExample_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(new MockHttpServletRequest())
            .getParameterValues("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getParameter(String)}.
   *
   * <ul>
   *   <li>When {@code https://example.org/example}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getParameter(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getParameter(String)"})
  public void testGetParameter_whenHttpsExampleOrgExample_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(new MockHttpServletRequest())
            .getParameter("https://example.org/example"));
  }
}
