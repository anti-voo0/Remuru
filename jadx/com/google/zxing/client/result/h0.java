package com.google.zxing.client.result;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: VINParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f90551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f90552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f90553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f90554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f90555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final char f90556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f90557j;

    public h0(String str, String str2, String str3, String str4, String str5, String str6, int i10, char c10, String str7) {
        super(r.VIN);
        this.f90549b = str;
        this.f90550c = str2;
        this.f90551d = str3;
        this.f90552e = str4;
        this.f90553f = str5;
        this.f90554g = str6;
        this.f90555h = i10;
        this.f90556i = c10;
        this.f90557j = str7;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(this.f90550c);
        sb2.append(StringUtil.SPACE);
        sb2.append(this.f90551d);
        sb2.append(StringUtil.SPACE);
        sb2.append(this.f90552e);
        sb2.append('\n');
        String str = this.f90553f;
        if (str != null) {
            sb2.append(str);
            sb2.append(StringUtil.SPACE);
        }
        sb2.append(this.f90555h);
        sb2.append(StringUtil.SPACE);
        sb2.append(this.f90556i);
        sb2.append(StringUtil.SPACE);
        return bc.a(sb2, this.f90557j, '\n');
    }

    public String e() {
        return this.f90553f;
    }

    public int f() {
        return this.f90555h;
    }

    public char g() {
        return this.f90556i;
    }

    public String h() {
        return this.f90557j;
    }

    public String i() {
        return this.f90549b;
    }

    public String j() {
        return this.f90554g;
    }

    public String k() {
        return this.f90551d;
    }

    public String l() {
        return this.f90552e;
    }

    public String m() {
        return this.f90550c;
    }
}