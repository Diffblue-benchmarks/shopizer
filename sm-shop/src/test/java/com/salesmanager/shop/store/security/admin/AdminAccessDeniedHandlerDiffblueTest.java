package com.salesmanager.shop.store.security.admin;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import java.io.IOException;
import java.util.Collection;
import java.util.Set;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.access.AccessDeniedException;

public class AdminAccessDeniedHandlerDiffblueTest {
  /**
   * Test {@link AdminAccessDeniedHandler#handle(HttpServletRequest, HttpServletResponse,
   * AccessDeniedException)}.
   *
   * <ul>
   *   <li>Then {@link MockHttpServletResponse} (default constructor) HeaderNames size is one.
   * </ul>
   *
   * <p>Method under test: {@link AdminAccessDeniedHandler#handle(HttpServletRequest,
   * HttpServletResponse, AccessDeniedException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AdminAccessDeniedHandler.handle(HttpServletRequest, HttpServletResponse, AccessDeniedException)"
  })
  public void testHandle_thenMockHttpServletResponseHeaderNamesSizeIsOne()
      throws IOException, ServletException {
    // Arrange
    AdminAccessDeniedHandler adminAccessDeniedHandler = new AdminAccessDeniedHandler();
    XssHttpServletRequestWrapper request =
        new XssHttpServletRequestWrapper(new MockHttpServletRequest());
    MockHttpServletResponse response = new MockHttpServletResponse();

    // Act
    adminAccessDeniedHandler.handle(request, response, new AccessDeniedException("Msg"));

    // Assert
    Collection<String> headerNames = response.getHeaderNames();
    assertEquals(1, headerNames.size());
    assertTrue(headerNames instanceof Set);
    assertEquals("null", response.getRedirectedUrl());
    assertEquals(302, response.getStatus());
    assertTrue(headerNames.contains("Location"));
    assertTrue(response.isCommitted());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link AdminAccessDeniedHandler}
   *   <li>{@link AdminAccessDeniedHandler#setAccessDeniedUrl(String)}
   *   <li>{@link AdminAccessDeniedHandler#getAccessDeniedUrl()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AdminAccessDeniedHandler.<init>()",
    "String AdminAccessDeniedHandler.getAccessDeniedUrl()",
    "void AdminAccessDeniedHandler.setAccessDeniedUrl(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AdminAccessDeniedHandler actualAdminAccessDeniedHandler = new AdminAccessDeniedHandler();
    actualAdminAccessDeniedHandler.setAccessDeniedUrl("https://example.org/example");

    // Assert
    assertEquals(
        "https://example.org/example", actualAdminAccessDeniedHandler.getAccessDeniedUrl());
  }
}
