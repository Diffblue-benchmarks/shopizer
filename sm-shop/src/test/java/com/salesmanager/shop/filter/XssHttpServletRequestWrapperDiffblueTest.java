package com.salesmanager.shop.filter;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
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
    assertSame(request, new XssHttpServletRequestWrapper(request).getRequest());
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getHeader(String)}.
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getHeader(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getHeader(String)"})
  public void testGetHeader() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(
                new HttpServletRequestWrapper(
                    new XssHttpServletRequestWrapper(new MockHttpServletRequest())))
            .getHeader("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getHeader(String)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getHeader(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getHeader(String)"})
  public void testGetHeader_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(new MockHttpServletRequest())
            .getHeader("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getHeader(String)}.
   *
   * <ul>
   *   <li>Then return {@code Value}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getHeader(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getHeader(String)"})
  public void testGetHeader_thenReturnValue() {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addHeader("https://example.org/example", "Value");

    // Act and Assert
    assertEquals(
        "Value",
        new XssHttpServletRequestWrapper(request).getHeader("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getParameterValues(String)}.
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getParameterValues(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String[] XssHttpServletRequestWrapper.getParameterValues(String)"})
  public void testGetParameterValues() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(
                new HttpServletRequestWrapper(
                    new XssHttpServletRequestWrapper(new MockHttpServletRequest())))
            .getParameterValues("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getParameterValues(String)}.
   *
   * <ul>
   *   <li>Then return array of {@link String} with {@code https://example.org/example}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getParameterValues(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String[] XssHttpServletRequestWrapper.getParameterValues(String)"})
  public void testGetParameterValues_thenReturnArrayOfStringWithHttpsExampleOrgExample() {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("https://example.org/example", "https://example.org/example");

    // Act and Assert
    assertArrayEquals(
        new String[] {"https://example.org/example"},
        new XssHttpServletRequestWrapper(request)
            .getParameterValues("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getParameterValues(String)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getParameterValues(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String[] XssHttpServletRequestWrapper.getParameterValues(String)"})
  public void testGetParameterValues_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(new MockHttpServletRequest())
            .getParameterValues("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getParameter(String)}.
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getParameter(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getParameter(String)"})
  public void testGetParameter() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(
                new HttpServletRequestWrapper(
                    new XssHttpServletRequestWrapper(new MockHttpServletRequest())))
            .getParameter("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getParameter(String)}.
   *
   * <ul>
   *   <li>Then return {@code https://example.org/example}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getParameter(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getParameter(String)"})
  public void testGetParameter_thenReturnHttpsExampleOrgExample() {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();
    request.addParameter("https://example.org/example", "https://example.org/example");

    // Act and Assert
    assertEquals(
        "https://example.org/example",
        new XssHttpServletRequestWrapper(request).getParameter("https://example.org/example"));
  }

  /**
   * Test {@link XssHttpServletRequestWrapper#getParameter(String)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link XssHttpServletRequestWrapper#getParameter(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String XssHttpServletRequestWrapper.getParameter(String)"})
  public void testGetParameter_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        new XssHttpServletRequestWrapper(new MockHttpServletRequest())
            .getParameter("https://example.org/example"));
  }
}
