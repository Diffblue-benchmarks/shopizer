package com.salesmanager.core.business.configuration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import javax.persistence.EntityManagerFactory;
import org.hibernate.engine.spi.SessionFactoryDelegatingImpl;
import org.junit.Test;
import org.junit.experimental.categories.Category;
import org.springframework.orm.jpa.DefaultJpaDialect;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

public class DataConfigurationDiffblueTest {
  /**
   * Test {@link DataConfiguration#transactionManager(EntityManagerFactory)}.
   *
   * <p>Method under test: {@link DataConfiguration#transactionManager(EntityManagerFactory)}
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "PlatformTransactionManager DataConfiguration.transactionManager(EntityManagerFactory)"
  })
  public void testTransactionManager() {
    // Arrange
    DataConfiguration dataConfiguration = new DataConfiguration();
    SessionFactoryDelegatingImpl entityManagerFactory = new SessionFactoryDelegatingImpl(null);

    // Act
    PlatformTransactionManager actualTransactionManagerResult =
        dataConfiguration.transactionManager(entityManagerFactory);

    // Assert
    EntityManagerFactory entityManagerFactory2 =
        ((JpaTransactionManager) actualTransactionManagerResult).getEntityManagerFactory();
    assertTrue(entityManagerFactory2 instanceof SessionFactoryDelegatingImpl);
    assertTrue(
        ((JpaTransactionManager) actualTransactionManagerResult).getJpaDialect()
            instanceof DefaultJpaDialect);
    assertTrue(actualTransactionManagerResult instanceof JpaTransactionManager);
    assertNull(((JpaTransactionManager) actualTransactionManagerResult).getPersistenceUnitName());
    assertNull(((JpaTransactionManager) actualTransactionManagerResult).getDataSource());
    assertEquals(-1, ((JpaTransactionManager) actualTransactionManagerResult).getDefaultTimeout());
    assertEquals(
        0,
        ((JpaTransactionManager) actualTransactionManagerResult).getTransactionSynchronization());
    assertFalse(
        ((JpaTransactionManager) actualTransactionManagerResult).isFailEarlyOnGlobalRollbackOnly());
    assertFalse(
        ((JpaTransactionManager) actualTransactionManagerResult).isRollbackOnCommitFailure());
    assertFalse(
        ((JpaTransactionManager) actualTransactionManagerResult).isValidateExistingTransaction());
    assertTrue(
        ((JpaTransactionManager) actualTransactionManagerResult).getJpaPropertyMap().isEmpty());
    assertTrue(
        ((JpaTransactionManager) actualTransactionManagerResult)
            .isGlobalRollbackOnParticipationFailure());
    assertTrue(
        ((JpaTransactionManager) actualTransactionManagerResult).isNestedTransactionAllowed());
    assertSame(entityManagerFactory, entityManagerFactory2);
    assertSame(
        entityManagerFactory,
        ((JpaTransactionManager) actualTransactionManagerResult).getResourceFactory());
  }
}
