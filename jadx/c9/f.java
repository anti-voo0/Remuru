package c9;

import com.sand.airdroidkid.common.components.g2;
import dagger.internal.s;
import dagger.internal.w;
import dagger.internal.x;

/* JADX INFO: compiled from: ConfigModule_ProvideOtherMmkvManagerFactory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x("javax.inject.Singleton")
@w
public final class f implements dagger.internal.h<g2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f68577a;

    private f(c module) {
        this.f68577a = module;
    }

    public static f a(c module) {
        return new f(module);
    }

    public static g2 c(c instance) {
        instance.getClass();
        g2 g2Var = g2.m;
        s.f(g2Var);
        return g2Var;
    }

    public g2 b() {
        return c(this.f68577a);
    }

    @Override // wb.c, sb.c
    public Object get() {
        return c(this.f68577a);
    }
}