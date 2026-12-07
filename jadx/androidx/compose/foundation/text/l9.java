package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: TextLinkScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\n\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/text/l9;", "", "", "width", "height", "Lkotlin/Function0;", "Landroidx/compose/ui/unit/r;", "place", "<init>", "(IILkotlin/jvm/functions/Function0;)V", "a", "I", "c", "()I", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class l9 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14741d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<androidx.compose.ui.unit.r> f14744c;

    public l9(int i10, int i11, @qd.l Function0<androidx.compose.ui.unit.r> function0) {
        this.f14742a = i10;
        this.f14743b = i11;
        this.f14744c = function0;
    }

    public final int a() {
        return this.f14743b;
    }

    @qd.l
    public final Function0<androidx.compose.ui.unit.r> b() {
        return this.f14744c;
    }

    public final int c() {
        return this.f14742a;
    }
}