package com.salesmanager.shop.application.config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import java.io.IOException;
import java.util.Properties;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.PropertiesFactoryBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {ShopizerPropertiesConfig.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class ShopizerPropertiesConfigDiffblueTest {
  @Autowired private ShopizerPropertiesConfig shopizerPropertiesConfig;

  /**
   * Test {@link ShopizerPropertiesConfig#mapper()}.
   *
   * <ul>
   *   <li>Given {@link ShopizerPropertiesConfig} (default constructor).
   *   <li>Then return Object is {@code null}.
   * </ul>
   *
   * <p>Method under test: {@link ShopizerPropertiesConfig#mapper()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PropertiesFactoryBean ShopizerPropertiesConfig.mapper()"})
  public void testMapper_givenShopizerPropertiesConfig_thenReturnObjectIsNull() throws IOException {
    // Arrange and Act
    PropertiesFactoryBean actualMapperResult = new ShopizerPropertiesConfig().mapper();

    // Assert
    assertNull(actualMapperResult.getObject());
    assertTrue(actualMapperResult.isSingleton());
    Class<Properties> expectedObjectType = Properties.class;
    assertEquals(expectedObjectType, actualMapperResult.getObjectType());
  }

  /**
   * Test {@link ShopizerPropertiesConfig#mapper()}.
   *
   * <ul>
   *   <li>Given {@link ShopizerPropertiesConfig}.
   *   <li>Then return Object size is twenty-four.
   * </ul>
   *
   * <p>Method under test: {@link ShopizerPropertiesConfig#mapper()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"PropertiesFactoryBean ShopizerPropertiesConfig.mapper()"})
  public void testMapper_givenShopizerPropertiesConfig_thenReturnObjectSizeIsTwentyFour()
      throws IOException {
    // Arrange and Act
    PropertiesFactoryBean actualMapperResult = shopizerPropertiesConfig.mapper();

    // Assert
    Properties object = actualMapperResult.getObject();
    assertEquals(24, object.size());
    assertEquals(".html", object.get("URL_EXTENSION"));
    assertEquals("1100", object.get("PRODUCT_IMAGE_HEIGHT_SIZE"));
    assertEquals("4000", object.get("PRODUCT_IMAGE_MAX_WIDTH_SIZE"));
    assertEquals("NO", object.get("shopizer.googlemaps_key"));
    assertEquals(
        "https://www.google.com/recaptcha/api/siteverify", object.get("shopizer.recapatcha_url"));
    assertEquals(
        "https://www.paypal.com/cgi-bin/webscr?cmd=_express-checkout&token=",
        object.get("PAYPAL_EXPRESSCHECKOUT_PRODUCTION"));
    assertTrue(actualMapperResult.isSingleton());
    Class<Properties> expectedObjectType = Properties.class;
    assertEquals(expectedObjectType, actualMapperResult.getObjectType());
  }
}
