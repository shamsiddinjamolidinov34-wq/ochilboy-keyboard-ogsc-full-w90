package com.ochilboy.keyboard.ui

import com.ochilboy.keyboard.model.UiLanguage
import java.util.Locale

data class UiStrings(
    val enableKeyboard: String,
    val selectKeyboard: String,
    val tabMain: String,
    val tabExtra: String,
    val tabAi: String,
    val uiLanguageTitle: String,
    val uzbekScriptsTitle: String,
    val otherLanguagesTitle: String,
    val translateLangTitle: String,
    val soundsTitle: String,
    val volumeLabel: String,
    val hapticLabel: String,
    val liftToTypeLabel: String,
    val clipboardSettingsTitle: String,
    val clipboardEnableLabel: String,
    val clipboardScreenshotsLabel: String,
    val clipboardMaxLabel: String,
    val fontSizeLabel: String,
    val keyHeightLabel: String,
    val showNumbersLabel: String,
    val themeTitle: String,
    val voiceEngineTitle: String,
    val aiProviderTitle: String,
    val saveBtn: String,
    val testKeyBtn: String
) {
    companion object {
        fun forLanguage(lang: UiLanguage): UiStrings {
            val resolved = if (lang == UiLanguage.SYSTEM) {
                when (Locale.getDefault().language) {
                    "ru" -> UiLanguage.RU
                    "tr" -> UiLanguage.TR
                    "en" -> UiLanguage.EN
                    else -> UiLanguage.UZ_NEW
                }
            } else lang

            return when (resolved) {
                UiLanguage.UZ_OLD -> UiStrings(
                    enableKeyboard = "Klaviaturani yoqish ⚙️",
                    selectKeyboard = "Klaviaturani tanlash / almashtirish 🔄",
                    tabMain = "Asosiy sozlamalar ⚙️",
                    tabExtra = "Qo‘shimcha sozlamalar 🛠️",
                    tabAi = "Sun'iy intellekt sozlamalari 🤖",
                    uiLanguageTitle = "Foydalanish tili (Ilova interfeysi)",
                    uzbekScriptsTitle = "O‘zbek yozuv turlari",
                    otherLanguagesTitle = "Boshqa yozish tillari",
                    translateLangTitle = "Standart tarjima tili",
                    soundsTitle = "Klaviatura ovozlari 🔊",
                    volumeLabel = "Ovoz balandligi",
                    hapticLabel = "Tebranish (Haptic)",
                    liftToTypeLabel = "TalkBack: Barmoqni ko‘targanda yozish 👆",
                    clipboardSettingsTitle = "Bufer (Clipboard) sozlamalari 📋",
                    clipboardEnableLabel = "Bufer tarixini yoqish",
                    clipboardScreenshotsLabel = "Skrinshotlarni buferda saqlash",
                    clipboardMaxLabel = "Saqlanadigan elementlar soni",
                    fontSizeLabel = "Shrift o‘lchami",
                    keyHeightLabel = "Tugma balandligi",
                    showNumbersLabel = "Raqamlar qatorini (1–0) ko‘rsatish",
                    themeTitle = "Mavzu va kontrast",
                    voiceEngineTitle = "Ovozli kiritish dvigateli 🎙",
                    aiProviderTitle = "Ustuvor AI provayder",
                    saveBtn = "Saqlash",
                    testKeyBtn = "Kalitni tekshirish"
                )
                UiLanguage.UZ_CYR -> UiStrings(
                    enableKeyboard = "Клавиатурани ёқиш ⚙️",
                    selectKeyboard = "Клавиатурани танлаш / алмаштириш 🔄",
                    tabMain = "Асосий созламалар ⚙️",
                    tabExtra = "Қўшимча созламалар 🛠️",
                    tabAi = "Сунъий интеллект созламалари 🤖",
                    uiLanguageTitle = "Фойдаланиш тили (Илова интерфейси)",
                    uzbekScriptsTitle = "Ўзбек ёзув турлари",
                    otherLanguagesTitle = "Бошқа ёзиш тиллари",
                    translateLangTitle = "Стандарт таржима тили",
                    soundsTitle = "Клавиатура овозлари 🔊",
                    volumeLabel = "Овоз баландлиги",
                    hapticLabel = "Тебраниш (Haptic)",
                    liftToTypeLabel = "TalkBack: Бармоқни кўтарганда ёзиш 👆",
                    clipboardSettingsTitle = "Буфер (Clipboard) созламалари 📋",
                    clipboardEnableLabel = "Буфер тарихини ёқиш",
                    clipboardScreenshotsLabel = "Скриншотларни буферда сақлаш",
                    clipboardMaxLabel = "Сақланадиган элементлар сони",
                    fontSizeLabel = "Шрифт ўлчами",
                    keyHeightLabel = "Тугма баландлиги",
                    showNumbersLabel = "Рақамлар қаторини (1–0) кўрсатиш",
                    themeTitle = "Мавзу ва контраст",
                    voiceEngineTitle = "Овозли киритиш двигатели 🎙",
                    aiProviderTitle = "Устувор AI провайдер",
                    saveBtn = "Сақлаш",
                    testKeyBtn = "Калитни текшириш"
                )
                UiLanguage.EN -> UiStrings(
                    enableKeyboard = "Enable Keyboard ⚙️",
                    selectKeyboard = "Select / Switch Keyboard 🔄",
                    tabMain = "Main Settings ⚙️",
                    tabExtra = "Extra Settings 🛠️",
                    tabAi = "AI Settings 🤖",
                    uiLanguageTitle = "App Interface Language",
                    uzbekScriptsTitle = "Uzbek Script Modes",
                    otherLanguagesTitle = "Other Typing Languages",
                    translateLangTitle = "Default Translation Language",
                    soundsTitle = "Keyboard Sounds 🔊",
                    volumeLabel = "Sound Volume",
                    hapticLabel = "Haptic Vibration",
                    liftToTypeLabel = "TalkBack: Lift-to-Type 👆",
                    clipboardSettingsTitle = "Clipboard Settings 📋",
                    clipboardEnableLabel = "Enable Clipboard History",
                    clipboardScreenshotsLabel = "Save Screenshots in Clipboard",
                    clipboardMaxLabel = "Max Saved Items",
                    fontSizeLabel = "Font Size",
                    keyHeightLabel = "Key Height",
                    showNumbersLabel = "Show Number Row (1–0)",
                    themeTitle = "Theme & Contrast",
                    voiceEngineTitle = "Voice Input Engine 🎙",
                    aiProviderTitle = "Preferred AI Provider",
                    saveBtn = "Save",
                    testKeyBtn = "Test Key"
                )
                UiLanguage.RU -> UiStrings(
                    enableKeyboard = "Включить клавиатуру ⚙️",
                    selectKeyboard = "Выбрать / сменить клавиатуру 🔄",
                    tabMain = "Основные настройки ⚙️",
                    tabExtra = "Дополнительные настройки 🛠️",
                    tabAi = "Настройки ИИ 🤖",
                    uiLanguageTitle = "Язык интерфейса",
                    uzbekScriptsTitle = "Узбекская письменность",
                    otherLanguagesTitle = "Другие языки ввода",
                    translateLangTitle = "Язык перевода по умолчанию",
                    soundsTitle = "Звуки клавиатуры 🔊",
                    volumeLabel = "Громкость звука",
                    hapticLabel = "Вибрация (Haptic)",
                    liftToTypeLabel = "TalkBack: Ввод при отпускании 👆",
                    clipboardSettingsTitle = "Настройки буфера обмена 📋",
                    clipboardEnableLabel = "Включить историю буфера",
                    clipboardScreenshotsLabel = "Сохранять скриншоты",
                    clipboardMaxLabel = "Максимум записей",
                    fontSizeLabel = "Размер шрифта",
                    keyHeightLabel = "Высота клавиш",
                    showNumbersLabel = "Показывать ряд цифр (1–0)",
                    themeTitle = "Тема и контраст",
                    voiceEngineTitle = "Движок голосового ввода 🎙",
                    aiProviderTitle = "Основной ИИ-провайдер",
                    saveBtn = "Сохранить",
                    testKeyBtn = "Проверить ключ"
                )
                UiLanguage.TR -> UiStrings(
                    enableKeyboard = "Klavyeyi Etkinleştir ⚙️",
                    selectKeyboard = "Klavyeyi Seç / Değiştir 🔄",
                    tabMain = "Ana Ayarlar ⚙️",
                    tabExtra = "Ek Ayarlar 🛠️",
                    tabAi = "Yapay Zeka Ayarları 🤖",
                    uiLanguageTitle = "Uygulama Arayüz Dili",
                    uzbekScriptsTitle = "Özbekçe Yazım Türleri",
                    otherLanguagesTitle = "Diğer Yazım Dilleri",
                    translateLangTitle = "Varsayılan Çeviri Dili",
                    soundsTitle = "Klavye Sesleri 🔊",
                    volumeLabel = "Ses Düzeyi",
                    hapticLabel = "Titreşim (Haptic)",
                    liftToTypeLabel = "TalkBack: Parmağı Kaldırınca Yaz 👆",
                    clipboardSettingsTitle = "Pano (Clipboard) Ayarları 📋",
                    clipboardEnableLabel = "Pano Geçmişini Aç",
                    clipboardScreenshotsLabel = "Ekran Görüntülerini Kaydet",
                    clipboardMaxLabel = "Maksimum Kayıt Sayısı",
                    fontSizeLabel = "Yazı Boyutu",
                    keyHeightLabel = "Tuş Yüksekliği",
                    showNumbersLabel = "Rakam Satırını (1–0) Göster",
                    themeTitle = "Tema ve Kontrast",
                    voiceEngineTitle = "Sesli Yazma Motoru 🎙",
                    aiProviderTitle = "Öncelikli Yapay Zeka",
                    saveBtn = "Kaydet",
                    testKeyBtn = "Anahtarı Test Et"
                )
                else -> UiStrings(
                    enableKeyboard = "Klaviaturani yoqiş ⚙️",
                    selectKeyboard = "Klaviaturani tanlaş / almaştiriş 🔄",
                    tabMain = "Asosiy sozlamalar ⚙️",
                    tabExtra = "Qöşimça sozlamalar 🛠️",
                    tabAi = "Sun'iy intellekt sozlamalari 🤖",
                    uiLanguageTitle = "Foydalaniş tili (Ilova interfeysi)",
                    uzbekScriptsTitle = "Özbek yozuv turlari",
                    otherLanguagesTitle = "Boşqa yoziş tillari",
                    translateLangTitle = "Standart tarjima tili",
                    soundsTitle = "Klaviatura ovozlari 🔊",
                    volumeLabel = "Ovoz balandligi",
                    hapticLabel = "Tebraniş (Haptic)",
                    liftToTypeLabel = "TalkBack: Barmoqni kötarganda yoziş 👆",
                    clipboardSettingsTitle = "Bufer (Clipboard) sozlamalari 📋",
                    clipboardEnableLabel = "Bufer tarixini yoqiş",
                    clipboardScreenshotsLabel = "Skrinşotlarni buferda saqlaş",
                    clipboardMaxLabel = "Saqlanadigan elementlar soni",
                    fontSizeLabel = "Şrift ölçami",
                    keyHeightLabel = "Tugma balandligi",
                    showNumbersLabel = "Raqamlar qatorini (1–0) körsatiş",
                    themeTitle = "Mavzu va kontrast",
                    voiceEngineTitle = "Ovozli kiritiş dvigateli 🎙",
                    aiProviderTitle = "Ustuvor AI provayder",
                    saveBtn = "Saqlaş",
                    testKeyBtn = "Kalitni tekşiriş"
                )
            }
        }
    }
}
