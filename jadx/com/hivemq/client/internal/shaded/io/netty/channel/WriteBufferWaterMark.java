package com.hivemq.client.internal.shaded.io.netty.channel;

import android.support.v4.media.b;
import androidx.compose.foundation.text.input.j;
import androidx.fragment.app.a;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;

/* JADX INFO: loaded from: classes5.dex */
public final class WriteBufferWaterMark {
    public static final WriteBufferWaterMark DEFAULT = new WriteBufferWaterMark(32768, 65536, false);
    private static final int DEFAULT_HIGH_WATER_MARK = 65536;
    private static final int DEFAULT_LOW_WATER_MARK = 32768;
    private final int high;
    private final int low;

    public WriteBufferWaterMark(int i10, int i11) {
        this(i10, i11, true);
    }

    public int high() {
        return this.high;
    }

    public int low() {
        return this.low;
    }

    public String toString() {
        StringBuilder sbA = a.a(55, "WriteBufferWaterMark(low: ");
        sbA.append(this.low);
        sbA.append(", high: ");
        return b.a(sbA, this.high, ")");
    }

    WriteBufferWaterMark(int i10, int i11, boolean z10) {
        if (z10) {
            ObjectUtil.checkPositiveOrZero(i10, "low");
            if (i11 < i10) {
                throw new IllegalArgumentException(j.a("write buffer's high water mark cannot be less than  low water mark (", i10, "): ", i11));
            }
        }
        this.low = i10;
        this.high = i11;
    }
}