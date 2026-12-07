package androidx.compose.foundation;

import android.os.Build;
import android.view.View;
import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformMagnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\ba\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011JO\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0016À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/m5;", "", "Landroid/view/View;", "view", "", "useTextDefault", "Landroidx/compose/ui/unit/m;", "size", "Landroidx/compose/ui/unit/i;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/ui/unit/e;", "density", "", "initialZoom", "Landroidx/compose/foundation/l5;", "a", "(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/e;F)Landroidx/compose/foundation/l5;", "b", "()Z", "canUpdateZoom", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f12218a = a.f12219a;

    /* JADX INFO: compiled from: PlatformMagnifier.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/m5$a;", "", "<init>", "()V", "Landroidx/compose/foundation/m5;", "a", "()Landroidx/compose/foundation/m5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f12219a = new a();

        private a() {
        }

        @a9
        @qd.l
        public final m5 a() {
            if (o4.d(0, 1, null)) {
                return Build.VERSION.SDK_INT == 28 ? n5.f12266b : o5.f12291b;
            }
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }

    @qd.l
    l5 a(@qd.l View view, boolean z10, long j10, float f10, float f11, boolean z11, @qd.l androidx.compose.ui.unit.e eVar, float f12);

    boolean b();
}