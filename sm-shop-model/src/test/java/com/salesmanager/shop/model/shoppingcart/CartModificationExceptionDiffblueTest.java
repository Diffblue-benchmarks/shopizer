package com.salesmanager.shop.model.shoppingcart;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class CartModificationExceptionDiffblueTest {
  /**
   * Test {@link CartModificationException#CartModificationException(Throwable)}.
   *
   * <ul>
   *   <li>Then return Message is {@code Throwable}.
   * </ul>
   *
   * <p>Method under test: {@link CartModificationException#CartModificationException(Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CartModificationException.<init>(String)",
    "void CartModificationException.<init>(String, Throwable)",
    "void CartModificationException.<init>(Throwable)"
  })
  public void testNewCartModificationException_thenReturnMessageIsJavaLangThrowable() {
    // Arrange
    Throwable t = new Throwable();

    // Act
    CartModificationException actualCartModificationException = new CartModificationException(t);

    // Assert
    assertEquals("java.lang.Throwable", actualCartModificationException.getMessage());
    assertEquals(0, actualCartModificationException.getSuppressed().length);
    assertSame(t, actualCartModificationException.getCause());
  }

  /**
   * Test {@link CartModificationException#CartModificationException(String)}.
   *
   * <ul>
   *   <li>When {@code Msg}.
   *   <li>Then return Cause is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link CartModificationException#CartModificationException(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CartModificationException.<init>(String)",
    "void CartModificationException.<init>(String, Throwable)",
    "void CartModificationException.<init>(Throwable)"
  })
  public void testNewCartModificationException_whenMsg_thenReturnCauseIsNull() {
    // Arrange and Act
    CartModificationException actualCartModificationException =
        new CartModificationException("Msg");

    // Assert
    assertEquals("Msg", actualCartModificationException.getMessage());
    assertNull(actualCartModificationException.getCause());
    assertEquals(0, actualCartModificationException.getSuppressed().length);
  }

  /**
   * Test {@link CartModificationException#CartModificationException(String, Throwable)}.
   *
   * <ul>
   *   <li>When {@code Msg}.
   *   <li>Then return Message is {@code Msg}.
   * </ul>
   *
   * <p>Method under test: {@link CartModificationException#CartModificationException(String,
   * Throwable)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void CartModificationException.<init>(String)",
    "void CartModificationException.<init>(String, Throwable)",
    "void CartModificationException.<init>(Throwable)"
  })
  public void testNewCartModificationException_whenMsg_thenReturnMessageIsMsg() {
    // Arrange
    Throwable cause = new Throwable();

    // Act
    CartModificationException actualCartModificationException =
        new CartModificationException("Msg", cause);

    // Assert
    assertEquals("Msg", actualCartModificationException.getMessage());
    assertEquals(0, actualCartModificationException.getSuppressed().length);
    assertSame(cause, actualCartModificationException.getCause());
  }
}
