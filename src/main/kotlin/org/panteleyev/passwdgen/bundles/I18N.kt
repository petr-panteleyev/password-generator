// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.passwdgen.bundles

import org.panteleyev.util.StringBundle

enum class I18N {
    COPY,
    CREATE_DESKTOP_ENTRY,
    DIGITS,
    EDIT,
    EXIT,
    GENERATE,
    FILE,
    LENGTH,
    OPTIONS,
    PASSWORD,
    PRESETS,
    SYMBOLS,
    TITLE,

    AVOID_AMBIGUOUS,
    LONG_PASSWORD,
    LOWER_CASE,
    MEDIUM_PASSWORD,
    UPPER_CASE;

    companion object {
        const val COLON = ":"
        val UI: StringBundle = StringBundle.getStringBundle(UiBundle::class.java.canonicalName)
    }
}