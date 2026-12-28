package com.example.data.repository

import kotlinx.coroutines.delay

interface AiRepository {
    val isLiveGeminiEnabled: Boolean
    suspend fun askDoctor(question: String): String
}

/**
 * Placeholder offline implementation used because Firebase setup (required for Firebase AI Logic
 * in AI Studio Android apps) was declined by the user. Every response is explicitly labeled as
 * a sample offline response rather than live Gemini output.
 */
class SamplePlaceholderAiRepository : AiRepository {
    override val isLiveGeminiEnabled: Boolean = false

    override suspend fun askDoctor(question: String): String {
        delay(550)
        val q = question.lowercase()

        val wantsUrdu = question.any { it in '\u0600'..'\u06FF' } ||
            listOf("bukhar", "dast", "afara", "doodh", "gaye", "bhains", "bakri", "dumba", "oont", "ilaj", "munh", "khur", "thain", "kiram", "batao", "kya", "hai")
                .any { it in q }

        return when {
            listOf("fmd", "munh", "khur", "foot", "mouth", "منہ", "کھر").any { it in q } ->
                buildSampleReply(
                    wantsUrdu = wantsUrdu,
                    en = "Possible signs of Foot & Mouth Disease (Munh Khur): fever, mouth blisters, drooling, and limping.\n\n" +
                        "• Immediate care: Separate the animal from the herd immediately.\n" +
                        "• Wash mouth and hooves gently with mild potassium permanganate (lal dawa) or baking soda water.\n" +
                        "• Give soft green fodder and clean water.\n" +
                        "• Call your local vet promptly to prevent secondary infection and update FMD vaccination once healthy.",
                    ur = "منہ کھر (FMD) کی ممکنہ علامات: تیز بخار، منہ میں چھالے، رال بہنا اور لنگڑا پن۔\n\n" +
                        "• فوری احتیاط: بیمار جانور کو باقی ریوڑ سے فوراً الگ کر دیں۔\n" +
                        "• منہ اور کھر کو ہلکے لال دوا (پوٹاشیم پرمینگنیٹ) یا میٹھے سوڈے کے پانی سے نرم ہاتھ سے دھوئیں۔\n" +
                        "• نرم سبز چارہ اور صاف پانی دیں۔\n" +
                        "• ثانوی انفیکشن سے بچاؤ کے لیے فوری طور پر قریبی ویٹرنری ڈاکٹر سے رابطہ کریں۔",
                )

            listOf("fever", "bukhar", "temp", "heat", "بخار", "گرمی").any { it in q } ->
                buildSampleReply(
                    wantsUrdu = wantsUrdu,
                    en = "For fever (Bukhar) in cattle, buffalo, or goats:\n\n" +
                        "• Check rectal temperature (normal cattle ~101.5°F, goat/sheep ~102–103°F).\n" +
                        "• Move the animal to cool shade with plenty of fresh drinking water.\n" +
                        "• Pour cool water gently over the head/neck if overheated.\n" +
                        "• Do not give heavy grain/wanda until appetite returns.\n" +
                        "• Have a vet diagnose the root cause (tick fever, HS, or infection) before antibiotics.",
                    ur = "جانور میں بخار کی صورت میں فوری اقدامات:\n\n" +
                        "• درجہ حرارت چیک کریں (گائے/بھینس عام تقریباً 101.5°F، بکری/دنبہ 102–103°F)۔\n" +
                        "• جانور کو ٹھنڈی چھاؤں میں رکھیں اور تازہ صاف پانی پلائیں۔\n" +
                        "• گرمی کی صورت میں سر اور گردن پر ہلکا ٹھنڈا پانی ڈالیں۔\n" +
                        "• بھوک بحال ہونے تک زیادہ ونڈا یا سخت دانہ نہ دیں۔\n" +
                        "• اینٹی بائیوٹک دینے سے پہلے ویٹرنری ڈاکٹر سے وجہ کی تشخیص کروائیں۔",
                )

            listOf("bloat", "afara", "gas", "stomach", "pet", "افارہ", "پیٹ").any { it in q } ->
                buildSampleReply(
                    wantsUrdu = wantsUrdu,
                    en = "For Bloat (Afara / Gas):\n\n" +
                        "• Stop green clover (berseem) or excess grain immediately.\n" +
                        "• Walk the animal gently and keep front legs slightly higher than back legs.\n" +
                        "• Mix vegetable oil (sarson/cooking oil) safely only on vet guidance if not choking.\n" +
                        "• Severe left-side swelling or open-mouth breathing is an emergency — call a vet immediately.",
                    ur = "افارہ (گیس) کا فوری انتظام:\n\n" +
                        "• گیلا برسیم یا زیادہ ونڈا فوراً بند کر دیں۔\n" +
                        "• جانور کو ہلکا پھلکا چلائیں اور اگلی ٹانگیں پچھلی ٹانگوں سے تھوڑی اونچی جگہ پر رکھیں۔\n" +
                        "• اگر بائیں جانب پیٹ بہت پھول جائے یا سانس لینے میں دشواری ہو تو یہ ایمرجنسی ہے، فوراً ڈاکٹر کو بلائیں۔",
                )

            listOf("mastitis", "thain", "udder", "milk", "doodh", "دودھ", "تھن").any { it in q } ->
                buildSampleReply(
                    wantsUrdu = wantsUrdu,
                    en = "For sudden milk drop or udder swelling (Mastitis / Thain ki Sozish):\n\n" +
                        "• Check milk for clots, flakes, blood, or watery texture.\n" +
                        "• Wash the udder with clean lukewarm water and dry thoroughly before milking.\n" +
                        "• Milk the affected animal LAST to avoid spreading infection to healthy herd members.\n" +
                        "• Early vet treatment saves milk production and prevents permanent udder damage.",
                    ur = "دودھ کی کمی یا تھنوں کی سوجن (سوجن تھن / Mastitis):\n\n" +
                        "• چیک کریں کہ دودھ میں چھیچڑے، خون یا پانی تو نہیں آ رہا۔\n" +
                        "• دھونے کے بعد تھنوں کو صاف کپڑے سے اچھی طرح خشک کریں۔\n" +
                        "• متاثرہ جانور کو سب سے آخر میں دوہیں تاکہ انفیکشن دوسرے جانوروں میں نہ پھیلے۔\n" +
                        "• بروقت ڈاکٹر کا علاج دودھ کی پیداوار کو محفوظ رکھتا ہے۔",
                )

            listOf("worm", "kiram", "diarrhea", "dast", "loose", "دھو", "دست", "کیڑے").any { it in q } ->
                buildSampleReply(
                    wantsUrdu = wantsUrdu,
                    en = "For diarrhea (Dast) or suspected worms (Kiram):\n\n" +
                        "• Hydration comes first: offer clean water with oral electrolytes/salt.\n" +
                        "• Separate young calves/kids from muddy bedding to avoid spread.\n" +
                        "• Follow a regular 3-month deworming schedule rotated by your vet.\n" +
                        "• Bloody diarrhea or sunken eyes needs urgent veterinary care.",
                    ur = "دست یا پیٹ کے کیڑوں کے لیے رہنمائی:\n\n" +
                        "• پانی کی کمی روکنے کے لیے صاف پانی اور نمکیات (او آر ایس/الیکٹرولائٹ) دیں۔\n" +
                        "• بچوں کو گیلی اور گندی جگہ سے دور خشک بچھونے پر رکھیں۔\n" +
                        "• ڈاکٹر کے مشورے سے ہر 3 ماہ بعد کرم کشی (ڈی ورمنگ) کروائیں۔",
                )

            else ->
                buildSampleReply(
                    wantsUrdu = wantsUrdu,
                    en = "General livestock health check:\n\n" +
                        "• Isolate any sick animal immediately and provide clean shade and fresh water.\n" +
                        "• Note appetite, rumination (jugali), temperature, droppings, and milk output.\n" +
                        "• Contact your local Punjab/Sindh/KPK/Balochistan livestock officer if symptoms last beyond 24 hours.\n" +
                        "• Ask me specifically about FMD (Munh Khur), Fever (Bukhar), Bloat (Afara), Mastitis, or Deworming for quick care checklists.",
                    ur = "جانوروں کی صحت کی عمومی دیکھ بھال:\n\n" +
                        "• کسی بھی بیمار جانور کو فوراً الگ کر کے ٹھنڈی چھاؤں اور صاف پانی فراہم کریں۔\n" +
                        "• جانور کی بھوک، جگالی، بخار، گوبر اور دودھ کی مقدار پر نظر رکھیں۔\n" +
                        "• اگر علامات 24 گھنٹے سے زیادہ رہیں تو اپنے قریبی ویٹرنری ڈاکٹر سے رابطہ کریں۔\n" +
                        "• منہ کھر، بخار، افارہ، دودھ کی کمی یا پیٹ کے کیڑوں کے بارے میں پوچھیں۔",
                )
        }
    }

    private fun buildSampleReply(wantsUrdu: Boolean, en: String, ur: String): String =
        if (wantsUrdu) {
            "[Sample Offline Response]\n$ur\n\n$en"
        } else {
            "[Sample Offline Response]\n$en\n\n$ur"
        }
}
