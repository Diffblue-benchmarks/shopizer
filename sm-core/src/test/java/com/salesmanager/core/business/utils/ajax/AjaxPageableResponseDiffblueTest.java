package com.salesmanager.core.business.utils.ajax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.HashMap;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AjaxPageableResponseDiffblueTest {
  /**
   * Test {@link AjaxPageableResponse#getPageInfo()}.
   *
   * <p>Method under test: {@link AjaxPageableResponse#getPageInfo()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxPageableResponse.getPageInfo()"})
  public void testGetPageInfo() {
    // Arrange, Act and Assert
    assertEquals(
        "\"startRow\":0,\"endRow\":0,\"totalRows\":0", new AjaxPageableResponse().getPageInfo());
  }

  /**
   * Test {@link AjaxPageableResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"startRow":0,"endRow":0,"totalRows":0}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxPageableResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxPageableResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0StartRow0EndRow0TotalRows0() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"startRow\":0,\"endRow\":0,\"totalRows\":0}}",
        new AjaxPageableResponse().toJSONString());
  }

  /**
   * Test {@link AjaxPageableResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code
   *       {"response":{"status":0,"startRow":0,"endRow":0,"totalRows":1,"data":[{}]}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxPageableResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxPageableResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0StartRow0EndRow0TotalRows1Data() {
    // Arrange
    AjaxPageableResponse ajaxPageableResponse = new AjaxPageableResponse();
    ajaxPageableResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"startRow\":0,\"endRow\":0,\"totalRows\":1,\"data\":[{}]}}",
        ajaxPageableResponse.toJSONString());
  }

  /**
   * Test {@link AjaxPageableResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"startRow":0,"endRow":0,"totalRows":1,"data":[{"{":"{"}]}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxPageableResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxPageableResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0StartRow0EndRow0TotalRows1Data2() {
    // Arrange
    HashMap<String, String> dataEntry = new HashMap<>();
    dataEntry.put("{", "{");

    AjaxPageableResponse ajaxPageableResponse = new AjaxPageableResponse();
    ajaxPageableResponse.addDataEntry(dataEntry);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"startRow\":0,\"endRow\":0,\"totalRows\":1,\"data\":[{\"{\":\"{\"}]}}",
        ajaxPageableResponse.toJSONString());
  }

  /**
   * Test {@link AjaxPageableResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code
   *       {"response":{"status":0,"startRow":0,"endRow":0,"totalRows":2,"data":[{},{}]}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxPageableResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxPageableResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0StartRow0EndRow0TotalRows2Data() {
    // Arrange
    AjaxPageableResponse ajaxPageableResponse = new AjaxPageableResponse();
    ajaxPageableResponse.addDataEntry(new HashMap<>());
    ajaxPageableResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"startRow\":0,\"endRow\":0,\"totalRows\":2,\"data\":[{},{}]}}",
        ajaxPageableResponse.toJSONString());
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link AjaxPageableResponse}
   *   <li>{@link AjaxPageableResponse#setEndRow(int)}
   *   <li>{@link AjaxPageableResponse#setStartRow(int)}
   *   <li>{@link AjaxPageableResponse#setTotalRow(int)}
   *   <li>{@link AjaxPageableResponse#getEndRow()}
   *   <li>{@link AjaxPageableResponse#getStartRow()}
   *   <li>{@link AjaxPageableResponse#getTotalRow()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AjaxPageableResponse.<init>()",
    "int AjaxPageableResponse.getEndRow()",
    "int AjaxPageableResponse.getStartRow()",
    "int AjaxPageableResponse.getTotalRow()",
    "void AjaxPageableResponse.setEndRow(int)",
    "void AjaxPageableResponse.setStartRow(int)",
    "void AjaxPageableResponse.setTotalRow(int)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AjaxPageableResponse actualAjaxPageableResponse = new AjaxPageableResponse();
    actualAjaxPageableResponse.setEndRow(3);
    actualAjaxPageableResponse.setStartRow(1);
    actualAjaxPageableResponse.setTotalRow(1);
    int actualEndRow = actualAjaxPageableResponse.getEndRow();
    int actualStartRow = actualAjaxPageableResponse.getStartRow();
    int actualTotalRow = actualAjaxPageableResponse.getTotalRow();

    // Assert
    assertNull(actualAjaxPageableResponse.getStatusMessage());
    assertEquals(0, actualAjaxPageableResponse.getStatus());
    assertEquals(1, actualStartRow);
    assertEquals(1, actualTotalRow);
    assertEquals(3, actualEndRow);
    assertTrue(actualAjaxPageableResponse.getData().isEmpty());
    assertTrue(actualAjaxPageableResponse.getDataMap().isEmpty());
    assertTrue(actualAjaxPageableResponse.getValidationMessages().isEmpty());
  }
}
