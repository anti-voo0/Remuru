package com.android.internal.telephony.cdma;

import android.util.SparseIntArray;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import kotlin.text.Typography;
import org.apache.commons.io.j;
import org.apache.commons.io.m;
import org.objectweb.asm.signature.b;

/* JADX INFO: loaded from: classes3.dex */
public class UserData {
    public static final int ASCII_CR_INDEX = 13;
    public static final int ASCII_NL_INDEX = 10;
    public static final int ENCODING_7BIT_ASCII = 2;
    public static final int ENCODING_GSM_7BIT_ALPHABET = 9;
    public static final int ENCODING_GSM_DCS = 10;
    public static final int ENCODING_IA5 = 3;
    public static final int ENCODING_IS91_EXTENDED_PROTOCOL = 1;
    public static final int ENCODING_KOREAN = 6;
    public static final int ENCODING_LATIN = 8;
    public static final int ENCODING_LATIN_HEBREW = 7;
    public static final int ENCODING_OCTET = 0;
    public static final int ENCODING_SHIFT_JIS = 5;
    public static final int ENCODING_UNICODE_16 = 4;
    public static final int IS91_MSG_TYPE_CLI = 132;
    public static final int IS91_MSG_TYPE_SHORT_MESSAGE = 133;
    public static final int IS91_MSG_TYPE_SHORT_MESSAGE_FULL = 131;
    public static final int IS91_MSG_TYPE_VOICEMAIL_STATUS = 130;
    public static final int PRINTABLE_ASCII_MIN_INDEX = 32;
    static final byte UNENCODABLE_7_BIT_CHAR = 32;
    public static final char[] ASCII_MAP = {StringUtil.SPACE, '!', '\"', MqttTopicFilter.MULTI_LEVEL_WILDCARD, Typography.f108788c, '%', Typography.f108789d, '\'', '(', ')', '*', '+', StringUtil.COMMA, b.f117578c, j.f116242a, '/', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', ':', ';', Typography.f108790e, b.f117579d, Typography.f108791f, '?', '@', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '[', m.f116259c, ']', '^', '_', '`', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '{', '|', '}', '~'};
    public static final SparseIntArray charToAscii = new SparseIntArray();

    static {
        int i10 = 0;
        while (true) {
            char[] cArr = ASCII_MAP;
            if (i10 >= cArr.length) {
                SparseIntArray sparseIntArray = charToAscii;
                sparseIntArray.put(10, 10);
                sparseIntArray.put(13, 13);
                return;
            }
            charToAscii.put(cArr[i10], i10 + 32);
            i10++;
        }
    }
}