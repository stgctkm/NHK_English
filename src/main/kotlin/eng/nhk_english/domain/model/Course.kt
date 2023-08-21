package eng.nhk_english.domain.model

enum class Course(val url: String, val courseName: String) {
    news("https://www.nhk.or.jp/radioondemand/json/7512/bangumi_7512_01.json", "ニュースで学ぶ「現代英語」"),
    english("https://www.nhk.or.jp/radioondemand/json/0916/bangumi_0916_01.json", "ラジオ英会話"),
    vocabrider("https://www.nhk.or.jp/radioondemand/json/4121/bangumi_4121_01.json", "ボキャブライダー"),
    enjoySimpleEnglish("https://www.nhk.or.jp/radioondemand/json/3064/bangumi_3064_01.json", "EnjoySimpleEnglish"),
    englishTimeTrial("https://www.nhk.or.jp/radioondemand/json/2331/bangumi_2331_01.json", "英会話タイムトライアル"),
    businessEnglish("https://www.nhk.or.jp/radioondemand/json/6809/bangumi_6809_01.json", "ラジオビジネス英語"),
//    kisoEngoInEnglish("https://www.nhk.or.jp/radioondemand/json/6808/bangumi_6808_01.json", "基礎英語InEnglish"),
//    kiso1("https://www.nhk.or.jp/radioondemand/json/6806/bangumi_6806_01.json", "基礎英語1"),
//    kiso2("https://www.nhk.or.jp/radioondemand/json/6807/bangumi_6807_01.json", "基礎英語2"),

}