// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.passwdgen.bundles

import org.panteleyev.util.StringBundle

class UiBundle : StringBundle() {
    override fun getContents(): Array<Array<Any>> = arrayOf(
        arrayOf(I18N.I18N_COPY.name, "Copy"),
        arrayOf(I18N.I18N_DIGITS.name, "Digits"),
        arrayOf(I18N.I18N_EDIT.name, "Edit"),
        arrayOf(I18N.I18N_EXIT.name, "Exit"),
        arrayOf(I18N.I18N_GENERATE.name, "Generate"),
        arrayOf(I18N.I18N_FILE.name, "File"),
        arrayOf(I18N.I18N_LENGTH.name, "Length"),
        arrayOf(I18N.I18N_OPTIONS.name, "Options"),
        arrayOf(I18N.I18N_PASSWORD.name, "Password"),
        arrayOf(I18N.I18N_PRESETS.name, "Presets"),
        arrayOf(I18N.I18N_SYMBOLS.name, "Symbols"),
        arrayOf(I18N.I18N_TITLE.name, "Password Generator"),
        //
        arrayOf(I18N.I18N_AVOID_AMBIGUOUS.name, "Avoid ambiguous letters"),
        arrayOf(I18N.I18N_LONG_PASSWORD.name, "Long Password"),
        arrayOf(I18N.I18N_LOWER_CASE.name, "Lower Case"),
        arrayOf(I18N.I18N_MEDIUM_PASSWORD.name, "Medium Password"),
        arrayOf(I18N.I18N_UPPER_CASE.name, "Upper Case")
    )
}