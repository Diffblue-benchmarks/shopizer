package com.salesmanager.shop.model.catalog.product.attribute;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class ReadableProductVariantValueDiffblueTest {
  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}, and {@link
   * ReadableProductVariantValue#hashCode()}.
   *
   * <ul>
   *   <li>When other is equal.
   *   <li>Then return equal.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ReadableProductVariantValue#equals(Object)}
   *   <li>{@link ReadableProductVariantValue#hashCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEqualsAndHashCode_whenOtherIsEqual_thenReturnEqual() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertEquals(readableProductVariantValue, readableProductVariantValue2);
    int expectedHashCodeResult = readableProductVariantValue.hashCode();
    assertEquals(expectedHashCodeResult, readableProductVariantValue2.hashCode());
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}, and {@link
   * ReadableProductVariantValue#hashCode()}.
   *
   * <ul>
   *   <li>When other is equal.
   *   <li>Then return equal.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ReadableProductVariantValue#equals(Object)}
   *   <li>{@link ReadableProductVariantValue#hashCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEqualsAndHashCode_whenOtherIsEqual_thenReturnEqual2() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode(null);
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode(null);
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertEquals(readableProductVariantValue, readableProductVariantValue2);
    int expectedHashCodeResult = readableProductVariantValue.hashCode();
    assertEquals(expectedHashCodeResult, readableProductVariantValue2.hashCode());
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}, and {@link
   * ReadableProductVariantValue#hashCode()}.
   *
   * <ul>
   *   <li>When other is equal.
   *   <li>Then return equal.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ReadableProductVariantValue#equals(Object)}
   *   <li>{@link ReadableProductVariantValue#hashCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEqualsAndHashCode_whenOtherIsEqual_thenReturnEqual3() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName(null);
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName(null);
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertEquals(readableProductVariantValue, readableProductVariantValue2);
    int expectedHashCodeResult = readableProductVariantValue.hashCode();
    assertEquals(expectedHashCodeResult, readableProductVariantValue2.hashCode());
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}, and {@link
   * ReadableProductVariantValue#hashCode()}.
   *
   * <ul>
   *   <li>When other is equal.
   *   <li>Then return equal.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ReadableProductVariantValue#equals(Object)}
   *   <li>{@link ReadableProductVariantValue#hashCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEqualsAndHashCode_whenOtherIsEqual_thenReturnEqual4() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(null);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(null);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertEquals(readableProductVariantValue, readableProductVariantValue2);
    int expectedHashCodeResult = readableProductVariantValue.hashCode();
    assertEquals(expectedHashCodeResult, readableProductVariantValue2.hashCode());
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}, and {@link
   * ReadableProductVariantValue#hashCode()}.
   *
   * <ul>
   *   <li>When other is same.
   *   <li>Then return equal.
   * </ul>
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>{@link ReadableProductVariantValue#equals(Object)}
   *   <li>{@link ReadableProductVariantValue#hashCode()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEqualsAndHashCode_whenOtherIsSame_thenReturnEqual() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    // Act and Assert
    assertEquals(readableProductVariantValue, readableProductVariantValue);
    int expectedHashCodeResult = readableProductVariantValue.hashCode();
    assertEquals(expectedHashCodeResult, readableProductVariantValue.hashCode());
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link ReadableProductVariantValue#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Name");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertNotEquals(readableProductVariantValue, readableProductVariantValue2);
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link ReadableProductVariantValue#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual2() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode(null);
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertNotEquals(readableProductVariantValue, readableProductVariantValue2);
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link ReadableProductVariantValue#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual3() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Code");
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertNotEquals(readableProductVariantValue, readableProductVariantValue2);
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link ReadableProductVariantValue#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual4() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName(null);
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertNotEquals(readableProductVariantValue, readableProductVariantValue2);
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link ReadableProductVariantValue#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual5() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(0L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertNotEquals(readableProductVariantValue, readableProductVariantValue2);
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}.
   *
   * <ul>
   *   <li>When other is different.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link ReadableProductVariantValue#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEquals_whenOtherIsDifferent_thenReturnNotEqual6() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(null);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    ReadableProductVariantValue readableProductVariantValue2 = new ReadableProductVariantValue();
    readableProductVariantValue2.setCode("Code");
    readableProductVariantValue2.setDescription("The characteristics of someone or something");
    readableProductVariantValue2.setName("Name");
    readableProductVariantValue2.setOption(1L);
    readableProductVariantValue2.setOrder(1);
    readableProductVariantValue2.setValue(42L);

    // Act and Assert
    assertNotEquals(readableProductVariantValue, readableProductVariantValue2);
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}.
   *
   * <ul>
   *   <li>When other is {@code null}.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link ReadableProductVariantValue#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEquals_whenOtherIsNull_thenReturnNotEqual() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    // Act and Assert
    assertNotEquals(readableProductVariantValue, null);
  }

  /**
   * Test {@link ReadableProductVariantValue#equals(Object)}.
   *
   * <ul>
   *   <li>When other is wrong type.
   *   <li>Then return not equal.
   * </ul>
   *
   * <p>Method under test: {@link ReadableProductVariantValue#equals(Object)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "boolean ReadableProductVariantValue.equals(Object)",
    "int ReadableProductVariantValue.hashCode()"
  })
  public void testEquals_whenOtherIsWrongType_thenReturnNotEqual() {
    // Arrange
    ReadableProductVariantValue readableProductVariantValue = new ReadableProductVariantValue();
    readableProductVariantValue.setCode("Code");
    readableProductVariantValue.setDescription("The characteristics of someone or something");
    readableProductVariantValue.setName("Name");
    readableProductVariantValue.setOption(1L);
    readableProductVariantValue.setOrder(1);
    readableProductVariantValue.setValue(42L);

    // Act and Assert
    assertNotEquals(readableProductVariantValue, "Different type to ReadableProductVariantValue");
  }

  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link ReadableProductVariantValue}
   *   <li>{@link ReadableProductVariantValue#setCode(String)}
   *   <li>{@link ReadableProductVariantValue#setDescription(String)}
   *   <li>{@link ReadableProductVariantValue#setName(String)}
   *   <li>{@link ReadableProductVariantValue#setOption(Long)}
   *   <li>{@link ReadableProductVariantValue#setOrder(int)}
   *   <li>{@link ReadableProductVariantValue#setValue(Long)}
   *   <li>{@link ReadableProductVariantValue#getCode()}
   *   <li>{@link ReadableProductVariantValue#getDescription()}
   *   <li>{@link ReadableProductVariantValue#getName()}
   *   <li>{@link ReadableProductVariantValue#getOption()}
   *   <li>{@link ReadableProductVariantValue#getOrder()}
   *   <li>{@link ReadableProductVariantValue#getValue()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void ReadableProductVariantValue.<init>()",
    "String ReadableProductVariantValue.getCode()",
    "String ReadableProductVariantValue.getDescription()",
    "String ReadableProductVariantValue.getName()",
    "Long ReadableProductVariantValue.getOption()",
    "int ReadableProductVariantValue.getOrder()",
    "Long ReadableProductVariantValue.getValue()",
    "void ReadableProductVariantValue.setCode(String)",
    "void ReadableProductVariantValue.setDescription(String)",
    "void ReadableProductVariantValue.setName(String)",
    "void ReadableProductVariantValue.setOption(Long)",
    "void ReadableProductVariantValue.setOrder(int)",
    "void ReadableProductVariantValue.setValue(Long)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    ReadableProductVariantValue actualReadableProductVariantValue =
        new ReadableProductVariantValue();
    actualReadableProductVariantValue.setCode("Code");
    actualReadableProductVariantValue.setDescription("The characteristics of someone or something");
    actualReadableProductVariantValue.setName("Name");
    actualReadableProductVariantValue.setOption(1L);
    actualReadableProductVariantValue.setOrder(1);
    actualReadableProductVariantValue.setValue(42L);
    String actualCode = actualReadableProductVariantValue.getCode();
    String actualDescription = actualReadableProductVariantValue.getDescription();
    String actualName = actualReadableProductVariantValue.getName();
    Long actualOption = actualReadableProductVariantValue.getOption();
    int actualOrder = actualReadableProductVariantValue.getOrder();
    Long actualValue = actualReadableProductVariantValue.getValue();

    // Assert
    assertEquals("Code", actualCode);
    assertEquals("Name", actualName);
    assertEquals("The characteristics of someone or something", actualDescription);
    assertEquals(1, actualOrder);
    assertEquals(1L, actualOption.longValue());
    assertEquals(42L, actualValue.longValue());
  }
}
