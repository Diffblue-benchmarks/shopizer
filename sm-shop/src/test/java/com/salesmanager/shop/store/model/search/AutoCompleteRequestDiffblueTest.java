package com.salesmanager.shop.store.model.search;

import static org.junit.Assert.assertEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class AutoCompleteRequestDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link AutoCompleteRequest#AutoCompleteRequest(String, String)}
   *   <li>{@link AutoCompleteRequest#setLanguageCode(String)}
   *   <li>{@link AutoCompleteRequest#setMerchantCode(String)}
   *   <li>{@link AutoCompleteRequest#getLanguageCode()}
   *   <li>{@link AutoCompleteRequest#getMerchantCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void AutoCompleteRequest.<init>(String, String)",
    "String AutoCompleteRequest.getLanguageCode()",
    "String AutoCompleteRequest.getMerchantCode()",
    "void AutoCompleteRequest.setLanguageCode(String)",
    "void AutoCompleteRequest.setMerchantCode(String)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    AutoCompleteRequest actualAutoCompleteRequest = new AutoCompleteRequest("Merchant Code", "en");
    actualAutoCompleteRequest.setLanguageCode("en");
    actualAutoCompleteRequest.setMerchantCode("Merchant Code");
    String actualLanguageCode = actualAutoCompleteRequest.getLanguageCode();

    // Assert
    assertEquals("Merchant Code", actualAutoCompleteRequest.getMerchantCode());
    assertEquals("en", actualLanguageCode);
  }

  /**
   * Test {@link AutoCompleteRequest#toJSONString(String)}.
   *
   * <p>Method under test: {@link AutoCompleteRequest#toJSONString(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AutoCompleteRequest.toJSONString(String)"})
  public void testToJSONString() {
    // Arrange, Act and Assert
    assertEquals(
        "{\"query\":{\"match\":{\"keyword\":{\"analyzer\":\"standard\",\"query\":\"Query\"}}}}",
        new AutoCompleteRequest("Merchant Code", "en").toJSONString("Query"));
  }

  /**
   * Test {@link AutoCompleteRequest#getCollectionName()}.
   *
   * <p>Method under test: {@link AutoCompleteRequest#getCollectionName()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String AutoCompleteRequest.getCollectionName()"})
  public void testGetCollectionName() {
    // Arrange, Act and Assert
    assertEquals(
        "keyword_en_merchant code",
        new AutoCompleteRequest("Merchant Code", "en").getCollectionName());
  }
}
