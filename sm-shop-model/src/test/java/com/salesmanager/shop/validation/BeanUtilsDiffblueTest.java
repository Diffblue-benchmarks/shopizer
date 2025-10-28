package com.salesmanager.shop.validation;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.beans.IntrospectionException;
import java.lang.reflect.InvocationTargetException;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class BeanUtilsDiffblueTest {
  /**
   * Test {@link BeanUtils#getPropertyValue(Object, String)}.
   *
   * <ul>
   *   <li>When {@code blank}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link BeanUtils#getPropertyValue(Object, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object BeanUtils.getPropertyValue(Object, String)"})
  public void testGetPropertyValue_whenBlank_thenReturnFalse()
      throws IntrospectionException,
          IllegalAccessException,
          IllegalArgumentException,
          InvocationTargetException {
    // Arrange, Act and Assert
    assertFalse((Boolean) BeanUtils.newInstance().getPropertyValue("Bean", "blank"));
  }

  /**
   * Test {@link BeanUtils#getPropertyValue(Object, String)}.
   *
   * <ul>
   *   <li>When empty string.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link BeanUtils#getPropertyValue(Object, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object BeanUtils.getPropertyValue(Object, String)"})
  public void testGetPropertyValue_whenEmptyString_thenReturnTrue()
      throws IntrospectionException,
          IllegalAccessException,
          IllegalArgumentException,
          InvocationTargetException {
    // Arrange, Act and Assert
    assertTrue((Boolean) BeanUtils.newInstance().getPropertyValue("", "blank"));
  }

  /**
   * Test {@link BeanUtils#getPropertyValue(Object, String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link BeanUtils#getPropertyValue(Object, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object BeanUtils.getPropertyValue(Object, String)"})
  public void testGetPropertyValue_whenNull_thenThrowIllegalArgumentException()
      throws IntrospectionException,
          IllegalAccessException,
          IllegalArgumentException,
          InvocationTargetException {
    // Arrange, Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> BeanUtils.newInstance().getPropertyValue("Bean", null));
  }

  /**
   * Test {@link BeanUtils#getPropertyValue(Object, String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link BeanUtils#getPropertyValue(Object, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object BeanUtils.getPropertyValue(Object, String)"})
  public void testGetPropertyValue_whenNull_thenThrowIllegalArgumentException2()
      throws IntrospectionException,
          IllegalAccessException,
          IllegalArgumentException,
          InvocationTargetException {
    // Arrange, Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> BeanUtils.newInstance().getPropertyValue(null, "Property"));
  }

  /**
   * Test {@link BeanUtils#getPropertyValue(Object, String)}.
   *
   * <ul>
   *   <li>When {@code Property}.
   *   <li>Then throw {@link IllegalArgumentException}.
   * </ul>
   *
   * <p>Method under test: {@link BeanUtils#getPropertyValue(Object, String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"Object BeanUtils.getPropertyValue(Object, String)"})
  public void testGetPropertyValue_whenProperty_thenThrowIllegalArgumentException()
      throws IntrospectionException,
          IllegalAccessException,
          IllegalArgumentException,
          InvocationTargetException {
    // Arrange, Act and Assert
    assertThrows(
        IllegalArgumentException.class,
        () -> BeanUtils.newInstance().getPropertyValue("Bean", "Property"));
  }
}
