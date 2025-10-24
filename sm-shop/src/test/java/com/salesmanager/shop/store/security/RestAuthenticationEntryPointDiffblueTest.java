package com.salesmanager.shop.store.security;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.store.security.common.CustomAuthenticationException;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.catalina.filters.AddDefaultCharsetFilter;
import org.apache.catalina.filters.AddDefaultCharsetFilter.ResponseWrapper;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.security.core.AuthenticationException;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {RestAuthenticationEntryPoint.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class RestAuthenticationEntryPointDiffblueTest {
  @Autowired private RestAuthenticationEntryPoint restAuthenticationEntryPoint;

  /**
   * Test {@link RestAuthenticationEntryPoint#commence(HttpServletRequest, HttpServletResponse,
   * AuthenticationException)}.
   *
   * <ul>
   *   <li>When {@link ResponseWrapper} {@link ResponseWrapper#sendError(int, String)} does nothing.
   *   <li>Then calls {@link ResponseWrapper#sendError(int, String)}.
   * </ul>
   *
   * <p>Method under test: {@link RestAuthenticationEntryPoint#commence(HttpServletRequest,
   * HttpServletResponse, AuthenticationException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void RestAuthenticationEntryPoint.commence(HttpServletRequest, HttpServletResponse, AuthenticationException)"
  })
  public void testCommence_whenResponseWrapperSendErrorDoesNothing_thenCallsSendError()
      throws IOException, ServletException {
    // Arrange
    XssHttpServletRequestWrapper request =
        new XssHttpServletRequestWrapper(new MockHttpServletRequest());
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).sendError(anyInt(), Mockito.<String>any());

    // Act
    restAuthenticationEntryPoint.commence(
        request, response, new CustomAuthenticationException("Msg"));

    // Assert
    verify(response).sendError(401, "Unauthorized");
  }

  /**
   * Test {@link RestAuthenticationEntryPoint#getOrder()}.
   *
   * <p>Method under test: {@link RestAuthenticationEntryPoint#getOrder()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"int RestAuthenticationEntryPoint.getOrder()"})
  public void testGetOrder() {
    // Arrange, Act and Assert
    assertEquals(1, new RestAuthenticationEntryPoint().getOrder());
  }
}
