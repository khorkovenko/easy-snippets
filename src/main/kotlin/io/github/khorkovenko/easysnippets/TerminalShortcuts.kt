package io.github.khorkovenko.easysnippets

import com.intellij.openapi.actionSystem.ActionManager
import com.intellij.terminal.frontend.view.TerminalAllowedActionsProvider

/**
 * While the reworked terminal has the focus it sends every key to the shell, except for the actions on its allow list.
 * Without this, the popup shortcut and the shortcuts of single commands typed control characters into the shell
 * (Ctrl+W showed up as ^W) instead of running. The extension point is the terminal's public, but experimental, way to
 * add to that list.
 */
class EasySnippetsTerminalAllowedActions : TerminalAllowedActionsProvider {
    override fun getActionIds(): List<String> =
        listOf(SHOW_POPUP_ACTION_ID) + ActionManager.getInstance().getActionIdList(SnippetShortcuts.ACTION_ID_PREFIX)
}

const val SHOW_POPUP_ACTION_ID = "EasySnippets.ShowPopup"
