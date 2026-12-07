package androidx.compose.material;

import kotlin.Metadata;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/material/hh;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "contentColor", "", "lightTheme", "b", "(JZ)J", "Landroidx/compose/material/ripple/l;", "a", "(JZ)Landroidx/compose/material/ripple/l;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class hh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final hh f17458a = new hh();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f17459b = 0;

    private hh() {
    }

    @qd.l
    public final androidx.compose.material.ripple.l a(long j10, boolean z10) {
        return z10 ? ((double) androidx.compose.ui.graphics.j2.r(j10)) > 0.5d ? jh.f17848d : jh.f17849e : jh.f17850f;
    }

    public final long b(long j10, boolean z10) {
        float fR = androidx.compose.ui.graphics.j2.r(j10);
        if (z10 || fR >= 0.5d) {
            return j10;
        }
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        return androidx.compose.ui.graphics.h2.f32499g;
    }
}