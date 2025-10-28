package com.salesmanager.core.business.utils.ajax;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

@RunWith(MockitoJUnitRunner.class)
public class AjaxResponseDiffblueTest {
  @InjectMocks private AjaxResponse ajaxResponse;

  @Mock private List<Map<String, String>> list;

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
    ajaxResponse.setErrorString("Error String");

    // Assert
    assertEquals("Error String", ajaxResponse.getStatusMessage());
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
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addValidationMessage("{", "Not all who wander are lost");

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"validations\":[{\"field\":\"{\",\"message\":\"Not all who wander are lost\"}]}}",
        ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link AjaxResponse} (default constructor) addValidationMessage {@code :} and
   *       {@code "response"}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_givenAjaxResponseAddValidationMessageColonAndResponse() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addValidationMessage(":", "\"response\"");
    ajaxResponse.addValidationMessage("{", "Not all who wander are lost");

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"validations\":[{\"field\":\":\",\"message\":\"\"response\"\"},{\"field\":\"{\",\"message\":\"Not"
            + " all who wander are lost\"}]}}",
        ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link AjaxResponse} (default constructor) Status is zero.
   *   <li>Then return {@code {"response":{"status":0,"data":[{}]}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_givenAjaxResponseStatusIsZero_thenReturnResponseStatus0Data() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(new HashMap<>());
    ajaxResponse.setDataMap(new HashMap<>());
    ajaxResponse.setValidationMessages(new HashMap<>());
    ajaxResponse.setStatusMessage("foo");
    ajaxResponse.setStatus(0);

    // Act and Assert
    assertEquals("{\"response\":{\"status\":0,\"data\":[{}]}}", ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Given {@link AjaxResponse} (default constructor) Status is zero.
   *   <li>Then return {@code {"response":{"status":0,"data":[{},{}]}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_givenAjaxResponseStatusIsZero_thenReturnResponseStatus0Data2() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(new HashMap<>());
    ajaxResponse.addDataEntry(new HashMap<>());
    ajaxResponse.setDataMap(new HashMap<>());
    ajaxResponse.setValidationMessages(new HashMap<>());
    ajaxResponse.setStatusMessage("foo");
    ajaxResponse.setStatus(0);

    // Act and Assert
    assertEquals("{\"response\":{\"status\":0,\"data\":[{},{}]}}", ajaxResponse.toJSONString());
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
   * <ul>
   *   <li>Given {@link HashMap#HashMap()} {@code "response"} is {@code {}.</li>
   *   <li>Then return a string.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_givenHashMapResponseIsLeftCurlyBracket_thenReturnAString() {
    // Arrange
    HashMap<String, String> dataEntry = new HashMap<>();
    dataEntry.put("\"response\"", "{");
    dataEntry.put("{", "42");

    AjaxPageableResponse ajaxPageableResponse = new AjaxPageableResponse();
    ajaxPageableResponse.addDataEntry(dataEntry);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"startRow\":0,\"endRow\":0,\"totalRows\":1,\"data\":[{\"\\\"response\\\"\":\"{\",\"{"
            + "\":\"42\"}]}}",
        ajaxPageableResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[]}}}.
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
    ArrayList<Map<String, String>> mapList = new ArrayList<>();
    when(list.iterator()).thenReturn(mapList.iterator());
    when(list.size()).thenReturn(3);

    // Act
    String actualToJSONStringResult = ajaxResponse.toJSONString();

    // Assert
    verify(list).iterator();
    verify(list).size();
    assertEquals("{\"response\":{\"status\":0,\"data\":[]}}", actualToJSONStringResult);
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"data":[{"{":"42"}]}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0Data42() {
    // Arrange
    HashMap<String, String> dataEntry = new HashMap<>();
    dataEntry.put("{", "42");

    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(dataEntry);
    ajaxResponse.setDataMap(new HashMap<>());
    ajaxResponse.setValidationMessages(new HashMap<>());
    ajaxResponse.setStatusMessage("foo");
    ajaxResponse.setStatus(0);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"data\":[{\"{\":\"42\"}]}}", ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,""response"":"{","{":"42"}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0Response42() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addEntry("\"response\"", "{");
    ajaxResponse.addEntry("{", "42");

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"\"response\"\":\"{\",\"{\":\"42\"}}",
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
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"startRow":0,"endRow":0,"totalRows":1,"data":[{"{":"42"}]}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0StartRow0EndRow0TotalRows1Data42() {
    // Arrange
    HashMap<String, String> dataEntry = new HashMap<>();
    dataEntry.put("{", "42");

    AjaxPageableResponse ajaxPageableResponse = new AjaxPageableResponse();
    ajaxPageableResponse.addDataEntry(dataEntry);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"startRow\":0,\"endRow\":0,\"totalRows\":1,\"data\":[{\"{\":\"42\"}]}}",
        ajaxPageableResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"startRow":0,"endRow":0,"totalRows":1,"data":[{"{":null}]}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus0StartRow0EndRow0TotalRows1DataNull() {
    // Arrange
    HashMap<String, String> dataEntry = new HashMap<>();
    dataEntry.put("{", null);

    AjaxPageableResponse ajaxPageableResponse = new AjaxPageableResponse();
    ajaxPageableResponse.addDataEntry(dataEntry);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":0,\"startRow\":0,\"endRow\":0,\"totalRows\":1,\"data\":[{\"{\":null}]}}",
        ajaxPageableResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   *
   * <ul>
   *   <li>Then return {@code {"response":{"status":1,"statusMessage":"foo","data":[{}]}}}.
   * </ul>
   *
   * <p>Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus1StatusMessageFooData() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addDataEntry(new HashMap<>());
    ajaxResponse.setDataMap(new HashMap<>());
    ajaxResponse.setValidationMessages(new HashMap<>());
    ajaxResponse.setStatusMessage("foo");
    ajaxResponse.setStatus(1);

    // Act and Assert
    assertEquals(
        "{\"response\":{\"status\":1,\"statusMessage\":\"foo\",\"data\":[{}]}}",
        ajaxResponse.toJSONString());
  }

  /**
   * Test {@link AjaxResponse#toJSONString()}.
   * <ul>
   *   <li>Then return {@code {"response":{"status":0,"{":"42"}}}.</li>
   * </ul>
   * <p>
   * Method under test: {@link AjaxResponse#toJSONString()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AjaxResponse.toJSONString()"})
  public void testToJSONString_thenReturnResponseStatus042() {
    // Arrange
    AjaxResponse ajaxResponse = new AjaxResponse();
    ajaxResponse.addEntry("{", "42");

    // Act and Assert
    assertEquals("{\"response\":{\"status\":0,\"{\":\"42\"}}", ajaxResponse.toJSONString());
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
