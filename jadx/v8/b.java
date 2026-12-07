package v8;

import android.content.Context;
import dagger.internal.e;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: ThirdPartChannelManager_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@e
@x("javax.inject.Singleton")
@w
public final class b implements h<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<Context> f119258a;

    private b(t<Context> contextProvider) {
        this.f119258a = contextProvider;
    }

    public static b a(t<Context> contextProvider) {
        return new b(contextProvider);
    }

    public static a c(Context context) {
        return new a(context);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return new a(this.f119258a.get());
    }
}