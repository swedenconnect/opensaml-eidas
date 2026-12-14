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
package se.swedenconnect.opensaml.eidas.ext.impl;

import org.opensaml.core.xml.XMLObject;
import org.opensaml.core.xml.io.UnmarshallingException;
import org.opensaml.saml.saml2.core.AttributeValue;
import se.swedenconnect.opensaml.eidas.common.EidasConstants;
import se.swedenconnect.opensaml.eidas.ext.RequestedAttribute;

import jakarta.annotation.Nonnull;
import javax.xml.namespace.QName;

/**
 * A thread safe unmarshaller for {@link RequestedAttribute}.
 * <p>
 * The eIDAS schema declares the values of a requested attribute as {@code <eidas:AttributeValue>} elements. These are
 * accepted in addition to the {@code <saml2:AttributeValue>} elements that the OpenSAML unmarshaller handles.
 * </p>
 *
 * @author Martin Lindström
 */
public class RequestedAttributeUnmarshaller
    extends org.opensaml.saml.saml2.metadata.impl.RequestedAttributeUnmarshaller {

  /** {@inheritDoc} */
  @Override
  protected void processChildElement(@Nonnull final XMLObject parentSAMLObject,
      @Nonnull final XMLObject childSAMLObject) throws UnmarshallingException {

    final QName childName = childSAMLObject.getElementQName();
    if (AttributeValue.DEFAULT_ELEMENT_LOCAL_NAME.equals(childName.getLocalPart())
        && EidasConstants.EIDAS_NS.equals(childName.getNamespaceURI())) {
      ((RequestedAttribute) parentSAMLObject).getAttributeValues().add(childSAMLObject);
    }
    else {
      super.processChildElement(parentSAMLObject, childSAMLObject);
    }
  }

}
