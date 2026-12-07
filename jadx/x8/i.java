package x8;

import android.content.Context;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: FCMChannelManager_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w
public final class i implements dagger.internal.h<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<Context> f119695a;

    private i(t<Context> contextProvider) {
        this.f119695a = contextProvider;
    }

    public static i a(t<Context> contextProvider) {
        return new i(contextProvider);
    }

    public static h c(Context context) {
        return new h(context);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public h get() {
        return new h((Context) this.f119695a.get());
    }
}