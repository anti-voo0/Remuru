package com.android.volley;

import android.text.TextUtils;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f72566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f72567b;

    public i(String str, String str2) {
        this.f72566a = str;
        this.f72567b = str2;
    }

    public final String a() {
        return this.f72566a;
    }

    public final String b() {
        return this.f72567b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (TextUtils.equals(this.f72566a, iVar.f72566a) && TextUtils.equals(this.f72567b, iVar.f72567b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f72567b.hashCode() + (this.f72566a.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Header[name=");
        sb2.append(this.f72566a);
        sb2.append(",value=");
        return android.support.v4.media.c.a(sb2, this.f72567b, "]");
    }
}