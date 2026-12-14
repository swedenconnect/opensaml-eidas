/*
 * Copyright 2016-2026 Sweden Connect
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package se.swedenconnect.opensaml.eidas.ext;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.opensaml.core.xml.util.XMLObjectSupport;
import org.w3c.dom.Element;

import se.swedenconnect.opensaml.eidas.OpenSAMLTestBase;

/**
 * Test cases for {@link RequestedAttributeTemplates}.
 *
 * @author Martin Lindström
 */
public class RequestedAttributeTemplatesTest extends OpenSAMLTestBase {

  /**
   * Test that {@code isRequired} is always written, also when {@code null} is given.
   *
   * @throws Exception for errors
   */
  @Test
  public void testIsRequiredDefaultsToFalse() throws Exception {
    final RequestedAttribute ra = RequestedAttributeTemplates.PERSON_IDENTIFIER(null, true);
    Assertions.assertEquals(Boolean.FALSE, ra.isRequired());

    final Element element = XMLObjectSupport.marshall(ra);
    Assertions.assertEquals("false",
        element.getAttribute(org.opensaml.saml.saml2.metadata.RequestedAttribute.IS_REQUIRED_ATTRIB_NAME));
  }

  /**
   * Test that a given {@code isRequired} value is used.
   */
  @Test
  public void testIsRequiredGiven() {
    Assertions.assertEquals(Boolean.TRUE, RequestedAttributeTemplates.PERSON_IDENTIFIER(true, true).isRequired());
    Assertions.assertEquals(Boolean.FALSE, RequestedAttributeTemplates.PERSON_IDENTIFIER(false, true).isRequired());
  }

}
