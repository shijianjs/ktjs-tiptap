package io.github.shijianjs.ktjs.tiptap.extensions

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import io.github.shijianjs.ktjs.tiptap.core.configure
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/extension-table` module. */
@JsModule("@tiptap/extension-table")
external object TableModule {
    /** The pre-configured `Table` node. */
    @JsName("Table")
    val Table: TiptapExtension

    /** The pre-configured `TableCell` node. */
    @JsName("TableCell")
    val TableCell: TiptapExtension

    /** The pre-configured `TableHeader` node. */
    @JsName("TableHeader")
    val TableHeader: TiptapExtension

    /** The pre-configured `TableRow` node. */
    @JsName("TableRow")
    val TableRow: TiptapExtension

    /** The pre-configured `TableKit` bundle. */
    @JsName("TableKit")
    val TableKit: TiptapExtension
}

/** Options of `Table`, upstream `TableOptions`. */
external interface TableOptions {
    /** HTML attributes added to the table element. */
    var HTMLAttributes: JsAny?

    /** Whether table columns can be resized. */
    var resizable: Boolean?

    /** Whether the table is wrapped in a `div.tableWrapper`. */
    var renderWrapper: Boolean?

    /** The width of the resize handle in pixels. */
    var handleWidth: Double?

    /** The minimum width of a cell in pixels. */
    var cellMinWidth: Double?

    /** The node view that renders the table. */
    var View: JsAny?

    /** Whether the last column can be resized. */
    var lastColumnResizable: Boolean?

    /** Whether a table can be selected as a node. */
    var allowTableNodeSelection: Boolean?
}

/** Builds [TableOptions]. */
inline fun tableOptions(block: TableOptions.() -> Unit): TableOptions = unsafeJso(block)

/** Options of a table cell or header. */
external interface TableCellOptions {
    /** HTML attributes added to the cell element. */
    var HTMLAttributes: JsAny?
}

/** Builds [TableCellOptions]. */
inline fun tableCellOptions(block: TableCellOptions.() -> Unit): TableCellOptions = unsafeJso(block)

/** Options of `TableRow`, upstream `TableRowOptions`. */
external interface TableRowOptions {
    /** HTML attributes added to the row element. */
    var HTMLAttributes: JsAny?
}

/** Builds [TableRowOptions]. */
inline fun tableRowOptions(block: TableRowOptions.() -> Unit): TableRowOptions = unsafeJso(block)

/** Options of `TableKit`, upstream `TableKitOptions`. */
external interface TableKitOptions {
    /** Table options, or `false` to leave the table node out. */
    var table: JsAny?

    /** Table cell options, or `false` to leave the cell out. */
    var tableCell: JsAny?

    /** Table header options, or `false` to leave the header out. */
    var tableHeader: JsAny?

    /** Table row options, or `false` to leave the row out. */
    var tableRow: JsAny?
}

/** Builds [TableKitOptions]. */
inline fun tableKitOptions(block: TableKitOptions.() -> Unit): TableKitOptions = unsafeJso(block)

/** Options accepted by `insertTable`. */
external interface InsertTableOptions {
    /** The number of rows, default 3. */
    var rows: Double?

    /** The number of columns, default 3. */
    var cols: Double?

    /** Whether to add a header row, default `false`. */
    var withHeaderRow: Boolean?
}

/** Builds [InsertTableOptions]. */
inline fun insertTableOptions(block: InsertTableOptions.() -> Unit): InsertTableOptions = unsafeJso(block)

/** A table with [rows] rows and [cols] columns. */
@Suppress("FunctionName")
fun InsertTableOptions(rows: Double, cols: Double, withHeaderRow: Boolean = false): InsertTableOptions =
    unsafeJso {
        this.rows = rows
        this.cols = cols
        this.withHeaderRow = withHeaderRow
    }

/** Options accepted by `setCellSelection`. */
external interface CellSelectionOptions {
    /** The anchor cell position. */
    var anchorCell: Double?

    /** The head cell position. */
    var headCell: Double?
}

/** Builds [CellSelectionOptions]. */
inline fun cellSelectionOptions(block: CellSelectionOptions.() -> Unit): CellSelectionOptions = unsafeJso(block)

/** Creates a copy of [Table] configured with [options]. */
fun table(options: TableOptions = tableOptions {}): TiptapExtension = TableModule.Table.configure(options)

/** Creates a copy of [TableCell] configured with [options]. */
fun tableCell(options: TableCellOptions = tableCellOptions {}): TiptapExtension =
    TableModule.TableCell.configure(options)

/** Creates a copy of [TableHeader] configured with [options]. */
fun tableHeader(options: TableCellOptions = tableCellOptions {}): TiptapExtension =
    TableModule.TableHeader.configure(options)

/** Creates a copy of [TableRow] configured with [options]. */
fun tableRow(options: TableRowOptions = tableRowOptions {}): TiptapExtension =
    TableModule.TableRow.configure(options)

/** Creates a copy of [TableKit] configured with [options]. */
fun tableKit(options: TableKitOptions = tableKitOptions {}): TiptapExtension =
    TableModule.TableKit.configure(options)
