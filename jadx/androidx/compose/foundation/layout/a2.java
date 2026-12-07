package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.h;
import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000 \f2\u00020\u0001:\u0004\u000e\f\u0014\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H ¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0003\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/layout/a2;", "", "<init>", "()V", "", "size", "itemCrossAxisSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/layout/t2;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(IILandroidx/compose/ui/unit/x;Landroidx/compose/ui/layout/t2;I)I", "b", "(Landroidx/compose/ui/layout/t2;)Ljava/lang/Integer;", "", "c", "()Z", "isRelative", "d", "Landroidx/compose/foundation/layout/a2$a;", "Landroidx/compose/foundation/layout/a2$c;", "Landroidx/compose/foundation/layout/a2$d;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f9734a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9735b = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0010¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/layout/a2$a;", "Landroidx/compose/foundation/layout/a2;", "Landroidx/compose/foundation/layout/h;", "alignmentLineProvider", "<init>", "(Landroidx/compose/foundation/layout/h;)V", "Landroidx/compose/ui/layout/t2;", "placeable", "", "b", "(Landroidx/compose/ui/layout/t2;)Ljava/lang/Integer;", "size", "itemCrossAxisSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "beforeCrossAxisAlignmentLine", "a", "(IILandroidx/compose/ui/unit/x;Landroidx/compose/ui/layout/t2;I)I", "c", "Landroidx/compose/foundation/layout/h;", "d", "()Landroidx/compose/foundation/layout/h;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class a extends a2 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final h f9736c;

        public a(@qd.l h hVar) {
            super(null);
            this.f9736c = hVar;
        }

        @Override // androidx.compose.foundation.layout.a2
        public int a(int i10, int i11, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.layout.t2 t2Var, int i12) {
            int iA = this.f9736c.a(t2Var);
            if (iA == Integer.MIN_VALUE) {
                return 0;
            }
            int i13 = i12 - iA;
            return xVar == androidx.compose.ui.unit.x.Rtl ? (i10 - i11) - i13 : i13;
        }

        @Override // androidx.compose.foundation.layout.a2
        @qd.l
        public Integer b(@qd.l androidx.compose.ui.layout.t2 t2Var) {
            return Integer.valueOf(this.f9736c.a(t2Var));
        }

        @qd.l
        public final h d() {
            return this.f9736c;
        }
    }

    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/a2$b;", "", "<init>", "()V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "Landroidx/compose/foundation/layout/a2;", "a", "(Landroidx/compose/ui/layout/a;)Landroidx/compose/foundation/layout/a2;", "Landroidx/compose/foundation/layout/h;", "alignmentLineProvider", "b", "(Landroidx/compose/foundation/layout/h;)Landroidx/compose/foundation/layout/a2;", "Landroidx/compose/ui/e$c;", "vertical", "d", "(Landroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/a2;", "Landroidx/compose/ui/e$b;", "horizontal", "c", "(Landroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/a2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final a2 a(@qd.l androidx.compose.ui.layout.a aVar) {
            return new a(new h.b(aVar));
        }

        @qd.l
        public final a2 b(@qd.l h hVar) {
            return new a(hVar);
        }

        @qd.l
        public final a2 c(@qd.l e.b bVar) {
            return new c(bVar);
        }

        @qd.l
        public final a2 d(@qd.l e.c cVar) {
            return new d(cVar);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/a2$c;", "Landroidx/compose/foundation/layout/a2;", "Landroidx/compose/ui/e$b;", "horizontal", "<init>", "(Landroidx/compose/ui/e$b;)V", "", "size", "itemCrossAxisSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/layout/t2;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(IILandroidx/compose/ui/unit/x;Landroidx/compose/ui/layout/t2;I)I", "d", "()Landroidx/compose/ui/e$b;", "e", "(Landroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/a2$c;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/ui/e$b;", "g", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class c extends a2 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final e.b f9737c;

        public c(@qd.l e.b bVar) {
            super(null);
            this.f9737c = bVar;
        }

        public static c f(c cVar, e.b bVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bVar = cVar.f9737c;
            }
            cVar.getClass();
            return new c(bVar);
        }

        @Override // androidx.compose.foundation.layout.a2
        public int a(int i10, int i11, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.layout.t2 t2Var, int i12) {
            return this.f9737c.a(i11, i10, xVar);
        }

        @qd.l
        public final e.b d() {
            return this.f9737c;
        }

        @qd.l
        public final c e(@qd.l e.b bVar) {
            return new c(bVar);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.g(this.f9737c, ((c) obj).f9737c);
        }

        @qd.l
        public final e.b g() {
            return this.f9737c;
        }

        public int hashCode() {
            return this.f9737c.hashCode();
        }

        @qd.l
        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.f9737c + ')';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/a2$d;", "Landroidx/compose/foundation/layout/a2;", "Landroidx/compose/ui/e$c;", "vertical", "<init>", "(Landroidx/compose/ui/e$c;)V", "", "size", "itemCrossAxisSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/layout/t2;", "placeable", "beforeCrossAxisAlignmentLine", "a", "(IILandroidx/compose/ui/unit/x;Landroidx/compose/ui/layout/t2;I)I", "d", "()Landroidx/compose/ui/e$c;", "e", "(Landroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/a2$d;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Landroidx/compose/ui/e$c;", "g", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class d extends a2 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final e.c f9738c;

        public d(@qd.l e.c cVar) {
            super(null);
            this.f9738c = cVar;
        }

        public static d f(d dVar, e.c cVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cVar = dVar.f9738c;
            }
            dVar.getClass();
            return new d(cVar);
        }

        @Override // androidx.compose.foundation.layout.a2
        public int a(int i10, int i11, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.layout.t2 t2Var, int i12) {
            return this.f9738c.a(i11, i10);
        }

        @qd.l
        public final e.c d() {
            return this.f9738c;
        }

        @qd.l
        public final d e(@qd.l e.c cVar) {
            return new d(cVar);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.g(this.f9738c, ((d) obj).f9738c);
        }

        @qd.l
        public final e.c g() {
            return this.f9738c;
        }

        public int hashCode() {
            return this.f9738c.hashCode();
        }

        @qd.l
        public String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.f9738c + ')';
        }
    }

    public /* synthetic */ a2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int a(int i10, int i11, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.layout.t2 t2Var, int i12);

    @qd.m
    public Integer b(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        return null;
    }

    public boolean c() {
        return this instanceof a;
    }

    private a2() {
    }
}