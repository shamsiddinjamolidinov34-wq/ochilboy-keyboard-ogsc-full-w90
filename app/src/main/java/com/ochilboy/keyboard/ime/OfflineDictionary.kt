package com.ochilboy.keyboard.ime

object OfflineDictionary {
    private val words = listOf(
        "salom", "assalomu", "alaykum", "rahmat", "xayr", "yaxşi", "yaxshi", "zör", "zo‘r",
        "özbekiston", "o‘zbekiston", "toşkent", "toshkent", "samarqand", "buxoro", "andijon",
        "kitob", "maktab", "öqituvçi", "o‘qituvchi", "talaba", "şahar", "shahar", "qişloq",
        "çiroyli", "chiroyli", "boğ", "bog‘", "toğ", "tog‘", "vaqt", "iş", "ish", "yöl", "yo‘l",
        "bugun", "ertaga", "keça", "kecha", "hozir", "keyin", "oldin", "doim", "har", "kun",
        "döst", "do‘st", "aka", "uka", "opa", "singil", "ona", "ota", "oila", "uy", "xona",
        "tölov", "to‘lov", "karta", "raqam", "telefon", "ilova", "klaviatura", "xabar", "yozuv",
        "men", "sen", "u", "biz", "siz", "ular", "bu", "şu", "shu", "nima", "qanday", "qayerda",
        "qançalik", "neça", "necha", "kim", "uchun", "uçun", "bilan", "lekin", "ammo", "çunki", "chunki",
        "kerak", "mumkin", "böladi", "bo‘ladi", "yöq", "yo‘q", "ha", "albatta", "mayli", "töğri", "to‘g‘ri",
        "xato", "yangi", "eski", "katta", "kiçik", "kichik", "tez", "sekin", "oson", "qiyin",
        "ovoz", "rasm", "skrinşot", "bufer", "tarjima", "sozlama", "kalit", "internet", "tarmoq",
        "салом", "ассалому", "алайкум", "раҳмат", "хайр", "яхши", "зўр", "ўзбекистон",
        "тошкент", "самарқанд", "китоб", "мактаб", "ўқитувчи", "шаҳар", "чиройли",
        "боғ", "тоғ", "вақт", "иш", "йўл", "бугун", "эртага", "кеча", "ҳозир", "кейин",
        "дўст", "оила", "тўлов", "карта", "рақам", "телефон", "илова", "клавиатура",
        "мен", "сен", "биз", "сиз", "нима", "қандай", "қаерда", "учун", "билан",
        "лекин", "чунки", "керак", "мумкин", "бўлади", "йўқ", "албатта", "тўғри", "янги", "эски"
    )

    fun suggest(prefix: String, limit: Int = 5): List<String> {
        if (prefix.isBlank()) return emptyList()
        val low = prefix.lowercase()
        return words
            .filter { it.startsWith(low) && it != low }
            .distinct()
            .take(limit)
    }
}
