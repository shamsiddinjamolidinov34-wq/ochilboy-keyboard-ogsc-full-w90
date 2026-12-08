package com.ochilboy.keyboard.ime

import android.view.inputmethod.InputConnection

object Transliterator {
    fun commitWithAutoConvert(ic: InputConnection, input: String) {
        val before = ic.getTextBeforeCursor(1, 0)?.toString() ?: ""

        if (input == "'" || input == "ʻ" || input == "’" || input == "‘") {
            when (before) {
                "o" -> { ic.deleteSurroundingText(1, 0); ic.commitText("ö", 1); return }
                "O" -> { ic.deleteSurroundingText(1, 0); ic.commitText("Ö", 1); return }
                "g" -> { ic.deleteSurroundingText(1, 0); ic.commitText("ğ", 1); return }
                "G" -> { ic.deleteSurroundingText(1, 0); ic.commitText("Ğ", 1); return }
            }
        }

        if (input == "h" || input == "H") {
            when (before) {
                "s" -> { ic.deleteSurroundingText(1, 0); ic.commitText("ş", 1); return }
                "S" -> { ic.deleteSurroundingText(1, 0); ic.commitText("Ş", 1); return }
                "c" -> { ic.deleteSurroundingText(1, 0); ic.commitText("ç", 1); return }
                "C" -> { ic.deleteSurroundingText(1, 0); ic.commitText("Ç", 1); return }
            }
        }

        ic.commitText(input, 1)
    }

    /**
     * Eski o'zbek lotinidagi matnni (o', g', sh, ch)
     * to'liq yangi o'zbek alifbosiga (ö, ğ, ş, ç) o'giradi.
     */
    fun toNewUzbekLatin(text: String): String {
        var out = text
        val apostrophes = listOf("ʻ", "’", "‘", "'", "`")
        for (ap in apostrophes) {
            out = out.replace("O$ap", "Ö")
            out = out.replace("o$ap", "ö")
            out = out.replace("G$ap", "Ğ")
            out = out.replace("g$ap", "ğ")
        }
        out = out.replace("SH", "Ş")
            .replace("Sh", "Ş")
            .replace("sh", "ş")
            .replace("CH", "Ç")
            .replace("Ch", "Ç")
            .replace("ch", "ç")
        return out
    }
}
