// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.passwdgen.bundles

import org.panteleyev.util.StringBundle

class UiBundle : StringBundle() {
    override fun getContents(): Array<Array<Any>> = arrayOf(
        arrayOf(I18N.COPY.name, "Copy"),
        arrayOf(I18N.CREATE_DESKTOP_ENTRY.name, "Create Desktop Entry"),
        arrayOf(I18N.DIGITS.name, "Digits"),
        arrayOf(I18N.EDIT.name, "Edit"),
        arrayOf(I18N.EXIT.name, "Exit"),
        arrayOf(I18N.GENERATE.name, "Generate"),
        arrayOf(I18N.FILE.name, "File"),
        arrayOf(I18N.LENGTH.name, "Length"),
        arrayOf(I18N.OPTIONS.name, "Options"),
        arrayOf(I18N.PASSWORD.name, "Password"),
        arrayOf(I18N.PRESETS.name, "Presets"),
        arrayOf(I18N.SYMBOLS.name, "Symbols"),
        arrayOf(I18N.TITLE.name, "Password Generator"),
        //
        arrayOf(I18N.AVOID_AMBIGUOUS.name, "Avoid ambiguous letters"),
        arrayOf(I18N.LONG_PASSWORD.name, "Long Password"),
        arrayOf(I18N.LOWER_CASE.name, "Lower Case"),
        arrayOf(I18N.MEDIUM_PASSWORD.name, "Medium Password"),
        arrayOf(I18N.UPPER_CASE.name, "Upper Case")
    )
}