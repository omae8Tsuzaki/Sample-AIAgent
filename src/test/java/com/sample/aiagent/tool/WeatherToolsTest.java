package com.sample.aiagent.tool;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * <p>{@link WeatherTools} のテストを行う。</p>
 *
 * <ul>
 *     <li>{@link #getWeatherToolSuccess01} 正常系：設定した都市名の場合。</li>
 *     <li>{@link #getWeatherToolSuccess02} 正常系：設定していない都市名の場合。</li>
 * </ul>
 */
public class WeatherToolsTest {

    /**
     * <p>正常系：設定した都市名の場合。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void getWeatherToolSuccess01() throws Exception {

        //
        // 事前準備
        //

        WeatherTools weatherTools = new WeatherTools();

        //
        // 実行・検証
        //

        assertEquals("東京の天気：晴れ、25°C", weatherTools.getWeatherTool("東京"));
        assertEquals("大阪の天気：曇り、22°C", weatherTools.getWeatherTool("大阪"));
    }

    /**
     * <p>正常系：設定していない都市名の場合。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void getWeatherToolSuccess02() throws Exception {

        //
        // 事前準備
        //

        WeatherTools weatherTools = new WeatherTools();

        //
        // 実行・検証
        //

        assertEquals("名古屋の天気情報は見つかりませんでした。", weatherTools.getWeatherTool("名古屋"));
    }

    /**
     * <p>正常系：現在の日時を取得する。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void getCurrentTimeSuccess01() throws Exception {

        //
        // 事前準備
        //

        WeatherTools weatherTools = new WeatherTools();

        //
        // 実行
        //

        String result = weatherTools.getCurrentTime();

        //
        // 検証
        //

        // 正規表現でフォーマットを確認
        assertTrue(result.matches("現在時刻: \\d{4}年\\d{2}月\\d{2}日 \\d{2}:\\d{2}:\\d{2}"));
    }

}