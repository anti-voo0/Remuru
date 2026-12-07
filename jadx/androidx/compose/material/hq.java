package androidx.compose.material;

import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.f;
import androidx.profileinstaller.n;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÏ\u0001\u0010!\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b!\u0010\"\u001aÃ\u0001\u0010#\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b#\u0010$\u001aã\u0001\u0010)\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b)\u0010*\u001aÙ\u0001\u0010+\u001a\u00020\u001d2\u0006\u0010\u0001\u001a\u00020%2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020'0&2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\b\b\u0002\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b+\u0010,\u001a*\u00101\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001f2\u0011\u00100\u001a\r\u0012\u0004\u0012\u00020\u001d0.¢\u0006\u0002\b/H\u0007¢\u0006\u0004\b1\u00102\u001a\u001f\u00105\u001a\u00020%2\u0006\u0010\u0001\u001a\u00020%2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106\u001a\u000f\u00107\u001a\u000203H\u0003¢\u0006\u0004\b7\u00108\"\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001f098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"", "text", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/unit/a0;", "fontSize", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/y;", "fontFamily", "letterSpacing", "Landroidx/compose/ui/text/style/n;", "textDecoration", "Landroidx/compose/ui/text/style/l;", "textAlign", "lineHeight", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Lkotlin/Function1;", "Landroidx/compose/ui/text/m4;", "", "onTextLayout", "Landroidx/compose/ui/text/v4;", "style", "o", "(Ljava/lang/String;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "q", "(Ljava/lang/String;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/text/f;", "", "Landroidx/compose/foundation/text/y4;", "inlineContent", "p", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "n", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZILjava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V", "value", "Lkotlin/Function0;", "Landroidx/compose/runtime/q;", "content", "l", "(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/text/n4;", "linkStyles", "y", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/n4;)Landroidx/compose/ui/text/f;", "B", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/n4;", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "A", "()Landroidx/compose/runtime/g6;", "LocalTextStyle", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Text.kt\nandroidx/compose/material/TextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,440:1\n75#2:441\n75#2:442\n75#2:443\n75#2:458\n75#2:465\n75#2:466\n75#2:467\n75#2:488\n75#2:489\n635#3:444\n635#3:445\n635#3:468\n635#3:469\n1047#4,6:446\n1047#4,6:452\n1047#4,6:459\n1047#4,6:470\n1047#4,6:476\n1047#4,6:482\n1047#4,6:490\n*S KotlinDebug\n*F\n+ 1 Text.kt\nandroidx/compose/material/TextKt\n*L\n115#1:441\n134#1:442\n135#1:443\n189#1:458\n288#1:465\n307#1:466\n308#1:467\n368#1:488\n411#1:489\n137#1:444\n139#1:445\n310#1:468\n312#1:469\n164#1:446,6\n188#1:452,6\n287#1:459,6\n320#1:470,6\n342#1:476,6\n367#1:482,6\n434#1:490,6\n*E\n"})
public final class hq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<androidx.compose.ui.text.v4> f17525a = new androidx.compose.runtime.v1(androidx.compose.runtime.t8.A(), new aq());

    /* JADX INFO: compiled from: Text.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements androidx.compose.ui.graphics.o2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f17526a;

        a(long j10) {
            this.f17526a = j10;
        }

        @Override // androidx.compose.ui.graphics.o2
        public final long a() {
            return this.f17526a;
        }
    }

    /* JADX INFO: compiled from: Text.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements androidx.compose.ui.graphics.o2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f17527a;

        b(long j10) {
            this.f17527a = j10;
        }

        @Override // androidx.compose.ui.graphics.o2
        public final long a() {
            return this.f17527a;
        }
    }

    @qd.l
    public static final androidx.compose.runtime.g6<androidx.compose.ui.text.v4> A() {
        return f17525a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 19440, key = 853203714, startOffset = 19169)
    @androidx.compose.runtime.q
    private static final androidx.compose.ui.text.n4 B(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(853203714, i10, -1, "androidx.compose.material.rememberTextLinkStyles (Text.kt:431)");
        }
        long j10 = sc.f19294a.a(h0Var, 6).j();
        boolean zU = h0Var.U(j10);
        Object objR0 = h0Var.r0();
        if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            androidx.compose.ui.text.style.n.f37056b.getClass();
            androidx.compose.ui.text.n4 n4Var = new androidx.compose.ui.text.n4(new androidx.compose.ui.text.z3(j10, 0L, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, androidx.compose.ui.text.style.n.f37059e, (androidx.compose.ui.graphics.h5) null, (androidx.compose.ui.text.z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 61438, (DefaultConstructorMarker) null), null, null, null, 14, null);
            h0Var.h0(n4Var);
            objR0 = n4Var;
        }
        androidx.compose.ui.text.n4 n4Var2 = (androidx.compose.ui.text.n4) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return n4Var2;
    }

    public static androidx.compose.ui.text.v4 c() {
        return tq.e();
    }

    public static Unit e(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    public static Unit h(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    public static Unit j(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.text.v4 k() {
        return tq.e();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 18556, key = -13499697, startOffset = 18338)
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void l(@qd.l final androidx.compose.ui.text.v4 v4Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-13499697);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(v4Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-13499697, i11, -1, "androidx.compose.material.ProvideTextStyle (Text.kt:409)");
            }
            androidx.compose.runtime.g6<androidx.compose.ui.text.v4> g6Var = f17525a;
            androidx.compose.runtime.y0.f(g6Var.e(((androidx.compose.ui.text.v4) h0VarA0.f0(g6Var)).e0(v4Var)), function2, h0VarA0, (i11 & org.objectweb.asm.w.Y1) | androidx.compose.runtime.h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.gq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return hq.m(v4Var, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.text.v4 v4Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        l(v4Var, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0134  */
    @androidx.compose.runtime.internal.k0(endOffset = 17496, key = -422393234, startOffset = 16426)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n(final androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, Map map, Function1 function1, androidx.compose.ui.text.v4 v4Var, androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        int i16;
        long j14;
        int i17;
        int i18;
        long j15;
        int i19;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i20;
        androidx.compose.ui.text.font.v0 v0Var2;
        int i21;
        androidx.compose.ui.text.font.y yVar2;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        boolean z11;
        int i34;
        int i35;
        int i36;
        int i37;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.text.style.l lVar2;
        final int i38;
        final int i39;
        final Map map2;
        final Function1 function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final boolean z12;
        final long j16;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final long j17;
        final androidx.compose.ui.text.font.v0 v0Var3;
        final androidx.compose.ui.text.font.y yVar3;
        final long j18;
        final androidx.compose.ui.text.style.n nVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        long j20;
        long j21;
        int i40;
        boolean z13;
        androidx.compose.ui.g0 g0Var3;
        int i41;
        Function1 function13;
        androidx.compose.ui.text.v4 v4Var3;
        int i42;
        long j22;
        Function1 function14;
        Map map3;
        androidx.compose.ui.text.style.l lVar3;
        androidx.compose.ui.g0 g0Var4;
        int i43;
        long j23;
        long j24;
        androidx.compose.ui.text.font.v0 v0Var4;
        androidx.compose.ui.text.font.y yVar4;
        androidx.compose.ui.text.style.n nVar3;
        long j25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-422393234);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(fVar) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        int i44 = i14 & 2;
        if (i44 != 0) {
            i15 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                i15 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i17 = i15 | androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                int i45 = i15;
                j14 = j10;
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i45 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i17 = i45;
            }
            i18 = i14 & 8;
            if (i18 == 0) {
                i17 |= 3072;
                j15 = j11;
            } else {
                j15 = j11;
                if ((i12 & 3072) == 0) {
                    i17 |= h0VarA0.U(j15) ? 2048 : 1024;
                }
            }
            i19 = i14 & 16;
            if (i19 == 0) {
                i17 |= 24576;
            } else {
                if ((i12 & 24576) == 0) {
                    q0Var2 = q0Var;
                    i17 |= h0VarA0.M(q0Var2) ? 16384 : 8192;
                }
                i20 = i14 & 32;
                if (i20 != 0) {
                    i17 |= n.c.f61245m;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i12 & n.c.f61245m) == 0) {
                        i17 |= h0VarA0.M(v0Var2) ? 131072 : 65536;
                    }
                }
                i21 = i14 & 64;
                int i46 = 524288;
                if (i21 != 0) {
                    i17 |= 1572864;
                    yVar2 = yVar;
                } else {
                    yVar2 = yVar;
                    if ((i12 & 1572864) == 0) {
                        i17 |= h0VarA0.M(yVar2) ? 1048576 : 524288;
                    }
                }
                i22 = i14 & 128;
                if (i22 != 0) {
                    i17 |= 12582912;
                } else {
                    if ((i12 & 12582912) == 0) {
                        i23 = i17 | (h0VarA0.U(j12) ? 8388608 : 4194304);
                    }
                    i24 = i14 & 256;
                    if (i24 == 0) {
                        i23 |= 100663296;
                    } else {
                        if ((i12 & 100663296) == 0) {
                            i25 = i24;
                            i23 |= h0VarA0.M(nVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i26 = i14 & 512;
                        if (i26 != 0) {
                            i23 |= 805306368;
                            i27 = i26;
                        } else if ((i12 & 805306368) == 0) {
                            i27 = i26;
                            i23 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                        } else {
                            i27 = i26;
                        }
                        i28 = i23;
                        i29 = i14 & 1024;
                        if (i29 != 0) {
                            i30 = i13 | 6;
                        } else if ((i13 & 6) == 0) {
                            i30 = i13 | (h0VarA0.U(j13) ? 4 : 2);
                        } else {
                            i30 = i13;
                        }
                        i31 = i14 & 2048;
                        if (i31 != 0) {
                            i30 |= 48;
                            i32 = i31;
                        } else if ((i13 & 48) == 0) {
                            i32 = i31;
                            i30 |= h0VarA0.T(i10) ? 32 : 16;
                        } else {
                            i32 = i31;
                        }
                        int i47 = i30;
                        i33 = i14 & 4096;
                        if (i33 != 0) {
                            i47 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                z11 = z10;
                                i47 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i34 = i14 & 8192;
                            if (i34 == 0) {
                                i35 = i47 | 3072;
                            } else {
                                int i48 = i47;
                                if ((i13 & 3072) == 0) {
                                    i35 = i48 | (h0VarA0.T(i11) ? 2048 : 1024);
                                } else {
                                    i35 = i48;
                                }
                            }
                            i36 = i14 & 16384;
                            if (i36 != 0) {
                                if ((i13 & 24576) == 0) {
                                    i35 |= h0VarA0.t0(map) ? 16384 : 8192;
                                }
                                i37 = i14 & 32768;
                                if (i37 != 0) {
                                    i35 |= n.c.f61245m;
                                } else if ((i13 & n.c.f61245m) == 0) {
                                    i35 |= h0VarA0.t0(function1) ? 131072 : 65536;
                                }
                                if ((i13 & 1572864) == 0) {
                                    if ((i14 & 65536) == 0 && h0VarA0.M(v4Var)) {
                                        i46 = 1048576;
                                    }
                                    i35 |= i46;
                                }
                                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                                    h0VarA0.u0();
                                    if ((i12 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var5 = i44 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        if (i16 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i18 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j15 = androidx.compose.ui.unit.a0.f37196d;
                                        }
                                        if (i19 != 0) {
                                            q0Var2 = null;
                                        }
                                        if (i20 != 0) {
                                            v0Var2 = null;
                                        }
                                        if (i21 != 0) {
                                            yVar2 = null;
                                        }
                                        if (i22 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i25 != 0 ? null : nVar;
                                        androidx.compose.ui.text.style.l lVar4 = i27 == 0 ? lVar : null;
                                        if (i29 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j13;
                                        }
                                        if (i32 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i40 = androidx.compose.ui.text.style.z.f37098c;
                                        } else {
                                            i40 = i10;
                                        }
                                        z13 = i33 == 0 ? z11 : true;
                                        int i49 = i34 != 0 ? Integer.MAX_VALUE : i11;
                                        Map mapZ = i36 != 0 ? MapsKt.z() : map;
                                        if (i37 != 0) {
                                            i41 = -3670017;
                                            Object objR0 = h0VarA0.r0();
                                            g0Var3 = g0Var5;
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = new dq();
                                                h0VarA0.h0(objR0);
                                            }
                                            function13 = (Function1) objR0;
                                        } else {
                                            g0Var3 = g0Var5;
                                            i41 = -3670017;
                                            function13 = function1;
                                        }
                                        if ((i14 & 65536) != 0) {
                                            i35 &= i41;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f17525a);
                                        } else {
                                            v4Var3 = v4Var;
                                        }
                                        i42 = i40;
                                        j22 = j21;
                                        function14 = function13;
                                        map3 = mapZ;
                                        lVar3 = lVar4;
                                        g0Var4 = g0Var3;
                                        long j26 = j20;
                                        i43 = i49;
                                        j23 = j14;
                                        j24 = j15;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        nVar3 = nVar4;
                                        j25 = j26;
                                    } else {
                                        h0VarA0.E();
                                        if ((i14 & 65536) != 0) {
                                            i35 &= -3670017;
                                        }
                                        g0Var4 = g0Var;
                                        lVar3 = lVar;
                                        j22 = j13;
                                        i42 = i10;
                                        i43 = i11;
                                        map3 = map;
                                        function14 = function1;
                                        v4Var3 = v4Var;
                                        z13 = z11;
                                        j23 = j14;
                                        j24 = j15;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        j25 = j12;
                                        nVar3 = nVar;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-422393234, i28, i35, "androidx.compose.material.Text (Text.kt:368)");
                                    }
                                    int i50 = i35 << 3;
                                    h0Var2 = h0VarA0;
                                    p(fVar, g0Var4, j23, j24, q0Var2, v0Var4, yVar4, j25, nVar3, lVar3, j22, i42, z13, i43, 1, map3, function14, v4Var3, h0Var2, i28 & 2147483646, (i35 & 14) | 24576 | (i35 & org.objectweb.asm.w.Y1) | (i35 & 896) | (i35 & 7168) | (458752 & i50) | (3670016 & i50) | (i50 & 29360128), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var4;
                                    j16 = j23;
                                    j17 = j24;
                                    q0Var3 = q0Var2;
                                    v0Var3 = v0Var4;
                                    yVar3 = yVar4;
                                    j18 = j25;
                                    nVar2 = nVar3;
                                    lVar2 = lVar3;
                                    j19 = j22;
                                    i38 = i42;
                                    z12 = z13;
                                    i39 = i43;
                                    map2 = map3;
                                    function12 = function14;
                                    v4Var2 = v4Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    lVar2 = lVar;
                                    i38 = i10;
                                    i39 = i11;
                                    map2 = map;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    z12 = z11;
                                    j16 = j14;
                                    q0Var3 = q0Var2;
                                    j17 = j15;
                                    v0Var3 = v0Var2;
                                    yVar3 = yVar2;
                                    j18 = j12;
                                    nVar2 = nVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.eq
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return hq.v(fVar, g0Var2, j16, j17, q0Var3, v0Var3, yVar3, j18, nVar2, lVar2, j19, i38, z12, i39, map2, function12, v4Var2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i35 |= 24576;
                            i37 = i14 & 32768;
                            if (i37 != 0) {
                            }
                            if ((i13 & 1572864) == 0) {
                            }
                            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        z11 = z10;
                        i34 = i14 & 8192;
                        if (i34 == 0) {
                        }
                        i36 = i14 & 16384;
                        if (i36 != 0) {
                        }
                        i37 = i14 & 32768;
                        if (i37 != 0) {
                        }
                        if ((i13 & 1572864) == 0) {
                        }
                        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i25 = i24;
                    i26 = i14 & 512;
                    if (i26 != 0) {
                    }
                    i28 = i23;
                    i29 = i14 & 1024;
                    if (i29 != 0) {
                    }
                    i31 = i14 & 2048;
                    if (i31 != 0) {
                    }
                    int i472 = i30;
                    i33 = i14 & 4096;
                    if (i33 != 0) {
                    }
                    z11 = z10;
                    i34 = i14 & 8192;
                    if (i34 == 0) {
                    }
                    i36 = i14 & 16384;
                    if (i36 != 0) {
                    }
                    i37 = i14 & 32768;
                    if (i37 != 0) {
                    }
                    if ((i13 & 1572864) == 0) {
                    }
                    if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i23 = i17;
                i24 = i14 & 256;
                if (i24 == 0) {
                }
                i25 = i24;
                i26 = i14 & 512;
                if (i26 != 0) {
                }
                i28 = i23;
                i29 = i14 & 1024;
                if (i29 != 0) {
                }
                i31 = i14 & 2048;
                if (i31 != 0) {
                }
                int i4722 = i30;
                i33 = i14 & 4096;
                if (i33 != 0) {
                }
                z11 = z10;
                i34 = i14 & 8192;
                if (i34 == 0) {
                }
                i36 = i14 & 16384;
                if (i36 != 0) {
                }
                i37 = i14 & 32768;
                if (i37 != 0) {
                }
                if ((i13 & 1572864) == 0) {
                }
                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            q0Var2 = q0Var;
            i20 = i14 & 32;
            if (i20 != 0) {
            }
            i21 = i14 & 64;
            int i462 = 524288;
            if (i21 != 0) {
            }
            i22 = i14 & 128;
            if (i22 != 0) {
            }
            i23 = i17;
            i24 = i14 & 256;
            if (i24 == 0) {
            }
            i25 = i24;
            i26 = i14 & 512;
            if (i26 != 0) {
            }
            i28 = i23;
            i29 = i14 & 1024;
            if (i29 != 0) {
            }
            i31 = i14 & 2048;
            if (i31 != 0) {
            }
            int i47222 = i30;
            i33 = i14 & 4096;
            if (i33 != 0) {
            }
            z11 = z10;
            i34 = i14 & 8192;
            if (i34 == 0) {
            }
            i36 = i14 & 16384;
            if (i36 != 0) {
            }
            i37 = i14 & 32768;
            if (i37 != 0) {
            }
            if ((i13 & 1572864) == 0) {
            }
            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        i18 = i14 & 8;
        if (i18 == 0) {
        }
        i19 = i14 & 16;
        if (i19 == 0) {
        }
        q0Var2 = q0Var;
        i20 = i14 & 32;
        if (i20 != 0) {
        }
        i21 = i14 & 64;
        int i4622 = 524288;
        if (i21 != 0) {
        }
        i22 = i14 & 128;
        if (i22 != 0) {
        }
        i23 = i17;
        i24 = i14 & 256;
        if (i24 == 0) {
        }
        i25 = i24;
        i26 = i14 & 512;
        if (i26 != 0) {
        }
        i28 = i23;
        i29 = i14 & 1024;
        if (i29 != 0) {
        }
        i31 = i14 & 2048;
        if (i31 != 0) {
        }
        int i472222 = i30;
        i33 = i14 & 4096;
        if (i33 != 0) {
        }
        z11 = z10;
        i34 = i14 & 8192;
        if (i34 == 0) {
        }
        i36 = i14 & 16384;
        if (i36 != 0) {
        }
        i37 = i14 & 32768;
        if (i37 != 0) {
        }
        if ((i13 & 1572864) == 0) {
        }
        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (599187 & i35) == 599186) ? false : true, i28 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:273:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0134  */
    @androidx.compose.runtime.internal.k0(endOffset = 8184, key = 1028090691, startOffset = 5311)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@qd.l final String str, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.y yVar, long j12, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function1, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i13, final int i14, final int i15) {
        int i16;
        int i17;
        long j14;
        int i18;
        int i19;
        long j15;
        int i20;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i21;
        androidx.compose.ui.text.font.v0 v0Var2;
        int i22;
        androidx.compose.ui.text.font.y yVar2;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        boolean z11;
        int i35;
        int i36;
        int i37;
        int i38;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.text.style.l lVar2;
        final int i39;
        final int i40;
        final int i41;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final boolean z12;
        final long j16;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final long j17;
        final androidx.compose.ui.text.font.v0 v0Var3;
        final androidx.compose.ui.text.font.y yVar3;
        final long j18;
        final androidx.compose.ui.text.style.n nVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        long j20;
        androidx.compose.ui.text.style.l lVar3;
        long j21;
        int i42;
        int i43;
        int i44;
        Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        androidx.compose.ui.text.v4 v4Var3;
        androidx.compose.ui.text.font.q0 q0Var4;
        long j22;
        androidx.compose.ui.text.style.n nVar3;
        androidx.compose.ui.text.font.v0 v0Var4;
        androidx.compose.ui.text.font.y yVar4;
        long j23;
        long j24;
        int iO;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1028090691);
        if ((i13 & 6) == 0) {
            i16 = (h0VarA0.M(str) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i45 = i15 & 2;
        if (i45 != 0) {
            i16 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                i16 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 == 0) {
                i18 = i16 | androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                int i46 = i16;
                j14 = j10;
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i46 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i18 = i46;
            }
            i19 = i15 & 8;
            if (i19 == 0) {
                i18 |= 3072;
                j15 = j11;
            } else {
                j15 = j11;
                if ((i13 & 3072) == 0) {
                    i18 |= h0VarA0.U(j15) ? 2048 : 1024;
                }
            }
            i20 = i15 & 16;
            if (i20 == 0) {
                i18 |= 24576;
            } else {
                if ((i13 & 24576) == 0) {
                    q0Var2 = q0Var;
                    i18 |= h0VarA0.M(q0Var2) ? 16384 : 8192;
                }
                i21 = i15 & 32;
                if (i21 != 0) {
                    i18 |= n.c.f61245m;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i13 & n.c.f61245m) == 0) {
                        i18 |= h0VarA0.M(v0Var2) ? 131072 : 65536;
                    }
                }
                i22 = i15 & 64;
                int i47 = 524288;
                if (i22 != 0) {
                    i18 |= 1572864;
                    yVar2 = yVar;
                } else {
                    yVar2 = yVar;
                    if ((i13 & 1572864) == 0) {
                        i18 |= h0VarA0.M(yVar2) ? 1048576 : 524288;
                    }
                }
                i23 = i15 & 128;
                if (i23 != 0) {
                    i18 |= 12582912;
                } else {
                    if ((i13 & 12582912) == 0) {
                        i24 = i18 | (h0VarA0.U(j12) ? 8388608 : 4194304);
                    }
                    i25 = i15 & 256;
                    if (i25 == 0) {
                        i24 |= 100663296;
                    } else {
                        if ((i13 & 100663296) == 0) {
                            i26 = i25;
                            i24 |= h0VarA0.M(nVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i27 = i15 & 512;
                        if (i27 != 0) {
                            i24 |= 805306368;
                            i28 = i27;
                        } else if ((i13 & 805306368) == 0) {
                            i28 = i27;
                            i24 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                        } else {
                            i28 = i27;
                        }
                        i29 = i24;
                        i30 = i15 & 1024;
                        if (i30 != 0) {
                            i31 = i14 | 6;
                        } else if ((i14 & 6) == 0) {
                            i31 = i14 | (h0VarA0.U(j13) ? 4 : 2);
                        } else {
                            i31 = i14;
                        }
                        i32 = i15 & 2048;
                        if (i32 != 0) {
                            i31 |= 48;
                            i33 = i32;
                        } else if ((i14 & 48) == 0) {
                            i33 = i32;
                            i31 |= h0VarA0.T(i10) ? 32 : 16;
                        } else {
                            i33 = i32;
                        }
                        int i48 = i31;
                        i34 = i15 & 4096;
                        if (i34 != 0) {
                            i48 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                                z11 = z10;
                                i48 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i35 = i15 & 8192;
                            if (i35 == 0) {
                                i36 = i48 | 3072;
                            } else {
                                int i49 = i48;
                                if ((i14 & 3072) == 0) {
                                    i36 = i49 | (h0VarA0.T(i11) ? 2048 : 1024);
                                } else {
                                    i36 = i49;
                                }
                            }
                            i37 = i15 & 16384;
                            if (i37 != 0) {
                                if ((i14 & 24576) == 0) {
                                    i36 |= h0VarA0.T(i12) ? 16384 : 8192;
                                }
                                i38 = i15 & 32768;
                                if (i38 != 0) {
                                    i36 |= n.c.f61245m;
                                } else if ((i14 & n.c.f61245m) == 0) {
                                    i36 |= h0VarA0.t0(function1) ? 131072 : 65536;
                                }
                                if ((i14 & 1572864) == 0) {
                                    if ((i15 & 65536) == 0 && h0VarA0.M(v4Var)) {
                                        i47 = 1048576;
                                    }
                                    i36 |= i47;
                                }
                                if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                                    h0VarA0.u0();
                                    if ((i13 & 1) == 0 || h0VarA0.H()) {
                                        g0Var3 = i45 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        if (i17 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i19 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j15 = androidx.compose.ui.unit.a0.f37196d;
                                        }
                                        if (i20 != 0) {
                                            q0Var2 = null;
                                        }
                                        if (i21 != 0) {
                                            v0Var2 = null;
                                        }
                                        if (i22 != 0) {
                                            yVar2 = null;
                                        }
                                        if (i23 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i26 != 0 ? null : nVar;
                                        lVar3 = i28 != 0 ? null : lVar;
                                        if (i30 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j13;
                                        }
                                        if (i33 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i42 = androidx.compose.ui.text.style.z.f37098c;
                                        } else {
                                            i42 = i10;
                                        }
                                        if (i34 != 0) {
                                            z11 = true;
                                        }
                                        i43 = i35 != 0 ? Integer.MAX_VALUE : i11;
                                        i44 = i37 == 0 ? i12 : 1;
                                        function13 = i38 == 0 ? function1 : null;
                                        if ((i15 & 65536) != 0) {
                                            i36 &= -3670017;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f17525a);
                                        } else {
                                            v4Var3 = v4Var;
                                        }
                                        q0Var4 = q0Var2;
                                        j22 = j15;
                                        nVar3 = nVar4;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        j23 = j20;
                                        j24 = j21;
                                    } else {
                                        h0VarA0.E();
                                        if ((i15 & 65536) != 0) {
                                            i36 &= -3670017;
                                        }
                                        g0Var3 = g0Var;
                                        j23 = j12;
                                        nVar3 = nVar;
                                        lVar3 = lVar;
                                        j24 = j13;
                                        i42 = i10;
                                        i43 = i11;
                                        i44 = i12;
                                        function13 = function1;
                                        v4Var3 = v4Var;
                                        q0Var4 = q0Var2;
                                        j22 = j15;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1028090691, i29, i36, "androidx.compose.material.Text (Text.kt:115)");
                                    }
                                    long jT = j14 != 16 ? j14 : v4Var3.t() != 16 ? v4Var3.t() : androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M(), ((Number) h0VarA0.f0(c7.c())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                                    if (lVar3 != null) {
                                        iO = lVar3.o();
                                    } else {
                                        androidx.compose.ui.text.style.l.f37047b.getClass();
                                        iO = androidx.compose.ui.text.style.l.f37054i;
                                    }
                                    androidx.compose.ui.text.v4 v4VarJ0 = androidx.compose.ui.text.v4.j0(v4Var3, 0L, j22, v0Var4, q0Var4, null, yVar4, null, j23, null, null, null, 0L, nVar3, null, null, iO, 0, j24, null, null, 0, 0, null, null, 16609105, null);
                                    boolean zU = h0VarA0.U(jT);
                                    Object objR0 = h0VarA0.r0();
                                    if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new a(jT);
                                        h0VarA0.h0(objR0);
                                    }
                                    int i50 = (i29 & 126) | ((i36 >> 6) & 7168);
                                    int i51 = i36 << 9;
                                    androidx.compose.foundation.text.y1.A(str, g0Var3, v4VarJ0, function13, i42, z11, i43, i44, (androidx.compose.ui.graphics.o2) objR0, null, h0VarA0, i50 | (57344 & i51) | (458752 & i51) | (3670016 & i51) | (i51 & 29360128), 512);
                                    h0Var2 = h0VarA0;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var3;
                                    j16 = j14;
                                    lVar2 = lVar3;
                                    i40 = i43;
                                    i41 = i44;
                                    i39 = i42;
                                    v4Var2 = v4Var3;
                                    v0Var3 = v0Var4;
                                    q0Var3 = q0Var4;
                                    j18 = j23;
                                    nVar2 = nVar3;
                                    j19 = j24;
                                    z12 = z11;
                                    function12 = function13;
                                    j17 = j22;
                                    yVar3 = yVar4;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    lVar2 = lVar;
                                    i39 = i10;
                                    i40 = i11;
                                    i41 = i12;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    z12 = z11;
                                    j16 = j14;
                                    q0Var3 = q0Var2;
                                    j17 = j15;
                                    v0Var3 = v0Var2;
                                    yVar3 = yVar2;
                                    j18 = j12;
                                    nVar2 = nVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.fq
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return hq.t(str, g0Var2, j16, j17, q0Var3, v0Var3, yVar3, j18, nVar2, lVar2, j19, i39, z12, i40, i41, function12, v4Var2, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i36 |= 24576;
                            i38 = i15 & 32768;
                            if (i38 != 0) {
                            }
                            if ((i14 & 1572864) == 0) {
                            }
                            if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        z11 = z10;
                        i35 = i15 & 8192;
                        if (i35 == 0) {
                        }
                        i37 = i15 & 16384;
                        if (i37 != 0) {
                        }
                        i38 = i15 & 32768;
                        if (i38 != 0) {
                        }
                        if ((i14 & 1572864) == 0) {
                        }
                        if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i26 = i25;
                    i27 = i15 & 512;
                    if (i27 != 0) {
                    }
                    i29 = i24;
                    i30 = i15 & 1024;
                    if (i30 != 0) {
                    }
                    i32 = i15 & 2048;
                    if (i32 != 0) {
                    }
                    int i482 = i31;
                    i34 = i15 & 4096;
                    if (i34 != 0) {
                    }
                    z11 = z10;
                    i35 = i15 & 8192;
                    if (i35 == 0) {
                    }
                    i37 = i15 & 16384;
                    if (i37 != 0) {
                    }
                    i38 = i15 & 32768;
                    if (i38 != 0) {
                    }
                    if ((i14 & 1572864) == 0) {
                    }
                    if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i24 = i18;
                i25 = i15 & 256;
                if (i25 == 0) {
                }
                i26 = i25;
                i27 = i15 & 512;
                if (i27 != 0) {
                }
                i29 = i24;
                i30 = i15 & 1024;
                if (i30 != 0) {
                }
                i32 = i15 & 2048;
                if (i32 != 0) {
                }
                int i4822 = i31;
                i34 = i15 & 4096;
                if (i34 != 0) {
                }
                z11 = z10;
                i35 = i15 & 8192;
                if (i35 == 0) {
                }
                i37 = i15 & 16384;
                if (i37 != 0) {
                }
                i38 = i15 & 32768;
                if (i38 != 0) {
                }
                if ((i14 & 1572864) == 0) {
                }
                if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            q0Var2 = q0Var;
            i21 = i15 & 32;
            if (i21 != 0) {
            }
            i22 = i15 & 64;
            int i472 = 524288;
            if (i22 != 0) {
            }
            i23 = i15 & 128;
            if (i23 != 0) {
            }
            i24 = i18;
            i25 = i15 & 256;
            if (i25 == 0) {
            }
            i26 = i25;
            i27 = i15 & 512;
            if (i27 != 0) {
            }
            i29 = i24;
            i30 = i15 & 1024;
            if (i30 != 0) {
            }
            i32 = i15 & 2048;
            if (i32 != 0) {
            }
            int i48222 = i31;
            i34 = i15 & 4096;
            if (i34 != 0) {
            }
            z11 = z10;
            i35 = i15 & 8192;
            if (i35 == 0) {
            }
            i37 = i15 & 16384;
            if (i37 != 0) {
            }
            i38 = i15 & 32768;
            if (i38 != 0) {
            }
            if ((i14 & 1572864) == 0) {
            }
            if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i17 = i15 & 4;
        if (i17 == 0) {
        }
        i19 = i15 & 8;
        if (i19 == 0) {
        }
        i20 = i15 & 16;
        if (i20 == 0) {
        }
        q0Var2 = q0Var;
        i21 = i15 & 32;
        if (i21 != 0) {
        }
        i22 = i15 & 64;
        int i4722 = 524288;
        if (i22 != 0) {
        }
        i23 = i15 & 128;
        if (i23 != 0) {
        }
        i24 = i18;
        i25 = i15 & 256;
        if (i25 == 0) {
        }
        i26 = i25;
        i27 = i15 & 512;
        if (i27 != 0) {
        }
        i29 = i24;
        i30 = i15 & 1024;
        if (i30 != 0) {
        }
        i32 = i15 & 2048;
        if (i32 != 0) {
        }
        int i482222 = i31;
        i34 = i15 & 4096;
        if (i34 != 0) {
        }
        z11 = z10;
        i35 = i15 & 8192;
        if (i35 == 0) {
        }
        i37 = i15 & 16384;
        if (i37 != 0) {
        }
        i38 = i15 & 32768;
        if (i38 != 0) {
        }
        if ((i14 & 1572864) == 0) {
        }
        if (h0VarA0.r(((i29 & 306783379) == 306783378 && (599187 & i36) == 599186) ? false : true, i29 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0133  */
    @androidx.compose.runtime.internal.k0(endOffset = 16282, key = 744129681, startOffset = 13124)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@qd.l final androidx.compose.ui.text.f fVar, @qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m androidx.compose.ui.text.font.q0 q0Var, @qd.m androidx.compose.ui.text.font.v0 v0Var, @qd.m androidx.compose.ui.text.font.y yVar, long j12, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, @qd.m Map<String, androidx.compose.foundation.text.y4> map, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function1, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i13, final int i14, final int i15) {
        int i16;
        androidx.compose.ui.g0 g0Var2;
        int i17;
        long j14;
        int i18;
        long j15;
        int i19;
        int i20;
        final androidx.compose.ui.text.font.v0 v0Var2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        boolean z11;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.text.font.y yVar2;
        final androidx.compose.ui.text.style.l lVar2;
        final int i40;
        final int i41;
        final int i42;
        final Map<String, androidx.compose.foundation.text.y4> map2;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final boolean z12;
        final long j16;
        final androidx.compose.ui.g0 g0Var3;
        final long j17;
        final androidx.compose.ui.text.font.q0 q0Var2;
        final long j18;
        final androidx.compose.ui.text.style.n nVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        long j20;
        long j21;
        int i43;
        int i44;
        int i45;
        Map<String, androidx.compose.foundation.text.y4> mapZ;
        androidx.compose.ui.text.style.l lVar3;
        Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        androidx.compose.ui.text.v4 v4Var3;
        int i46;
        androidx.compose.ui.text.font.q0 q0Var3;
        androidx.compose.ui.text.font.v0 v0Var3;
        androidx.compose.ui.text.font.y yVar3;
        androidx.compose.ui.text.style.n nVar3;
        long j22;
        long j23;
        long j24;
        Function1<? super androidx.compose.ui.text.m4, Unit> function14;
        androidx.compose.ui.text.style.l lVar4;
        int iO;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(744129681);
        if ((i13 & 6) == 0) {
            i16 = (h0VarA0.M(fVar) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i47 = i15 & 2;
        if (i47 != 0) {
            i16 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i16 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 == 0) {
                i16 |= androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                j14 = j10;
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i16 |= h0VarA0.U(j14) ? 256 : 128;
                }
            }
            i18 = i15 & 8;
            if (i18 == 0) {
                i16 |= 3072;
                j15 = j11;
            } else {
                j15 = j11;
                if ((i13 & 3072) == 0) {
                    i16 |= h0VarA0.U(j15) ? 2048 : 1024;
                }
            }
            i19 = i15 & 16;
            if (i19 == 0) {
                i16 |= 24576;
            } else {
                if ((i13 & 24576) == 0) {
                    i16 |= h0VarA0.M(q0Var) ? 16384 : 8192;
                }
                i20 = i15 & 32;
                if (i20 != 0) {
                    i16 |= n.c.f61245m;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i13 & n.c.f61245m) == 0) {
                        i16 |= h0VarA0.M(v0Var2) ? 131072 : 65536;
                    }
                }
                i21 = i15 & 64;
                if (i21 != 0) {
                    i16 |= 1572864;
                } else if ((i13 & 1572864) == 0) {
                    i16 |= h0VarA0.M(yVar) ? 1048576 : 524288;
                }
                i22 = i15 & 128;
                int i48 = 4194304;
                if (i22 != 0) {
                    i16 |= 12582912;
                } else {
                    if ((i13 & 12582912) == 0) {
                        i23 = i16 | (h0VarA0.U(j12) ? 8388608 : 4194304);
                    }
                    i24 = i15 & 256;
                    if (i24 == 0) {
                        i23 |= 100663296;
                    } else {
                        if ((i13 & 100663296) == 0) {
                            i25 = i24;
                            i23 |= h0VarA0.M(nVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i26 = i15 & 512;
                        if (i26 != 0) {
                            i23 |= 805306368;
                            i27 = i26;
                        } else if ((i13 & 805306368) == 0) {
                            i27 = i26;
                            i23 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                        } else {
                            i27 = i26;
                        }
                        i28 = i23;
                        i29 = i15 & 1024;
                        if (i29 != 0) {
                            i30 = i14 | 6;
                        } else if ((i14 & 6) == 0) {
                            i30 = i14 | (h0VarA0.U(j13) ? 4 : 2);
                        } else {
                            i30 = i14;
                        }
                        i31 = i15 & 2048;
                        if (i31 != 0) {
                            i30 |= 48;
                            i32 = i31;
                        } else if ((i14 & 48) == 0) {
                            i32 = i31;
                            i30 |= h0VarA0.T(i10) ? 32 : 16;
                        } else {
                            i32 = i31;
                        }
                        int i49 = i30;
                        i33 = i15 & 4096;
                        if (i33 != 0) {
                            i49 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                                z11 = z10;
                                i49 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i34 = i15 & 8192;
                            if (i34 == 0) {
                                i35 = i49 | 3072;
                            } else {
                                int i50 = i49;
                                if ((i14 & 3072) == 0) {
                                    i35 = i50 | (h0VarA0.T(i11) ? 2048 : 1024);
                                } else {
                                    i35 = i50;
                                }
                            }
                            i36 = i15 & 16384;
                            if (i36 != 0) {
                                if ((i14 & 24576) == 0) {
                                    i35 |= h0VarA0.T(i12) ? 16384 : 8192;
                                }
                                i37 = i15 & 32768;
                                if (i37 != 0) {
                                    i35 |= n.c.f61245m;
                                } else if ((i14 & n.c.f61245m) == 0) {
                                    i35 |= h0VarA0.t0(map) ? 131072 : 65536;
                                }
                                i38 = i15 & 65536;
                                if (i38 != 0) {
                                    i35 |= 1572864;
                                } else if ((i14 & 1572864) == 0) {
                                    i35 |= h0VarA0.t0(function1) ? 1048576 : 524288;
                                }
                                if ((i14 & 12582912) == 0) {
                                    if ((i15 & 131072) == 0 && h0VarA0.M(v4Var)) {
                                        i48 = 8388608;
                                    }
                                    i35 |= i48;
                                }
                                i39 = i35;
                                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (i39 & 4793491) == 4793490) ? false : true, i28 & 1)) {
                                    h0VarA0.u0();
                                    if ((i13 & 1) == 0 || h0VarA0.H()) {
                                        if (i47 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i17 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i18 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j15 = androidx.compose.ui.unit.a0.f37196d;
                                        }
                                        androidx.compose.ui.text.font.q0 q0Var4 = i19 != 0 ? null : q0Var;
                                        if (i20 != 0) {
                                            v0Var2 = null;
                                        }
                                        androidx.compose.ui.text.font.y yVar4 = i21 != 0 ? null : yVar;
                                        if (i22 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i25 != 0 ? null : nVar;
                                        androidx.compose.ui.text.style.l lVar5 = i27 == 0 ? lVar : null;
                                        if (i29 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j13;
                                        }
                                        if (i32 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i43 = androidx.compose.ui.text.style.z.f37098c;
                                        } else {
                                            i43 = i10;
                                        }
                                        if (i33 != 0) {
                                            z11 = true;
                                        }
                                        i44 = i34 != 0 ? Integer.MAX_VALUE : i11;
                                        i45 = i36 != 0 ? 1 : i12;
                                        mapZ = i37 != 0 ? MapsKt.z() : map;
                                        if (i38 != 0) {
                                            Object objR0 = h0VarA0.r0();
                                            lVar3 = lVar5;
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = new bq();
                                                h0VarA0.h0(objR0);
                                            }
                                            function13 = (Function1) objR0;
                                        } else {
                                            lVar3 = lVar5;
                                            function13 = function1;
                                        }
                                        if ((i15 & 131072) != 0) {
                                            q0Var3 = q0Var4;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f17525a);
                                            v0Var3 = v0Var2;
                                            yVar3 = yVar4;
                                            nVar3 = nVar4;
                                            j22 = j15;
                                            i46 = i39 & (-29360129);
                                        } else {
                                            v4Var3 = v4Var;
                                            i46 = i39;
                                            q0Var3 = q0Var4;
                                            v0Var3 = v0Var2;
                                            yVar3 = yVar4;
                                            nVar3 = nVar4;
                                            j22 = j15;
                                        }
                                        j23 = j20;
                                        j24 = j21;
                                        function14 = function13;
                                        lVar4 = lVar3;
                                    } else {
                                        h0VarA0.E();
                                        if ((i15 & 131072) != 0) {
                                            q0Var3 = q0Var;
                                            yVar3 = yVar;
                                            j23 = j12;
                                            nVar3 = nVar;
                                            j24 = j13;
                                            i43 = i10;
                                            i44 = i11;
                                            i45 = i12;
                                            mapZ = map;
                                            function14 = function1;
                                            v4Var3 = v4Var;
                                            i46 = i39 & (-29360129);
                                            v0Var3 = v0Var2;
                                            j22 = j15;
                                            lVar4 = lVar;
                                        } else {
                                            q0Var3 = q0Var;
                                            yVar3 = yVar;
                                            j23 = j12;
                                            nVar3 = nVar;
                                            lVar4 = lVar;
                                            j24 = j13;
                                            i43 = i10;
                                            i44 = i11;
                                            i45 = i12;
                                            mapZ = map;
                                            function14 = function1;
                                            v4Var3 = v4Var;
                                            i46 = i39;
                                            v0Var3 = v0Var2;
                                            j22 = j15;
                                        }
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(744129681, i28, i46, "androidx.compose.material.Text (Text.kt:288)");
                                    }
                                    long jT = j14 != 16 ? j14 : v4Var3.t() != 16 ? v4Var3.t() : androidx.compose.ui.graphics.h2.w(((androidx.compose.ui.graphics.h2) h0VarA0.f0(d7.a())).M(), ((Number) h0VarA0.f0(c7.c())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                                    androidx.compose.ui.text.n4 n4VarB = B(h0VarA0, 0);
                                    boolean zM = ((i28 & 14) == 4) | h0VarA0.M(n4VarB);
                                    Object objR02 = h0VarA0.r0();
                                    if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = y(fVar, n4VarB);
                                        h0VarA0.h0(objR02);
                                    }
                                    androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) objR02;
                                    if (lVar4 != null) {
                                        iO = lVar4.o();
                                    } else {
                                        androidx.compose.ui.text.style.l.f37047b.getClass();
                                        iO = androidx.compose.ui.text.style.l.f37054i;
                                    }
                                    androidx.compose.ui.text.v4 v4VarJ0 = androidx.compose.ui.text.v4.j0(v4Var3, 0L, j22, v0Var3, q0Var3, null, yVar3, null, j23, null, null, null, 0L, nVar3, null, null, iO, 0, j24, null, null, 0, 0, null, null, 16609105, null);
                                    boolean zU = h0VarA0.U(jT);
                                    Object objR03 = h0VarA0.r0();
                                    if (zU || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR03 = new b(jT);
                                        h0VarA0.h0(objR03);
                                    }
                                    int i51 = (i28 & org.objectweb.asm.w.Y1) | ((i46 >> 9) & 7168);
                                    int i52 = i46 << 9;
                                    androidx.compose.foundation.text.y1.y(fVar2, g0Var2, v4VarJ0, function14, i43, z11, i44, i45, mapZ, (androidx.compose.ui.graphics.o2) objR03, null, h0VarA0, (i52 & 234881024) | i51 | (57344 & i52) | (458752 & i52) | (3670016 & i52) | (29360128 & i52), 0, 1024);
                                    h0Var2 = h0VarA0;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    lVar2 = lVar4;
                                    function12 = function14;
                                    i42 = i45;
                                    j16 = j14;
                                    g0Var3 = g0Var2;
                                    map2 = mapZ;
                                    v4Var2 = v4Var3;
                                    j17 = j22;
                                    v0Var2 = v0Var3;
                                    yVar2 = yVar3;
                                    j18 = j23;
                                    nVar2 = nVar3;
                                    j19 = j24;
                                    i41 = i44;
                                    i40 = i43;
                                    z12 = z11;
                                    q0Var2 = q0Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    yVar2 = yVar;
                                    lVar2 = lVar;
                                    i40 = i10;
                                    i41 = i11;
                                    i42 = i12;
                                    map2 = map;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    z12 = z11;
                                    j16 = j14;
                                    g0Var3 = g0Var2;
                                    j17 = j15;
                                    q0Var2 = q0Var;
                                    j18 = j12;
                                    nVar2 = nVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.cq
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return hq.s(fVar, g0Var3, j16, j17, q0Var2, v0Var2, yVar2, j18, nVar2, lVar2, j19, i40, z12, i41, i42, map2, function12, v4Var2, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i35 |= 24576;
                            i37 = i15 & 32768;
                            if (i37 != 0) {
                            }
                            i38 = i15 & 65536;
                            if (i38 != 0) {
                            }
                            if ((i14 & 12582912) == 0) {
                            }
                            i39 = i35;
                            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (i39 & 4793491) == 4793490) ? false : true, i28 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        z11 = z10;
                        i34 = i15 & 8192;
                        if (i34 == 0) {
                        }
                        i36 = i15 & 16384;
                        if (i36 != 0) {
                        }
                        i37 = i15 & 32768;
                        if (i37 != 0) {
                        }
                        i38 = i15 & 65536;
                        if (i38 != 0) {
                        }
                        if ((i14 & 12582912) == 0) {
                        }
                        i39 = i35;
                        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (i39 & 4793491) == 4793490) ? false : true, i28 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i25 = i24;
                    i26 = i15 & 512;
                    if (i26 != 0) {
                    }
                    i28 = i23;
                    i29 = i15 & 1024;
                    if (i29 != 0) {
                    }
                    i31 = i15 & 2048;
                    if (i31 != 0) {
                    }
                    int i492 = i30;
                    i33 = i15 & 4096;
                    if (i33 != 0) {
                    }
                    z11 = z10;
                    i34 = i15 & 8192;
                    if (i34 == 0) {
                    }
                    i36 = i15 & 16384;
                    if (i36 != 0) {
                    }
                    i37 = i15 & 32768;
                    if (i37 != 0) {
                    }
                    i38 = i15 & 65536;
                    if (i38 != 0) {
                    }
                    if ((i14 & 12582912) == 0) {
                    }
                    i39 = i35;
                    if (h0VarA0.r(((i28 & 306783379) == 306783378 && (i39 & 4793491) == 4793490) ? false : true, i28 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i23 = i16;
                i24 = i15 & 256;
                if (i24 == 0) {
                }
                i25 = i24;
                i26 = i15 & 512;
                if (i26 != 0) {
                }
                i28 = i23;
                i29 = i15 & 1024;
                if (i29 != 0) {
                }
                i31 = i15 & 2048;
                if (i31 != 0) {
                }
                int i4922 = i30;
                i33 = i15 & 4096;
                if (i33 != 0) {
                }
                z11 = z10;
                i34 = i15 & 8192;
                if (i34 == 0) {
                }
                i36 = i15 & 16384;
                if (i36 != 0) {
                }
                i37 = i15 & 32768;
                if (i37 != 0) {
                }
                i38 = i15 & 65536;
                if (i38 != 0) {
                }
                if ((i14 & 12582912) == 0) {
                }
                i39 = i35;
                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (i39 & 4793491) == 4793490) ? false : true, i28 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i20 = i15 & 32;
            if (i20 != 0) {
            }
            i21 = i15 & 64;
            if (i21 != 0) {
            }
            i22 = i15 & 128;
            int i482 = 4194304;
            if (i22 != 0) {
            }
            i23 = i16;
            i24 = i15 & 256;
            if (i24 == 0) {
            }
            i25 = i24;
            i26 = i15 & 512;
            if (i26 != 0) {
            }
            i28 = i23;
            i29 = i15 & 1024;
            if (i29 != 0) {
            }
            i31 = i15 & 2048;
            if (i31 != 0) {
            }
            int i49222 = i30;
            i33 = i15 & 4096;
            if (i33 != 0) {
            }
            z11 = z10;
            i34 = i15 & 8192;
            if (i34 == 0) {
            }
            i36 = i15 & 16384;
            if (i36 != 0) {
            }
            i37 = i15 & 32768;
            if (i37 != 0) {
            }
            i38 = i15 & 65536;
            if (i38 != 0) {
            }
            if ((i14 & 12582912) == 0) {
            }
            i39 = i35;
            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (i39 & 4793491) == 4793490) ? false : true, i28 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i17 = i15 & 4;
        if (i17 == 0) {
        }
        i18 = i15 & 8;
        if (i18 == 0) {
        }
        i19 = i15 & 16;
        if (i19 == 0) {
        }
        i20 = i15 & 32;
        if (i20 != 0) {
        }
        i21 = i15 & 64;
        if (i21 != 0) {
        }
        i22 = i15 & 128;
        int i4822 = 4194304;
        if (i22 != 0) {
        }
        i23 = i16;
        i24 = i15 & 256;
        if (i24 == 0) {
        }
        i25 = i24;
        i26 = i15 & 512;
        if (i26 != 0) {
        }
        i28 = i23;
        i29 = i15 & 1024;
        if (i29 != 0) {
        }
        i31 = i15 & 2048;
        if (i31 != 0) {
        }
        int i492222 = i30;
        i33 = i15 & 4096;
        if (i33 != 0) {
        }
        z11 = z10;
        i34 = i15 & 8192;
        if (i34 == 0) {
        }
        i36 = i15 & 16384;
        if (i36 != 0) {
        }
        i37 = i15 & 32768;
        if (i37 != 0) {
        }
        i38 = i15 & 65536;
        if (i38 != 0) {
        }
        if ((i14 & 12582912) == 0) {
        }
        i39 = i35;
        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (i39 & 4793491) == 4793490) ? false : true, i28 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0130  */
    @androidx.compose.runtime.internal.k0(endOffset = 9305, key = -366126944, startOffset = 8328)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with minLines instead")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(final String str, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, Function1 function1, androidx.compose.ui.text.v4 v4Var, androidx.compose.runtime.h0 h0Var, final int i12, final int i13, final int i14) {
        int i15;
        int i16;
        long j14;
        int i17;
        int i18;
        long j15;
        int i19;
        androidx.compose.ui.text.font.q0 q0Var2;
        int i20;
        androidx.compose.ui.text.font.v0 v0Var2;
        int i21;
        androidx.compose.ui.text.font.y yVar2;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        boolean z11;
        int i34;
        int i35;
        int i36;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.text.style.l lVar2;
        final int i37;
        final int i38;
        final Function1 function12;
        final androidx.compose.ui.text.v4 v4Var2;
        final boolean z12;
        final long j16;
        final androidx.compose.ui.text.font.q0 q0Var3;
        final long j17;
        final androidx.compose.ui.text.font.v0 v0Var3;
        final androidx.compose.ui.text.font.y yVar3;
        final long j18;
        final androidx.compose.ui.text.style.n nVar2;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        long j20;
        long j21;
        int i39;
        int i40;
        Function1 function13;
        androidx.compose.ui.g0 g0Var3;
        boolean z13;
        long j22;
        androidx.compose.ui.text.v4 v4Var3;
        Function1 function14;
        int i41;
        androidx.compose.ui.text.style.l lVar3;
        int i42;
        long j23;
        long j24;
        androidx.compose.ui.text.font.v0 v0Var4;
        androidx.compose.ui.text.font.y yVar4;
        androidx.compose.ui.text.style.n nVar3;
        long j25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-366126944);
        if ((i12 & 6) == 0) {
            i15 = (h0VarA0.M(str) ? 4 : 2) | i12;
        } else {
            i15 = i12;
        }
        int i43 = i14 & 2;
        if (i43 != 0) {
            i15 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                i15 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i17 = i15 | androidx.media3.exoplayer.i5.R0;
                j14 = j10;
            } else {
                int i44 = i15;
                j14 = j10;
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i44 |= h0VarA0.U(j14) ? 256 : 128;
                }
                i17 = i44;
            }
            i18 = i14 & 8;
            if (i18 == 0) {
                i17 |= 3072;
                j15 = j11;
            } else {
                j15 = j11;
                if ((i12 & 3072) == 0) {
                    i17 |= h0VarA0.U(j15) ? 2048 : 1024;
                }
            }
            i19 = i14 & 16;
            if (i19 == 0) {
                i17 |= 24576;
            } else {
                if ((i12 & 24576) == 0) {
                    q0Var2 = q0Var;
                    i17 |= h0VarA0.M(q0Var2) ? 16384 : 8192;
                }
                i20 = i14 & 32;
                int i45 = 65536;
                if (i20 != 0) {
                    i17 |= n.c.f61245m;
                    v0Var2 = v0Var;
                } else {
                    v0Var2 = v0Var;
                    if ((i12 & n.c.f61245m) == 0) {
                        i17 |= h0VarA0.M(v0Var2) ? 131072 : 65536;
                    }
                }
                i21 = i14 & 64;
                if (i21 != 0) {
                    i17 |= 1572864;
                    yVar2 = yVar;
                } else {
                    yVar2 = yVar;
                    if ((i12 & 1572864) == 0) {
                        i17 |= h0VarA0.M(yVar2) ? 1048576 : 524288;
                    }
                }
                i22 = i14 & 128;
                if (i22 != 0) {
                    i17 |= 12582912;
                } else {
                    if ((i12 & 12582912) == 0) {
                        i23 = i17 | (h0VarA0.U(j12) ? 8388608 : 4194304);
                    }
                    i24 = i14 & 256;
                    if (i24 == 0) {
                        i23 |= 100663296;
                    } else {
                        if ((i12 & 100663296) == 0) {
                            i25 = i24;
                            i23 |= h0VarA0.M(nVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i26 = i14 & 512;
                        if (i26 != 0) {
                            i23 |= 805306368;
                            i27 = i26;
                        } else if ((i12 & 805306368) == 0) {
                            i27 = i26;
                            i23 |= h0VarA0.M(lVar) ? 536870912 : 268435456;
                        } else {
                            i27 = i26;
                        }
                        i28 = i23;
                        i29 = i14 & 1024;
                        if (i29 != 0) {
                            i30 = i13 | 6;
                        } else if ((i13 & 6) == 0) {
                            i30 = i13 | (h0VarA0.U(j13) ? 4 : 2);
                        } else {
                            i30 = i13;
                        }
                        i31 = i14 & 2048;
                        if (i31 != 0) {
                            i30 |= 48;
                            i32 = i31;
                        } else if ((i13 & 48) == 0) {
                            i32 = i31;
                            i30 |= h0VarA0.T(i10) ? 32 : 16;
                        } else {
                            i32 = i31;
                        }
                        int i46 = i30;
                        i33 = i14 & 4096;
                        if (i33 != 0) {
                            i46 |= androidx.media3.exoplayer.i5.R0;
                        } else {
                            if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                                z11 = z10;
                                i46 |= h0VarA0.P(z11) ? 256 : 128;
                            }
                            i34 = i14 & 8192;
                            if (i34 == 0) {
                                i35 = i46 | 3072;
                            } else {
                                int i47 = i46;
                                if ((i13 & 3072) == 0) {
                                    i35 = i47 | (h0VarA0.T(i11) ? 2048 : 1024);
                                } else {
                                    i35 = i47;
                                }
                            }
                            i36 = i14 & 16384;
                            if (i36 != 0) {
                                if ((i13 & 24576) == 0) {
                                    i35 |= h0VarA0.t0(function1) ? 16384 : 8192;
                                }
                                if ((i13 & n.c.f61245m) == 0) {
                                    if ((i14 & 32768) == 0 && h0VarA0.M(v4Var)) {
                                        i45 = 131072;
                                    }
                                    i35 |= i45;
                                }
                                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                                    h0VarA0.u0();
                                    if ((i12 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var4 = i43 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                        if (i16 != 0) {
                                            androidx.compose.ui.graphics.h2.f32494b.getClass();
                                            j14 = androidx.compose.ui.graphics.h2.f32507o;
                                        }
                                        if (i18 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j15 = androidx.compose.ui.unit.a0.f37196d;
                                        }
                                        if (i19 != 0) {
                                            q0Var2 = null;
                                        }
                                        if (i20 != 0) {
                                            v0Var2 = null;
                                        }
                                        if (i21 != 0) {
                                            yVar2 = null;
                                        }
                                        if (i22 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j20 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j20 = j12;
                                        }
                                        androidx.compose.ui.text.style.n nVar4 = i25 != 0 ? null : nVar;
                                        androidx.compose.ui.text.style.l lVar4 = i27 == 0 ? lVar : null;
                                        if (i29 != 0) {
                                            androidx.compose.ui.unit.a0.f37194b.getClass();
                                            j21 = androidx.compose.ui.unit.a0.f37196d;
                                        } else {
                                            j21 = j13;
                                        }
                                        if (i32 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i39 = androidx.compose.ui.text.style.z.f37098c;
                                        } else {
                                            i39 = i10;
                                        }
                                        boolean z14 = i33 == 0 ? z11 : true;
                                        int i48 = i34 != 0 ? Integer.MAX_VALUE : i11;
                                        if (i36 != 0) {
                                            Object objR0 = h0VarA0.r0();
                                            i40 = -458753;
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = new yp();
                                                h0VarA0.h0(objR0);
                                            }
                                            function13 = (Function1) objR0;
                                        } else {
                                            i40 = -458753;
                                            function13 = function1;
                                        }
                                        if ((i14 & 32768) != 0) {
                                            i35 &= i40;
                                            z13 = z14;
                                            j22 = j21;
                                            function14 = function13;
                                            v4Var3 = (androidx.compose.ui.text.v4) h0VarA0.f0(f17525a);
                                            i41 = i39;
                                            g0Var3 = g0Var4;
                                        } else {
                                            g0Var3 = g0Var4;
                                            z13 = z14;
                                            j22 = j21;
                                            v4Var3 = v4Var;
                                            function14 = function13;
                                            i41 = i39;
                                        }
                                        lVar3 = lVar4;
                                        long j26 = j20;
                                        i42 = i48;
                                        j23 = j14;
                                        j24 = j15;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        nVar3 = nVar4;
                                        j25 = j26;
                                    } else {
                                        h0VarA0.E();
                                        if ((i14 & 32768) != 0) {
                                            i35 &= -458753;
                                        }
                                        g0Var3 = g0Var;
                                        lVar3 = lVar;
                                        j22 = j13;
                                        i41 = i10;
                                        i42 = i11;
                                        function14 = function1;
                                        v4Var3 = v4Var;
                                        z13 = z11;
                                        j23 = j14;
                                        j24 = j15;
                                        v0Var4 = v0Var2;
                                        yVar4 = yVar2;
                                        j25 = j12;
                                        nVar3 = nVar;
                                    }
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-366126944, i28, i35, "androidx.compose.material.Text (Text.kt:189)");
                                    }
                                    int i49 = i35 << 3;
                                    h0Var2 = h0VarA0;
                                    o(str, g0Var3, j23, j24, q0Var2, v0Var4, yVar4, j25, nVar3, lVar3, j22, i41, z13, i42, 1, function14, v4Var3, h0Var2, i28 & 2147483646, (i35 & 14) | 24576 | (i35 & org.objectweb.asm.w.Y1) | (i35 & 896) | (i35 & 7168) | (458752 & i49) | (i49 & 3670016), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var2 = g0Var3;
                                    j16 = j23;
                                    j17 = j24;
                                    q0Var3 = q0Var2;
                                    v0Var3 = v0Var4;
                                    yVar3 = yVar4;
                                    j18 = j25;
                                    nVar2 = nVar3;
                                    lVar2 = lVar3;
                                    j19 = j22;
                                    i37 = i41;
                                    z12 = z13;
                                    i38 = i42;
                                    function12 = function14;
                                    v4Var2 = v4Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    g0Var2 = g0Var;
                                    lVar2 = lVar;
                                    i37 = i10;
                                    i38 = i11;
                                    function12 = function1;
                                    v4Var2 = v4Var;
                                    z12 = z11;
                                    j16 = j14;
                                    q0Var3 = q0Var2;
                                    j17 = j15;
                                    v0Var3 = v0Var2;
                                    yVar3 = yVar2;
                                    j18 = j12;
                                    nVar2 = nVar;
                                    j19 = j13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.zp
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return hq.x(str, g0Var2, j16, j17, q0Var3, v0Var3, yVar3, j18, nVar2, lVar2, j19, i37, z12, i38, function12, v4Var2, i12, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i35 |= 24576;
                            if ((i13 & n.c.f61245m) == 0) {
                            }
                            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        z11 = z10;
                        i34 = i14 & 8192;
                        if (i34 == 0) {
                        }
                        i36 = i14 & 16384;
                        if (i36 != 0) {
                        }
                        if ((i13 & n.c.f61245m) == 0) {
                        }
                        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i25 = i24;
                    i26 = i14 & 512;
                    if (i26 != 0) {
                    }
                    i28 = i23;
                    i29 = i14 & 1024;
                    if (i29 != 0) {
                    }
                    i31 = i14 & 2048;
                    if (i31 != 0) {
                    }
                    int i462 = i30;
                    i33 = i14 & 4096;
                    if (i33 != 0) {
                    }
                    z11 = z10;
                    i34 = i14 & 8192;
                    if (i34 == 0) {
                    }
                    i36 = i14 & 16384;
                    if (i36 != 0) {
                    }
                    if ((i13 & n.c.f61245m) == 0) {
                    }
                    if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i23 = i17;
                i24 = i14 & 256;
                if (i24 == 0) {
                }
                i25 = i24;
                i26 = i14 & 512;
                if (i26 != 0) {
                }
                i28 = i23;
                i29 = i14 & 1024;
                if (i29 != 0) {
                }
                i31 = i14 & 2048;
                if (i31 != 0) {
                }
                int i4622 = i30;
                i33 = i14 & 4096;
                if (i33 != 0) {
                }
                z11 = z10;
                i34 = i14 & 8192;
                if (i34 == 0) {
                }
                i36 = i14 & 16384;
                if (i36 != 0) {
                }
                if ((i13 & n.c.f61245m) == 0) {
                }
                if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            q0Var2 = q0Var;
            i20 = i14 & 32;
            int i452 = 65536;
            if (i20 != 0) {
            }
            i21 = i14 & 64;
            if (i21 != 0) {
            }
            i22 = i14 & 128;
            if (i22 != 0) {
            }
            i23 = i17;
            i24 = i14 & 256;
            if (i24 == 0) {
            }
            i25 = i24;
            i26 = i14 & 512;
            if (i26 != 0) {
            }
            i28 = i23;
            i29 = i14 & 1024;
            if (i29 != 0) {
            }
            i31 = i14 & 2048;
            if (i31 != 0) {
            }
            int i46222 = i30;
            i33 = i14 & 4096;
            if (i33 != 0) {
            }
            z11 = z10;
            i34 = i14 & 8192;
            if (i34 == 0) {
            }
            i36 = i14 & 16384;
            if (i36 != 0) {
            }
            if ((i13 & n.c.f61245m) == 0) {
            }
            if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        i18 = i14 & 8;
        if (i18 == 0) {
        }
        i19 = i14 & 16;
        if (i19 == 0) {
        }
        q0Var2 = q0Var;
        i20 = i14 & 32;
        int i4522 = 65536;
        if (i20 != 0) {
        }
        i21 = i14 & 64;
        if (i21 != 0) {
        }
        i22 = i14 & 128;
        if (i22 != 0) {
        }
        i23 = i17;
        i24 = i14 & 256;
        if (i24 == 0) {
        }
        i25 = i24;
        i26 = i14 & 512;
        if (i26 != 0) {
        }
        i28 = i23;
        i29 = i14 & 1024;
        if (i29 != 0) {
        }
        i31 = i14 & 2048;
        if (i31 != 0) {
        }
        int i462222 = i30;
        i33 = i14 & 4096;
        if (i33 != 0) {
        }
        z11 = z10;
        i34 = i14 & 8192;
        if (i34 == 0) {
        }
        i36 = i14 & 16384;
        if (i36 != 0) {
        }
        if ((i13 & n.c.f61245m) == 0) {
        }
        if (h0VarA0.r(((i28 & 306783379) == 306783378 && (74899 & i35) == 74898) ? false : true, i28 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit r(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, Map map, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        p(fVar, g0Var, j10, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, i12, map, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, int i12, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        o(str, g0Var, j10, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, i12, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    private static final Unit u(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, Map map, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        n(fVar, g0Var, j10, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, map, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    private static final Unit w(androidx.compose.ui.text.m4 m4Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(String str, androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.ui.text.font.q0 q0Var, androidx.compose.ui.text.font.v0 v0Var, androidx.compose.ui.text.font.y yVar, long j12, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.text.style.l lVar, long j13, int i10, boolean z10, int i11, Function1 function1, androidx.compose.ui.text.v4 v4Var, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        q(str, g0Var, j10, j11, q0Var, v0Var, yVar, j12, nVar, lVar, j13, i10, z10, i11, function1, v4Var, h0Var, androidx.compose.runtime.n6.a(i12 | 1), androidx.compose.runtime.n6.a(i13), i14);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.text.f y(androidx.compose.ui.text.f fVar, final androidx.compose.ui.text.n4 n4Var) {
        return fVar.s(new Function1() { // from class: androidx.compose.material.xp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hq.z(n4Var, (f.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f.e z(androidx.compose.ui.text.n4 n4Var, f.e eVar) {
        f.a aVar = (f.a) eVar.h();
        if (aVar instanceof c0.b) {
            c0.b bVar = (c0.b) aVar;
            if (bVar.b() == null) {
                return f.e.f(eVar, c0.b.d(bVar, null, n4Var, null, 5, null), 0, 0, null, 14, null);
            }
        }
        if (aVar instanceof c0.a) {
            c0.a aVar2 = (c0.a) aVar;
            if (aVar2.b() == null) {
                return f.e.f(eVar, c0.a.d(aVar2, null, n4Var, null, 5, null), 0, 0, null, 14, null);
            }
        }
        return eVar;
    }
}