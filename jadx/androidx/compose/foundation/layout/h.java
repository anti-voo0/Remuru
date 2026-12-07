package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0007\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/layout/h;", "", "<init>", "()V", "Landroidx/compose/ui/layout/t2;", "placeable", "", "a", "(Landroidx/compose/ui/layout/t2;)I", "b", "Landroidx/compose/foundation/layout/h$a;", "Landroidx/compose/foundation/layout/h$b;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f10005a = 0;

    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/h$a;", "Landroidx/compose/foundation/layout/h;", "Landroidx/compose/foundation/layout/i;", "lineProviderBlock", "<init>", "(Landroidx/compose/foundation/layout/i;)V", "Landroidx/compose/ui/layout/t2;", "placeable", "", "a", "(Landroidx/compose/ui/layout/t2;)I", "b", "()Landroidx/compose/foundation/layout/i;", "c", "(Landroidx/compose/foundation/layout/i;)Landroidx/compose/foundation/layout/h$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/layout/i;", "e", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f10006c = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final i f10007b;

        public a(@qd.l i iVar) {
            super(null);
            this.f10007b = iVar;
        }

        public static a d(a aVar, i iVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iVar = aVar.f10007b;
            }
            aVar.getClass();
            return new a(iVar);
        }

        @Override // androidx.compose.foundation.layout.h
        public int a(@qd.l androidx.compose.ui.layout.t2 t2Var) {
            return this.f10007b.a(t2Var);
        }

        @qd.l
        public final i b() {
            return this.f10007b;
        }

        @qd.l
        public final a c(@qd.l i iVar) {
            return new a(iVar);
        }

        @qd.l
        public final i e() {
            return this.f10007b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.g(this.f10007b, ((a) obj).f10007b);
        }

        public int hashCode() {
            return this.f10007b.hashCode();
        }

        @qd.l
        public String toString() {
            return "Block(lineProviderBlock=" + this.f10007b + ')';
        }
    }

    /* JADX INFO: compiled from: RowColumnImpl.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/h$b;", "Landroidx/compose/foundation/layout/h;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "<init>", "(Landroidx/compose/ui/layout/a;)V", "Landroidx/compose/ui/layout/t2;", "placeable", "", "a", "(Landroidx/compose/ui/layout/t2;)I", "b", "()Landroidx/compose/ui/layout/a;", "c", "(Landroidx/compose/ui/layout/a;)Landroidx/compose/foundation/layout/h$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/layout/a;", "e", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class b extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f10008c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.layout.a f10009b;

        public b(@qd.l androidx.compose.ui.layout.a aVar) {
            super(null);
            this.f10009b = aVar;
        }

        public static b d(b bVar, androidx.compose.ui.layout.a aVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aVar = bVar.f10009b;
            }
            bVar.getClass();
            return new b(aVar);
        }

        @Override // androidx.compose.foundation.layout.h
        public int a(@qd.l androidx.compose.ui.layout.t2 t2Var) {
            return t2Var.L(this.f10009b);
        }

        @qd.l
        public final androidx.compose.ui.layout.a b() {
            return this.f10009b;
        }

        @qd.l
        public final b c(@qd.l androidx.compose.ui.layout.a aVar) {
            return new b(aVar);
        }

        @qd.l
        public final androidx.compose.ui.layout.a e() {
            return this.f10009b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.g(this.f10009b, ((b) obj).f10009b);
        }

        public int hashCode() {
            return this.f10009b.hashCode();
        }

        @qd.l
        public String toString() {
            return "Value(alignmentLine=" + this.f10009b + ')';
        }
    }

    public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int a(@qd.l androidx.compose.ui.layout.t2 t2Var);

    private h() {
    }
}