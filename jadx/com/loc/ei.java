package com.loc;

import androidx.camera.core.impl.r3;

/* JADX INFO: compiled from: AmapWifi.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f92081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f92082b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f92084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f92085e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public short f92087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f92088h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f92083c = -113;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f92086f = 0;

    public ei(boolean z10) {
        this.f92088h = z10;
    }

    public static long a(String str) {
        if (str == null || str.length() == 0) {
            return 0L;
        }
        int i10 = 0;
        long j10 = 0;
        for (int length = str.length() - 1; length >= 0; length--) {
            long jCharAt = str.charAt(length);
            long j11 = 48;
            if (jCharAt < 48 || jCharAt > 57) {
                if (jCharAt >= 97 && jCharAt <= 102) {
                    j11 = 87;
                } else if (jCharAt >= 65 && jCharAt <= 70) {
                    j11 = 55;
                } else if (jCharAt != 58 && jCharAt != 124) {
                    return 0L;
                }
                j10 += (jCharAt - j11) << i10;
                i10 += 4;
            } else {
                j10 += (jCharAt - j11) << i10;
                i10 += 4;
            }
        }
        if (i10 != 48) {
            return 0L;
        }
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ei clone() {
        ei eiVar = new ei(this.f92088h);
        eiVar.f92081a = this.f92081a;
        eiVar.f92082b = this.f92082b;
        eiVar.f92083c = this.f92083c;
        eiVar.f92084d = this.f92084d;
        eiVar.f92085e = this.f92085e;
        eiVar.f92086f = this.f92086f;
        eiVar.f92087g = this.f92087g;
        eiVar.f92088h = this.f92088h;
        return eiVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AmapWifi{mac=");
        sb2.append(this.f92081a);
        sb2.append(", ssid='");
        sb2.append(this.f92082b);
        sb2.append("', rssi=");
        sb2.append(this.f92083c);
        sb2.append(", frequency=");
        sb2.append(this.f92084d);
        sb2.append(", timestamp=");
        sb2.append(this.f92085e);
        sb2.append(", lastUpdateUtcMills=");
        sb2.append(this.f92086f);
        sb2.append(", freshness=");
        sb2.append((int) this.f92087g);
        sb2.append(", connected=");
        return r3.a(sb2, this.f92088h, '}');
    }

    public final String a() {
        return this.f92088h + "#" + this.f92081a;
    }

    public static String a(long j10) {
        if (j10 < 0 || j10 > 281474976710655L) {
            return null;
        }
        return eq.a(eq.a(j10), ":");
    }
}