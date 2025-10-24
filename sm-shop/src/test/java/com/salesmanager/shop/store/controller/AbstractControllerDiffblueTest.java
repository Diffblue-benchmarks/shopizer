package com.salesmanager.shop.store.controller;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.content.ContentService;
import com.salesmanager.shop.controller.FilesController;
import com.salesmanager.shop.filter.XssHttpServletRequestWrapper;
import com.salesmanager.shop.store.model.paging.PaginationData;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {FilesController.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class AbstractControllerDiffblueTest {
  @Autowired private AbstractController abstractController;

  @MockBean private ContentService contentService;

  /**
   * Test {@link AbstractController#getSessionAttribute(String, HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AbstractController#getSessionAttribute(String,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object AbstractController.getSessionAttribute(String, HttpServletRequest)"})
  public void testGetSessionAttribute_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        abstractController.getSessionAttribute(
            "Key", new XssHttpServletRequestWrapper(new MockHttpServletRequest())));
  }

  /**
   * Test {@link AbstractController#setSessionAttribute(String, Object, HttpServletRequest)}.
   *
   * <p>Method under test: {@link AbstractController#setSessionAttribute(String, Object,
   * HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AbstractController.setSessionAttribute(String, Object, HttpServletRequest)"
  })
  public void testSetSessionAttribute() {
    // Arrange
    XssHttpServletRequestWrapper request =
        new XssHttpServletRequestWrapper(new MockHttpServletRequest());

    // Act
    abstractController.setSessionAttribute("Key", "Value", request);

    // Assert
    HttpSession session = request.getSession();
    assertTrue(session instanceof MockHttpSession);
    assertArrayEquals(new String[] {"Key"}, session.getValueNames());
  }

  /**
   * Test {@link AbstractController#getLanguage(HttpServletRequest)}.
   *
   * <ul>
   *   <li>Then return {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link AbstractController#getLanguage(HttpServletRequest)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.reference.language.Language AbstractController.getLanguage(HttpServletRequest)"
  })
  public void testGetLanguage_thenReturnNull() {
    // Arrange, Act and Assert
    assertNull(
        abstractController.getLanguage(
            new XssHttpServletRequestWrapper(new MockHttpServletRequest())));
  }

  /**
   * Test {@link AbstractController#createPaginaionData(int, int)}.
   *
   * <ul>
   *   <li>When three.
   *   <li>Then return CountByPage is zero.
   * </ul>
   *
   * <p>Method under test: {@link AbstractController#createPaginaionData(int, int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PaginationData AbstractController.createPaginaionData(int, int)"})
  public void testCreatePaginaionData_whenThree_thenReturnCountByPageIsZero() {
    // Arrange and Act
    PaginationData actualCreatePaginaionDataResult = abstractController.createPaginaionData(10, 3);

    // Assert
    assertEquals(0, actualCreatePaginaionDataResult.getCountByPage());
    PaginationData next = actualCreatePaginaionDataResult.getNext();
    assertEquals(0, next.getCountByPage());
    assertEquals(0, actualCreatePaginaionDataResult.getTotalCount());
    assertEquals(0, next.getTotalCount());
    assertEquals(0, actualCreatePaginaionDataResult.getTotalPages());
    assertEquals(0, next.getTotalPages());
    assertEquals(1, actualCreatePaginaionDataResult.getPageNumber());
    assertEquals(1, next.getPageNumber());
    assertEquals(10, actualCreatePaginaionDataResult.getCurrentPage());
    assertEquals(28, actualCreatePaginaionDataResult.getOffset());
    assertEquals(3, next.getCurrentPage());
    assertEquals(3, actualCreatePaginaionDataResult.getPageSize());
    assertEquals(3, next.getPageSize());
    assertEquals(7, next.getOffset());
  }

  /**
   * Test {@link AbstractController#calculatePaginaionData(PaginationData, int, int)}.
   *
   * <p>Method under test: {@link AbstractController#calculatePaginaionData(PaginationData, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PaginationData AbstractController.calculatePaginaionData(PaginationData, int, int)"
  })
  public void testCalculatePaginaionData() {
    // Arrange
    PaginationData paginationData = new PaginationData(3, 1);

    // Act
    PaginationData actualCalculatePaginaionDataResult =
        abstractController.calculatePaginaionData(paginationData, 3, 3);

    // Assert
    assertEquals(1, paginationData.getTotalPages());
    assertEquals(3, paginationData.getCountByPage());
    assertEquals(3, paginationData.getTotalCount());
    assertSame(paginationData, actualCalculatePaginaionDataResult);
  }

  /**
   * Test {@link AbstractController#calculatePaginaionData(PaginationData, int, int)}.
   *
   * <ul>
   *   <li>Given one.
   *   <li>Then return {@link PaginationData}.
   * </ul>
   *
   * <p>Method under test: {@link AbstractController#calculatePaginaionData(PaginationData, int,
   * int)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PaginationData AbstractController.calculatePaginaionData(PaginationData, int, int)"
  })
  public void testCalculatePaginaionData_givenOne_thenReturnPaginationData() {
    // Arrange
    PaginationData paginationData = mock(PaginationData.class);
    when(paginationData.getCurrentPage()).thenReturn(1);
    doNothing().when(paginationData).setCountByPage(anyInt());
    doNothing().when(paginationData).setTotalCount(anyInt());

    // Act
    PaginationData actualCalculatePaginaionDataResult =
        abstractController.calculatePaginaionData(paginationData, 3, 3);

    // Assert
    verify(paginationData).getCurrentPage();
    verify(paginationData).setCountByPage(3);
    verify(paginationData).setTotalCount(3);
    assertSame(paginationData, actualCalculatePaginaionDataResult);
  }
}
