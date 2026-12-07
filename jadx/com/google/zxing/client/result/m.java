package com.google.zxing.client.result;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: GeoParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f90587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f90588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f90589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f90590e;

    m(double d10, double d11, double d12, String str) {
        super(r.GEO);
        this.f90587b = d10;
        this.f90588c = d11;
        this.f90589d = d12;
        this.f90590e = str;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(this.f90587b);
        sb2.append(", ");
        sb2.append(this.f90588c);
        if (this.f90589d > 0.0d) {
            sb2.append(", ");
            sb2.append(this.f90589d);
            sb2.append('m');
        }
        if (this.f90590e != null) {
            sb2.append(" (");
            sb2.append(this.f90590e);
            sb2.append(')');
        }
        return sb2.toString();
    }

    public double e() {
        return this.f90589d;
    }

    public String f() {
        StringBuilder sb2 = new StringBuilder("geo:");
        sb2.append(this.f90587b);
        sb2.append(StringUtil.COMMA);
        sb2.append(this.f90588c);
        if (this.f90589d > 0.0d) {
            sb2.append(StringUtil.COMMA);
            sb2.append(this.f90589d);
        }
        if (this.f90590e != null) {
            sb2.append('?');
            sb2.append(this.f90590e);
        }
        return sb2.toString();
    }

    public double g() {
        return this.f90587b;
    }

    public double h() {
        return this.f90588c;
    }

    public String i() {
        return this.f90590e;
    }
}