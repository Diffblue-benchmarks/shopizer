package com.salesmanager.core.business.utils.ajax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AjaxResponseDiffblueTest {
  /**
   * Test {@link AjaxResponse#addDataEntry(Map)}.
   *
   * <p>Method under test: {@link AjaxResponse#addDataEntry(Map)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AjaxResponse.addDataEntry(Map)"})
  public void testAddDataEntry() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    HashMap<String, String> dataEntry = new HashMap<>();

    // Act
    ajaxResponse.addDataEntry(dataEntry);

    // Assert
    List<Map<String, String>> data = ajaxResponse.getData();
    assertEquals(1, data.size());
    assertSame(dataEntry, data.get(0));
  }

  /**
   * Test {@link AjaxResponse#addEntry(String, String)}.
   *
   * <p>Method under test: {@link AjaxResponse#addEntry(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AjaxResponse.addEntry(String, String)"})
  public void testAddEntry() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();

    // Act
    ajaxResponse.addEntry("Key", "42");

    // Assert
    Map<String, String> dataMap = ajaxResponse.getDataMap();
    assertEquals(1, dataMap.size());
    assertEquals("42", dataMap.get("Key"));
  }

  /**
   * Test {@link AjaxResponse#setErrorString(String)}.
   *
   * <p>Method under test: {@link AjaxResponse#setErrorString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AjaxResponse.setErrorString(String)"})
  public void testSetErrorString() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();

    // Act
    ajaxResponse.setErrorString("foo");

    // Assert
    assertEquals("foo", ajaxResponse.getStatusMessage());
  }

  /**
   * Test {@link AjaxResponse#addValidationMessage(String, String)}.
   *
   * <p>Method under test: {@link AjaxResponse#addValidationMessage(String, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void AjaxResponse.addValidationMessage(String, String)"})
  public void testAddValidationMessage() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();

    // Act
    ajaxResponse.addValidationMessage("Field Name", "Not all who wander are lost");

    // Assert
    Map<String, String> validationMessages = ajaxResponse.getValidationMessages();
    assertEquals(1, validationMessages.size());
    assertEquals("Not all who wander are lost", validationMessages.get("Field Name"));
  }

  /**
   * Test {@link AjaxResponse#getJsonInfo()}.
   * <ul>
   *   <li>Given {@link AjaxResponse} (default constructor) Status is zero.</li>
   *   <li>Then return {@code {"response":{"status":0}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#getJsonInfo()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.getJsonInfo()"})
  public void testGetJsonInfo_givenAjaxResponseStatusIsZero_thenReturnResponseStatus0() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.setStatusMessage("foo");
    ajaxResponse.setStatus(0);

    // Act and Assert
    assertEquals("{\"response\":{\"status\":0", ajaxResponse.getJsonInfo());
  }

  /**
   * Test {@link AjaxResponse#getJsonInfo()}.
   * <ul>
   *   <li>Given {@link AjaxResponse} (default constructor).</li>
   *   <li>Then return {@code {"response":{"status":0}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#getJsonInfo()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.getJsonInfo()"})
  public void testGetJsonInfo_givenAjaxResponse_thenReturnResponseStatus0() {
    // Arrange, Act and Assert
    assertEquals("{\"response\":{\"status\":0", new AjaxResponse().getJsonInfo());
  }

  /**
   * Test {@link AjaxResponse#getJsonInfo()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":1,"statusMessage":"foo"}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#getJsonInfo()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.getJsonInfo()"})
  public void testGetJsonInfo_thenReturnResponseStatus1StatusMessageFoo() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.setStatusMessage("foo");
    ajaxResponse.setStatus(1);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":1,\"statusMessage\":\"foo\"", ajaxResponse.getJsonInfo());
  }

  /**
   * Test {@link AjaxResponse#getJsonInfo()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":1,"statusMessage":"\"response\""}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#getJsonInfo()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.getJsonInfo()"})
  public void testGetJsonInfo_thenReturnResponseStatus1StatusMessageResponse() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.setStatusMessage("\"response\"");
    ajaxResponse.setStatus(1);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":1,\"statusMessage\":\"\\\"response\\\"\"",
        ajaxResponse.getJsonInfo());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Given {@link AjaxResponse} (default constructor) StatusMessage is {@code {}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_givenAjaxResponseStatusMessageIsLeftCurlyBracket() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.setStatusMessage("{");
    ajaxResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals("{\"response\":{\"status\":0,\"data\":[{}]}}", ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link AjaxResponse} (default constructor).
   *   <li>Then return {@code {"response":{"status":0}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_givenAjaxResponse_thenReturnResponseStatus0() {
    // Arrange, Act and Assert
    assertEquals("{\"response\":{\"status\":0}}", new AjaxResponse().toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return a string.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnAString() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addValidationMessage("Field Name", "{");
    ajaxResponse.addValidationMessage("\"response\"", "{");
    ajaxResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"data\":[{}],\"validations\":[{\"field\":\"\"response\"\",\"message\":\"{\"},{\"field\":\"Field"
            + " Name\",\"message\":\"{\"}]}}",
        ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{}]}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0Data() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals("{\"response\":{\"status\":0,\"data\":[{}]}}", ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{},{}]}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0Data2() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(new HashMap<>());
    ajaxResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals("{\"response\":{\"status\":0,\"data\":[{},{}]}}", ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{"{":"{"}]}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0Data3() {
    // Arrange
    HashMap<String, String> dataEntry = new HashMap<>();
    dataEntry.put("{", "{");

    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(dataEntry);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"data\":[{\"{\":\"{\"}]}}", ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{"{":null}]}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0DataNull() {
    // Arrange
    HashMap<String, String> dataEntry = new HashMap<>();
    dataEntry.put("{", null);

    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(dataEntry);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"data\":[{\"{\":null}]}}", ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{}],""response"":"{"}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0DataResponse() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addEntry("\"response\"", "{");
    ajaxResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"data\":[{}],\"\"response\"\":\"{\"}}",
        ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{}],""response"":"{","{":"42"}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0DataResponse42() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addEntry("{", "42");
    ajaxResponse.addEntry("\"response\"", "{");
    ajaxResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"data\":[{}],\"\"response\"\":\"{\",\"{\":\"42\"}}",
        ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{"\"response\"":"\"response\"","{":"{"}]}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0DataResponseResponse() {
    // Arrange
    HashMap<String, String> dataEntry = new HashMap<>();
    dataEntry.put("\"response\"", "\"response\"");
    dataEntry.put("{", "{");

    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(dataEntry);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"data\":[{\"\\\"response\\\"\":\"\\\"response\\\"\",\"{\":\"{\"}]}}",
        ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{}],"validations":[{"field":""response"","message":"{"}]}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0DataValidationsFieldResponseMessage() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addValidationMessage("\"response\"", "{");
    ajaxResponse.addDataEntry(new HashMap<>());

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"data\":[{}],\"validations\":[{\"field\":\"\"response\"\",\"message\":\"{\"}]}}",
        ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"startRow":0,"endRow":0,"totalRows":0}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0StartRow0EndRow0TotalRows0() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"startRow\":0,\"endRow\":0,\"totalRows\":0}}",
        new AjaxPageableResponse().toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code
   *       {"response":{"status":0,"startRow":0,"endRow":0,"totalRows":1,"data":[{}]}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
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
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link AjaxResponse}
   *   <li>{@link AjaxResponse#setDataMap(Map)}
   *   <li>{@link AjaxResponse#setStatus(int)}
   *   <li>{@link AjaxResponse#setStatusMessage(String)}
   *   <li>{@link AjaxResponse#setValidationMessages(Map)}
   *   <li>{@link AjaxResponse#getData()}
   *   <li>{@link AjaxResponse#getDataMap()}
   *   <li>{@link AjaxResponse#getStatus()}
   *   <li>{@link AjaxResponse#getStatusMessage()}
   *   <li>{@link AjaxResponse#getValidationMessages()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AjaxResponse.<init>()",
    "List AjaxResponse.getData()",
    "Map AjaxResponse.getDataMap()",
    "int AjaxResponse.getStatus()",
    "String AjaxResponse.getStatusMessage()",
    "Map AjaxResponse.getValidationMessages()",
    "void AjaxResponse.setDataMap(Map)",
    "void AjaxResponse.setStatus(int)",
    "void AjaxResponse.setStatusMessage(String)",
    "void AjaxResponse.setValidationMessages(Map)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AjaxResponse actualAjaxResponse = new AjaxResponse();
    HashMap<String, String> dataMap = new HashMap<>();
    actualAjaxResponse.setDataMap(dataMap);
    actualAjaxResponse.setStatus(1);
    actualAjaxResponse.setStatusMessage("Status Message");
    HashMap<String, String> validationMessages = new HashMap<>();
    actualAjaxResponse.setValidationMessages(validationMessages);
    List<Map<String, String>> actualData = actualAjaxResponse.getData();
    Map<String, String> actualDataMap = actualAjaxResponse.getDataMap();
    int actualStatus = actualAjaxResponse.getStatus();
    String actualStatusMessage = actualAjaxResponse.getStatusMessage();
    Map<String, String> actualValidationMessages = actualAjaxResponse.getValidationMessages();

    // Assert
    assertEquals("Status Message", actualStatusMessage);
    assertEquals(1, actualStatus);
    assertTrue(actualData.isEmpty());
    assertTrue(actualDataMap.isEmpty());
    assertTrue(actualValidationMessages.isEmpty());
    assertSame(dataMap, actualDataMap);
    assertSame(validationMessages, actualValidationMessages);
  }
}
