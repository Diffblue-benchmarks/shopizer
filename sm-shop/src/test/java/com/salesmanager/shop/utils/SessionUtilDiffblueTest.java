package com.salesmanager.shop.utils;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import javax.servlet.http.HttpServletRequest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.mock.web.MockHttpServletRequest;

public class SessionUtilDiffblueTest {
  /**
   * Test {@link SessionUtil#getSessionAttribute(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>When {@link MockHttpServletRequest#MockHttpServletRequest()}.
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link SessionUtil#getSessionAttribute(String, HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "java.lang.Object SessionUtil.getSessionAttribute(String, HttpServletRequest)"
  })
  public void testGetSessionAttribute_whenMockHttpServletRequest_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(SessionUtil.getSessionAttribute("Key", new MockHttpServletRequest()));
  }
}
