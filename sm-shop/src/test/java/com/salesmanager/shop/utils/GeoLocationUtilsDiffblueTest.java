package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;
import org.springframework.web.multipart.support.DefaultMultipartHttpServletRequest;

public class GeoLocationUtilsDiffblueTest {
  /**
   * Test {@link GeoLocationUtils#getClientIpAddress(HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given null.
   * </ul>
   *
   * <p>Method under test: {@link GeoLocationUtils#getClientIpAddress(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String GeoLocationUtils.getClientIpAddress(HttpServletRequest)"})
  public void testGetClientIpAddress_givenNull() {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getRemoteAddr()).thenReturn("42 Main St");
    when(request.getHeader(Mockito.<String>any())).thenReturn("\u0000");

    // Act
    String actualClientIpAddress =
        GeoLocationUtils.getClientIpAddress(new XssHttpServletRequestWrapper(request));

    // Assert
    verify(request).getRemoteAddr();
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    assertEquals("42 Main St", actualClientIpAddress);
  }

  /**
   * Test {@link GeoLocationUtils#getClientIpAddress(HttpServletRequest)}.
   *
   * <ul>
   *   <li>Given {@code unknown}.
   * </ul>
   *
   * <p>Method under test: {@link GeoLocationUtils#getClientIpAddress(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String GeoLocationUtils.getClientIpAddress(HttpServletRequest)"})
  public void testGetClientIpAddress_givenUnknown() {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getRemoteAddr()).thenReturn("42 Main St");
    when(request.getHeader(Mockito.<String>any())).thenReturn("unknown");

    // Act
    String actualClientIpAddress =
        GeoLocationUtils.getClientIpAddress(new XssHttpServletRequestWrapper(request));

    // Assert
    verify(request).getRemoteAddr();
    verify(request, atLeast(1)).getHeader(Mockito.<String>any());
    assertEquals("42 Main St", actualClientIpAddress);
  }

  /**
   * Test {@link GeoLocationUtils#getClientIpAddress(HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then return {@code https://example.org/example}.
   * </ul>
   *
   * <p>Method under test: {@link GeoLocationUtils#getClientIpAddress(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String GeoLocationUtils.getClientIpAddress(HttpServletRequest)"})
  public void testGetClientIpAddress_thenReturnHttpsExampleOrgExample() {
    // Arrange
    DefaultMultipartHttpServletRequest request = mock(DefaultMultipartHttpServletRequest.class);
    when(request.getHeader(Mockito.<String>any())).thenReturn("https://example.org/example");

    // Act
    String actualClientIpAddress =
        GeoLocationUtils.getClientIpAddress(new XssHttpServletRequestWrapper(request));

    // Assert
    verify(request).getHeader("X-Forwarded-For");
    assertEquals("https://example.org/example", actualClientIpAddress);
  }
}
