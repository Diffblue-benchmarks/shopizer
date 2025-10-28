package com.salesmanager.shop.store.security;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.store.security.common.CustomAuthenticationException;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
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
   * <p>Method under test: {@link RestAuthenticationEntryPoint#commence(HttpServletRequest,
   * HttpServletResponse, AuthenticationException)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void RestAuthenticationEntryPoint.commence(HttpServletRequest, HttpServletResponse, AuthenticationException)"
  })
  public void testCommence() throws IOException, ServletException {
    // Arrange
    MockHttpServletRequest request = new MockHttpServletRequest();
    MockHttpServletResponse response = new MockHttpServletResponse();

    // Act
    restAuthenticationEntryPoint.commence(
        request, response, new CustomAuthenticationException("Msg"));

    // Assert
    assertEquals("Unauthorized", response.getErrorMessage());
    assertEquals(401, response.getStatus());
    assertTrue(response.isCommitted());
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
