package org.fossify.keyboard.models

data class ClipsSectionLabel(val value: String, val isCurrent: Boolean, val isHistory: Boolean = false) : ListItem()
