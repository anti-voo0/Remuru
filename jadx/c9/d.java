package c9;

import dagger.internal.s;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: ConfigModule_ProvideAppConfigFactory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x
@w
public final class d implements dagger.internal.h<com.sand.airdroidkid.common.configs.app.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f68574a;

    private d(c module) {
        this.f68574a = module;
    }

    public static d a(c module) {
        return new d(module);
    }

    public static com.sand.airdroidkid.common.configs.app.a c(c instance) {
        com.sand.airdroidkid.common.configs.app.a aVarA = instance.a();
        s.f(aVarA);
        return aVarA;
    }

    public com.sand.airdroidkid.common.configs.app.a b() {
        return c(this.f68574a);
    }

    @Override // wb.c, sb.c
    public Object get() {
        return c(this.f68574a);
    }
}