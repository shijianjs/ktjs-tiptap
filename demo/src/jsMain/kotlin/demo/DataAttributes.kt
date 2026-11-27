package demo

import io.github.shijianjs.ktjs.dom.attribute.Attribute
import io.github.shijianjs.ktjs.dom.attribute.dataBooleanAttribute
import io.github.shijianjs.ktjs.dom.attribute.dataBooleanTextAttribute
import io.github.shijianjs.ktjs.dom.attribute.dataIntAttribute
import web.html.HTMLElement

/**
 * The `data-*` hooks this demo writes, each declared once.
 *
 * A `dataset["name"]` call site spells the name again, where a typo compiles and silently
 * selects nothing. Here the name exists once and the call site is a typed assignment.
 */

/** Whether the toolbar button's mark is active. */
val HTMLElement.dataActiveAttr: Attribute<Boolean>
    get() = dataBooleanTextAttribute("active")

/** How many characters the document holds. */
val HTMLElement.dataCharsAttr: Attribute<Int>
    get() = dataIntAttribute("chars")

/** Marks the element holding the editor html. */
val HTMLElement.dataHtmlAttr: Attribute<Boolean>
    get() = dataBooleanAttribute("html")

/** How long the document html is. */
val HTMLElement.dataHtmlLengthAttr: Attribute<Int>
    get() = dataIntAttribute("htmlLength")

/** How many words the document holds. */
val HTMLElement.dataWordsAttr: Attribute<Int>
    get() = dataIntAttribute("words")
