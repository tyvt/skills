package com.zhishu.autonomy.common.utils;

public class NumberUtil {

    private NumberUtil() { }

    /**
     * 中文数字
     */
    private static final String[] numArray = {"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};

    /**
     * 中文数字单位
     */
    private static final String[] unitArray = {"", "十", "百", "千", "万", "十", "百", "千", "亿", "十", "百", "千"};

    /**
     * 阿拉伯数字转中文,包含单位
     * 1234:一千二百三十四
     */
    public static String toChineseIncludeUnit(String str) {
        if(str == null || "".equals(str.trim())){
            return "";
        }
        StringBuffer sb = new StringBuffer();
        char[] numChar = str.trim().toCharArray();
        int size = numChar.length;
        for (int i = 0; i < size; i++) {
            int num = Integer.parseInt(String.valueOf(numChar[i]));
            if (i != 0) {
                sb.append(unitArray[size - i - 1] + numArray[num]);
            }else {
                sb.append(numArray[num]);
            }
        }
        return sb.toString().replaceAll("零[千百十]", "零").replaceAll("零+万", "万")
                .replaceAll("零+亿", "亿").replaceAll("亿万", "亿零")
                .replaceAll("零+", "零").replaceAll("零$", "");
    }
}
