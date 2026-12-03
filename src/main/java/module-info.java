// Copyright (c) Petr Panteleyev
// SPDX-License-Identifier: MIT
open module password.generator {
    requires java.base;
    requires java.desktop;
    requires com.formdev.flatlaf;
    requires org.panteleyev.crypto;
    requires org.panteleyev.util;
    requires org.panteleyev.freedesktop;
    requires kotlin.stdlib;

    exports org.panteleyev.passwdgen;
}