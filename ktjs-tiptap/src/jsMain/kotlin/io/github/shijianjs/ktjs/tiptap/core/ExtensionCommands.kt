package io.github.shijianjs.ktjs.tiptap.core

import io.github.shijianjs.ktjs.tiptap.extensions.CellSelectionOptions
import io.github.shijianjs.ktjs.tiptap.extensions.HighlightAttributes
import io.github.shijianjs.ktjs.tiptap.extensions.InsertTableOptions
import io.github.shijianjs.ktjs.tiptap.extensions.SetImageOptions
import kotlin.js.JsAny
import kotlin.js.definedExternally

/**
 * Commands contributed by the wrapped extension packages.
 *
 * These are the same members upstream adds to `ChainedCommands` through module augmentation when
 * the extension is installed. They live on separate interfaces so [TiptapChainedCommands],
 * [TiptapSingleCommands] and [TiptapCanCommands] can extend their flavour without repeating them;
 * a command whose extension is missing is `undefined` at runtime, exactly as upstream.
 */
external interface TiptapExtensionChainedCommands {
    /** Sets an image node. */
    fun setImage(options: SetImageOptions): TiptapChainedCommands

    /** Inserts a table. */
    fun insertTable(options: InsertTableOptions? = definedExternally): TiptapChainedCommands

    /** Adds a column before the current column. */
    fun addColumnBefore(): TiptapChainedCommands

    /** Adds a column after the current column. */
    fun addColumnAfter(): TiptapChainedCommands

    /** Deletes the current column. */
    fun deleteColumn(): TiptapChainedCommands

    /** Adds a row before the current row. */
    fun addRowBefore(): TiptapChainedCommands

    /** Adds a row after the current row. */
    fun addRowAfter(): TiptapChainedCommands

    /** Deletes the current row. */
    fun deleteRow(): TiptapChainedCommands

    /** Deletes the current table. */
    fun deleteTable(): TiptapChainedCommands

    /** Merges the selected cells. */
    fun mergeCells(): TiptapChainedCommands

    /** Splits the current cell. */
    fun splitCell(): TiptapChainedCommands

    /** Toggles whether the current column is a header column. */
    fun toggleHeaderColumn(): TiptapChainedCommands

    /** Toggles whether the current row is a header row. */
    fun toggleHeaderRow(): TiptapChainedCommands

    /** Toggles whether the current cell is a header cell. */
    fun toggleHeaderCell(): TiptapChainedCommands

    /** Merges or splits the selected cells. */
    fun mergeOrSplit(): TiptapChainedCommands

    /** Sets an attribute on the current cell. */
    fun setCellAttribute(name: String, value: JsAny): TiptapChainedCommands

    /** Moves the selection to the next cell. */
    fun goToNextCell(): TiptapChainedCommands

    /** Moves the selection to the previous cell. */
    fun goToPreviousCell(): TiptapChainedCommands

    /** Fixes malformed table structure. */
    fun fixTables(): TiptapChainedCommands

    /** Selects the given cell range. */
    fun setCellSelection(position: CellSelectionOptions): TiptapChainedCommands

    /** Sets a highlight mark. */
    fun setHighlight(attributes: HighlightAttributes? = definedExternally): TiptapChainedCommands

    /** Toggles a highlight mark. */
    fun toggleHighlight(attributes: HighlightAttributes? = definedExternally): TiptapChainedCommands

    /** Removes the highlight mark. */
    fun unsetHighlight(): TiptapChainedCommands

    /** Sets the subscript mark. */
    fun setSubscript(): TiptapChainedCommands

    /** Toggles the subscript mark. */
    fun toggleSubscript(): TiptapChainedCommands

    /** Removes the subscript mark. */
    fun unsetSubscript(): TiptapChainedCommands

    /** Sets the superscript mark. */
    fun setSuperscript(): TiptapChainedCommands

    /** Toggles the superscript mark. */
    fun toggleSuperscript(): TiptapChainedCommands

    /** Removes the superscript mark. */
    fun unsetSuperscript(): TiptapChainedCommands

    /** Sets the text alignment. */
    fun setTextAlign(alignment: String): TiptapChainedCommands

    /** Removes the text alignment. */
    fun unsetTextAlign(): TiptapChainedCommands

    /** Toggles the text alignment. */
    fun toggleTextAlign(alignment: String): TiptapChainedCommands

    /** Toggles a task list around the selection. */
    fun toggleTaskList(): TiptapChainedCommands

}

