package io.github.shijianjs.ktjs.tiptap.extensions

import io.github.shijianjs.ktjs.tiptap.TiptapExtension
import io.github.shijianjs.ktjs.tiptap.core.configure
import js.objects.unsafeJso
import kotlin.js.JsAny
import kotlin.js.JsName

/** The `@tiptap/extension-list` module: task lists alongside the list nodes StarterKit wraps. */
@JsModule("@tiptap/extension-list")
external object ListModule {
    /** The pre-configured `TaskList` node. */
    @JsName("TaskList")
    val TaskList: TiptapExtension

    /** The pre-configured `TaskItem` node. */
    @JsName("TaskItem")
    val TaskItem: TiptapExtension
}

/** Options of `TaskList`, upstream `TaskListOptions`. */
external interface TaskListOptions {
    /** The node type name for a task item. */
    var itemTypeName: String?

    /** HTML attributes added to the task list element. */
    var HTMLAttributes: JsAny?
}

/** Builds [TaskListOptions]. */
inline fun taskListOptions(block: TaskListOptions.() -> Unit): TaskListOptions = unsafeJso(block)

/** Options of `TaskItem`, upstream `TaskItemOptions`. */
external interface TaskItemOptions {
    /** Whether task items can be nested. */
    var nested: Boolean?

    /** HTML attributes added to the task item element. */
    var HTMLAttributes: JsAny?

    /** The node type name for task lists. */
    var taskListTypeName: String?

    /** Accessibility options for the checkbox. */
    var a11y: JsAny?

    /** Called when a checkbox is clicked in read-only mode. */
    var onReadOnlyChecked: ((JsAny, Boolean) -> Boolean)?
}

/** Builds [TaskItemOptions]. */
inline fun taskItemOptions(block: TaskItemOptions.() -> Unit): TaskItemOptions = unsafeJso(block)

/** Creates a copy of [TaskList] configured with [options]. */
fun taskList(options: TaskListOptions = taskListOptions {}): TiptapExtension =
    ListModule.TaskList.configure(options)

/** Creates a copy of [TaskItem] configured with [options]. */
fun taskItem(options: TaskItemOptions = taskItemOptions {}): TiptapExtension =
    ListModule.TaskItem.configure(options)
