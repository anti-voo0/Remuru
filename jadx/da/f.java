package da;

import android.content.Context;
import com.sand.airdroidkids.base.v0;
import dagger.internal.h;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: UpdateCurrentLocationUseCase_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w
public final class f implements h<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<Context> f96445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<v0> f96446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t<com.sand.airdroidkid.common.freetrial.h> f96447c;

    private f(t<Context> contextProvider, t<v0> locationHelperProvider, t<com.sand.airdroidkid.common.freetrial.h> userRoleUseCaseProvider) {
        this.f96445a = contextProvider;
        this.f96446b = locationHelperProvider;
        this.f96447c = userRoleUseCaseProvider;
    }

    public static f a(t<Context> contextProvider, t<v0> locationHelperProvider, t<com.sand.airdroidkid.common.freetrial.h> userRoleUseCaseProvider) {
        return new f(contextProvider, locationHelperProvider, userRoleUseCaseProvider);
    }

    public static e c(Context context, v0 locationHelper, com.sand.airdroidkid.common.freetrial.h userRoleUseCase) {
        return new e(context, locationHelper, userRoleUseCase);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return new e(this.f96445a.get(), this.f96446b.get(), this.f96447c.get());
    }
}