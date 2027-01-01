/*
 * This file is part of NoteBlockTool-Desktop - https://github.com/RaphiMC/NoteBlockTool-Desktop
 * Copyright (C) 2022-2027 RK_01/RaphiMC and contributors
 *
 * SPDX-License-Identifier: LGPL-3.0-or-later
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package net.raphimc.noteblocktool.elements;

import javax.swing.BorderFactory;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.border.Border;
import java.awt.Component;

public class FastScrollPane extends JScrollPane {

    private final Border defaultBorder = this.getBorder();

    public FastScrollPane() {
    }

    public FastScrollPane(final Component view) {
        super(view);
    }

    {
        this.setBorder(BorderFactory.createEmptyBorder());
    }

    public FastScrollPane setDefaultBorder() {
        this.setBorder(this.defaultBorder);
        return this;
    }

    public Border getDefaultBorder() {
        return this.defaultBorder;
    }

    @Override
    public JScrollBar createVerticalScrollBar() {
        final JScrollBar scrollBar = super.createVerticalScrollBar();
        scrollBar.setUnitIncrement(16);
        scrollBar.setBlockIncrement(16);
        return scrollBar;
    }

    @Override
    public JScrollBar createHorizontalScrollBar() {
        final JScrollBar scrollBar = super.createHorizontalScrollBar();
        scrollBar.setUnitIncrement(16);
        scrollBar.setBlockIncrement(16);
        return scrollBar;
    }

}
