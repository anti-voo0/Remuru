package org.apache.log4j.pattern;

import org.apache.log4j.spi.LoggingEvent;

/* JADX INFO: loaded from: classes7.dex */
public class RelativeTimePatternConverter extends LoggingEventPatternConverter {
    private CachedTimestamp lastTimestamp;

    private static final class CachedTimestamp {
        private final String formatted;
        private final long timestamp;

        public CachedTimestamp(long j10, String str) {
            this.timestamp = j10;
            this.formatted = str;
        }

        public boolean format(long j10, StringBuffer stringBuffer) {
            if (j10 != this.timestamp) {
                return false;
            }
            stringBuffer.append(this.formatted);
            return true;
        }
    }

    public RelativeTimePatternConverter() {
        super("Time", "time");
        this.lastTimestamp = new CachedTimestamp(0L, "");
    }

    public static RelativeTimePatternConverter newInstance(String[] strArr) {
        return new RelativeTimePatternConverter();
    }

    @Override // org.apache.log4j.pattern.LoggingEventPatternConverter
    public void format(LoggingEvent loggingEvent, StringBuffer stringBuffer) {
        long j10 = loggingEvent.timeStamp;
        if (this.lastTimestamp.format(j10, stringBuffer)) {
            return;
        }
        String string = Long.toString(j10 - LoggingEvent.getStartTime());
        stringBuffer.append(string);
        this.lastTimestamp = new CachedTimestamp(j10, string);
    }
}