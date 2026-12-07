package androidx.compose.material.ripple;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RippleAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e\"\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0014"}, d2 = {"Lo0/n;", "size", "", "b", "(J)F", "Landroidx/compose/ui/unit/e;", "", "bounded", "a", "(Landroidx/compose/ui/unit/e;ZJ)F", "Landroidx/compose/ui/unit/i;", "F", "BoundedRippleExtraRadius", "", "I", "FadeInDuration", "c", "RadiusDuration", "d", "FadeOutDuration", "material-ripple"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRippleAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimationKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,182:1\n149#2:183\n*S KotlinDebug\n*F\n+ 1 RippleAnimation.kt\nandroidx/compose/material/ripple/RippleAnimationKt\n*L\n177#1:183\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19158a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f19159b = 75;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f19160c = 225;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f19161d = 150;

    public static final float a(@qd.l androidx.compose.ui.unit.e eVar, boolean z10, long j10) {
        float fM = o0.g.m(o0.h.a(o0.n.t(j10), o0.n.m(j10))) / 2.0f;
        return z10 ? eVar.va(f19158a) + fM : fM;
    }

    public static final float b(long j10) {
        return Math.max(o0.n.t(j10), o0.n.m(j10)) * 0.3f;
    }
}