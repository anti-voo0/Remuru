package com.android.internal.telephony.cdma;

import com.android.internal.telephony.GsmAlphabet;

/* JADX INFO: loaded from: classes3.dex */
public class BearerData {
    public static GsmAlphabet.TextEncodingDetails calcTextEncodingDetails(CharSequence charSequence, boolean z10) {
        int iCountAsciiSeptets = countAsciiSeptets(charSequence, z10);
        if (iCountAsciiSeptets != -1 && iCountAsciiSeptets <= 160) {
            GsmAlphabet.TextEncodingDetails textEncodingDetails = new GsmAlphabet.TextEncodingDetails();
            textEncodingDetails.msgCount = 1;
            textEncodingDetails.codeUnitCount = iCountAsciiSeptets;
            textEncodingDetails.codeUnitsRemaining = 160 - iCountAsciiSeptets;
            textEncodingDetails.codeUnitSize = 1;
            return textEncodingDetails;
        }
        GsmAlphabet.TextEncodingDetails textEncodingDetailsCalculateLength = com.android.internal.telephony.gsm.SmsMessage.calculateLength(charSequence, z10);
        if (textEncodingDetailsCalculateLength.msgCount == 1 && textEncodingDetailsCalculateLength.codeUnitSize == 1) {
            int length = charSequence.length();
            textEncodingDetailsCalculateLength.codeUnitCount = length;
            int i10 = length * 2;
            if (i10 > 140) {
                int i11 = (i10 + 133) / 134;
                textEncodingDetailsCalculateLength.msgCount = i11;
                textEncodingDetailsCalculateLength.codeUnitsRemaining = ((i11 * 134) - i10) / 2;
            } else {
                textEncodingDetailsCalculateLength.msgCount = 1;
                textEncodingDetailsCalculateLength.codeUnitsRemaining = (140 - i10) / 2;
            }
            textEncodingDetailsCalculateLength.codeUnitSize = 3;
        }
        return textEncodingDetailsCalculateLength;
    }

    private static int countAsciiSeptets(CharSequence charSequence, boolean z10) {
        int length = charSequence.length();
        if (!z10) {
            for (int i10 = 0; i10 < length; i10++) {
                if (UserData.charToAscii.get(charSequence.charAt(i10), -1) == -1) {
                    return -1;
                }
            }
        }
        return length;
    }
}