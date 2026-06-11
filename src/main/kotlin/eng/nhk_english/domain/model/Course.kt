package eng.nhk_english.domain.model

enum class Course(val url: String, val courseName: String) {

    enjoySimpleEnglish("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=BR8Z3NX7XM&corner_site_id=01", "EnjoySimpleEnglish"),
    news              ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=77RQWQX1L6&corner_site_id=01", "ニュースで学ぶ「現代英語」"),
    businessEnglish   ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=368315KKP8&corner_site_id=01", "ラジオビジネス英語"),
    english           ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=PMMJ59J6N2&corner_site_id=01", "ラジオ英会話"),
    englishTimeTrial  ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=8Z6XJ6J415&corner_site_id=01", "英会話タイムトライアル"),

//    vocabrider        ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=7Y5N5G674R&corner_site_id=01", "ボキャブライダー"),

//    news              ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=7512&corner_site_id=01", "ニュースで学ぶ「現代英語」"),
//    english           ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=0916&corner_site_id=01", "ラジオ英会話"),
//    vocabrider        ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=4121&corner_site_id=01", "ボキャブライダー"),
//    enjoySimpleEnglish("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=3064&corner_site_id=01", "EnjoySimpleEnglish"),
//    englishTimeTrial  ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=2331&corner_site_id=01", "英会話タイムトライアル"),
//    businessEnglish   ("https://www.nhk.or.jp/radio-api/app/v1/web/ondemand/series?site_id=6809&corner_site_id=01", "ラジオビジネス英語"),


//    news("https://www.nhk.or.jp/radioondemand/json/7512/bangumi_7512_01.json", "ニュースで学ぶ「現代英語」"),
//    english("https://www.nhk.or.jp/radioondemand/json/0916/bangumi_0916_01.json", "ラジオ英会話"),
//    vocabrider("https://www.nhk.or.jp/radioondemand/json/4121/bangumi_4121_01.json", "ボキャブライダー"),
//    enjoySimpleEnglish("https://www.nhk.or.jp/radioondemand/json/3064/bangumi_3064_01.json", "EnjoySimpleEnglish"),
//    englishTimeTrial("https://www.nhk.or.jp/radioondemand/json/2331/bangumi_2331_01.json", "英会話タイムトライアル"),
//    businessEnglish("https://www.nhk.or.jp/radioondemand/json/6809/bangumi_6809_01.json", "ラジオビジネス英語"),
////    kisoEngoInEnglish("https://www.nhk.or.jp/radioondemand/json/6808/bangumi_6808_01.json", "基礎英語InEnglish"),
////    kiso1("https://www.nhk.or.jp/radioondemand/json/6806/bangumi_6806_01.json", "基礎英語1"),
////    kiso2("https://www.nhk.or.jp/radioondemand/json/6807/bangumi_6807_01.json", "基礎英語2"),

}