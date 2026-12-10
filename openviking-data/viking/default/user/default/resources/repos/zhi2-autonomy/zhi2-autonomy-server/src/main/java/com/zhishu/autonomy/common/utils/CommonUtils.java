package com.zhishu.autonomy.common.utils;

public class CommonUtils {

    /**
     * 对传入的名字进行脱敏处理
     * @param name
     * @return
     */
    public static String getName(String name){
        if (name != null && !name.trim().isEmpty() && name.length() > 1) {
            String namexx = "";
            for (int i = 0; i < name.length() - 1; i++) {
                namexx += "*";
            }
            name = name.substring(0, 1) + namexx;
        }
        return name;

    }

    /**
     * 证件号脱敏
     * @param idCardNumber
     * @return
     */
    public static String getCertNumber(String idCardNumber){
        // 证件号脱敏
        if (idCardNumber != null && !idCardNumber.isEmpty() && idCardNumber.length() > 2) {
            String idCardNumberxx = "";
            for (int i = 0; i < idCardNumber.length() - 2; i++) {
                idCardNumberxx += "*";
            }

            idCardNumber=  idCardNumber.substring(0, 1) + idCardNumberxx + idCardNumber.substring(idCardNumber.length() - 1);
        }
        return idCardNumber;

    }

    /**
     * 手机号脱敏
     * @param phone
     * @return
     */
    public static String getPhone(String phone){
        String telPhonePJ ="";
        if (phone != null && !phone.isEmpty() && phone.length() > 5) {
            telPhonePJ = phone.substring(0, 3);
            telPhonePJ += "****";
            telPhonePJ += phone.substring(phone.length() - 4);
        }

        return telPhonePJ;

    }
}
