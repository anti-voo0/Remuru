package com.google.zxing;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;

/* JADX INFO: compiled from: LuminanceSource.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f90754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90755b;

    protected h(int i10, int i11) {
        this.f90754a = i10;
        this.f90755b = i11;
    }

    public h a(int i10, int i11, int i12, int i13) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }

    public final int b() {
        return this.f90755b;
    }

    public abstract byte[] c();

    public abstract byte[] d(int i10, byte[] bArr);

    public final int e() {
        return this.f90754a;
    }

    public h f() {
        return new g(this);
    }

    public boolean g() {
        return this instanceof k;
    }

    public boolean h() {
        return false;
    }

    public h i() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public h j() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
    }

    public final String toString() {
        int i10 = this.f90754a;
        byte[] bArrD = new byte[i10];
        StringBuilder sb2 = new StringBuilder((i10 + 1) * this.f90755b);
        for (int i11 = 0; i11 < this.f90755b; i11++) {
            bArrD = d(i11, bArrD);
            for (int i12 = 0; i12 < this.f90754a; i12++) {
                int i13 = bArrD[i12] & 255;
                sb2.append(i13 < 64 ? MqttTopicFilter.MULTI_LEVEL_WILDCARD : i13 < 128 ? '+' : i13 < 192 ? org.apache.commons.io.j.f116242a : StringUtil.SPACE);
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}