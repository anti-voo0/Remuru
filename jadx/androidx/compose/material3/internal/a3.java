package androidx.compose.material3.internal;

import androidx.compose.material3.internal.g4;
import androidx.compose.material3.internal.p;
import androidx.compose.runtime.a9;
import androidx.compose.ui.e;
import kotlin.Metadata;

/* JADX INFO: compiled from: MenuPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0014\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/internal/a3;", "", "<init>", "()V", "", "offset", "Landroidx/compose/material3/internal/a3$a;", "m", "(I)Landroidx/compose/material3/internal/a3$a;", "g", "margin", "i", "k", "Landroidx/compose/material3/internal/a3$b;", "o", "(I)Landroidx/compose/material3/internal/a3$b;", "a", "e", "q", "c", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a3 f23030a = new a3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f23031b = 0;

    /* JADX INFO: compiled from: MenuPosition.kt */
    @a9
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material3/internal/a3$a;", "", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "", "menuWidth", "Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "(Landroidx/compose/ui/unit/t;JILandroidx/compose/ui/unit/x;)I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        int a(@qd.l androidx.compose.ui.unit.t tVar, long j10, int i10, @qd.l androidx.compose.ui.unit.x xVar);
    }

    /* JADX INFO: compiled from: MenuPosition.kt */
    @a9
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material3/internal/a3$b;", "", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "", "menuHeight", "a", "(Landroidx/compose/ui/unit/t;JI)I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        int a(@qd.l androidx.compose.ui.unit.t tVar, long j10, int i10);
    }

    private a3() {
    }

    public static /* synthetic */ b b(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.a(i10);
    }

    public static /* synthetic */ b d(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.c(i10);
    }

    public static /* synthetic */ b f(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.e(i10);
    }

    public static /* synthetic */ a h(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.g(i10);
    }

    public static /* synthetic */ a j(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.i(i10);
    }

    public static /* synthetic */ a l(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.k(i10);
    }

    public static /* synthetic */ a n(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.m(i10);
    }

    public static /* synthetic */ b p(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.o(i10);
    }

    public static /* synthetic */ b r(a3 a3Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return a3Var.q(i10);
    }

    @qd.l
    public final b a(int i10) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return new p.b(aVar.a(), aVar.w(), i10);
    }

    @qd.l
    public final b c(int i10) {
        return new g4.b(androidx.compose.ui.e.f31990a.a(), i10);
    }

    @qd.l
    public final b e(int i10) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return new p.b(aVar.q(), aVar.w(), i10);
    }

    @qd.l
    public final a g(int i10) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return new p.a(aVar.s(), aVar.s(), i10);
    }

    @qd.l
    public final a i(int i10) {
        return new g4.a(androidx.compose.ui.a.f31659a.i(), i10);
    }

    @qd.l
    public final a k(int i10) {
        return new g4.a(androidx.compose.ui.a.f31659a.k(), i10);
    }

    @qd.l
    public final a m(int i10) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return new p.a(aVar.u(), aVar.u(), i10);
    }

    @qd.l
    public final b o(int i10) {
        e.a aVar = androidx.compose.ui.e.f31990a;
        return new p.b(aVar.w(), aVar.a(), i10);
    }

    @qd.l
    public final b q(int i10) {
        return new g4.b(androidx.compose.ui.e.f31990a.w(), i10);
    }
}