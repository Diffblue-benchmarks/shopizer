package com.salesmanager.shop.utils;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.util.Locale;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.NoSuchMessageException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {LabelUtils.class})
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
@RunWith(SpringJUnit4ClassRunner.class)
public class LabelUtilsDiffblueTest {
  @Autowired private LabelUtils labelUtils;

  /**
   * Test {@link LabelUtils#getMessage(String, String[], Locale)} with {@code key}, {@code args},
   * {@code locale}.
   *
   * <ul>
   *   <li>Then return {@code Not all who wander are lost}.
   * </ul>
   *
   * <p>Method under test: {@link LabelUtils#getMessage(String, String[], Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LabelUtils.getMessage(String, String[], Locale)"})
  public void testGetMessageWithKeyArgsLocale_thenReturnNotAllWhoWanderAreLost()
      throws BeansException, NoSuchMessageException {
    // Arrange
    AnnotationConfigApplicationContext applicationContext =
        mock(AnnotationConfigApplicationContext.class);
    when(applicationContext.getMessage(
            Mockito.<String>any(), Mockito.<Object[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    LabelUtils labelUtils = new LabelUtils();
    labelUtils.setApplicationContext(applicationContext);

    // Act
    String actualMessage = labelUtils.getMessage("Key", new String[] {"Args"}, Locale.getDefault());

    // Assert
    verify(applicationContext).getMessage(eq("Key"), isA(Object[].class), isA(Locale.class));
    assertEquals("Not all who wander are lost", actualMessage);
  }

  /**
   * Test {@link LabelUtils#getMessage(String, Locale, String)} with {@code key}, {@code locale},
   * {@code defaultValue}.
   *
   * <ul>
   *   <li>Given {@link LabelUtils}.
   *   <li>Then return {@code 42}.
   * </ul>
   *
   * <p>Method under test: {@link LabelUtils#getMessage(String, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LabelUtils.getMessage(String, Locale, String)"})
  public void testGetMessageWithKeyLocaleDefaultValue_givenLabelUtils_thenReturn42() {
    // Arrange, Act and Assert
    assertEquals("42", labelUtils.getMessage("Key", Locale.getDefault(), "42"));
  }

  /**
   * Test {@link LabelUtils#getMessage(String, Locale, String)} with {@code key}, {@code locale},
   * {@code defaultValue}.
   *
   * <ul>
   *   <li>Then return {@code Not all who wander are lost}.
   * </ul>
   *
   * <p>Method under test: {@link LabelUtils#getMessage(String, Locale, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LabelUtils.getMessage(String, Locale, String)"})
  public void testGetMessageWithKeyLocaleDefaultValue_thenReturnNotAllWhoWanderAreLost()
      throws BeansException, NoSuchMessageException {
    // Arrange
    AnnotationConfigApplicationContext applicationContext =
        mock(AnnotationConfigApplicationContext.class);
    when(applicationContext.getMessage(
            Mockito.<String>any(), Mockito.<Object[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    LabelUtils labelUtils = new LabelUtils();
    labelUtils.setApplicationContext(applicationContext);

    // Act
    String actualMessage = labelUtils.getMessage("Key", Locale.getDefault(), "42");

    // Assert
    verify(applicationContext).getMessage(eq("Key"), isNull(), isA(Locale.class));
    assertEquals("Not all who wander are lost", actualMessage);
  }

  /**
   * Test {@link LabelUtils#getMessage(String, Locale)} with {@code key}, {@code locale}.
   *
   * <ul>
   *   <li>Then return {@code Not all who wander are lost}.
   * </ul>
   *
   * <p>Method under test: {@link LabelUtils#getMessage(String, Locale)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String LabelUtils.getMessage(String, Locale)"})
  public void testGetMessageWithKeyLocale_thenReturnNotAllWhoWanderAreLost()
      throws BeansException, NoSuchMessageException {
    // Arrange
    AnnotationConfigApplicationContext applicationContext =
        mock(AnnotationConfigApplicationContext.class);
    when(applicationContext.getMessage(
            Mockito.<String>any(), Mockito.<Object[]>any(), Mockito.<Locale>any()))
        .thenReturn("Not all who wander are lost");

    LabelUtils labelUtils = new LabelUtils();
    labelUtils.setApplicationContext(applicationContext);

    // Act
    String actualMessage = labelUtils.getMessage("Key", Locale.getDefault());

    // Assert
    verify(applicationContext).getMessage(eq("Key"), isNull(), isA(Locale.class));
    assertEquals("Not all who wander are lost", actualMessage);
  }
}
