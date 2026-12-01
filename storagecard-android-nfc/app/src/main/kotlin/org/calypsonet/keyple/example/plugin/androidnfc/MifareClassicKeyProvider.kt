/* ******************************************************************************
 * Copyright (c) 2025 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the
 * terms of the BSD 3-Clause License which is available at
 * https://opensource.org/licenses/BSD-3-Clause.
 *
 * SPDX-License-Identifier: BSD-3-Clause
 ****************************************************************************** */
package org.calypsonet.keyple.example.plugin.androidnfc

import org.eclipse.keyple.core.util.HexUtil
import org.eclipse.keyple.plugin.android.nfc.spi.KeyProvider

class MifareClassicKeyProvider : KeyProvider {
  override fun getKey(keyNumber: Int): ByteArray? {
    // Returns a default key for demonstration purposes, ignoring the keyNumber.
    return HexUtil.toByteArray("FFFFFFFFFFFF")
  }
}
