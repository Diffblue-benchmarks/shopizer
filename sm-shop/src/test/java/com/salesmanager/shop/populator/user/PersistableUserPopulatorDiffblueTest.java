package com.salesmanager.shop.populator.user;

import static org.junit.Assert.assertNull;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.services.merchant.MerchantStoreService;
import com.salesmanager.core.business.services.reference.language.LanguageService;
import com.salesmanager.core.business.services.user.GroupService;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {PersistableUserPopulator.class, PasswordEncoder.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class PersistableUserPopulatorDiffblueTest {
  @MockBean private GroupService groupService;

  @MockBean private LanguageService languageService;

  @MockBean private MerchantStoreService merchantStoreService;

  @MockBean private PasswordEncoder passwordEncoder;

  @Autowired private PersistableUserPopulator persistableUserPopulator;

  /**
   * Test {@link PersistableUserPopulator#createTarget()}.
   *
   * <p>Method under test: {@link PersistableUserPopulator#createTarget()}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "com.salesmanager.core.model.user.User PersistableUserPopulator.createTarget()"
  })
  public void testCreateTarget() {
    // Arrange, Act and Assert
    assertNull(persistableUserPopulator.createTarget());
  }
}
