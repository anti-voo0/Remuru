package da;

import android.content.Context;
import com.sand.airdroidkids.base.v0;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: StartLocationFusedProviderUseCase_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w
public final class d implements h<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<Context> f96438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<v0> f96439b;

    private d(t<Context> contextProvider, t<v0> locationHelperProvider) {
        this.f96438a = contextProvider;
        this.f96439b = locationHelperProvider;
    }

    public static d a(t<Context> contextProvider, t<v0> locationHelperProvider) {
        return new d(contextProvider, locationHelperProvider);
    }

    public static c c(Context context, v0 locationHelper) {
        return new c(context, locationHelper);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return new c(this.f96438a.get(), this.f96439b.get());
    }
}