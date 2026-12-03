// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.passwdgen.bundles

import org.panteleyev.util.StringBundle

class UiBundle_ru_RU : StringBundle() {
    override fun getContents(): Array<Array<Any>> = arrayOf(
        arrayOf(I18N.COPY.name, "Копировать"),
        arrayOf(I18N.CREATE_DESKTOP_ENTRY.name, "Создать ярлык приложения"),
        arrayOf(I18N.DIGITS.name, "Цифры"),
        arrayOf(I18N.EDIT.name, "Правка"),
        arrayOf(I18N.EXIT.name, "Выход"),
        arrayOf(I18N.GENERATE.name, "Генерировать"),
        arrayOf(I18N.FILE.name, "Файл"),
        arrayOf(I18N.LENGTH.name, "Длина"),
        arrayOf(I18N.OPTIONS.name, "Настройки"),
        arrayOf(I18N.PASSWORD.name, "Пароль"),
        arrayOf(I18N.PRESETS.name, "Варианты"),
        arrayOf(I18N.SYMBOLS.name, "Символы"),
        arrayOf(I18N.TITLE.name, "Генератор паролей"),
        //
        arrayOf(I18N.AVOID_AMBIGUOUS.name, "Избегать неоднозначных символов"),
        arrayOf(I18N.LONG_PASSWORD.name, "Длинный пароль"),
        arrayOf(I18N.LOWER_CASE.name, "Нижний регистр"),
        arrayOf(I18N.MEDIUM_PASSWORD.name, "Средний пароль"),
        arrayOf(I18N.UPPER_CASE.name, "Верхний регистр")
    )
}