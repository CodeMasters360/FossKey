package org.fossify.keyboard.helpers

import android.content.Context
import org.fossify.keyboard.extensions.config

/**
 * The last [MAX_CLIPBOARD_HISTORY_SIZE] texts that were copied, the most recent one first.
 */
class ClipboardHistory(private val context: Context) {
    companion object {
        // the history is changed from the keyboard service and from the clipboard panel
        private val lock = Any()
    }

    fun getItems(): List<String> {
        synchronized(lock) {
            return context.config.clipboardHistory
        }
    }

    fun add(text: String) {
        if (text.isBlank() || text.length > MAX_CLIPBOARD_HISTORY_ITEM_LENGTH) {
            return
        }

        synchronized(lock) {
            val items = context.config.clipboardHistory.toMutableList()

            // copying the same text again only moves it to the top
            items.remove(text)
            items.add(0, text)
            context.config.clipboardHistory = items.take(MAX_CLIPBOARD_HISTORY_SIZE)
        }
    }

    fun clear() {
        synchronized(lock) {
            context.config.clipboardHistory = emptyList()
        }
    }
}
