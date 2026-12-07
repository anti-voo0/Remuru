package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: PausableComposition.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 3*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J:\u0010\u001e\u001a\u00020\u00072\u001f\u0010\u001c\u001a\u001b\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\nJ#\u0010$\u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\nR\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,R\"\u00102\u001a\u00028\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b(\u00100\"\u0004\b1\u0010\u0005¨\u00064"}, d2 = {"Landroidx/compose/runtime/d7;", "N", "Landroidx/compose/runtime/h;", "root", "<init>", "(Ljava/lang/Object;)V", "node", "", "n", "o", "()V", "", "index", "count", "b", "(II)V", "from", "to", "i", "(III)V", "clear", "instance", "m", "(ILjava/lang/Object;)V", "l", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "block", "value", "k", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V", "e", "applier", "Landroidx/compose/runtime/internal/v0;", "rememberManager", "q", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/internal/v0;)V", "p", "Landroidx/collection/y1;", "a", "Landroidx/collection/y1;", "operations", "Landroidx/collection/n2;", "Landroidx/collection/n2;", "instances", "c", "Ljava/lang/Object;", "()Ljava/lang/Object;", "r", "current", "d", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/RecordingApplier\n+ 2 IntList.kt\nandroidx/collection/IntListKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,592:1\n905#2:593\n1516#3:594\n1516#3:596\n65#4:595\n1395#5,4:597\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/RecordingApplier\n*L\n358#1:593\n359#1:594\n417#1:596\n415#1:595\n472#1:597,4\n*E\n"})
public final class d7<N> implements h<N> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f30221d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f30222e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30223f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f30224g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f30225h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f30226i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f30227j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f30228k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f30229l = 6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f30230m = 7;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f30231n = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f30232o = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.y1 f30233a = new androidx.collection.y1(0, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.collection.n2<Object> f30234b = new androidx.collection.n2<>(0, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private N f30235c;

    /* JADX INFO: compiled from: PausableComposition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/d7$a;", "", "<init>", "()V", "", "UP", "I", "DOWN", "REMOVE", "MOVE", "CLEAR", "INSERT_BOTTOM_UP", "INSERT_TOP_DOWN", "APPLY", "REUSE", "RECOMPOSE_PENDING", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public d7(N n10) {
        this.f30235c = n10;
    }

    @Override // androidx.compose.runtime.h
    public N a() {
        return this.f30235c;
    }

    @Override // androidx.compose.runtime.h
    public void b(int i10, int i11) {
        this.f30233a.b0(2);
        this.f30233a.b0(i10);
        this.f30233a.b0(i11);
    }

    @Override // androidx.compose.runtime.h
    public void clear() {
        this.f30233a.b0(4);
    }

    @Override // androidx.compose.runtime.h
    public void e() {
        this.f30233a.b0(8);
    }

    @Override // androidx.compose.runtime.h
    public void i(int i10, int i11, int i12) {
        this.f30233a.b0(3);
        this.f30233a.b0(i10);
        this.f30233a.b0(i11);
        this.f30233a.b0(i12);
    }

    @Override // androidx.compose.runtime.h
    public void k(@qd.l Function2<? super N, Object, Unit> function2, @qd.m Object obj) {
        this.f30233a.b0(7);
        this.f30234b.a0(function2);
        this.f30234b.a0(obj);
    }

    @Override // androidx.compose.runtime.h
    public void l(int i10, N n10) {
        this.f30233a.b0(6);
        this.f30233a.b0(i10);
        this.f30234b.a0(n10);
    }

    @Override // androidx.compose.runtime.h
    public void m(int i10, N n10) {
        this.f30233a.b0(5);
        this.f30233a.b0(i10);
        this.f30234b.a0(n10);
    }

    @Override // androidx.compose.runtime.h
    public void n(N n10) {
        this.f30233a.b0(1);
        this.f30234b.a0(n10);
    }

    @Override // androidx.compose.runtime.h
    public void o() {
        this.f30233a.b0(0);
    }

    public final void p() {
        this.f30233a.b0(9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(@qd.l h<N> hVar, @qd.l androidx.compose.runtime.internal.v0 v0Var) {
        Exception exc;
        int i10;
        int i11;
        androidx.collection.y1 y1Var = this.f30233a;
        int i12 = y1Var.f6066b;
        androidx.collection.n2<Object> n2Var = this.f30234b;
        androidx.collection.n2 n2Var2 = new androidx.collection.n2(0, 1, null);
        hVar.getClass();
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i13 + 1;
            try {
                try {
                    switch (y1Var.w(i13)) {
                        case 0:
                            hVar.o();
                            i13 = i15;
                            break;
                        case 1:
                            int i16 = i14 + 1;
                            hVar.n(n2Var.y(i14));
                            i14 = i16;
                            i13 = i15;
                            break;
                        case 2:
                            int i17 = i13 + 2;
                            i13 += 3;
                            hVar.b(y1Var.w(i15), y1Var.w(i17));
                            break;
                        case 3:
                            int i18 = i13 + 2;
                            try {
                                i10 = i13 + 3;
                            } catch (Exception e10) {
                                exc = e10;
                                i13 = i18;
                            }
                            try {
                                i13 += 4;
                                hVar.i(y1Var.w(i15), y1Var.w(i18), y1Var.w(i10));
                            } catch (Exception e11) {
                                exc = e11;
                                i13 = i10;
                                throw new e0(n2Var, n2Var2, y1Var, i13 - 1, exc);
                            }
                            break;
                        case 4:
                            hVar.clear();
                            i13 = i15;
                            break;
                        case 5:
                            i13 += 2;
                            i11 = i14 + 1;
                            hVar.m(y1Var.w(i15), n2Var.y(i14));
                            i14 = i11;
                            break;
                        case 6:
                            i13 += 2;
                            try {
                                i11 = i14 + 1;
                                hVar.l(y1Var.w(i15), n2Var.y(i14));
                                i14 = i11;
                            } catch (Exception e12) {
                                exc = e12;
                                throw new e0(n2Var, n2Var2, y1Var, i13 - 1, exc);
                            }
                            break;
                        case 7:
                            int i19 = i14 + 1;
                            Object objY = n2Var.y(i14);
                            Intrinsics.n(objY, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            TypeIntrinsics.q(objY, 2);
                            i14 += 2;
                            hVar.k((Function2) objY, n2Var.y(i19));
                            i13 = i15;
                            break;
                        case 8:
                            Object objA = hVar.a();
                            if (objA instanceof c0) {
                                v0Var.k((c0) objA);
                            }
                            n2Var2.a0(objA);
                            hVar.e();
                            i13 = i15;
                            break;
                        default:
                            i13 = i15;
                            break;
                    }
                } catch (Exception e13) {
                    exc = e13;
                    i13 = i15;
                }
            } catch (Throwable th) {
                hVar.c();
                throw th;
            }
        }
        if (i14 != n2Var.f6298b) {
            j0.d("Applier operation size mismatch");
        }
        n2Var.l0();
        y1Var.f6066b = 0;
        hVar.c();
    }

    public void r(N n10) {
        this.f30235c = n10;
    }
}