// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.passwdgen.bundles

import org.panteleyev.util.StringBundle

class UiBundle_ru_RU : StringBundle() {
    override fun getContents(): Array<Array<Any>> = arrayOf(
        arrayOf(I18N.I18N_COPY.name, "Копировать"),
        arrayOf(I18N.I18N_DIGITS.name, "Цифры"),
        arrayOf(I18N.I18N_EDIT.name, "Правка"),
        arrayOf(I18N.I18N_EXIT.name, "Выход"),
        arrayOf(I18N.I18N_GENERATE.name, "Генерировать"),
        arrayOf(I18N.I18N_FILE.name, "Файл"),
        arrayOf(I18N.I18N_LENGTH.name, "Длина"),
        arrayOf(I18N.I18N_OPTIONS.name, "Настройки"),
        arrayOf(I18N.I18N_PASSWORD.name, "Пароль"),
        arrayOf(I18N.I18N_PRESETS.name, "Варианты"),
        arrayOf(I18N.I18N_SYMBOLS.name, "Символы"),
        arrayOf(I18N.I18N_TITLE.name, "Генератор паролей"),
        //
        arrayOf(I18N.I18N_AVOID_AMBIGUOUS.name, "Избегать неоднозначных символов"),
        arrayOf(I18N.I18N_LONG_PASSWORD.name, "Длинный пароль"),
        arrayOf(I18N.I18N_LOWER_CASE.name, "Нижний регистр"),
        arrayOf(I18N.I18N_MEDIUM_PASSWORD.name, "Средний пароль"),
        arrayOf(I18N.I18N_UPPER_CASE.name, "Верхний регистр")
    )
}