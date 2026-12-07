package d4;

import androidx.window.area.g;
import androidx.window.core.f;
import androidx.window.core.h;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: WindowAreaAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@f
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ld4/a;", "", "<init>", "()V", "", "status", "", "sessionActive", "vendorApiLevel", "Landroidx/window/area/g$b;", "a", "(IZI)Landroidx/window/area/g$b;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f96414a = new a();

    private a() {
    }

    public static /* synthetic */ g.b b(a aVar, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z10 = false;
        }
        if ((i12 & 4) != 0) {
            i11 = h.f64296a.a();
        }
        return aVar.a(i10, z10, i11);
    }

    @l
    public final g.b a(int i10, boolean z10, int i11) {
        return i11 <= 3 ? b.f96415a.a(i10, z10) : c.f96416a.a(i10);
    }
}