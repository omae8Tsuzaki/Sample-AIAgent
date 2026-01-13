package com.sample.aiagent.tool;

import dev.langchain4j.agent.tool.Tool;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * <p>天気情報を取得するためのツールクラス。</p>
 */
public class WeatherTools {

    // 日時フォーマット
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日 HH:mm:ss");

    /**
     * <p>指定された都市の天気情報を取得する。</p>
     *
     * @param cityName 都市名
     * @return 天気情報の文字列
     */
    @Tool("指定された都市の天気情報を取得します。")
    public String getWeatherTool(String cityName) {
        // サンプルなのでAPIではなく、特定の文字を返します。
        if ("東京".equals(cityName)) {
            return "東京の天気：晴れ、25°C";
        } else if ("大阪".equals(cityName)) {
            return "大阪の天気：曇り、22°C";
        } else {
            return cityName + "の天気情報は見つかりませんでした。";
        }
    }

    /**
     * <p>現在の日時を取得する。</p>
     *
     * @return 現在の日時の文字列
     */
    @Tool("現在の日時を取得します")
    public String getCurrentTime() {
        LocalDateTime now = LocalDateTime.now();
        return "現在時刻: " + now.format(formatter);
    }
}
