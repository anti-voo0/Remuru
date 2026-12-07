package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.h1;
import com.google.common.collect.k6;
import com.google.common.collect.z8;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CueGroup.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z8<a> f48733c = z8.c0().k0(new b());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @h1
    public static final e f48734d = new e(k6.I(), 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f48735e = Integer.toString(0, 36);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f48736f = Integer.toString(1, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6<a> f48737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @h1
    public final long f48738b;

    @h1
    public e(List<a> list, long j10) {
        this.f48737a = k6.i0(f48733c, list);
        this.f48738b = j10;
    }

    private static k6<a> b(List<a> list) {
        k6.a aVarS = k6.s();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).f48700d == null) {
                aVarS.j(list.get(i10));
            }
        }
        return aVarS.e();
    }

    @h1
    public static e c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f48735e);
        return new e(parcelableArrayList == null ? k6.I() : androidx.media3.common.util.i.d(new c(), parcelableArrayList), bundle.getLong(f48736f));
    }

    @h1
    public Bundle d() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f48735e, androidx.media3.common.util.i.i(b(this.f48737a), new d()));
        bundle.putLong(f48736f, this.f48738b);
        return bundle;
    }
}