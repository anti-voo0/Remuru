package androidx.compose.material3;

import androidx.compose.runtime.h0;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ExposedDropdownMenu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u0095\u0001\u0010#\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u001e¢\u0006\u0002\b ¢\u0006\u0002\b!H\u0007¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u0004*\u00020\u0004H\u0007¢\u0006\u0004\b%\u0010&J\u009f\u0001\u0010)\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010'\u001a\u00020\u00072\b\b\u0002\u0010(\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u001e¢\u0006\u0002\b ¢\u0006\u0002\b!H\u0007¢\u0006\u0004\b)\u0010*JW\u0010+\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u001c\u0010\"\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u001e¢\u0006\u0002\b ¢\u0006\u0002\b!H\u0007¢\u0006\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00058 X \u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00102\u001a\u00020\u00078 X \u0004¢\u0006\u0006\u001a\u0004\b0\u00101\u0082\u0001\u00013¨\u00064"}, d2 = {"Landroidx/compose/material3/kf;", "", "<init>", "()V", "Landroidx/compose/ui/g0;", "Landroidx/compose/material3/ef;", "type", "", "enabled", "s", "(Landroidx/compose/ui/g0;Ljava/lang/String;Z)Landroidx/compose/ui/g0;", "matchAnchorWidth", "n", "(Landroidx/compose/ui/g0;Z)Landroidx/compose/ui/g0;", "expanded", "Lkotlin/Function0;", "", "onDismissRequest", "modifier", "Landroidx/compose/foundation/m6;", "scrollState", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/l1;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "i", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;ZLandroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "r", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "focusable", "matchTextFieldWidth", "h", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;ZZLandroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "f", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "q", "()Ljava/lang/String;", "anchorType", "p", "()Z", "alwaysFocusable", "Landroidx/compose/material3/lf;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuBoxScope\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,1537:1\n1282#2,6:1538\n1282#2,6:1545\n1282#2,6:1551\n1282#2,6:1557\n1282#2,6:1563\n75#3:1544\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuBoxScope\n*L\n325#1:1538,6\n330#1:1545,6\n334#1:1551,6\n338#1:1557,6\n340#1:1563,6\n326#1:1544\n*E\n"})
public abstract class kf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f24317a = 0;

    /* JADX INFO: compiled from: ExposedDropdownMenu.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f24319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f24320c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.y1<Boolean> f24321d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<androidx.compose.ui.graphics.s5> f24322e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.m6 f24323f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f24324g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f24325h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f24326i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f24327j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.l1 f24328k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f24329l;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.animation.core.y1<Boolean> y1Var, androidx.compose.runtime.e5<androidx.compose.ui.graphics.s5> e5Var, androidx.compose.foundation.m6 m6Var, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, float f11, androidx.compose.foundation.l1 l1Var, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f24319b = g0Var;
            this.f24320c = z10;
            this.f24321d = y1Var;
            this.f24322e = e5Var;
            this.f24323f = m6Var;
            this.f24324g = j5Var;
            this.f24325h = j10;
            this.f24326i = f10;
            this.f24327j = f11;
            this.f24328k = l1Var;
            this.f24329l = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2063119149, i10, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.kt:355)");
            }
            ck.d(kf.this.n(this.f24319b, this.f24320c), this.f24321d, this.f24322e, this.f24323f, this.f24324g, this.f24325h, this.f24326i, this.f24327j, this.f24328k, this.f24329l, h0Var, (androidx.compose.animation.core.y1.f7022e << 3) | androidx.media3.exoplayer.i5.R0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) throws Throwable {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    private kf() {
    }

    public static Unit c(androidx.compose.runtime.e5 e5Var) {
        Unit unit = Unit.f107790a;
        e5Var.setValue(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(kf kfVar, boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        kfVar.f(z10, function0, g0Var, m6Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(kf kfVar, boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, boolean z11, boolean z12, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, float f11, androidx.compose.foundation.l1 l1Var, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        kfVar.h(z10, function0, g0Var, m6Var, z11, z12, j5Var, j10, f10, f11, l1Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    private static final Unit k(androidx.compose.runtime.e5 e5Var) {
        Unit unit = Unit.f107790a;
        e5Var.setValue(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.runtime.e5 e5Var, androidx.compose.ui.unit.t tVar, androidx.compose.ui.unit.t tVar2) {
        e5Var.setValue(androidx.compose.ui.graphics.s5.b(ck.l(tVar, tVar2)));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(kf kfVar, boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, boolean z11, androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, float f11, androidx.compose.foundation.l1 l1Var, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        kfVar.i(z10, function0, g0Var, m6Var, z11, j5Var, j10, f10, f11, l1Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    public static /* synthetic */ androidx.compose.ui.g0 o(kf kfVar, androidx.compose.ui.g0 g0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposedDropdownSize");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return kfVar.n(g0Var, z10);
    }

    public static /* synthetic */ androidx.compose.ui.g0 t(kf kfVar, androidx.compose.ui.g0 g0Var, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: menuAnchor-2Hz36ac");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return kfVar.s(g0Var, str, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0146  */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v7, types: [androidx.compose.material3.kf] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with customization options parameters.")
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void f(final boolean z10, final Function0 function0, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.m6 m6Var, final Function3 function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        boolean z11;
        int i12;
        Function0 function02;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.foundation.m6 m6Var2;
        Function3 function32;
        ?? r82;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.foundation.m6 m6VarF;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1501437777);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            z11 = z10;
        } else {
            z11 = z10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.P(z11) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    m6Var2 = m6Var;
                    int i14 = h0VarA0.M(m6Var2) ? 2048 : 1024;
                    i12 |= i14;
                } else {
                    m6Var2 = m6Var;
                }
                i12 |= i14;
            } else {
                m6Var2 = m6Var;
            }
            if ((i11 & 16) == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    function32 = function3;
                    i12 |= h0VarA0.t0(function32) ? 16384 : 8192;
                }
                if ((i11 & 32) == 0) {
                    if ((i10 & n.c.f61245m) == 0) {
                        Object obj = this;
                        i12 |= h0VarA0.M(obj) ? 131072 : 65536;
                        r82 = obj;
                    }
                    if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                        androidx.compose.runtime.h0 h0Var3 = h0VarA0;
                        h0Var3.E();
                        h0Var2 = h0Var3;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                                g0Var3 = g0Var4;
                                m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1501437777, i12, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:430)");
                                }
                                xj xjVar = xj.f28912a;
                                int i15 = i12 >> 9;
                                androidx.compose.runtime.h0 h0Var4 = h0VarA0;
                                r82.h(z11, function02, g0Var3, m6VarF, false, true, xjVar.e(h0VarA0, 6), xjVar.a(h0VarA0, 6), xjVar.f(), xjVar.d(), null, function32, h0Var4, (i12 & 14) | 906166272 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168), (i15 & org.objectweb.asm.w.Y1) | 6 | (i15 & 896), 16);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                m6Var2 = m6VarF;
                                h0Var2 = h0Var4;
                            } else {
                                g0Var3 = g0Var4;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            g0Var3 = g0Var2;
                        }
                        m6VarF = m6Var2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        xj xjVar2 = xj.f28912a;
                        int i152 = i12 >> 9;
                        androidx.compose.runtime.h0 h0Var42 = h0VarA0;
                        r82.h(z11, function02, g0Var3, m6VarF, false, true, xjVar2.e(h0VarA0, 6), xjVar2.a(h0VarA0, 6), xjVar2.f(), xjVar2.d(), null, function32, h0Var42, (i12 & 14) | 906166272 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168), (i152 & org.objectweb.asm.w.Y1) | 6 | (i152 & 896), 16);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var2 = g0Var3;
                        m6Var2 = m6VarF;
                        h0Var2 = h0Var42;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ff
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return kf.g(this.f21982a, z10, function0, g0Var2, m6Var2, function3, i10, i11, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                r82 = this;
                if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function32 = function3;
            if ((i11 & 32) == 0) {
            }
            r82 = this;
            if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) != 0) {
        }
        if ((i11 & 16) == 0) {
        }
        function32 = function3;
        if ((i11 & 32) == 0) {
        }
        r82 = this;
        if (h0VarA0.r((74899 & i12) == 74898, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011a  */
    @Deprecated(level = DeprecationLevel.WARNING, message = "The `focusable` parameter is unused. Pass the proper ExposedDropdownMenuAnchorType to Modifier.menuAnchor instead, which will handle focusability automatically.")
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.m6 m6Var, boolean z11, boolean z12, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, float f11, @qd.m androidx.compose.foundation.l1 l1Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function0<Unit> function02;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5Var2;
        long jA;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.m6 m6Var2;
        final float f12;
        final boolean z14;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j11;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z15;
        final float f13;
        final androidx.compose.foundation.l1 l1Var2;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z16;
        androidx.compose.foundation.m6 m6VarF;
        boolean z17;
        androidx.compose.ui.graphics.j5 j5VarE;
        androidx.compose.foundation.l1 l1Var3;
        boolean z18;
        float f14;
        androidx.compose.foundation.m6 m6Var3;
        androidx.compose.ui.graphics.j5 j5Var4;
        float f15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1772805535);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function02 = function0;
                i13 |= h0VarA0.t0(function02) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    i13 |= ((i12 & 8) == 0 && h0VarA0.M(m6Var)) ? 2048 : 1024;
                }
                i15 = i12 & 32;
                if (i15 != 0) {
                    i13 |= n.c.f61245m;
                    z13 = z12;
                } else {
                    z13 = z12;
                    if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.P(z13) ? 131072 : 65536;
                    }
                }
                if ((i10 & 1572864) == 0) {
                    j5Var2 = j5Var;
                    i13 |= ((i12 & 64) == 0 && h0VarA0.M(j5Var2)) ? 1048576 : 524288;
                } else {
                    j5Var2 = j5Var;
                }
                if ((i10 & 12582912) == 0) {
                    jA = j10;
                    i13 |= ((i12 & 128) == 0 && h0VarA0.U(jA)) ? 8388608 : 4194304;
                } else {
                    jA = j10;
                }
                i16 = i12 & 256;
                if (i16 != 0) {
                    i13 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i13 |= h0VarA0.R(f10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                i17 = i12 & 512;
                if (i17 != 0) {
                    i13 |= 805306368;
                } else {
                    if ((i10 & 805306368) == 0) {
                        i18 = i17;
                        i13 |= h0VarA0.R(f11) ? 536870912 : 268435456;
                    }
                    i19 = i12 & 1024;
                    if (i19 == 0) {
                        i21 = i11 | 6;
                        i20 = i19;
                    } else if ((i11 & 6) == 0) {
                        i20 = i19;
                        i21 = i11 | (h0VarA0.M(l1Var) ? 4 : 2);
                    } else {
                        i20 = i19;
                        i21 = i11;
                    }
                    if ((i12 & 2048) == 0) {
                        i21 |= 48;
                    } else if ((i11 & 48) == 0) {
                        i21 |= h0VarA0.t0(function3) ? 32 : 16;
                    }
                    i22 = i21;
                    if ((i12 & 4096) != 0) {
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i22 |= h0VarA0.M(this) ? 256 : 128;
                        }
                        if (h0VarA0.r(((i13 & 306775187) == 306775186 && (i22 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i14 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i12 & 8) != 0) {
                                    z16 = true;
                                    m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                    i13 &= -7169;
                                } else {
                                    z16 = true;
                                    m6VarF = m6Var;
                                }
                                z17 = (i12 & 16) != 0 ? z16 : z11;
                                if (i15 == 0) {
                                    z16 = z13;
                                }
                                if ((i12 & 64) != 0) {
                                    j5VarE = xj.f28912a.e(h0VarA0, 6);
                                    i13 &= -3670017;
                                } else {
                                    j5VarE = j5Var2;
                                }
                                if ((i12 & 128) != 0) {
                                    jA = xj.f28912a.a(h0VarA0, 6);
                                    i13 &= -29360129;
                                }
                                float f16 = i16 != 0 ? xj.f28912a.f() : f10;
                                float fD = i18 != 0 ? xj.f28912a.d() : f11;
                                if (i20 != 0) {
                                    z18 = z16;
                                    f14 = f16;
                                    m6Var3 = m6VarF;
                                    j5Var4 = j5VarE;
                                    f15 = fD;
                                    l1Var3 = null;
                                } else {
                                    l1Var3 = l1Var;
                                    z18 = z16;
                                    f14 = f16;
                                    m6Var3 = m6VarF;
                                    j5Var4 = j5VarE;
                                    f15 = fD;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i12 & 8) != 0) {
                                    i13 &= -7169;
                                }
                                if ((i12 & 64) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                m6Var3 = m6Var;
                                z17 = z11;
                                f14 = f10;
                                f15 = f11;
                                l1Var3 = l1Var;
                                z18 = z13;
                                j5Var4 = j5Var2;
                            }
                            long j12 = jA;
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1772805535, i13, i22, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:401)");
                            }
                            int i23 = i13 >> 3;
                            h0Var2 = h0VarA0;
                            i(z10, function02, g0Var4, m6Var3, z18, j5Var4, j12, f14, f15, l1Var3, function3, h0Var2, (i13 & 8190) | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024) | ((i22 << 27) & androidx.media3.common.z.J), (i22 >> 3) & 126, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z15 = z17;
                            g0Var3 = g0Var4;
                            m6Var2 = m6Var3;
                            z14 = z18;
                            j5Var3 = j5Var4;
                            j11 = j12;
                            f12 = f14;
                            f13 = f15;
                            l1Var2 = l1Var3;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            m6Var2 = m6Var;
                            f12 = f10;
                            z14 = z13;
                            j5Var3 = j5Var2;
                            j11 = jA;
                            g0Var3 = g0Var2;
                            z15 = z11;
                            f13 = f11;
                            l1Var2 = l1Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.gf
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return kf.j(this.f22214a, z10, function0, g0Var3, m6Var2, z15, z14, j5Var3, j11, f12, f13, l1Var2, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i22 |= androidx.media3.exoplayer.i5.R0;
                    if (h0VarA0.r(((i13 & 306775187) == 306775186 && (i22 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i18 = i17;
                i19 = i12 & 1024;
                if (i19 == 0) {
                }
                if ((i12 & 2048) == 0) {
                }
                i22 = i21;
                if ((i12 & 4096) != 0) {
                }
                if (h0VarA0.r(((i13 & 306775187) == 306775186 && (i22 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            if ((i10 & 3072) == 0) {
            }
            i15 = i12 & 32;
            if (i15 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i16 = i12 & 256;
            if (i16 != 0) {
            }
            i17 = i12 & 512;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i12 & 1024;
            if (i19 == 0) {
            }
            if ((i12 & 2048) == 0) {
            }
            i22 = i21;
            if ((i12 & 4096) != 0) {
            }
            if (h0VarA0.r(((i13 & 306775187) == 306775186 && (i22 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        function02 = function0;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) == 0) {
        }
        i15 = i12 & 32;
        if (i15 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i16 = i12 & 256;
        if (i16 != 0) {
        }
        i17 = i12 & 512;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i12 & 1024;
        if (i19 == 0) {
        }
        if ((i12 & 2048) == 0) {
        }
        i22 = i21;
        if ((i12 & 4096) != 0) {
        }
        if (h0VarA0.r(((i13 & 306775187) == 306775186 && (i22 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.m6 m6Var, boolean z11, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, float f10, float f11, @qd.m androidx.compose.foundation.l1 l1Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        Function0<Unit> function02;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.foundation.m6 m6Var2;
        int i15;
        boolean z12;
        final long jA;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f12;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.m6 m6Var3;
        final boolean z13;
        final float f13;
        final androidx.compose.foundation.l1 l1Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.m6 m6VarF;
        int i23;
        androidx.compose.ui.graphics.j5 j5VarE;
        androidx.compose.foundation.l1 l1Var3;
        androidx.compose.ui.g0 g0Var4;
        float f14;
        long j11;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.foundation.m6 m6Var4;
        float f15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-126848451);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function02 = function0;
                i13 |= h0VarA0.t0(function02) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i13 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i12 & 8) == 0) {
                        m6Var2 = m6Var;
                        int i24 = h0VarA0.M(m6Var2) ? 2048 : 1024;
                        i13 |= i24;
                    } else {
                        m6Var2 = m6Var;
                    }
                    i13 |= i24;
                } else {
                    m6Var2 = m6Var;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        z12 = z11;
                        i13 |= h0VarA0.P(z12) ? 16384 : 8192;
                    }
                    if ((i10 & n.c.f61245m) == 0) {
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(j5Var)) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) != 0) {
                        jA = j10;
                        i13 |= ((i12 & 64) == 0 && h0VarA0.U(jA)) ? 1048576 : 524288;
                    } else {
                        jA = j10;
                    }
                    i16 = i12 & 128;
                    if (i16 == 0) {
                        i13 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i13 |= h0VarA0.R(f10) ? 8388608 : 4194304;
                    }
                    i17 = i12 & 256;
                    if (i17 == 0) {
                        i13 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i13 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i19 = i12 & 512;
                        if (i19 != 0) {
                            i13 |= 805306368;
                        } else {
                            if ((i10 & 805306368) == 0) {
                                i20 = i19;
                                i13 |= h0VarA0.M(l1Var) ? 536870912 : 268435456;
                            }
                            if ((i12 & 1024) == 0) {
                                i21 = i11 | 6;
                            } else if ((i11 & 6) == 0) {
                                i21 = i11 | (h0VarA0.t0(function3) ? 4 : 2);
                            } else {
                                i21 = i11;
                            }
                            if ((i12 & 2048) != 0) {
                                if ((i11 & 48) == 0) {
                                    i21 |= h0VarA0.M(this) ? 32 : 16;
                                }
                                i22 = i21;
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var5 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        if ((i12 & 8) != 0) {
                                            m6VarF = androidx.compose.foundation.b6.f(0, h0VarA0, 0, 1);
                                            i13 &= -7169;
                                        } else {
                                            m6VarF = m6Var2;
                                        }
                                        if (i15 != 0) {
                                            z12 = true;
                                        }
                                        if ((i12 & 32) != 0) {
                                            i23 = 6;
                                            j5VarE = xj.f28912a.e(h0VarA0, 6);
                                            i13 &= -458753;
                                        } else {
                                            i23 = 6;
                                            j5VarE = j5Var;
                                        }
                                        if ((i12 & 64) != 0) {
                                            jA = xj.f28912a.a(h0VarA0, i23);
                                            i13 &= -3670017;
                                        }
                                        float f16 = i16 != 0 ? xj.f28912a.f() : f10;
                                        float fD = i18 != 0 ? xj.f28912a.d() : f11;
                                        if (i20 != 0) {
                                            g0Var4 = g0Var5;
                                            l1Var3 = null;
                                        } else {
                                            l1Var3 = l1Var;
                                            g0Var4 = g0Var5;
                                        }
                                        f14 = f16;
                                        j11 = jA;
                                        j5Var3 = j5VarE;
                                        m6Var4 = m6VarF;
                                        f15 = fD;
                                    } else {
                                        h0VarA0.E();
                                        if ((i12 & 8) != 0) {
                                            i13 &= -7169;
                                        }
                                        if ((i12 & 32) != 0) {
                                            i13 &= -458753;
                                        }
                                        if ((i12 & 64) != 0) {
                                            i13 &= -3670017;
                                        }
                                        j5Var3 = j5Var;
                                        f14 = f10;
                                        f15 = f11;
                                        l1Var3 = l1Var;
                                        j11 = jA;
                                        g0Var4 = g0Var2;
                                        m6Var4 = m6Var2;
                                    }
                                    boolean z14 = z12;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-126848451, i13, i22, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                    }
                                    Object objR0 = h0VarA0.r0();
                                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                                    if (objR0 == aVar.a()) {
                                        objR0 = androidx.compose.runtime.t8.k(Unit.f107790a, androidx.compose.runtime.t8.o());
                                        h0VarA0.h0(objR0);
                                    }
                                    final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
                                    androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                                    int i25 = ((androidx.compose.foundation.layout.k) androidx.compose.foundation.layout.jc.C(androidx.compose.foundation.layout.qa.f10358a, h0VarA0, 6)).e().f43021b;
                                    if (z10) {
                                        h0VarA0.N(629991660);
                                        Object objR02 = h0VarA0.r0();
                                        if (objR02 == aVar.a()) {
                                            objR02 = new Function0() { // from class: androidx.compose.material3.hf
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    androidx.compose.runtime.e5 e5Var2 = e5Var;
                                                    Unit unit = Unit.f107790a;
                                                    e5Var2.setValue(unit);
                                                    return unit;
                                                }
                                            };
                                            h0VarA0.h0(objR02);
                                        }
                                        gg.d((Function0) objR02, h0VarA0, 6);
                                        h0VarA0.J();
                                    } else {
                                        h0VarA0.N(630077189);
                                        h0VarA0.J();
                                    }
                                    Object objR03 = h0VarA0.r0();
                                    if (objR03 == aVar.a()) {
                                        objR03 = new androidx.compose.animation.core.y1(Boolean.FALSE);
                                        h0VarA0.h0(objR03);
                                    }
                                    androidx.compose.animation.core.y1 y1Var = (androidx.compose.animation.core.y1) objR03;
                                    y1Var.f(Boolean.valueOf(z10));
                                    if (((Boolean) y1Var.a()).booleanValue() || ((Boolean) y1Var.b()).booleanValue()) {
                                        h0VarA0.N(630396489);
                                        Object objR04 = h0VarA0.r0();
                                        if (objR04 == aVar.a()) {
                                            androidx.compose.ui.graphics.s5.f32902b.getClass();
                                            objR04 = androidx.compose.runtime.y8.g(androidx.compose.ui.graphics.s5.b(androidx.compose.ui.graphics.s5.f32903c), null, 2, null);
                                            h0VarA0.h0(objR04);
                                        }
                                        final androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) objR04;
                                        boolean zM = h0VarA0.M(eVar) | h0VarA0.T(i25);
                                        Object objR05 = h0VarA0.r0();
                                        if (zM || objR05 == aVar.a()) {
                                            objR05 = new cg(eVar, i25, e5Var, 0, new Function2() { // from class: androidx.compose.material3.if
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return kf.l(e5Var2, (androidx.compose.ui.unit.t) obj, (androidx.compose.ui.unit.t) obj2);
                                                }
                                            }, 8, null);
                                            h0VarA0.h0(objR05);
                                        }
                                        androidx.compose.ui.window.c.a((cg) objR05, function02, gg.l(q(), p(), h0VarA0, 0), androidx.compose.runtime.internal.a0.e(2063119149, true, new a(g0Var4, z14, y1Var, e5Var2, m6Var4, j5Var3, j11, f14, f15, l1Var3, function3), h0VarA0, 54), h0VarA0, (i13 & org.objectweb.asm.w.Y1) | 3072, 0);
                                        h0Var2 = h0VarA0;
                                        h0Var2.J();
                                    } else {
                                        h0VarA0.N(631807237);
                                        h0VarA0.J();
                                        h0Var2 = h0VarA0;
                                    }
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    z13 = z14;
                                    m6Var3 = m6Var4;
                                    j5Var2 = j5Var3;
                                    jA = j11;
                                    f12 = f14;
                                    f13 = f15;
                                    l1Var2 = l1Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    j5Var2 = j5Var;
                                    f12 = f10;
                                    g0Var3 = g0Var2;
                                    m6Var3 = m6Var2;
                                    z13 = z12;
                                    f13 = f11;
                                    l1Var2 = l1Var;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.jf
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return kf.m(this.f23863a, z10, function0, g0Var3, m6Var3, z13, j5Var2, jA, f12, f13, l1Var2, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i21 |= 48;
                            i22 = i21;
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i20 = i19;
                        if ((i12 & 1024) == 0) {
                        }
                        if ((i12 & 2048) != 0) {
                        }
                        i22 = i21;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i18 = i17;
                    i19 = i12 & 512;
                    if (i19 != 0) {
                    }
                    i20 = i19;
                    if ((i12 & 1024) == 0) {
                    }
                    if ((i12 & 2048) != 0) {
                    }
                    i22 = i21;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z12 = z11;
                if ((i10 & n.c.f61245m) == 0) {
                }
                if ((i10 & 1572864) != 0) {
                }
                i16 = i12 & 128;
                if (i16 == 0) {
                }
                i17 = i12 & 256;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i12 & 512;
                if (i19 != 0) {
                }
                i20 = i19;
                if ((i12 & 1024) == 0) {
                }
                if ((i12 & 2048) != 0) {
                }
                i22 = i21;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            if ((i10 & 3072) == 0) {
            }
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            z12 = z11;
            if ((i10 & n.c.f61245m) == 0) {
            }
            if ((i10 & 1572864) != 0) {
            }
            i16 = i12 & 128;
            if (i16 == 0) {
            }
            i17 = i12 & 256;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i12 & 512;
            if (i19 != 0) {
            }
            i20 = i19;
            if ((i12 & 1024) == 0) {
            }
            if ((i12 & 2048) != 0) {
            }
            i22 = i21;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        function02 = function0;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        g0Var2 = g0Var;
        if ((i10 & 3072) == 0) {
        }
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        z12 = z11;
        if ((i10 & n.c.f61245m) == 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        i16 = i12 & 128;
        if (i16 == 0) {
        }
        i17 = i12 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i12 & 512;
        if (i19 != 0) {
        }
        i20 = i19;
        if ((i12 & 1024) == 0) {
        }
        if ((i12 & 2048) != 0) {
        }
        i22 = i21;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i22 & 19) == 18) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    public abstract androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, boolean z10);

    public abstract boolean p();

    @qd.l
    public abstract String q();

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use overload that takes ExposedDropdownMenuAnchorType and enabled parameters", replaceWith = @ReplaceWith(expression = "menuAnchor(type, enabled)", imports = {}))
    @qd.l
    public final androidx.compose.ui.g0 r(@qd.l androidx.compose.ui.g0 g0Var) {
        ef.f21693b.getClass();
        return t(this, g0Var, ef.f21694c, false, 2, null);
    }

    @qd.l
    public abstract androidx.compose.ui.g0 s(@qd.l androidx.compose.ui.g0 g0Var, @qd.l String str, boolean z10);

    public kf(DefaultConstructorMarker defaultConstructorMarker) {
    }
}