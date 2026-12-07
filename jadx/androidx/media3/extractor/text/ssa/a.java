package androidx.media3.extractor.text.ssa;

import android.text.TextUtils;
import androidx.annotation.q0;
import com.google.common.base.j0;

/* JADX INFO: compiled from: SsaDialogueFormat.java */
/* JADX INFO: loaded from: classes3.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f56769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f56770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f56771f;

    private a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f56766a = i10;
        this.f56767b = i11;
        this.f56768c = i12;
        this.f56769d = i13;
        this.f56770e = i14;
        this.f56771f = i15;
    }

    @q0
    public static a a(String str) {
        j0.d(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < strArrSplit.length; i15++) {
            String strG = com.google.common.base.c.g(strArrSplit[i15].trim());
            strG.getClass();
            switch (strG) {
                case "end":
                    i12 = i15;
                    break;
                case "text":
                    i14 = i15;
                    break;
                case "layer":
                    i10 = i15;
                    break;
                case "start":
                    i11 = i15;
                    break;
                case "style":
                    i13 = i15;
                    break;
            }
        }
        if (i11 == -1 || i12 == -1 || i14 == -1) {
            return null;
        }
        return new a(i10, i11, i12, i13, i14, strArrSplit.length);
    }
}