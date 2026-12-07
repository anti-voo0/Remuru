package androidx.compose.ui.text.platform;

import androidx.annotation.m1;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: EmojiCompatStatus.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\t\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/platform/x;", "Landroidx/compose/ui/text/platform/y;", "<init>", "()V", "newDelegate", "", "b", "(Landroidx/compose/ui/text/platform/y;)V", "Landroidx/compose/ui/text/platform/y;", "delegate", "Landroidx/compose/runtime/d9;", "", "a", "()Landroidx/compose/runtime/d9;", "fontLoaded", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class x implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x f36967a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static y f36968b = new v();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36969c = 8;

    private x() {
    }

    @Override // androidx.compose.ui.text.platform.y
    @qd.l
    public d9<Boolean> a() {
        return f36968b.a();
    }

    @m1
    public final void b(@qd.m y yVar) {
        if (yVar == null) {
            yVar = new v();
        }
        f36968b = yVar;
    }
}