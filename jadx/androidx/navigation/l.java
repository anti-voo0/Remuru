package androidx.navigation;

import androidx.navigation.g;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityNavigatorExtras.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/core/app/g;", "activityOptions", "", "flags", "Landroidx/navigation/g$c;", "a", "(Landroidx/core/app/g;I)Landroidx/navigation/g$c;", "navigation-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/ActivityNavigatorExtrasKt")
final /* synthetic */ class l {
    @qd.l
    public static final g.c a(@qd.m androidx.core.app.g gVar, int i10) {
        g.c.a aVar = new g.c.a();
        if (gVar != null) {
            aVar.c(gVar);
        }
        aVar.a(i10);
        return aVar.b();
    }

    public static g.c b(androidx.core.app.g gVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gVar = null;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return a(gVar, i10);
    }
}