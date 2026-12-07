package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.j4;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Path.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000 J2\u00020\u0001:\u0002kJJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0007J/\u0010\u0011\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0013\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J/\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0012J/\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J?\u0010\u001c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010 \u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u001dJ/\u0010'\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J/\u0010+\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b+\u0010(J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H'¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\b\b\u0002\u0010/\u001a\u00020.H&¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00052\u0006\u00102\u001a\u00020!H'¢\u0006\u0004\b3\u0010-J!\u00104\u001a\u00020\u00052\u0006\u00102\u001a\u00020!2\b\b\u0002\u0010/\u001a\u00020.H&¢\u0006\u0004\b4\u00101J\u0017\u0010\u0003\u001a\u00020\u00052\u0006\u00106\u001a\u000205H'¢\u0006\u0004\b\u0003\u00107J!\u00108\u001a\u00020\u00052\u0006\u00106\u001a\u0002052\b\b\u0002\u0010/\u001a\u00020.H&¢\u0006\u0004\b8\u00109J'\u0010:\u001a\u00020\u00052\u0006\u00102\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0002H&¢\u0006\u0004\b:\u0010;J'\u0010<\u001a\u00020\u00052\u0006\u00102\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u0002H&¢\u0006\u0004\b<\u0010;J!\u0010@\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00002\b\b\u0002\u0010?\u001a\u00020>H&¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0005H&¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0005H&¢\u0006\u0004\bD\u0010CJ\u000f\u0010E\u001a\u00020\u0005H\u0016¢\u0006\u0004\bE\u0010CJ\u0017\u0010F\u001a\u00020\u00052\u0006\u0010?\u001a\u00020>H&¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00052\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020!H&¢\u0006\u0004\bL\u0010MJ\u0010\u0010O\u001a\u00020NH\u0096\u0002¢\u0006\u0004\bO\u0010PJ!\u0010T\u001a\u00020N2\u0006\u0010R\u001a\u00020Q2\b\b\u0002\u0010S\u001a\u00020\u0002H\u0016¢\u0006\u0004\bT\u0010UJ'\u0010Z\u001a\u00020%2\u0006\u0010V\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u00002\u0006\u0010Y\u001a\u00020XH&¢\u0006\u0004\bZ\u0010[J\u0018\u0010\\\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\\\u0010]J\u0018\u0010^\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b^\u0010]J\u0018\u0010_\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\b_\u0010]J\u0018\u0010`\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\b`\u0010]J\u0018\u0010a\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u0000H\u0096\u0004¢\u0006\u0004\ba\u0010]R\u001c\u0010f\u001a\u00020b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010c\"\u0004\bd\u0010eR\u0014\u0010i\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010j\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\bj\u0010hø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006lÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/d4;", "", "", "x", "y", "", "E", "(FF)V", "dx", "dy", "e", "I", "W", "x1", "y1", "x2", "y2", "L", "(FFFF)V", "O", "dx1", "dy1", "dx2", "dy2", "g", "p", "x3", "y3", "T", "(FFFFFF)V", "dx3", "dy3", "f", "Lo0/j;", "rect", "startAngleRadians", "sweepAngleRadians", "", "forceMoveTo", "Q", "(Lo0/j;FFZ)V", "startAngleDegrees", "sweepAngleDegrees", "d", "B", "(Lo0/j;)V", "Landroidx/compose/ui/graphics/d4$c;", "direction", "t", "(Lo0/j;Landroidx/compose/ui/graphics/d4$c;)V", "oval", "D", "q", "Lo0/l;", "roundRect", "(Lo0/l;)V", "F", "(Lo0/l;Landroidx/compose/ui/graphics/d4$c;)V", "C", "(Lo0/j;FF)V", "X", "path", "Lo0/g;", "offset", "H", "(Landroidx/compose/ui/graphics/d4;J)V", "close", "()V", "reset", "rewind", "m", "(J)V", "Landroidx/compose/ui/graphics/v3;", "matrix", "a", "([F)V", "getBounds", "()Lo0/j;", "Landroidx/compose/ui/graphics/j4;", "iterator", "()Landroidx/compose/ui/graphics/j4;", "Landroidx/compose/ui/graphics/j4$a;", "conicEvaluation", "tolerance", "M", "(Landroidx/compose/ui/graphics/j4$a;F)Landroidx/compose/ui/graphics/j4;", "path1", "path2", "Landroidx/compose/ui/graphics/m4;", "operation", "V", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;I)Z", "b", "(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;", "K", "w", "r", "P", "Landroidx/compose/ui/graphics/f4;", "()I", "N", "(I)V", "fillType", "J", "()Z", "isConvex", "isEmpty", "c", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPath.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Path.kt\nandroidx/compose/ui/graphics/Path\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n1#2:365\n*E\n"})
public interface d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f32388a = a.f32389a;

    /* JADX INFO: compiled from: Path.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/d4$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/m4;", "operation", "Landroidx/compose/ui/graphics/d4;", "path1", "path2", "a", "(ILandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32389a = new a();

        private a() {
        }

        @qd.l
        public final d4 a(int i10, @qd.l d4 d4Var, @qd.l d4 d4Var2) {
            d4 d4VarA = c1.a();
            if (((v0) d4VarA).V(d4Var, d4Var2, i10)) {
                return d4VarA;
            }
            throw new IllegalArgumentException("Path.combine() failed.  This may be due an invalid path; in particular, check for NaN values.");
        }
    }

    /* JADX INFO: compiled from: Path.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        @qd.l
        @Deprecated
        public static d4 e(@qd.l d4 d4Var, @qd.l d4 d4Var2) {
            return d4.super.r(d4Var2);
        }

        @Deprecated
        public static void f(@qd.l d4 d4Var, @qd.l o0.j jVar, float f10, float f11, boolean z10) {
            d4.super.Q(jVar, f10, f11, z10);
        }

        @qd.l
        @Deprecated
        public static j4 g(@qd.l d4 d4Var) {
            return d4.super.iterator();
        }

        @qd.l
        @Deprecated
        public static j4 h(@qd.l d4 d4Var, @qd.l j4.a aVar, float f10) {
            return d4.c(d4Var, aVar, f10);
        }

        @qd.l
        @Deprecated
        public static d4 j(@qd.l d4 d4Var, @qd.l d4 d4Var2) {
            return d4.super.K(d4Var2);
        }

        @qd.l
        @Deprecated
        public static d4 k(@qd.l d4 d4Var, @qd.l d4 d4Var2) {
            return d4.h(d4Var, d4Var2);
        }

        @qd.l
        @Deprecated
        public static d4 l(@qd.l d4 d4Var, @qd.l d4 d4Var2) {
            return d4.super.b(d4Var2);
        }

        @Deprecated
        public static void m(@qd.l d4 d4Var, float f10, float f11, float f12, float f13) {
            d4.k(d4Var, f10, f11, f12, f13);
        }

        @Deprecated
        public static void n(@qd.l d4 d4Var, float f10, float f11, float f12, float f13) {
            d4.U(d4Var, f10, f11, f12, f13);
        }

        @Deprecated
        public static void o(@qd.l d4 d4Var) {
            d4.G(d4Var);
        }

        @Deprecated
        public static void p(@qd.l d4 d4Var, @qd.l float[] fArr) {
            d4Var.getClass();
        }

        @qd.l
        @Deprecated
        public static d4 q(@qd.l d4 d4Var, @qd.l d4 d4Var2) {
            return d4.super.P(d4Var2);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Path.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/graphics/d4$c;", "", "<init>", "(Ljava/lang/String;I)V", "CounterClockwise", "Clockwise", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c CounterClockwise = new c("CounterClockwise", 0);
        public static final c Clockwise = new c("Clockwise", 1);

        static {
            c[] cVarArrA = a();
            $VALUES = cVarArrA;
            $ENTRIES = EnumEntriesKt.c(cVarArrA);
        }

        private c(String str, int i10) {
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{CounterClockwise, Clockwise};
        }

        @qd.l
        public static EnumEntries<c> b() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    static /* synthetic */ void A(d4 d4Var, o0.l lVar, c cVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i10 & 2) != 0) {
            cVar = c.CounterClockwise;
        }
        d4Var.F(lVar, cVar);
    }

    static void G(d4 d4Var) {
        d4Var.reset();
    }

    static /* synthetic */ void R(d4 d4Var, o0.j jVar, c cVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addOval");
        }
        if ((i10 & 2) != 0) {
            cVar = c.CounterClockwise;
        }
        d4Var.q(jVar, cVar);
    }

    static void U(d4 d4Var, float f10, float f11, float f12, float f13) {
        d4Var.g(f10, f11, f12, f13);
    }

    static j4 c(d4 d4Var, j4.a aVar, float f10) {
        d4Var.getClass();
        return new y0(d4Var, aVar, f10);
    }

    static d4 h(d4 d4Var, d4 d4Var2) {
        return d4Var.b(d4Var2);
    }

    static void k(d4 d4Var, float f10, float f11, float f12, float f13) {
        d4Var.L(f10, f11, f12, f13);
    }

    static /* synthetic */ void s(d4 d4Var, o0.j jVar, c cVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i10 & 2) != 0) {
            cVar = c.CounterClockwise;
        }
        d4Var.t(jVar, cVar);
    }

    static /* synthetic */ j4 v(d4 d4Var, j4.a aVar, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: iterator");
        }
        if ((i10 & 2) != 0) {
            f10 = 0.25f;
        }
        return d4Var.M(aVar, f10);
    }

    static void z(d4 d4Var, d4 d4Var2, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114491c;
        }
        d4Var.H(d4Var2, j10);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Prefer usage of addRect() with a winding direction", replaceWith = @ReplaceWith(expression = "addRect(rect)", imports = {}))
    /* synthetic */ void B(o0.j jVar);

    void C(@qd.l o0.j jVar, float f10, float f11);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Prefer usage of addOval() with a winding direction", replaceWith = @ReplaceWith(expression = "addOval(oval)", imports = {}))
    /* synthetic */ void D(o0.j jVar);

    void E(float f10, float f11);

    void F(@qd.l o0.l lVar, @qd.l c cVar);

    void H(@qd.l d4 d4Var, long j10);

    void I(float f10, float f11);

    boolean J();

    @qd.l
    default d4 K(@qd.l d4 d4Var) {
        d4 d4VarA = c1.a();
        m4.f32758b.getClass();
        ((v0) d4VarA).V(this, d4Var, m4.f32759c);
        return d4VarA;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use quadraticTo() for consistency with cubicTo()", replaceWith = @ReplaceWith(expression = "quadraticTo(x1, y1, x2, y2)", imports = {}))
    void L(float f10, float f11, float f12, float f13);

    @qd.l
    default j4 M(@qd.l j4.a aVar, float f10) {
        return new y0(this, aVar, f10);
    }

    void N(int i10);

    default void O(float f10, float f11, float f12, float f13) {
        L(f10, f11, f12, f13);
    }

    @qd.l
    default d4 P(@qd.l d4 d4Var) {
        d4 d4VarA = c1.a();
        m4.f32758b.getClass();
        ((v0) d4VarA).V(this, d4Var, m4.f32762f);
        return d4VarA;
    }

    default void Q(@qd.l o0.j jVar, float f10, float f11, boolean z10) {
        d(jVar, f10 * 57.29578f, f11 * 57.29578f, z10);
    }

    void T(float f10, float f11, float f12, float f13, float f14, float f15);

    boolean V(@qd.l d4 d4Var, @qd.l d4 d4Var2, int i10);

    void W(float f10, float f11);

    void X(@qd.l o0.j jVar, float f10, float f11);

    default void a(@qd.l float[] fArr) {
    }

    @qd.l
    default d4 b(@qd.l d4 d4Var) {
        d4 d4VarA = c1.a();
        m4.f32758b.getClass();
        ((v0) d4VarA).V(this, d4Var, m4.f32761e);
        return d4VarA;
    }

    void close();

    void d(@qd.l o0.j jVar, float f10, float f11, boolean z10);

    void e(float f10, float f11);

    void f(float f10, float f11, float f12, float f13, float f14, float f15);

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use relativeQuadraticTo() for consistency with relativeCubicTo()", replaceWith = @ReplaceWith(expression = "relativeQuadraticTo(dx1, dy1, dx2, dy2)", imports = {}))
    void g(float f10, float f11, float f12, float f13);

    @qd.l
    o0.j getBounds();

    boolean isEmpty();

    @qd.l
    default j4 iterator() {
        return z0.b(this, null, 0.0f, 6, null);
    }

    void m(long j10);

    default void p(float f10, float f11, float f12, float f13) {
        g(f10, f11, f12, f13);
    }

    void q(@qd.l o0.j jVar, @qd.l c cVar);

    @qd.l
    default d4 r(@qd.l d4 d4Var) {
        d4 d4VarA = c1.a();
        m4.f32758b.getClass();
        ((v0) d4VarA).V(this, d4Var, m4.f32760d);
        return d4VarA;
    }

    void reset();

    default void rewind() {
        reset();
    }

    void t(@qd.l o0.j jVar, @qd.l c cVar);

    @qd.l
    default d4 w(@qd.l d4 d4Var) {
        return b(d4Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Prefer usage of addRoundRect() with a winding direction", replaceWith = @ReplaceWith(expression = "addRoundRect(roundRect)", imports = {}))
    /* synthetic */ void x(o0.l lVar);

    int y();
}