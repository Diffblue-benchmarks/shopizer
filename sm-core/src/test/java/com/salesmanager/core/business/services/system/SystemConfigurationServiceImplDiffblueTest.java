package com.salesmanager.core.business.services.system;

import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.business.exception.ServiceException;
import com.salesmanager.core.business.repositories.system.SystemConfigurationRepository;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.system.SystemConfiguration;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@ContextConfiguration(classes = {SystemConfigurationServiceImpl.class})
@RunWith(SpringJUnit4ClassRunner.class)
public class SystemConfigurationServiceImplDiffblueTest {
  @MockBean private SystemConfigurationRepository systemConfigurationRepository;

  @Autowired private SystemConfigurationServiceImpl systemConfigurationServiceImpl;

  /**
   * Test {@link SystemConfigurationServiceImpl#getByKey(String)}.
   *
   * <p>Method under test: {@link SystemConfigurationServiceImpl#getByKey(String)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({"SystemConfiguration SystemConfigurationServiceImpl.getByKey(String)"})
  public void testGetByKey() throws ServiceException {
    // Arrange
    AuditSection auditSection = new AuditSection();
    auditSection.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    auditSection.setModifiedBy("JaneDoe");

    SystemConfiguration systemConfiguration = new SystemConfiguration();
    systemConfiguration.setAuditSection(auditSection);
    systemConfiguration.setId(1L);
    systemConfiguration.setKey("Key");
    systemConfiguration.setValue("42");
    when(systemConfigurationRepository.findByKey(Mockito.<String>any()))
        .thenReturn(systemConfiguration);

    // Act
    SystemConfiguration actualByKey = systemConfigurationServiceImpl.getByKey("Key");

    // Assert
    verify(systemConfigurationRepository).findByKey("Key");
    assertSame(systemConfiguration, actualByKey);
  }
}
