// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
package org.panteleyev.passwdgen

import org.panteleyev.freedesktop.Utility
import org.panteleyev.freedesktop.Utility.isLinux
import org.panteleyev.freedesktop.entry.DesktopEntryBuilder
import org.panteleyev.freedesktop.entry.DesktopEntryBuilder.localeString
import org.panteleyev.freedesktop.entry.DesktopEntryType
import org.panteleyev.freedesktop.menu.Category
import org.panteleyev.passwdgen.Shortcuts.CTRL_C
import org.panteleyev.passwdgen.Shortcuts.CTRL_G
import org.panteleyev.passwdgen.Shortcuts.CTRL_L
import org.panteleyev.passwdgen.Shortcuts.CTRL_M
import org.panteleyev.passwdgen.Shortcuts.CTRL_P
import org.panteleyev.passwdgen.Shortcuts.CTRL_U
import org.panteleyev.passwdgen.bundles.I18N
import org.panteleyev.passwdgen.bundles.I18N.Companion.COLON
import org.panteleyev.passwdgen.bundles.I18N.Companion.UI
import org.panteleyev.password.PasswordCharacterSet
import org.panteleyev.password.PasswordGenerator
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection
import java.io.File
import javax.swing.BorderFactory
import javax.swing.Box
import javax.swing.BoxLayout
import javax.swing.DefaultComboBoxModel
import javax.swing.ImageIcon
import javax.swing.JCheckBox
import javax.swing.JComboBox
import javax.swing.JFrame
import javax.swing.JLabel
import javax.swing.JMenu
import javax.swing.JMenuBar
import javax.swing.JMenuItem
import javax.swing.JPanel
import javax.swing.JSeparator
import javax.swing.JTextField
import javax.swing.border.EmptyBorder
import kotlin.system.exitProcess

class GeneratorController : JFrame() {
    private val upperCaseCheckBox = JCheckBox(UI.get(I18N.UPPER_CASE))
    private val lowerCaseCheckBox = JCheckBox(UI.get(I18N.LOWER_CASE))
    private val digitsCheckBox = JCheckBox(UI.get(I18N.DIGITS))
    private val symbolsCheckBox = JCheckBox(UI.get(I18N.SYMBOLS))

    private val characterSetCheckBoxes = listOf(
        upperCaseCheckBox, lowerCaseCheckBox, digitsCheckBox, symbolsCheckBox
    )

    private val charsetMap = mapOf(
        upperCaseCheckBox.text to PasswordCharacterSet.UPPER_CASE_LETTERS,
        lowerCaseCheckBox.text to PasswordCharacterSet.LOWER_CASE_LETTERS,
        digitsCheckBox.text to PasswordCharacterSet.DIGITS,
        symbolsCheckBox.text to PasswordCharacterSet.SYMBOLS
    )

    private val avoidAmbiguousLettersCheckBox = JCheckBox(UI.get(I18N.AVOID_AMBIGUOUS)).apply {
        alignmentX = 0.0f
        border = EmptyBorder(5, 5, 5, 5)
    }

    private val passwdField = JTextField(40).apply {
        isEditable = false
        inputMap.put(CTRL_C, "none")
    }

    private val lengthComboBox = JComboBox<PasswordLength>().apply {
        model = DefaultComboBoxModel(PasswordLength.entries.toTypedArray())
        maximumSize = minimumSize
    }

    private val generator = PasswordGenerator()

    init {
        title = UI.get(I18N.TITLE)
        defaultCloseOperation = EXIT_ON_CLOSE
        jMenuBar = createMenuBar()
        iconImage = getIcon().image

        with(contentPane) {
            layout = BoxLayout(this, BoxLayout.Y_AXIS)
            add(Box.createVerticalStrut(5))
            add(JPanel().apply {
                border = BorderFactory.createCompoundBorder(
                    BorderFactory.createTitledBorder(UI.get(I18N.PASSWORD)),
                    EmptyBorder(5, 5, 5, 5)
                )
                alignmentX = 0.0f
                add(passwdField)
            })
            add(Box.createVerticalStrut(5))
            add(JPanel().apply {
                border = BorderFactory.createCompoundBorder(
                    BorderFactory.createTitledBorder(UI.get(I18N.OPTIONS)),
                    EmptyBorder(5, 5, 5, 5)
                )
                layout = BoxLayout(this, BoxLayout.Y_AXIS)
                alignmentX = 0.0f

                add(JPanel().apply {
                    layout = BoxLayout(this, BoxLayout.X_AXIS)
                    alignmentX = 0.0f
                    border = EmptyBorder(5, 5, 5, 5)
                    add(upperCaseCheckBox)
                    add(Box.createHorizontalStrut(10))
                    add(lowerCaseCheckBox)
                    add(Box.createHorizontalStrut(10))
                    add(digitsCheckBox)
                    add(Box.createHorizontalStrut(10))
                    add(symbolsCheckBox)
                    add(Box.createHorizontalGlue())
                })
                add(JPanel().apply {
                    layout = BoxLayout(this, BoxLayout.X_AXIS)
                    alignmentX = 0.0f
                    border = EmptyBorder(5, 5, 5, 5)
                    add(JLabel(UI.get(I18N.LENGTH, COLON)))
                    add(Box.createHorizontalStrut(5))
                    add(lengthComboBox)
                    add(Box.createHorizontalGlue())
                })
                add(avoidAmbiguousLettersCheckBox)
            })
            add(Box.createVerticalStrut(5))
        }

        setInitialState()

        isResizable = false
        pack()
        setLocationRelativeTo(null)
    }

