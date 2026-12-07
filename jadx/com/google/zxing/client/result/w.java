package com.google.zxing.client.result;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.text.Typography;

/* JADX INFO: compiled from: SMSParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f90602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f90603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f90604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f90605e;

    public w(String str, String str2, String str3, String str4) {
        super(r.SMS);
        this.f90602b = new String[]{str};
        this.f90603c = new String[]{str2};
        this.f90604d = str3;
        this.f90605e = str4;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(100);
        q.d(this.f90602b, sb2);
        q.c(this.f90604d, sb2);
        q.c(this.f90605e, sb2);
        return sb2.toString();
    }

    public String e() {
        return this.f90605e;
    }

    public String[] f() {
        return this.f90602b;
    }

    public String g() {
        StringBuilder sb2 = new StringBuilder("sms:");
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f90602b.length; i10++) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(StringUtil.COMMA);
            }
            sb2.append(this.f90602b[i10]);
            String[] strArr = this.f90603c;
            if (strArr != null && strArr[i10] != null) {
                sb2.append(";via=");
                sb2.append(this.f90603c[i10]);
            }
        }
        boolean z11 = this.f90605e != null;
        boolean z12 = this.f90604d != null;
        if (z11 || z12) {
            sb2.append('?');
            if (z11) {
                sb2.append("body=");
                sb2.append(this.f90605e);
            }
            if (z12) {
                if (z11) {
                    sb2.append(Typography.f108789d);
                }
                sb2.append("subject=");
                sb2.append(this.f90604d);
            }
        }
        return sb2.toString();
    }

    public String h() {
        return this.f90604d;
    }

    public String[] i() {
        return this.f90603c;
    }

    public w(String[] strArr, String[] strArr2, String str, String str2) {
        super(r.SMS);
        this.f90602b = strArr;
        this.f90603c = strArr2;
        this.f90604d = str;
        this.f90605e = str2;
    }
}