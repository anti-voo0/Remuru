package coil3;

import android.content.Context;
import coil3.l;
import coil3.t;
import coil3.z;
import kotlin.Metadata;

/* JADX INFO: compiled from: imageLoaders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u0007*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lcoil3/t;", "a", "(Landroid/content/Context;)Lcoil3/t;", "Lcoil3/t$a;", "", "enable", "c", "(Lcoil3/t$a;Z)Lcoil3/t$a;", "Lcoil3/l$c;", "Lcoil3/l$c;", "serviceLoaderEnabledKey", "Lcoil3/z$a;", "b", "(Lcoil3/z$a;)Z", "serviceLoaderEnabled", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final l.c<Boolean> f69614a = new l.c<>(Boolean.TRUE);

    @qd.l
    public static final t a(@qd.l Context context) {
        return new t.a(context).g();
    }

    public static final boolean b(@qd.l z.a aVar) {
        return ((Boolean) m.c(aVar.l().f(), f69614a)).booleanValue();
    }

    @qd.l
    public static final t.a c(@qd.l t.a aVar, boolean z10) {
        aVar.B().b(f69614a, Boolean.valueOf(z10));
        return aVar;
    }
}