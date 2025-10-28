package com.salesmanager.shop.store.security.common;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.shop.store.security.JWTTokenUtil;
import com.salesmanager.shop.store.security.admin.JWTAdminAuthenticationManager;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {JWTAdminAuthenticationManager.class})
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
@EnableConfigurationProperties
@PropertySource("classpath:application-test.properties")
@RunWith(SpringJUnit4ClassRunner.class)
public class CustomAuthenticationManagerDiffblueTest {
  @Autowired private CustomAuthenticationManager customAuthenticationManager;

  @MockBean private JWTTokenUtil jWTTokenUtil;

  @MockBean private UserDetailsService userDetailsService;

  /**
   * Test {@link CustomAuthenticationManager#getTokenHeader()}.
   *
   * <p>Method under test: {@link CustomAuthenticationManager#getTokenHeader()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"String CustomAuthenticationManager.getTokenHeader()"})
  public void testGetTokenHeader() {
    // Arrange, Act and Assert
    assertEquals("${authToken.header}", customAuthenticationManager.getTokenHeader());
  }

  /**
   * Test {@link CustomAuthenticationManager#setTokenHeader(String)}.
   *
   * <p>Method under test: {@link CustomAuthenticationManager#setTokenHeader(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"void CustomAuthenticationManager.setTokenHeader(String)"})
  public void testSetTokenHeader() {
    // Arrange and Act
    customAuthenticationManager.setTokenHeader("ABC123");

    // Assert
    assertTrue(customAuthenticationManager instanceof JWTAdminAuthenticationManager);
    assertEquals("ABC123", customAuthenticationManager.getTokenHeader());
  }
}
