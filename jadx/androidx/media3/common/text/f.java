package androidx.media3.common.text;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import androidx.annotation.q0;
import androidx.media3.common.util.r1;
import java.util.ArrayList;

/* JADX INFO: compiled from: CustomSpanBundler.java */
/* JADX INFO: loaded from: classes3.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f48739a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f48740b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f48741c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f48742d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f48743e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f48744f = r1.k1(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f48745g = Integer.toString(1, 36);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f48746h = Integer.toString(2, 36);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f48747i = Integer.toString(3, 36);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f48748j = Integer.toString(4, 36);

    private f() {
    }

    public static ArrayList<Bundle> a(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (i iVar : (i[]) spanned.getSpans(0, spanned.length(), i.class)) {
            arrayList.add(b(spanned, iVar, 1, iVar.b()));
        }
        for (l lVar : (l[]) spanned.getSpans(0, spanned.length(), l.class)) {
            arrayList.add(b(spanned, lVar, 2, lVar.b()));
        }
        for (g gVar : (g[]) spanned.getSpans(0, spanned.length(), g.class)) {
            arrayList.add(b(spanned, gVar, 3, null));
        }
        for (m mVar : (m[]) spanned.getSpans(0, spanned.length(), m.class)) {
            arrayList.add(b(spanned, mVar, 4, mVar.b()));
        }
        return arrayList;
    }

    private static Bundle b(Spanned spanned, Object obj, int i10, @q0 Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f48744f, spanned.getSpanStart(obj));
        bundle2.putInt(f48745g, spanned.getSpanEnd(obj));
        bundle2.putInt(f48746h, spanned.getSpanFlags(obj));
        bundle2.putInt(f48747i, i10);
        if (bundle != null) {
            bundle2.putBundle(f48748j, bundle);
        }
        return bundle2;
    }

    public static void c(Bundle bundle, Spannable spannable) {
        int i10 = bundle.getInt(f48744f);
        int i11 = bundle.getInt(f48745g);
        int i12 = bundle.getInt(f48746h);
        int i13 = bundle.getInt(f48747i, -1);
        Bundle bundle2 = bundle.getBundle(f48748j);
        if (i13 == 1) {
            bundle2.getClass();
            spannable.setSpan(i.a(bundle2), i10, i11, i12);
            return;
        }
        if (i13 == 2) {
            bundle2.getClass();
            spannable.setSpan(l.a(bundle2), i10, i11, i12);
        } else if (i13 == 3) {
            spannable.setSpan(new g(), i10, i11, i12);
        } else {
            if (i13 != 4) {
                return;
            }
            bundle2.getClass();
            spannable.setSpan(m.a(bundle2), i10, i11, i12);
        }
    }
}