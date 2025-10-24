package com.salesmanager.shop.utils;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {FileNameUtils.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class FileNameUtilsDiffblueTest {
  @Autowired private FileNameUtils fileNameUtils;

  /**
   * Test {@link FileNameUtils#validFileName(String)}.
   *
   * <ul>
   *   <li>When {@code File Name}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link FileNameUtils#validFileName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean FileNameUtils.validFileName(String)"})
  public void testValidFileName_whenFileName_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(fileNameUtils.validFileName("File Name"));
  }

  /**
   * Test {@link FileNameUtils#validFileName(String)}.
   *
   * <ul>
   *   <li>When {@code foo.txt}.
   *   <li>Then return {@code true}.
   * </ul>
   *
   * <p>Method under test: {@link FileNameUtils#validFileName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean FileNameUtils.validFileName(String)"})
  public void testValidFileName_whenFooTxt_thenReturnTrue() {
    // Arrange, Act and Assert
    assertTrue(fileNameUtils.validFileName("foo.txt"));
  }

  /**
   * Test {@link FileNameUtils#validFileName(String)}.
   *
   * <ul>
   *   <li>When {@code null}.
   *   <li>Then return {@code false}.
   * </ul>
   *
   * <p>Method under test: {@link FileNameUtils#validFileName(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"boolean FileNameUtils.validFileName(String)"})
  public void testValidFileName_whenNull_thenReturnFalse() {
    // Arrange, Act and Assert
    assertFalse(fileNameUtils.validFileName(null));
  }
}
