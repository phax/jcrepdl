/*
 * Copyright (C) 2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.helger.crepdl;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

/**
 * Test class for class {@link CJcrepdlVersion}.
 *
 * @author Philip Helger
 */
final class CJcrepdlVersionTest
{
  @Test
  void testBasic ()
  {
    assertNotNull (CJcrepdlVersion.BUILD_VERSION);
    assertNotEquals ("undefined", CJcrepdlVersion.BUILD_VERSION);
    assertFalse (CJcrepdlVersion.BUILD_VERSION.contains ("${"));
    assertNotNull (CJcrepdlVersion.BUILD_TIMESTAMP);
    assertNotEquals ("undefined", CJcrepdlVersion.BUILD_TIMESTAMP);
    assertFalse (CJcrepdlVersion.BUILD_TIMESTAMP.contains ("${"));
  }
}
