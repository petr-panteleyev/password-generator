// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.passwdgen.bundles

import org.panteleyev.util.StringBundle

enum class I18N {
    I18N_COPY,
    I18N_DIGITS,
    I18N_EDIT,
    I18N_EXIT,
    I18N_GENERATE,
    I18N_FILE,
    I18N_LENGTH,
    I18N_OPTIONS,
    I18N_PASSWORD,
    I18N_PRESETS,
    I18N_SYMBOLS,
    I18N_TITLE,

    I18N_AVOID_AMBIGUOUS,
    I18N_LONG_PASSWORD,
    I18N_LOWER_CASE,
    I18N_MEDIUM_PASSWORD,
    I18N_UPPER_CASE;

    companion object {
        const val COLON = ":"
        val UI: StringBundle = StringBundle.getStringBundle(UiBundle::class.java.canonicalName)
    }
}