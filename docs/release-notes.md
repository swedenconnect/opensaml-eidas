![Logo](https://docs.swedenconnect.se/technical-framework/img/sweden-connect.png)

# opensaml-eidas

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0) 

---

## Release Notes

### 3.3.5

**Date:** _not yet released_

-

### 3.3.4

**Date:** 2026-12-14

- An `AuthnRequest` failed to unmarshal if a `RequestedAttribute` held values as `<eidas:AttributeValue>` elements, which is how the eIDAS schema defines them. These elements are now accepted, together with `<saml2:AttributeValue>`. See [#51](https://github.com/swedenconnect/opensaml-eidas/issues/51).

- [RequestedAttributeTemplates](https://github.com/swedenconnect/opensaml-eidas/blob/main/src/main/java/se/swedenconnect/opensaml/eidas/ext/RequestedAttributeTemplates.java) created a `RequestedAttribute` without the `isRequired` attribute when `null` was given, although the eIDAS schema requires it. `null` is now treated as `false`. See [#52](https://github.com/swedenconnect/opensaml-eidas/issues/52).

- An invalid `NodeCountry`, `Nationality`, `CountryOfBirth`, `CountryOfResidence` or `DateOfBirth` value in a received message made unmarshalling fail with an unchecked exception, such as `IllegalArgumentException`. These cases now give an `UnmarshallingException` that states the reason. See [#53](https://github.com/swedenconnect/opensaml-eidas/issues/53).

- A received `DateOfBirth` value with a time zone, such as `1969-11-29Z`, could not be unmarshalled, although it is a valid `xsd:date`. Such values are now accepted, and the time zone is ignored. See [#54](https://github.com/swedenconnect/opensaml-eidas/issues/54).

- When a received `CurrentAddress` attribute was changed and marshalled again, for example by a proxy service, the address was written as plain XML elements instead of the Base64 encoded value. The address is now written as it was received. See [#55](https://github.com/swedenconnect/opensaml-eidas/issues/55).

- A received name attribute with `LatinScript="1"` was read as `false`, so the value was taken as a non-Latin script variant. The values `1` and `0` are now read as `true` and `false`, and are written back in the same form. See [#56](https://github.com/swedenconnect/opensaml-eidas/issues/56).

- A `MetadataServiceList` with `IssueDate` or `NextUpdate` set could not be marshalled, and failed with a `DOMException`. The attributes are now written without a namespace prefix, as the schema defines them. See [#57](https://github.com/swedenconnect/opensaml-eidas/issues/57).

### 3.3.3

**Date:** 2026-11-01

- The identifier part of a `PersonIdentifier` value was cut off at the first `/` character. See [#33](https://github.com/swedenconnect/opensaml-eidas/issues/33).

- Changing the type of an `SPType` element that had already been marshalled had no effect when it was marshalled again. See [#31](https://github.com/swedenconnect/opensaml-eidas/issues/31).

- Received gender values such as `male` were not mapped to the constants of [GenderTypeEnumeration](https://github.com/swedenconnect/opensaml-eidas/blob/main/src/main/java/se/swedenconnect/opensaml/eidas/ext/attributes/GenderTypeEnumeration.java), so they were not equal to `GenderTypeEnumeration.MALE`. See [#30](https://github.com/swedenconnect/opensaml-eidas/issues/30).

- `CurrentAddress` values containing `&`, `<` or `>` were not escaped when marshalled, so the attribute could not be parsed by the receiver, and a value could add extra address elements. See [#29](https://github.com/swedenconnect/opensaml-eidas/issues/29).

- When unmarshalling a `CurrentAddress` value, a namespace prefix declared on an ancestor element took precedence over the same prefix declared closer to the value, which could cause the address elements to be ignored. See [#32](https://github.com/swedenconnect/opensaml-eidas/issues/32).

- `parseStringValue` of a `CurrentAddress` attribute value ignored its input. It now reads the format produced by `toStringValue`. See [#34](https://github.com/swedenconnect/opensaml-eidas/issues/34).

- Unmarshalling a `CurrentAddress` value in structured form logged an error even though it succeeded. See [#35](https://github.com/swedenconnect/opensaml-eidas/issues/35).

- Setting `null` as the value of a `CountryOfBirth` or `CountryOfResidence` attribute value failed with a `NullPointerException`. See [#28](https://github.com/swedenconnect/opensaml-eidas/issues/28).

- [Eidas_1_4_SecurityConfiguration](https://github.com/swedenconnect/opensaml-eidas/blob/main/src/main/java/se/swedenconnect/opensaml/eidas/xmlsec/Eidas_1_4_SecurityConfiguration.java) failed with a `StackOverflowError` when its decryption configuration was created, so the eIDAS 1.4 security profile could not be used. See [#27](https://github.com/swedenconnect/opensaml-eidas/issues/27).

---

Copyright &copy; 2016-2026, [Sweden Connect](https://swedenconnect.se). Licensed under version 2.0 of the [Apache License](http://www.apache.org/licenses/LICENSE-2.0).
