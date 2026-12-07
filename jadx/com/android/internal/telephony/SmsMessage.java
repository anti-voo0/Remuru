package com.android.internal.telephony;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.android.internal.telephony.GsmAlphabet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class SmsMessage {
    private static int sNetworkType = -1;

    public static ArrayList<String> divideSms(Context context, String str) {
        if (sNetworkType == -1) {
            sNetworkType = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
        }
        return fragmentText(sNetworkType, str);
    }

    public static ArrayList<String> fragmentText(int i10, String str) {
        int i11;
        int iMin;
        int iFindGsmSeptetLimitIndex;
        int i12 = 0;
        GsmAlphabet.TextEncodingDetails textEncodingDetailsCalculateLength = 2 == i10 ? com.android.internal.telephony.cdma.SmsMessage.calculateLength(str, false) : com.android.internal.telephony.gsm.SmsMessage.calculateLength(str, false);
        if (textEncodingDetailsCalculateLength.codeUnitSize == 1) {
            int i13 = textEncodingDetailsCalculateLength.languageTable;
            int i14 = (i13 == 0 || textEncodingDetailsCalculateLength.languageShiftTable == 0) ? (i13 == 0 && textEncodingDetailsCalculateLength.languageShiftTable == 0) ? 0 : 4 : 7;
            if (textEncodingDetailsCalculateLength.msgCount > 1) {
                i14 += 6;
            }
            if (i14 != 0) {
                i14++;
            }
            i11 = 160 - i14;
        } else {
            i11 = textEncodingDetailsCalculateLength.msgCount > 1 ? 134 : 140;
        }
        int length = str.length();
        ArrayList<String> arrayList = new ArrayList<>(textEncodingDetailsCalculateLength.msgCount);
        while (i12 < length) {
            if (textEncodingDetailsCalculateLength.codeUnitSize != 1) {
                iMin = Math.min(i11 / 2, length - i12);
            } else if (i10 == 2 && textEncodingDetailsCalculateLength.msgCount == 1) {
                iMin = Math.min(i11, length - i12);
            } else {
                iFindGsmSeptetLimitIndex = GsmAlphabet.findGsmSeptetLimitIndex(str, i12, i11, textEncodingDetailsCalculateLength.languageTable, textEncodingDetailsCalculateLength.languageShiftTable);
                if (iFindGsmSeptetLimitIndex <= i12 || iFindGsmSeptetLimitIndex > length) {
                    break;
                }
                arrayList.add(str.substring(i12, iFindGsmSeptetLimitIndex));
                i12 = iFindGsmSeptetLimitIndex;
            }
            iFindGsmSeptetLimitIndex = iMin + i12;
            if (iFindGsmSeptetLimitIndex <= i12) {
                break;
            }
            break;
            break;
        }
        return arrayList;
    }
}