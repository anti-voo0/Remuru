package coil3;

import android.content.Context;
import coil3.g0;
import coil3.l;
import coil3.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SingletonImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0018\u0010\r\u001a\u00020\n*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcoil3/g0$a;", "a", "Lcoil3/g0$a;", "DefaultSingletonImageLoaderFactory", "Lcoil3/l$c;", "", "b", "Lcoil3/l$c;", "DefaultSingletonImageLoaderKey", "Lcoil3/t;", "", "e", "(Lcoil3/t;)Z", "isDefault", "coil_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingletonImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingletonImageLoader.kt\ncoil3/SingletonImageLoaderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g0.a f69140a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l.c<Unit> f69141b = new l.c<>(Unit.f107790a);

    /* JADX INFO: Access modifiers changed from: private */
    public static final t b(Context context) {
        t.a aVar = new t.a(context);
        aVar.B().b(f69141b, Unit.f107790a);
        return aVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(t tVar) {
        return tVar.b().f().c(f69141b) != null;
    }
}