package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;

/* JADX INFO: compiled from: RubySpan.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f48749c = r1.k1(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f48750d = Integer.toString(1, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48752b;

    public i(String str, int i10) {
        this.f48751a = str;
        this.f48752b = i10;
    }

    public static i a(Bundle bundle) {
        String string = bundle.getString(f48749c);
        string.getClass();
        return new i(string, bundle.getInt(f48750d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f48749c, this.f48751a);
        bundle.putInt(f48750d, this.f48752b);
        return bundle;
    }
}