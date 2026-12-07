package androidx.media3.extractor.metadata.dvbsi;

import androidx.media3.common.g1;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: AppInfoTable.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a implements g1.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f55574c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f55575d = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55577b;

    public a(int i10, String str) {
        this.f55576a = i10;
        this.f55577b = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Ait(controlCode=");
        sb2.append(this.f55576a);
        sb2.append(",url=");
        return android.support.v4.media.c.a(sb2, this.f55577b, ")");
    }
}