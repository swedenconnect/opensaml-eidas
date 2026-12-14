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
package se.swedenconnect.opensaml.eidas.ext.attributes.impl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import org.opensaml.core.xml.XMLObject;
import org.opensaml.core.xml.io.AbstractXMLObjectUnmarshaller;
import org.opensaml.core.xml.io.UnmarshallingException;

import se.swedenconnect.opensaml.eidas.ext.attributes.DateOfBirthType;

import jakarta.annotation.Nonnull;

/**
 * Thread-safe unmarshaller for {@link DateOfBirthType} objects.
 * <p>
 * The value is an {@code xsd:date}, so a time zone is accepted, for example {@code 1969-11-29Z} or
 * {@code 1969-11-29+01:00}. The time zone is not kept.
 * </p>
 *
 * @author Martin Lindström
 */
public class DateOfBirthTypeUnmarshaller extends AbstractXMLObjectUnmarshaller {

  /** {@inheritDoc} */
  @Override
  protected void processElementContent(@Nonnull final XMLObject xmlObject, @Nonnull final String elementContent)
      throws UnmarshallingException {
    final DateOfBirthType date = (DateOfBirthType) xmlObject;
    try {
      date.setDate(LocalDate.parse(elementContent, DateTimeFormatter.ISO_DATE));
    }
    catch (final DateTimeParseException e) {
      throw new UnmarshallingException(String.format("Invalid DateOfBirth - %s", e.getMessage()), e);
    }
  }

}
