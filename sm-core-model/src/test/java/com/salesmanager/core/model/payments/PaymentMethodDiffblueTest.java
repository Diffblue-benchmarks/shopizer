package com.salesmanager.core.model.payments;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import com.diffblue.cover.annotations.ContributionFromDiffblue;
import com.diffblue.cover.annotations.ManagedByDiffblue;
import com.diffblue.cover.annotations.MethodsUnderTest;
import com.salesmanager.core.model.common.audit.AuditSection;
import com.salesmanager.core.model.system.IntegrationConfiguration;
import com.salesmanager.core.model.system.IntegrationModule;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import org.junit.Test;
import org.junit.experimental.categories.Category;

public class PaymentMethodDiffblueTest {
  /**
   * Test getters and setters.
   *
   * <p>Methods under test:
   *
   * <ul>
   *   <li>default or parameterless constructor of {@link PaymentMethod}
   *   <li>{@link PaymentMethod#setDefaultSelected(boolean)}
   *   <li>{@link PaymentMethod#setInformations(IntegrationConfiguration)}
   *   <li>{@link PaymentMethod#setModule(IntegrationModule)}
   *   <li>{@link PaymentMethod#setPaymentMethodCode(String)}
   *   <li>{@link PaymentMethod#setPaymentType(PaymentType)}
   *   <li>{@link PaymentMethod#getInformations()}
   *   <li>{@link PaymentMethod#getModule()}
   *   <li>{@link PaymentMethod#getPaymentMethodCode()}
   *   <li>{@link PaymentMethod#getPaymentType()}
   *   <li>{@link PaymentMethod#isDefaultSelected()}
   * </ul>
   */
  @Test
  @Category(ContributionFromDiffblue.class)
  @ManagedByDiffblue
  @MethodsUnderTest({
    "void PaymentMethod.<init>()",
    "IntegrationConfiguration PaymentMethod.getInformations()",
    "IntegrationModule PaymentMethod.getModule()",
    "String PaymentMethod.getPaymentMethodCode()",
    "PaymentType PaymentMethod.getPaymentType()",
    "boolean PaymentMethod.isDefaultSelected()",
    "void PaymentMethod.setDefaultSelected(boolean)",
    "void PaymentMethod.setInformations(IntegrationConfiguration)",
    "void PaymentMethod.setModule(IntegrationModule)",
    "void PaymentMethod.setPaymentMethodCode(String)",
    "void PaymentMethod.setPaymentType(PaymentType)"
  })
  public void testGettersAndSetters() {
    // Arrange and Act
    PaymentMethod actualPaymentMethod = new PaymentMethod();
    actualPaymentMethod.setDefaultSelected(true);
    IntegrationConfiguration informations = new IntegrationConfiguration();
    actualPaymentMethod.setInformations(informations);
    AuditSection audit = new AuditSection();
    audit.setDateCreated(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setDateModified(
        Date.from(LocalDate.of(1970, 1, 1).atStartOfDay().atZone(ZoneOffset.UTC).toInstant()));
    audit.setModifiedBy("JaneDoe");
    IntegrationModule resultModule = new IntegrationModule();
    resultModule.setAuditSection(audit);
    resultModule.setBinaryImage("Binary Image");
    resultModule.setCode("Code");
    resultModule.setConfigDetails("Config Details");
    resultModule.setConfigurable("Configurable");
    resultModule.setConfiguration("Configuration");
    resultModule.setCustomModule(true);
    resultModule.setDetails(new HashMap<>());
    resultModule.setId(1L);
    resultModule.setImage("Image");
    resultModule.setModule("Module");
    resultModule.setModuleConfigs(new HashMap<>());
    resultModule.setRegions("us-east-2");
    resultModule.setRegionsSet(new HashSet<>());
    resultModule.setType("Type");
    actualPaymentMethod.setModule(resultModule);
    actualPaymentMethod.setPaymentMethodCode("Payment Method Code");
    actualPaymentMethod.setPaymentType(PaymentType.CREDITCARD);
    IntegrationConfiguration actualInformations = actualPaymentMethod.getInformations();
    IntegrationModule actualModule = actualPaymentMethod.getModule();
    String actualPaymentMethodCode = actualPaymentMethod.getPaymentMethodCode();
    PaymentType actualPaymentType = actualPaymentMethod.getPaymentType();

    // Assert
    assertEquals("Payment Method Code", actualPaymentMethodCode);
    assertEquals(PaymentType.CREDITCARD, actualPaymentType);
    assertTrue(actualPaymentMethod.isDefaultSelected());
    assertSame(informations, actualInformations);
    assertSame(resultModule, actualModule);
  }
}
