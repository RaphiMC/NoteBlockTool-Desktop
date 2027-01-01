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
package net.raphimc.noteblocktool.video.window.impl;

import net.raphimc.noteblocktool.video.thingl.ExtendedThinGL;
import net.raphimc.noteblocktool.video.window.Window;
import net.raphimc.thingl.implementation.application.GLFWApplicationRunner;
import org.joml.Matrix4fStack;

public class GlfwImpl extends GLFWApplicationRunner implements Window.Impl {

    private final Window window;

    public GlfwImpl(final Window window) {
        super(window.getConfiguration());
        this.window = window;
    }

    @Override
    protected void launchWindowSystem() {
        super.launchWindowSystem();
        this.window.invokeOpenListener();
    }

    @Override
    protected void initThinGL() {
        this.thinGL = new ExtendedThinGL(this.windowInterface);
    }

    @Override
    protected void render(final Matrix4fStack positionMatrix) {
        this.window.render(positionMatrix);
    }

    @Override
    protected void freeGL() {
        this.window.freeRenderer();
        super.freeGL();
    }

    @Override
    protected void freeWindowSystem() {
        super.freeWindowSystem();
        this.window.invokeCloseListener();
    }

}
