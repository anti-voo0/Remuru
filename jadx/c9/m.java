package c9;

import androidx.lifecycle.g2;
import dagger.internal.t;
import dagger.internal.w;
import dagger.internal.x;
import java.util.Map;

/* JADX INFO: compiled from: ViewModelFactory_Factory.java */
/* JADX INFO: loaded from: classes6.dex */
@dagger.internal.e
@x("javax.inject.Singleton")
@w
public final class m implements dagger.internal.h<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<Map<Class<? extends g2>, wb.c<g2>>> f68584a;

    private m(t<Map<Class<? extends g2>, wb.c<g2>>> creatorsProvider) {
        this.f68584a = creatorsProvider;
    }

    public static m a(t<Map<Class<? extends g2>, wb.c<g2>>> creatorsProvider) {
        return new m(creatorsProvider);
    }

    public static l c(Map<Class<? extends g2>, wb.c<g2>> creators) {
        return new l(creators);
    }

    @Override // wb.c, sb.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l get() {
        return new l(this.f68584a.get());
    }
}