package org.apache.log4j.helpers;

import org.apache.log4j.spi.LoggingEvent;

/* JADX INFO: loaded from: classes7.dex */
public abstract class PatternConverter {
    static String[] SPACES = {" ", "  ", "    ", "        ", "                ", "                                "};
    boolean leftAlign;
    int max;
    int min;
    public PatternConverter next;

    protected PatternConverter() {
        this.min = -1;
        this.max = Integer.MAX_VALUE;
        this.leftAlign = false;
    }

    protected abstract String convert(LoggingEvent loggingEvent);

    public void format(StringBuffer stringBuffer, LoggingEvent loggingEvent) {
        String strConvert = convert(loggingEvent);
        if (strConvert == null) {
            int i10 = this.min;
            if (i10 > 0) {
                spacePad(stringBuffer, i10);
                return;
            }
            return;
        }
        int length = strConvert.length();
        int i11 = this.max;
        if (length > i11) {
            stringBuffer.append(strConvert.substring(length - i11));
            return;
        }
        int i12 = this.min;
        if (length >= i12) {
            stringBuffer.append(strConvert);
        } else if (this.leftAlign) {
            stringBuffer.append(strConvert);
            spacePad(stringBuffer, this.min - length);
        } else {
            spacePad(stringBuffer, i12 - length);
            stringBuffer.append(strConvert);
        }
    }

    public void spacePad(StringBuffer stringBuffer, int i10) {
        while (i10 >= 32) {
            stringBuffer.append(SPACES[5]);
            i10 -= 32;
        }
        for (int i11 = 4; i11 >= 0; i11--) {
            if (((1 << i11) & i10) != 0) {
                stringBuffer.append(SPACES[i11]);
            }
        }
    }

    protected PatternConverter(FormattingInfo formattingInfo) {
        this.min = -1;
        this.max = Integer.MAX_VALUE;
        this.leftAlign = false;
        this.min = formattingInfo.min;
        this.max = formattingInfo.max;
        this.leftAlign = formattingInfo.leftAlign;
    }
}