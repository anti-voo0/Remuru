package androidx.media3.common.text;

import android.os.Bundle;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;

/* JADX INFO: compiled from: VoiceSpan.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f48769b = r1.k1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48770a;

    public m(String str) {
        this.f48770a = str;
    }

    public static m a(Bundle bundle) {
        String string = bundle.getString(f48769b);
        string.getClass();
        return new m(string);
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f48769b, this.f48770a);
        return bundle;
    }
}