/** Extension commands called one at a time; each reports whether it applied. */
external interface TiptapExtensionSingleCommands {
    /** Sets an image node. */
    fun setImage(options: SetImageOptions): Boolean

    /** Inserts a table. */
    fun insertTable(options: InsertTableOptions? = definedExternally): Boolean

    /** Adds a column before the current column. */
    fun addColumnBefore(): Boolean

    /** Adds a column after the current column. */
    fun addColumnAfter(): Boolean

    /** Deletes the current column. */
    fun deleteColumn(): Boolean

    /** Adds a row before the current row. */
    fun addRowBefore(): Boolean

    /** Adds a row after the current row. */
    fun addRowAfter(): Boolean

    /** Deletes the current row. */
    fun deleteRow(): Boolean

    /** Deletes the current table. */
    fun deleteTable(): Boolean

    /** Merges the selected cells. */
    fun mergeCells(): Boolean

    /** Splits the current cell. */
    fun splitCell(): Boolean

    /** Toggles whether the current column is a header column. */
    fun toggleHeaderColumn(): Boolean

    /** Toggles whether the current row is a header row. */
    fun toggleHeaderRow(): Boolean

    /** Toggles whether the current cell is a header cell. */
    fun toggleHeaderCell(): Boolean

    /** Merges or splits the selected cells. */
    fun mergeOrSplit(): Boolean

    /** Sets an attribute on the current cell. */
    fun setCellAttribute(name: String, value: JsAny): Boolean

    /** Moves the selection to the next cell. */
    fun goToNextCell(): Boolean

    /** Moves the selection to the previous cell. */
    fun goToPreviousCell(): Boolean

    /** Fixes malformed table structure. */
    fun fixTables(): Boolean

    /** Selects the given cell range. */
    fun setCellSelection(position: CellSelectionOptions): Boolean

    /** Sets a highlight mark. */
    fun setHighlight(attributes: HighlightAttributes? = definedExternally): Boolean

    /** Toggles a highlight mark. */
    fun toggleHighlight(attributes: HighlightAttributes? = definedExternally): Boolean

    /** Removes the highlight mark. */
    fun unsetHighlight(): Boolean

    /** Sets the subscript mark. */
    fun setSubscript(): Boolean

    /** Toggles the subscript mark. */
    fun toggleSubscript(): Boolean

    /** Removes the subscript mark. */
    fun unsetSubscript(): Boolean

    /** Sets the superscript mark. */
    fun setSuperscript(): Boolean

    /** Toggles the superscript mark. */
    fun toggleSuperscript(): Boolean

    /** Removes the superscript mark. */
    fun unsetSuperscript(): Boolean

    /** Sets the text alignment. */
    fun setTextAlign(alignment: String): Boolean

    /** Removes the text alignment. */
    fun unsetTextAlign(): Boolean

    /** Toggles the text alignment. */
    fun toggleTextAlign(alignment: String): Boolean

    /** Toggles a task list around the selection. */
    fun toggleTaskList(): Boolean

}

/** Extension commands that only report whether they would apply. */
external interface TiptapExtensionCanCommands {
    /** Sets an image node. */
    fun setImage(options: SetImageOptions): Boolean

    /** Inserts a table. */
    fun insertTable(options: InsertTableOptions? = definedExternally): Boolean

    /** Adds a column before the current column. */
    fun addColumnBefore(): Boolean

    /** Adds a column after the current column. */
    fun addColumnAfter(): Boolean

    /** Deletes the current column. */
    fun deleteColumn(): Boolean

    /** Adds a row before the current row. */
    fun addRowBefore(): Boolean

    /** Adds a row after the current row. */
    fun addRowAfter(): Boolean

    /** Deletes the current row. */
    fun deleteRow(): Boolean

    /** Deletes the current table. */
    fun deleteTable(): Boolean

    /** Merges the selected cells. */
    fun mergeCells(): Boolean

    /** Splits the current cell. */
    fun splitCell(): Boolean

    /** Toggles whether the current column is a header column. */
    fun toggleHeaderColumn(): Boolean

    /** Toggles whether the current row is a header row. */
    fun toggleHeaderRow(): Boolean

    /** Toggles whether the current cell is a header cell. */
    fun toggleHeaderCell(): Boolean

    /** Merges or splits the selected cells. */
    fun mergeOrSplit(): Boolean

    /** Sets an attribute on the current cell. */
    fun setCellAttribute(name: String, value: JsAny): Boolean

    /** Moves the selection to the next cell. */
    fun goToNextCell(): Boolean

    /** Moves the selection to the previous cell. */
    fun goToPreviousCell(): Boolean

    /** Fixes malformed table structure. */
    fun fixTables(): Boolean

    /** Selects the given cell range. */
    fun setCellSelection(position: CellSelectionOptions): Boolean

    /** Sets a highlight mark. */
    fun setHighlight(attributes: HighlightAttributes? = definedExternally): Boolean

    /** Toggles a highlight mark. */
    fun toggleHighlight(attributes: HighlightAttributes? = definedExternally): Boolean

    /** Removes the highlight mark. */
    fun unsetHighlight(): Boolean

    /** Sets the subscript mark. */
    fun setSubscript(): Boolean

    /** Toggles the subscript mark. */
    fun toggleSubscript(): Boolean

    /** Removes the subscript mark. */
    fun unsetSubscript(): Boolean

    /** Sets the superscript mark. */
    fun setSuperscript(): Boolean

    /** Toggles the superscript mark. */
    fun toggleSuperscript(): Boolean

    /** Removes the superscript mark. */
    fun unsetSuperscript(): Boolean

    /** Sets the text alignment. */
    fun setTextAlign(alignment: String): Boolean

    /** Removes the text alignment. */
    fun unsetTextAlign(): Boolean

    /** Toggles the text alignment. */
    fun toggleTextAlign(alignment: String): Boolean

    /** Toggles a task list around the selection. */
    fun toggleTaskList(): Boolean

}
