package demo.page.editor

import io.github.shijianjs.ktjs.dom.i18n.Lang
import io.github.shijianjs.ktjs.dom.i18n.Localized

/** Every string the editor page's toolbar and menus show, in one language. */
internal class EditorTexts(
    override val i18nLang: Lang,
    val title: String,
    val summary: String,
    val undo: String,
    val redo: String,
    val heading: String,
    val list: String,
    val blockquote: String,
    val codeBlock: String,
    val bold: String,
    val italic: String,
    val strike: String,
    val code: String,
    val underline: String,
    val highlight: String,
    val link: String,
    val superscript: String,
    val subscript: String,
    val alignLeft: String,
    val alignCenter: String,
    val alignRight: String,
    val alignJustify: String,
    val image: String,
    val theme: String,
    val paragraph: String,
    val heading1: String,
    val heading2: String,
    val heading3: String,
    val heading4: String,
    val bulletList: String,
    val orderedList: String,
    val taskList: String,
    val linkPlaceholder: String,
    val linkApply: String,
    val linkRemove: String,
) : Localized
