package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.atLeast;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.merchant.MerchantStore;
import java.util.Locale;
import java.util.Map;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.mockito.Mockito;

public class EmailUtilsDiffblueTest {
  /**
   * Test {@link EmailUtils#createEmailObjectsMap(String, MerchantStore, LabelUtils, Locale)}.
   *
   * <ul>
   *   <li>Then return size is six.
   * </ul>
   *
   * <p>Method under test: {@link EmailUtils#createEmailObjectsMap(String, MerchantStore,
   * LabelUtils, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "Map EmailUtils.createEmailObjectsMap(String, MerchantStore, LabelUtils, Locale)"
  })
  public void testCreateEmailObjectsMap_thenReturnSizeIsSix() {
    //   Diffblue Cover was unable to create a Spring-specific test for this Spring method.
    //   Run dcover create --keep-partial-tests to gain insights into why
    //   a non-Spring test was created.

    // Arrange
    EmailUtils emailUtils = new EmailUtils();
    MerchantStore store = mock(MerchantStore.class);
    when(store.getStoreLogo()).thenReturn(null);
    when(store.getStoreEmailAddress()).thenReturn("42 Main St");
    when(store.getStorename()).thenReturn("Storename");
    LabelUtils messages = mock(LabelUtils.class);
    when(messages.getMessage(Mockito.<String>any(), Mockito.<String[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");
    when(messages.getMessage(Mockito.<String>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    // Act
    Map<String, String> actualCreateEmailObjectsMapResult =
        emailUtils.createEmailObjectsMap("Context Path", store, messages, Locale.getDefault());

    // Assert
    verify(store).getStoreEmailAddress();
    verify(store).getStoreLogo();
    verify(store, atLeast(1)).getStorename();
    verify(messages).getMessage(eq("email.spam.disclaimer"), isA(Locale.class));
    verify(messages, atLeast(1))
        .getMessage(Mockito.<String>any(), Mockito.<String[]>any(), isA(Locale.class));
    assertEquals(6, actualCreateEmailObjectsMapResult.size());
    assertEquals(
        "Not all who wander are lost", actualCreateEmailObjectsMapResult.get("EMAIL_ADMIN_LABEL"));
    assertEquals(
        "Not all who wander are lost", actualCreateEmailObjectsMapResult.get("EMAIL_DISCLAIMER"));
    assertEquals(
        "Not all who wander are lost",
        actualCreateEmailObjectsMapResult.get("EMAIL_FOOTER_COPYRIGHT"));
    assertEquals(
        "Not all who wander are lost",
        actualCreateEmailObjectsMapResult.get("EMAIL_SPAM_DISCLAIMER"));
    assertEquals("Storename", actualCreateEmailObjectsMapResult.get("EMAIL_STORE_NAME"));
    assertEquals("Storename", actualCreateEmailObjectsMapResult.get("LOGOPATH"));
  }
}
