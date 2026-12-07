package com.android.internal.telephony.gsm;

import com.android.internal.telephony.GsmAlphabet;

/* JADX INFO: loaded from: classes3.dex */
public class SmsMessage {
    public static GsmAlphabet.TextEncodingDetails calculateLength(CharSequence charSequence, boolean z10) {
        GsmAlphabet.TextEncodingDetails textEncodingDetailsCountGsmSeptets = GsmAlphabet.countGsmSeptets(charSequence, z10);
        if (textEncodingDetailsCountGsmSeptets == null) {
            textEncodingDetailsCountGsmSeptets = new GsmAlphabet.TextEncodingDetails();
            int length = charSequence.length() * 2;
            textEncodingDetailsCountGsmSeptets.codeUnitCount = charSequence.length();
            if (length > 140) {
                int i10 = (length + 133) / 134;
                textEncodingDetailsCountGsmSeptets.msgCount = i10;
                textEncodingDetailsCountGsmSeptets.codeUnitsRemaining = ((i10 * 134) - length) / 2;
            } else {
                textEncodingDetailsCountGsmSeptets.msgCount = 1;
                textEncodingDetailsCountGsmSeptets.codeUnitsRemaining = (140 - length) / 2;
            }
            textEncodingDetailsCountGsmSeptets.codeUnitSize = 3;
        }
        return textEncodingDetailsCountGsmSeptets;
    }
}