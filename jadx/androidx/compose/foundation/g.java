package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.foundation.layout.g8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/g;", "Landroidx/compose/foundation/g5;", "Landroid/content/Context;", "context", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/h2;", "glowColor", "Landroidx/compose/foundation/layout/g8;", "glowDrawPadding", "<init>", "(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/f5;", "a", "()Landroidx/compose/foundation/f5;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroid/content/Context;", "b", "Landroidx/compose/ui/unit/e;", "c", "J", "d", "Landroidx/compose/foundation/layout/g8;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g implements g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f8197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f8198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f8199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final g8 f8200d;

    public /* synthetic */ g(Context context, androidx.compose.ui.unit.e eVar, long j10, g8 g8Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, eVar, j10, g8Var);
    }

    @Override // androidx.compose.foundation.g5
    @qd.l
    public f5 a() {
        return new f(this.f8197a, this.f8198b, this.f8199c, this.f8200d, null);
    }

    @Override // androidx.compose.foundation.g5
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!g.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
        g gVar = (g) obj;
        return Intrinsics.g(this.f8197a, gVar.f8197a) && Intrinsics.g(this.f8198b, gVar.f8198b) && androidx.compose.ui.graphics.h2.y(this.f8199c, gVar.f8199c) && Intrinsics.g(this.f8200d, gVar.f8200d);
    }

    @Override // androidx.compose.foundation.g5
    public int hashCode() {
        return this.f8200d.hashCode() + ((androidx.compose.ui.graphics.h2.K(this.f8199c) + ((this.f8198b.hashCode() + (this.f8197a.hashCode() * 31)) * 31)) * 31);
    }

    private g(Context context, androidx.compose.ui.unit.e eVar, long j10, g8 g8Var) {
        this.f8197a = context;
        this.f8198b = eVar;
        this.f8199c = j10;
        this.f8200d = g8Var;
    }

    public /* synthetic */ g(Context context, androidx.compose.ui.unit.e eVar, long j10, g8 g8Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, eVar, (i10 & 4) != 0 ? v.f16120b : j10, (i10 & 8) != 0 ? v.f16121c : g8Var);
    }
}