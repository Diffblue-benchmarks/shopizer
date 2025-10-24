package com.salesmanager.shop.store.controller.error;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;
import org.springframework.web.servlet.ModelAndView;

@ContextConfiguration(classes = {ShopErrorController.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ShopErrorControllerDiffblueTest {
  @Autowired private ShopErrorController shopErrorController;

  /**
   * Test {@link ShopErrorController#handleException(Exception)}.
   *
   * <ul>
   *   <li>Then return ViewName is {@code error/access_denied}.
   * </ul>
   *
   * <p>Method under test: {@link ShopErrorController#handleException(Exception)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ModelAndView ShopErrorController.handleException(Exception)"})
  public void testHandleException_thenReturnViewNameIsErrorAccessDenied() {
    // Arrange and Act
    ModelAndView actualHandleExceptionResult =
        shopErrorController.handleException(new AccessDeniedException("Msg"));

    // Assert
    assertEquals("error/access_denied", actualHandleExceptionResult.getViewName());
    assertNull(actualHandleExceptionResult.getStatus());
    assertNull(actualHandleExceptionResult.getView());
    assertFalse(actualHandleExceptionResult.isEmpty());
    Map<String, Object> model = actualHandleExceptionResult.getModel();
    assertTrue(model.isEmpty());
    assertTrue(actualHandleExceptionResult.hasView());
    assertTrue(actualHandleExceptionResult.isReference());
    assertSame(model, actualHandleExceptionResult.getModelMap());
  }

  /**
   * Test {@link ShopErrorController#handleCatchAllException(Model)}.
   *
   * <p>Method under test: {@link ShopErrorController#handleCatchAllException(Model)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"ModelAndView ShopErrorController.handleCatchAllException(Model)"})
  public void testHandleCatchAllException() {
    // Arrange and Act
    ModelAndView actualHandleCatchAllExceptionResult =
        shopErrorController.handleCatchAllException(new ConcurrentModel());

    // Assert
    assertEquals("error/generic_error", actualHandleCatchAllExceptionResult.getViewName());
    assertNull(actualHandleCatchAllExceptionResult.getStatus());
    assertNull(actualHandleCatchAllExceptionResult.getView());
    assertFalse(actualHandleCatchAllExceptionResult.isEmpty());
    Map<String, Object> model = actualHandleCatchAllExceptionResult.getModel();
    assertTrue(model.isEmpty());
    assertTrue(actualHandleCatchAllExceptionResult.hasView());
    assertTrue(actualHandleCatchAllExceptionResult.isReference());
    assertSame(model, actualHandleCatchAllExceptionResult.getModelMap());
  }
}
