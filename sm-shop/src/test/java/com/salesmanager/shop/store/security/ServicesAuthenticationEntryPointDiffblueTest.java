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

@ContextConfiguration(classes = {ServicesAuthenticationEntryPoint.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ServicesAuthenticationEntryPointDiffblueTest {
  @Autowired private ServicesAuthenticationEntryPoint servicesAuthenticationEntryPoint;

  /**
   * Test {@link ServicesAuthenticationEntryPoint#commence(HttpServletRequest, HttpServletResponse,
   * AuthenticationException)}.
   *
   * <ul>
   *   <li>When {@link ResponseWrapper} {@link ResponseWrapper#sendError(int, String)} does nothing.
   *   <li>Then calls {@link ResponseWrapper#sendError(int, String)}.
   * </ul>
   *
   * <p>Method under test: {@link ServicesAuthenticationEntryPoint#commence(HttpServletRequest,
   * HttpServletResponse, AuthenticationException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ServicesAuthenticationEntryPoint.commence(HttpServletRequest, HttpServletResponse, AuthenticationException)"
  })
  public void testCommence_whenResponseWrapperSendErrorDoesNothing_thenCallsSendError()
      throws IOException {
    // Arrange
    XssHttpServletRequestWrapper request =
        new XssHttpServletRequestWrapper(new MockHttpServletRequest());
    ResponseWrapper response = mock(ResponseWrapper.class);
    doNothing().when(response).sendError(anyInt(), Mockito.<String>any());

    // Act
    servicesAuthenticationEntryPoint.commence(
        request, response, new CustomAuthenticationException("Msg"));

    // Assert
    verify(response).sendError(401, "Unauthorized");
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ServicesAuthenticationEntryPoint}
   *   <li>{@link ServicesAuthenticationEntryPoint#getOrder()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ServicesAuthenticationEntryPoint.<init>()",
    "int ServicesAuthenticationEntryPoint.getOrder()"
  })
  public void testGettersAndSetters() {
    // Arrange, Act and Assert
    assertEquals(0, new ServicesAuthenticationEntryPoint().getOrder());
  }
}
