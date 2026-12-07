package ia;

import android.content.Context;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: AndroidWifiBssidProvider_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x("javax.inject.Singleton")
@w
public final class c implements h<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<Context> f98570a;

    private c(t<Context> contextProvider) {
        this.f98570a = contextProvider;
    }

    public static c a(t<Context> contextProvider) {
        return new c(contextProvider);
    }

    public static b c(Context context) {
        return new b(context);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return new b(this.f98570a.get());
    }
}