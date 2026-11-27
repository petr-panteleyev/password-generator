// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.passwdgen

import com.formdev.flatlaf.FlatLightLaf
import javax.swing.SwingUtilities

fun main() {
    FlatLightLaf.setup()
    SwingUtilities.invokeLater { GeneratorController().isVisible = true }
}