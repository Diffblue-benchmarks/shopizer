package com.salesmanager.shop.utils;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpSession;

public class SessionUtilDiffblueTest {
  /**
   * Test {@link SessionUtil#getSessionAttribute(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link SessionUtil#getSessionAttribute(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object SessionUtil.getSessionAttribute(String, HttpServletRequest)"})
  public void testGetSessionAttribute_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        SessionUtil.getSessionAttribute(
            "Key", new XssHttpServletRequestWrapper(new MockHttpServletRequest())));
  }

  /**
   * Test {@link SessionUtil#setSessionAttribute(String, Object, HttpServletRequest)}.
   *
   * <p>Method under test: {@link SessionUtil#setSessionAttribute(String, Object,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void SessionUtil.setSessionAttribute(String, Object, HttpServletRequest)"})
  public void testSetSessionAttribute() {
    // Arrange
    XssHttpServletRequestWrapper request =
        new XssHttpServletRequestWrapper(new MockHttpServletRequest());

    // Act
    SessionUtil.setSessionAttribute("Key", "Value", request);

    // Assert
    HttpSession session = request.getSession();
    assertTrue(session instanceof MockHttpSession);
    assertArrayEquals(new String[] {"Key"}, session.getValueNames());
  }
}
