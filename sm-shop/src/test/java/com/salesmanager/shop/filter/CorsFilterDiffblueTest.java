package com.salesmanager.shop.filter;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.Collection;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {CorsFilter.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class CorsFilterDiffblueTest {
  @Autowired private CorsFilter corsFilter;

  /**
   * Test {@link CorsFilter#preHandle(HttpServletRequest, HttpServletResponse, Object)}.
   *
   * <ul>
   *   <li>Given empty string.
   * </ul>
   *
   * <p>Method under test: {@link CorsFilter#preHandle(HttpServletRequest, HttpServletResponse,
   * Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean CorsFilter.preHandle(HttpServletRequest, HttpServletResponse, Object)"
  })
  public void testPreHandle_givenEmptyString() throws Exception {
    // Arrange
    XssHttpServletRequestWrapper request = mock(XssHttpServletRequestWrapper.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    MockHttpServletResponse response = new MockHttpServletResponse();

    // Act
    boolean actualPreHandleResult = corsFilter.preHandle(request2, response, "Handler");

    // Assert
    verify(request).getHeader("origin");
    Collection<String> headerNames = response.getHeaderNames();
    assertEquals(3, headerNames.size());
    assertTrue(headerNames instanceof Set);
    assertTrue(actualPreHandleResult);
    assertTrue(headerNames.contains("Access-Control-Allow-Headers"));
    assertTrue(headerNames.contains("Access-Control-Allow-Methods"));
    assertTrue(headerNames.contains("Access-Control-Allow-Origin"));
  }

  /**
   * Test {@link CorsFilter#preHandle(HttpServletRequest, HttpServletResponse, Object)}.
   *
   * <ul>
   *   <li>Given {@code https://example.org/example}.
   *   <li>Then calls {@link XssHttpServletRequestWrapper#getHeader(String)}.
   * </ul>
   *
   * <p>Method under test: {@link CorsFilter#preHandle(HttpServletRequest, HttpServletResponse,
   * Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean CorsFilter.preHandle(HttpServletRequest, HttpServletResponse, Object)"
  })
  public void testPreHandle_givenHttpsExampleOrgExample_thenCallsGetHeader() throws Exception {
    // Arrange
    XssHttpServletRequestWrapper request = mock(XssHttpServletRequestWrapper.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");
    XssHttpServletRequestWrapper request2 = new XssHttpServletRequestWrapper(request);
    MockHttpServletResponse response = new MockHttpServletResponse();

    // Act
    boolean actualPreHandleResult = corsFilter.preHandle(request2, response, "Handler");

    // Assert
    verify(request, atLeast(1)).getHeader("origin");
    Collection<String> headerNames = response.getHeaderNames();
    assertEquals(3, headerNames.size());
    assertTrue(headerNames instanceof Set);
    assertTrue(actualPreHandleResult);
    assertTrue(headerNames.contains("Access-Control-Allow-Headers"));
    assertTrue(headerNames.contains("Access-Control-Allow-Methods"));
    assertTrue(headerNames.contains("Access-Control-Allow-Origin"));
  }

  /**
   * Test {@link CorsFilter#preHandle(HttpServletRequest, HttpServletResponse, Object)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequest#MockHttpServletRequest()}.
   * </ul>
   *
   * <p>Method under test: {@link CorsFilter#preHandle(HttpServletRequest, HttpServletResponse,
   * Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean CorsFilter.preHandle(HttpServletRequest, HttpServletResponse, Object)"
  })
  public void testPreHandle_whenMockHttpServletRequest() throws Exception {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();
    MockHttpServletResponse response = new MockHttpServletResponse();

    // Act
    boolean actualPreHandleResult = corsFilter.preHandle(request, response, "Handler");

    // Assert
    Collection<String> headerNames = response.getHeaderNames();
    assertEquals(3, headerNames.size());
    assertTrue(headerNames instanceof Set);
    assertTrue(actualPreHandleResult);
    assertTrue(headerNames.contains("Access-Control-Allow-Headers"));
    assertTrue(headerNames.contains("Access-Control-Allow-Methods"));
    assertTrue(headerNames.contains("Access-Control-Allow-Origin"));
  }
}
