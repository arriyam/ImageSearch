package com.example.imagesearch.extensions

/**
 * Converts a string to title case, where each word is capitalized.
 * Words can be separated by spaces or underscores.
 * For example, "hello_world" or "hello world" will become "Hello World".
 */
fun String.toTitleCase(): String {
    return this.lowercase().replace('_', ' ').split(' ').joinToString(" ") {
        it.replaceFirstChar { char ->
            if (char.isLowerCase()) char.titlecase() else char.toString()
        }
    }
}
