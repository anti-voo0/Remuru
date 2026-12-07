package androidx.compose.material3;

import androidx.compose.foundation.interaction.a;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import androidx.compose.material3.bj;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Label.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a`\u0010\u000e\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0002\b\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00020\f¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/material3/l90;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "label", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "", "isPersistent", "Lkotlin/Function0;", "content", "f", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "enabled", "Landroidx/compose/material3/o90;", "state", "d", "(ZLandroidx/compose/material3/o90;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;I)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLabel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Label.kt\nandroidx/compose/material3/LabelKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,143:1\n1282#2,6:144\n1282#2,6:150\n1282#2,6:156\n1282#2,6:162\n1282#2,6:168\n*S KotlinDebug\n*F\n+ 1 Label.kt\nandroidx/compose/material3/LabelKt\n*L\n72#1:144,6\n77#1:150,6\n80#1:156,6\n81#1:162,6\n111#1:168,6\n*E\n"})
public final class bj {

    /* JADX INFO: compiled from: Label.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.LabelKt$HandleInteractions$1$1", f = "Label.kt", i = {}, l = {org.objectweb.asm.w.Y1}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f20573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o90 f20574c;

        /* JADX INFO: renamed from: androidx.compose.material3.bj$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Label.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/foundation/interaction/g;", "interaction", "", "<anonymous>", "(Landroidx/compose/foundation/interaction/g;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.LabelKt$HandleInteractions$1$1$1", f = "Label.kt", i = {}, l = {org.objectweb.asm.w.f117655d2}, m = "invokeSuspend", n = {}, s = {})
        static final class C0155a extends SuspendLambda implements Function2<androidx.compose.foundation.interaction.g, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f20575a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f20576b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ o90 f20577c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0155a(o90 o90Var, Continuation<? super C0155a> continuation) {
                super(2, continuation);
                this.f20577c = o90Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0155a c0155a = new C0155a(this.f20577c, continuation);
                c0155a.f20576b = obj;
                return c0155a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f20575a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.interaction.g gVar = (androidx.compose.foundation.interaction.g) this.f20576b;
                    if ((gVar instanceof l.b) || (gVar instanceof a.b) || (gVar instanceof e.a)) {
                        o90 o90Var = this.f20577c;
                        androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.UserInput;
                        this.f20575a = 1;
                        if (o90Var.c(z4Var, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else if ((gVar instanceof l.c) || (gVar instanceof a.c) || (gVar instanceof e.b)) {
                        this.f20577c.dismiss();
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                return ((C0155a) create(gVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.interaction.j jVar, o90 o90Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f20573b = jVar;
            this.f20574c = o90Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f20573b, this.f20574c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20572a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f20573b.c();
                C0155a c0155a = new C0155a(this.f20574c, null);
                this.f20572a = 1;
                if (kotlinx.coroutines.flow.k.A(iVarC, c0155a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Label.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<l90, androidx.compose.runtime.h0, Integer, Unit> f20578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n90 f20579b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super l90, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, n90 n90Var) {
            this.f20578a = function3;
            this.f20579b = n90Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1572484206, i10, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:88)");
            }
            this.f20578a.r(this.f20579b, h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Label.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLabel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Label.kt\nandroidx/compose/material3/LabelKt$Label$wrappedContent$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,143:1\n70#2:144\n67#2,9:145\n77#2:184\n79#3,6:154\n86#3,3:169\n89#3,2:178\n93#3:183\n347#4,9:160\n356#4,3:180\n4206#5,6:172\n*S KotlinDebug\n*F\n+ 1 Label.kt\nandroidx/compose/material3/LabelKt$Label$wrappedContent$1\n*L\n84#1:144\n84#1:145,9\n84#1:184\n84#1:154,6\n84#1:169,3\n84#1:178,2\n84#1:183\n84#1:160,9\n84#1:180,3\n84#1:172,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<androidx.compose.runtime.e5<androidx.compose.ui.layout.j0>> f20580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20581b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Ref.ObjectRef<androidx.compose.runtime.e5<androidx.compose.ui.layout.j0>> objectRef, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f20580a = objectRef;
            this.f20581b = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(Ref.ObjectRef objectRef, androidx.compose.ui.layout.j0 j0Var) {
            ((androidx.compose.runtime.e5) objectRef.f108336a).setValue(j0Var);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-44123786, i10, -1, "androidx.compose.material3.Label.<anonymous> (Label.kt:83)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            final Ref.ObjectRef<androidx.compose.runtime.e5<androidx.compose.ui.layout.j0>> objectRef = this.f20580a;
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.x1.a(aVar, new Function1() { // from class: androidx.compose.material3.cj
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return bj.c.h(objectRef, (androidx.compose.ui.layout.j0) obj);
                }
            });
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f20581b;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    @androidx.compose.runtime.q
    private static final void d(final boolean z10, final o90 o90Var, final androidx.compose.foundation.interaction.j jVar, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-627258109);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? h0VarA0.M(o90Var) : h0VarA0.t0(o90Var) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.M(jVar) ? 256 : 128;
        }
        boolean z11 = true;
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-627258109, i11, -1, "androidx.compose.material3.HandleInteractions (Label.kt:108)");
            }
            if (z10) {
                h0VarA0.N(756598818);
                boolean z12 = (i11 & 896) == 256;
                if ((i11 & org.objectweb.asm.w.Y1) != 32 && ((i11 & 64) == 0 || !h0VarA0.t0(o90Var))) {
                    z11 = false;
                }
                boolean z13 = z12 | z11;
                Object objR0 = h0VarA0.r0();
                if (z13 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new a(jVar, o90Var, null);
                    h0VarA0.h0(objR0);
                }
                androidx.compose.runtime.y1.i(jVar, (Function2) objR0, h0VarA0, (i11 >> 6) & 14);
                h0VarA0.J();
            } else {
                h0VarA0.N(757210975);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.yi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return bj.e(z10, o90Var, jVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(boolean z10, o90 o90Var, androidx.compose.foundation.interaction.j jVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        d(z10, o90Var, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01bd  */
    /* JADX WARN: Type inference failed for: r8v12, types: [T, androidx.compose.runtime.e5] */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(@qd.l final Function3<? super l90, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.foundation.interaction.j jVar, boolean z10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        androidx.compose.foundation.interaction.j jVar2;
        int i14;
        boolean z11;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.foundation.interaction.j jVar3;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.interaction.j jVar4;
        o90 o90VarY;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-458575864);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    jVar2 = jVar;
                    i12 |= h0VarA0.M(jVar2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 == 0) {
                    if ((i10 & 3072) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                    }
                    if ((i11 & 16) == 0) {
                        i12 |= 24576;
                    } else if ((i10 & 24576) == 0) {
                        i12 |= h0VarA0.t0(function2) ? 16384 : 8192;
                    }
                    boolean z13 = false;
                    if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        jVar3 = jVar2;
                        z12 = z11;
                    } else {
                        androidx.compose.ui.g0 g0Var4 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        DefaultConstructorMarker defaultConstructorMarker = null;
                        androidx.compose.foundation.interaction.j jVar5 = i13 != 0 ? null : jVar2;
                        boolean z14 = i14 != 0 ? false : z11;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(-458575864, i12, -1, "androidx.compose.material3.Label (Label.kt:69)");
                        }
                        if (jVar5 == null) {
                            h0VarA0.N(857748595);
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = androidx.compose.foundation.interaction.i.a();
                                h0VarA0.h0(objR0);
                            }
                            jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(1690236644);
                            h0VarA0.J();
                            jVar4 = jVar5;
                        }
                        v80 v80Var = v80.f28161a;
                        t80.f27559b.getClass();
                        androidx.compose.ui.window.v vVarO = v80Var.o(t80.f27560c, 0.0f, h0VarA0, 390, 2);
                        if (z14) {
                            h0VarA0.N(857995293);
                            Object objR02 = h0VarA0.r0();
                            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR02 = new dj(z13, z13, 3, defaultConstructorMarker);
                                h0VarA0.h0(objR02);
                            }
                            o90VarY = (dj) objR02;
                            h0VarA0.J();
                        } else {
                            h0VarA0.N(1690246656);
                            o90VarY = androidx.compose.material3.internal.c1.y(false, false, new androidx.compose.foundation.a5(), h0VarA0, 0, 3);
                            h0VarA0.J();
                        }
                        o90 o90Var = o90VarY;
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        Object objR03 = h0VarA0.r0();
                        h0.a aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR03 == aVar.a()) {
                            objR03 = androidx.compose.runtime.y8.g(null, null, 2, null);
                            h0VarA0.h0(objR03);
                        }
                        objectRef.f108336a = (androidx.compose.runtime.e5) objR03;
                        Object objR04 = h0VarA0.r0();
                        if (objR04 == aVar.a()) {
                            objR04 = new n90(new Function0() { // from class: androidx.compose.material3.zi
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return bj.g(objectRef);
                                }
                            }, vVarO);
                            h0VarA0.h0(objR04);
                        }
                        androidx.compose.material3.internal.c1.i(vVarO, androidx.compose.runtime.internal.a0.e(-1572484206, true, new b(function3, (n90) objR04), h0VarA0, 54), o90Var, g0Var4, null, false, false, false, androidx.compose.runtime.internal.a0.e(-44123786, true, new c(objectRef, function2), h0VarA0, 54), h0VarA0, ((i12 << 6) & 7168) | 102432816, 144);
                        h0VarA0 = h0VarA0;
                        d(!z14, o90Var, jVar4, h0VarA0, 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        jVar3 = jVar5;
                        z12 = z14;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.aj
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return bj.h(function3, g0Var3, jVar3, z12, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 3072;
                z11 = z10;
                if ((i11 & 16) == 0) {
                }
                boolean z132 = false;
                if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            jVar2 = jVar;
            i14 = i11 & 8;
            if (i14 == 0) {
            }
            z11 = z10;
            if ((i11 & 16) == 0) {
            }
            boolean z1322 = false;
            if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        jVar2 = jVar;
        i14 = i11 & 8;
        if (i14 == 0) {
        }
        z11 = z10;
        if ((i11 & 16) == 0) {
        }
        boolean z13222 = false;
        if (h0VarA0.r((i12 & 9363) == 9362, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.j0 g(Ref.ObjectRef objectRef) {
        return (androidx.compose.ui.layout.j0) ((androidx.compose.runtime.e5) objectRef.f108336a).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function3 function3, androidx.compose.ui.g0 g0Var, androidx.compose.foundation.interaction.j jVar, boolean z10, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        f(function3, g0Var, jVar, z10, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}