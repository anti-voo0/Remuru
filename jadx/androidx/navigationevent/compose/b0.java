package androidx.navigationevent.compose;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.y1;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationEventHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001as\u0010\f\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\f\u0010\r\u001aG\u0010\u000e\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aG\u0010\u0010\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/navigationevent/compose/d0;", "Landroidx/navigationevent/g;", "state", "", "isForwardEnabled", "Lkotlin/Function0;", "", "onForwardCancelled", "onForwardCompleted", "isBackEnabled", "onBackCancelled", "onBackCompleted", "w", "(Landroidx/navigationevent/compose/d0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "r", "(Landroidx/navigationevent/compose/d0;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "G", "navigationevent-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationEventHandler.kt\nandroidx/navigationevent/compose/NavigationEventHandlerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,258:1\n1282#2,6:259\n1282#2,6:265\n1282#2,6:271\n1282#2,6:277\n1282#2,6:283\n1282#2,6:289\n1282#2,6:295\n1282#2,6:301\n1282#2,6:307\n1282#2,6:313\n1282#2,6:319\n1282#2,6:325\n1282#2,6:331\n66#3,5:337\n*S KotlinDebug\n*F\n+ 1 NavigationEventHandler.kt\nandroidx/navigationevent/compose/NavigationEventHandlerKt\n*L\n74#1:259,6\n75#1:265,6\n78#1:271,6\n79#1:277,6\n94#1:283,6\n103#1:289,6\n115#1:295,6\n151#1:301,6\n156#1:307,6\n157#1:313,6\n186#1:319,6\n194#1:325,6\n195#1:331,6\n123#1:337,5\n*E\n"})
public final class b0 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 NavigationEventHandler.kt\nandroidx/navigationevent/compose/NavigationEventHandlerKt\n*L\n1#1,69:1\n124#2,3:70\n*E\n"})
    public static final class a implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f59471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f59472b;

        public a(g gVar, d0 d0Var) {
            this.f59471a = gVar;
            this.f59472b = d0Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f59471a.x();
            this.f59472b.i(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 A(d0 d0Var, g gVar, androidx.navigationevent.c cVar, s1 s1Var) {
        if (d0Var.d() == null) {
            d0Var.i(gVar);
            androidx.navigationevent.c.c(cVar, gVar, 0, 2, null);
            return new a(gVar, d0Var);
        }
        throw new IllegalArgumentException(("NavigationEventState '" + d0Var + "' is already registered with a NavigationEventHandler '" + gVar + "'.").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(d0 d0Var, boolean z10, Function0 function0, Function0 function02, boolean z11, Function0 function03, Function0 function04, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        w(d0Var, z10, function0, function02, z11, function03, function04, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final Unit C() {
        return Unit.f107790a;
    }

    private static final Unit D() {
        return Unit.f107790a;
    }

    private static final Unit E() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(d0 d0Var, boolean z10, Function0 function0, Function0 function02, boolean z11, Function0 function03, Function0 function04, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        w(d0Var, z10, function0, function02, z11, function03, function04, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void G(@qd.l final d0<? extends androidx.navigationevent.g> d0Var, boolean z10, @qd.m Function0<Unit> function0, @qd.l final Function0<Unit> function02, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        d0<? extends androidx.navigationevent.g> d0Var2;
        int i12;
        boolean z11;
        int i13;
        final Function0<Unit> function03;
        final boolean z12;
        o7 o7VarC0;
        Function0<Unit> function04;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1737636087);
        if ((i10 & 6) == 0) {
            d0Var2 = d0Var;
            i12 = (h0VarA0.M(d0Var2) ? 4 : 2) | i10;
        } else {
            d0Var2 = d0Var;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                z11 = z10;
                i12 |= h0VarA0.P(z11) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    i12 |= h0VarA0.t0(function0) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    i12 |= h0VarA0.t0(function02) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    boolean z13 = i14 != 0 ? true : z11;
                    if (i13 != 0) {
                        Object objR0 = h0VarA0.r0();
                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new k();
                            h0VarA0.h0(objR0);
                        }
                        function04 = (Function0) objR0;
                    } else {
                        function04 = function0;
                    }
                    if (j0.G()) {
                        j0.Q(-1737636087, i12, -1, "androidx.navigationevent.compose.NavigationForwardHandler (NavigationEventHandler.kt:187)");
                    }
                    Object objR02 = h0VarA0.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR02 == aVar.a()) {
                        objR02 = new s();
                        h0VarA0.h0(objR02);
                    }
                    Function0 function05 = (Function0) objR02;
                    Object objR03 = h0VarA0.r0();
                    if (objR03 == aVar.a()) {
                        objR03 = new t();
                        h0VarA0.h0(objR03);
                    }
                    w(d0Var2, z13, function04, function02, false, function05, (Function0) objR03, h0VarA0, (i12 & 14) | 1794048 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168), 0);
                    if (j0.G()) {
                        j0.P();
                    }
                    z12 = z13;
                    function03 = function04;
                } else {
                    h0VarA0.E();
                    function03 = function0;
                    z12 = z11;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigationevent.compose.u
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.K(d0Var, z12, function03, function02, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 384;
            if ((i10 & 3072) == 0) {
            }
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        z11 = z10;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        if ((i10 & 3072) == 0) {
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit H() {
        return Unit.f107790a;
    }

    private static final Unit I() {
        return Unit.f107790a;
    }

    private static final Unit J() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(d0 d0Var, boolean z10, Function0 function0, Function0 function02, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        G(d0Var, z10, function0, function02, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static Unit a() {
        return Unit.f107790a;
    }

    public static Unit b(d0 d0Var, androidx.navigationevent.j jVar) {
        d0Var.j(jVar);
        return Unit.f107790a;
    }

    public static Unit d() {
        return Unit.f107790a;
    }

    public static Unit f() {
        return Unit.f107790a;
    }

    public static Unit g() {
        return Unit.f107790a;
    }

    public static Unit h() {
        return Unit.f107790a;
    }

    public static Unit i() {
        return Unit.f107790a;
    }

    public static Unit l() {
        return Unit.f107790a;
    }

    public static Unit o() {
        return Unit.f107790a;
    }

    public static Unit p() {
        return Unit.f107790a;
    }

    public static Unit q() {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@qd.l final d0<? extends androidx.navigationevent.g> d0Var, boolean z10, @qd.m Function0<Unit> function0, @qd.l final Function0<Unit> function02, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        d0<? extends androidx.navigationevent.g> d0Var2;
        int i12;
        boolean z11;
        int i13;
        Function0<Unit> function03;
        final boolean z12;
        final Function0<Unit> function04;
        o7 o7VarC0;
        Function0<Unit> function05;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1220469155);
        if ((i10 & 6) == 0) {
            d0Var2 = d0Var;
            i12 = (h0VarA0.M(d0Var2) ? 4 : 2) | i10;
        } else {
            d0Var2 = d0Var;
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                z11 = z10;
                i12 |= h0VarA0.P(z11) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    function03 = function0;
                    i12 |= h0VarA0.t0(function03) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    i12 |= h0VarA0.t0(function02) ? 2048 : 1024;
                }
                if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
                    boolean z13 = i14 == 0 ? z11 : true;
                    if (i13 != 0) {
                        Object objR0 = h0VarA0.r0();
                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new v();
                            h0VarA0.h0(objR0);
                        }
                        function05 = (Function0) objR0;
                    } else {
                        function05 = function03;
                    }
                    if (j0.G()) {
                        j0.Q(1220469155, i12, -1, "androidx.navigationevent.compose.NavigationBackHandler (NavigationEventHandler.kt:152)");
                    }
                    Object objR02 = h0VarA0.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR02 == aVar.a()) {
                        objR02 = new w();
                        h0VarA0.h0(objR02);
                    }
                    Function0 function06 = (Function0) objR02;
                    Object objR03 = h0VarA0.r0();
                    if (objR03 == aVar.a()) {
                        objR03 = new x();
                        h0VarA0.h0(objR03);
                    }
                    Function0 function07 = (Function0) objR03;
                    int i15 = (i12 & 14) | 3504;
                    int i16 = i12 << 9;
                    w(d0Var2, false, function06, function07, z13, function05, function02, h0VarA0, i15 | (57344 & i16) | (458752 & i16) | (i16 & 3670016), 0);
                    if (j0.G()) {
                        j0.P();
                    }
                    z12 = z13;
                    function04 = function05;
                } else {
                    h0VarA0.E();
                    z12 = z11;
                    function04 = function03;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigationevent.compose.y
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return b0.v(d0Var, z12, function04, function02, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 384;
            function03 = function0;
            if ((i10 & 3072) == 0) {
            }
            if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        z11 = z10;
        i13 = i11 & 4;
        if (i13 != 0) {
        }
        function03 = function0;
        if ((i10 & 3072) == 0) {
        }
        if (h0VarA0.r((i12 & 1171) != 1170, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit s() {
        return Unit.f107790a;
    }

    private static final Unit t() {
        return Unit.f107790a;
    }

    private static final Unit u() {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(d0 d0Var, boolean z10, Function0 function0, Function0 function02, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        r(d0Var, z10, function0, function02, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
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
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void w(@qd.l d0<? extends androidx.navigationevent.g> d0Var, boolean z10, @qd.m Function0<Unit> function0, @qd.m Function0<Unit> function02, boolean z11, @qd.m Function0<Unit> function03, @qd.m Function0<Unit> function04, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        boolean z12;
        int i13;
        int i14;
        Function0<Unit> function05;
        int i15;
        boolean z13;
        int i16;
        Function0<Unit> function06;
        int i17;
        final Function0<Unit> function07;
        final boolean z14;
        final Function0<Unit> function08;
        final boolean z15;
        final Function0<Unit> function09;
        final Function0<Unit> function010;
        o7 o7VarC0;
        Function2 function2;
        final d0<? extends androidx.navigationevent.g> d0Var2 = d0Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(898330592);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(d0Var2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                z12 = z10;
                i12 |= h0VarA0.P(z12) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= 384;
            } else {
                if ((i10 & 384) == 0) {
                    i12 |= h0VarA0.t0(function0) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function05 = function02;
                        i12 |= h0VarA0.t0(function05) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 != 0) {
                        if ((i10 & 24576) == 0) {
                            z13 = z11;
                            i12 |= h0VarA0.P(z13) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                            function06 = function03;
                        } else {
                            function06 = function03;
                            if ((i10 & n.c.f61245m) == 0) {
                                i12 |= h0VarA0.t0(function06) ? 131072 : 65536;
                            }
                        }
                        i17 = i11 & 64;
                        if (i17 != 0) {
                            i12 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function04) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                            if (i18 != 0) {
                                z12 = true;
                            }
                            if (i13 != 0) {
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new z();
                                    h0VarA0.h0(objR0);
                                }
                                function07 = (Function0) objR0;
                            } else {
                                function07 = function0;
                            }
                            if (i14 != 0) {
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = new a0();
                                    h0VarA0.h0(objR02);
                                }
                                function09 = (Function0) objR02;
                            } else {
                                function09 = function05;
                            }
                            final boolean z16 = z12;
                            z15 = i15 != 0 ? true : z13;
                            if (i16 != 0) {
                                Object objR03 = h0VarA0.r0();
                                if (objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR03 = new l();
                                    h0VarA0.h0(objR03);
                                }
                                function08 = (Function0) objR03;
                            } else {
                                function08 = function06;
                            }
                            if (i17 != 0) {
                                Object objR04 = h0VarA0.r0();
                                if (objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR04 = new m();
                                    h0VarA0.h0(objR04);
                                }
                                function010 = (Function0) objR04;
                            } else {
                                function010 = function04;
                            }
                            if (j0.G()) {
                                j0.Q(898330592, i12, -1, "androidx.navigationevent.compose.NavigationEventHandler (NavigationEventHandler.kt:79)");
                            }
                            if (c0.a(h0VarA0, 0)) {
                                if (j0.G()) {
                                    j0.P();
                                }
                                o7VarC0 = h0VarA0.c0();
                                if (o7VarC0 != null) {
                                    function2 = new Function2() { // from class: androidx.navigationevent.compose.n
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return b0.F(d0Var2, z16, function07, function09, z15, function08, function010, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    };
                                    ((m6) o7VarC0).a(function2);
                                    return;
                                }
                                return;
                            }
                            androidx.navigationevent.d dVarC = i.f59493a.c(h0VarA0, 6);
                            if (dVarC == null) {
                                throw new IllegalStateException("No NavigationEventDispatcher was provided via LocalNavigationEventDispatcherOwner");
                            }
                            final androidx.navigationevent.c navigationEventDispatcher = dVarC.getNavigationEventDispatcher();
                            int i19 = i12 & 14;
                            boolean z17 = i19 == 4;
                            Object objR05 = h0VarA0.r0();
                            if (z17 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR05 = new g(d0Var2.b(), new Function1() { // from class: androidx.navigationevent.compose.o
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        d0Var2.j((androidx.navigationevent.j) obj);
                                        return Unit.f107790a;
                                    }
                                });
                                h0VarA0.h0(objR05);
                            }
                            final g gVar = (g) objR05;
                            boolean zT0 = ((i12 & 3670016) == 1048576) | h0VarA0.t0(gVar) | ((i12 & org.objectweb.asm.w.Y1) == 32) | ((i12 & 896) == 256) | ((i12 & 7168) == 2048) | ((57344 & i12) == 16384) | ((458752 & i12) == 131072) | (i19 == 4);
                            Object objR06 = h0VarA0.r0();
                            if (zT0 || objR06 == androidx.compose.runtime.h0.f30440a.a()) {
                                z14 = z16;
                                Function0 function011 = new Function0() { // from class: androidx.navigationevent.compose.p
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return b0.z(gVar, z14, function07, function09, z15, function08, function010, d0Var2);
                                    }
                                };
                                d0Var2 = d0Var2;
                                h0VarA0.h0(function011);
                                objR06 = function011;
                            } else {
                                z14 = z16;
                            }
                            y1.m((Function0) objR06, h0VarA0, 0);
                            boolean zT02 = (i19 == 4) | h0VarA0.t0(gVar) | h0VarA0.t0(navigationEventDispatcher);
                            Object objR07 = h0VarA0.r0();
                            if (zT02 || objR07 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR07 = new Function1() { // from class: androidx.navigationevent.compose.q
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return b0.A(d0Var2, gVar, navigationEventDispatcher, (s1) obj);
                                    }
                                };
                                h0VarA0.h0(objR07);
                            }
                            y1.d(d0Var2, (Function1) objR07, h0VarA0, i19);
                            if (j0.G()) {
                                j0.P();
                            }
                        } else {
                            h0VarA0.E();
                            function07 = function0;
                            z14 = z12;
                            function08 = function06;
                            z15 = z13;
                            function09 = function05;
                            function010 = function04;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            function2 = new Function2() { // from class: androidx.navigationevent.compose.r
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return b0.B(d0Var2, z14, function07, function09, z15, function08, function010, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            };
                            ((m6) o7VarC0).a(function2);
                            return;
                        }
                        return;
                    }
                    i12 |= 24576;
                    z13 = z11;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    i17 = i11 & 64;
                    if (i17 != 0) {
                    }
                    if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function05 = function02;
                i15 = i11 & 16;
                if (i15 != 0) {
                }
                z13 = z11;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                i17 = i11 & 64;
                if (i17 != 0) {
                }
                if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function05 = function02;
            i15 = i11 & 16;
            if (i15 != 0) {
            }
            z13 = z11;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            i17 = i11 & 64;
            if (i17 != 0) {
            }
            if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        z12 = z10;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function05 = function02;
        i15 = i11 & 16;
        if (i15 != 0) {
        }
        z13 = z11;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        i17 = i11 & 64;
        if (i17 != 0) {
        }
        if (h0VarA0.r((i12 & 599187) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final Unit x() {
        return Unit.f107790a;
    }

    private static final Unit y(d0 d0Var, androidx.navigationevent.j jVar) {
        d0Var.j(jVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(g gVar, boolean z10, Function0 function0, Function0 function02, boolean z11, Function0 function03, Function0 function04, d0 d0Var) {
        gVar.A(z10);
        gVar.V(function0);
        gVar.W(function02);
        gVar.y(z11);
        gVar.T(function03);
        gVar.U(function04);
        gVar.D(d0Var.b(), d0Var.a(), d0Var.c());
        return Unit.f107790a;
    }
}