    private fun createMenuBar() = JMenuBar().apply {
        add(JMenu(UI.get(I18N.FILE)).apply {
            add(JMenuItem(UI.get(I18N.GENERATE)).apply {
                accelerator = CTRL_G
                addActionListener { onGenerate() }
            })
            if (isLinux()) {
                add(JSeparator())
                add(JMenuItem(UI.get(I18N.CREATE_DESKTOP_ENTRY)).apply {
                    addActionListener { onCreateDesktopEntry() }
                })
            }
            add(JSeparator())
            add(JMenuItem(UI.get(I18N.EXIT)).apply {
                addActionListener { onExit() }
            })
        })
        add(JMenu(UI.get(I18N.EDIT)).apply {
            add(JMenuItem(UI.get(I18N.COPY)).apply {
                accelerator = CTRL_C
                addActionListener { onCopy() }
            })
        })
        add(JMenu(UI.get(I18N.PRESETS)).apply {
            add(JMenuItem(UI.get(I18N.MEDIUM_PASSWORD)).apply {
                accelerator = CTRL_M
                addActionListener { onMediumPassword() }
            })
            add(JMenuItem(UI.get(I18N.LONG_PASSWORD)).apply {
                accelerator = CTRL_L
                addActionListener { onLongPassword() }
            })
            add(JSeparator())
            add(JMenuItem("Unix").apply {
                accelerator = CTRL_U
                addActionListener { onUnix() }
            })
            add(JMenuItem("PIN").apply {
                accelerator = CTRL_P
                addActionListener { onPin() }
            })
        })
    }

    private fun setInitialState() {
        avoidAmbiguousLettersCheckBox.isSelected = true
        upperCaseCheckBox.isSelected = true
        lowerCaseCheckBox.isSelected = true
        digitsCheckBox.isSelected = true
        lengthComboBox.selectedItem = PasswordLength.THIRTY_TWO
    }

    private fun onUnix() {
        upperCaseCheckBox.isSelected = true
        lowerCaseCheckBox.isSelected = true
        digitsCheckBox.isSelected = true
        symbolsCheckBox.isSelected = true
        lengthComboBox.selectedItem = PasswordLength.EIGHT
        onGenerate()
    }

    private fun onPin() {
        upperCaseCheckBox.isSelected = false
        lowerCaseCheckBox.isSelected = false
        digitsCheckBox.isSelected = true
        symbolsCheckBox.isSelected = false
        lengthComboBox.selectedItem = PasswordLength.FOUR
        onGenerate()
    }

    private fun onMediumPassword() {
        upperCaseCheckBox.isSelected = true
        lowerCaseCheckBox.isSelected = true
        digitsCheckBox.isSelected = true
        symbolsCheckBox.isSelected = true
        lengthComboBox.selectedItem = PasswordLength.SIXTEEN
        onGenerate()
    }

    private fun onLongPassword() {
        upperCaseCheckBox.isSelected = true
        lowerCaseCheckBox.isSelected = true
        digitsCheckBox.isSelected = true
        symbolsCheckBox.isSelected = true
        lengthComboBox.selectedItem = PasswordLength.THIRTY_TWO
        onGenerate()
    }

    private fun onGenerate() {
        val characterSets = characterSetCheckBoxes
            .filter { it.isSelected }
            .mapNotNull { charsetMap[it.text] }
            .toSet()

        passwdField.text = generator.generate(
            characterSets,
            (lengthComboBox.selectedItem as PasswordLength).length,
            !avoidAmbiguousLettersCheckBox.isSelected
        )
    }

    private fun getIcon() = ImageIcon(javaClass.getResource("/icon.png"))

    private fun onCopy() {
        val cb = Toolkit.getDefaultToolkit().systemClipboard
        val ct = StringSelection(passwdField.text)
        cb.setContents(ct, null)
    }

    private fun onExit(): Nothing = exitProcess(0)

    private fun onCreateDesktopEntry() {
        if (!isLinux()) return

        Utility.getExecutablePath().ifPresent { command ->
            run {
                val execFile = File(command)
                val rootDir = execFile.getParentFile().getParentFile().absolutePath

                val desktopEntry = DesktopEntryBuilder(DesktopEntryType.APPLICATION)
                    .version(DesktopEntryBuilder.VERSION_1_5)
                    .name("Password Generator")
                    .name(localeString("Генератор паролей", "ru_RU"))
                    .categories(listOf(Category.UTILITY, Category.JAVA))
                    .comment("Application to generate passwords")
                    .comment(localeString("Приложение для генерации паролей", "ru_RU"))
                    .exec("\"" + command + "\"")
                    .icon("$rootDir/lib/Password Generator.png")
                    .build()
                desktopEntry.write("password-generator")
            }
        }
    }
}