package androidx.compose.foundation.text.input.internal;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: CursorAnchorInfoController.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010$R\u0016\u0010&\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010%R\u0016\u0010'\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010%R\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010%R\u0016\u0010\u0011\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010%R\u0016\u0010\u0012\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010%R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Landroidx/compose/foundation/text/input/internal/c1;", "", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/u;", "composeImm", "Lkotlinx/coroutines/r0;", "monitorScope", "<init>", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/u;Lkotlinx/coroutines/r0;)V", "", "immediate", "monitor", "includeInsertionMarker", "includeCharacterBounds", "includeEditorBounds", "includeLineBounds", "", "e", "(ZZZZZZ)V", "f", "()V", "Landroid/view/inputmethod/CursorAnchorInfo;", "c", "()Landroid/view/inputmethod/CursorAnchorInfo;", "", "cursorUpdateMode", "d", "(I)V", "a", "Landroidx/compose/foundation/text/input/internal/n7;", "b", "Landroidx/compose/foundation/text/input/internal/d7;", "Landroidx/compose/foundation/text/input/internal/u;", "Lkotlinx/coroutines/r0;", "Z", "monitorEnabled", "hasPendingImmediateRequest", "Lkotlinx/coroutines/m2;", "g", "Lkotlinx/coroutines/m2;", "monitorJob", "h", "i", "j", "k", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "l", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Landroidx/compose/ui/graphics/v3;", "m", "[F", "matrix", "Landroid/graphics/Matrix;", "n", "Landroid/graphics/Matrix;", "androidMatrix", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nCursorAnchorInfoController.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorAnchorInfoController.android.kt\nandroidx/compose/foundation/text/input/internal/CursorAnchorInfoController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
public final class c1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f13781o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n7 f13782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final d7 f13783b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u f13784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f13785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13786e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13787f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.m2 f13788g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13789h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13790i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f13791j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f13792k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final CursorAnchorInfo.Builder f13793l = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final float[] f13794m = androidx.compose.ui.graphics.v3.c(null, 1, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Matrix f13795n = new Matrix();

    /* JADX INFO: compiled from: CursorAnchorInfoController.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1", f = "CursorAnchorInfoController.android.kt", i = {}, l = {org.objectweb.asm.w.O2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13796a;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.c1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CursorAnchorInfoController.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0111a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ c1 f13798a;

            C0111a(c1 c1Var) {
                this.f13798a = c1Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(CursorAnchorInfo cursorAnchorInfo, Continuation<? super Unit> continuation) {
                this.f13798a.f13784c.d(cursorAnchorInfo);
                return Unit.f107790a;
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public static CursorAnchorInfo j(c1 c1Var) {
            return c1Var.c();
        }

        private static final CursorAnchorInfo n(c1 c1Var) {
            return c1Var.c();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c1.this.new a(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13796a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final c1 c1Var = c1.this;
                e0.g gVar = new e0.g(kotlinx.coroutines.flow.k.j0(t8.z(new Function0() { // from class: androidx.compose.foundation.text.input.internal.b1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return c1Var.c();
                    }
                }), 1));
                C0111a c0111a = new C0111a(c1.this);
                this.f13796a = 1;
                if (gVar.collect(c0111a, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public c1(@qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l u uVar, @qd.l kotlinx.coroutines.r0 r0Var) {
        this.f13782a = n7Var;
        this.f13783b = d7Var;
        this.f13784c = uVar;
        this.f13785d = r0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CursorAnchorInfo c() {
        androidx.compose.ui.layout.j0 j0VarD;
        androidx.compose.ui.layout.j0 j0VarE;
        androidx.compose.ui.text.m4 m4VarF;
        androidx.compose.ui.layout.j0 j0VarK = this.f13783b.k();
        if (j0VarK != null) {
            if (!j0VarK.z()) {
                j0VarK = null;
            }
            if (j0VarK != null && (j0VarD = this.f13783b.d()) != null) {
                if (!j0VarD.z()) {
                    j0VarD = null;
                }
                if (j0VarD != null && (j0VarE = this.f13783b.e()) != null) {
                    if (!j0VarE.z()) {
                        j0VarE = null;
                    }
                    if (j0VarE != null && (m4VarF = this.f13783b.f()) != null) {
                        androidx.compose.foundation.text.input.m mVarW = this.f13782a.w();
                        androidx.compose.ui.graphics.v3.m(this.f13794m);
                        j0VarK.Q0(this.f13794m);
                        androidx.compose.ui.graphics.s0.a(this.f13795n, this.f13794m);
                        o0.j jVarQ = androidx.compose.foundation.text.selection.i3.q(j0VarD);
                        o0.g.f114490b.getClass();
                        return a1.b(this.f13793l, mVarW, mVarW.h(), mVarW.d(), m4VarF, this.f13795n, jVarQ.T(j0VarK.w0(j0VarD, o0.g.f114491c)), androidx.compose.foundation.text.selection.i3.q(j0VarE).T(j0VarK.w0(j0VarE, o0.g.f114491c)), this.f13789h, this.f13790i, this.f13791j, this.f13792k);
                    }
                }
            }
        }
        return null;
    }

    private final void e(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f13789h = z12;
        this.f13790i = z13;
        this.f13791j = z14;
        this.f13792k = z15;
        if (z10) {
            this.f13787f = true;
            CursorAnchorInfo cursorAnchorInfoC = c();
            if (cursorAnchorInfoC != null) {
                this.f13784c.d(cursorAnchorInfoC);
            }
        }
        this.f13786e = z11;
        f();
    }

    private final void f() {
        if (!this.f13786e) {
            kotlinx.coroutines.m2 m2Var = this.f13788g;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.f13788g = null;
            return;
        }
        kotlinx.coroutines.m2 m2Var2 = this.f13788g;
        if (m2Var2 == null || !m2Var2.isActive()) {
            this.f13788g = kotlinx.coroutines.k.f(this.f13785d, null, kotlinx.coroutines.t0.UNDISPATCHED, new a(null), 1, null);
        }
    }

    public final void d(int i10) {
        c1 c1Var;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = false;
        boolean z15 = (i10 & 1) != 0;
        boolean z16 = (i10 & 2) != 0;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            boolean z17 = (i10 & 16) != 0;
            boolean z18 = (i10 & 8) != 0;
            boolean z19 = (i10 & 4) != 0;
            if (i11 >= 34 && (i10 & 32) != 0) {
                z14 = true;
            }
            if (z17 || z18 || z19 || z14) {
                z11 = z14;
                z10 = z19;
                z13 = z18;
                z12 = z17;
                c1Var = this;
            } else {
                c1Var = this;
                if (i11 >= 34) {
                    z12 = true;
                    z13 = true;
                    z10 = true;
                    z11 = true;
                } else {
                    z11 = z14;
                    z12 = true;
                    z13 = true;
                    z10 = true;
                }
            }
        } else {
            c1Var = this;
            z10 = false;
            z11 = false;
            z12 = true;
            z13 = true;
        }
        c1Var.e(z15, z16, z12, z13, z10, z11);
    }
}