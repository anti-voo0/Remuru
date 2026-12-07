package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.gestures.j5;
import androidx.compose.foundation.gestures.z2;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.focus.p0;
import androidx.compose.ui.focus.q0;
import androidx.compose.ui.focus.v0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.a1;
import androidx.compose.ui.input.pointer.c1;
import androidx.compose.ui.input.pointer.e0;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.input.pointer.n0;
import androidx.compose.ui.input.pointer.s;
import androidx.compose.ui.input.pointer.t0;
import androidx.compose.ui.input.pointer.u;
import androidx.compose.ui.node.f2;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: StylusHandwriting.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0017R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\tR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/foundation/text/handwriting/l;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/f2;", "Landroidx/compose/ui/focus/m;", "Landroidx/compose/ui/focus/p0;", "Lkotlin/Function0;", "", "onHandwritingSlopExceeded", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/focus/v0;", "focusState", "e0", "(Landroidx/compose/ui/focus/v0;)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "s4", "()V", "L8", "s", "Lkotlin/jvm/functions/Function0;", "sc", "()Lkotlin/jvm/functions/Function0;", "tc", "", "t", "Z", "focused", "Landroidx/compose/ui/input/pointer/c1;", "u", "Landroidx/compose/ui/input/pointer/c1;", "suspendingPointerInputModifierNode", "Landroidx/compose/ui/node/p2;", "u3", "()J", "touchBoundsExpansion", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public class l extends androidx.compose.ui.node.m implements f2, androidx.compose.ui.focus.m, p0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f13679v = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f13680s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f13681t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final c1 f13682u;

    /* JADX INFO: compiled from: StylusHandwriting.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: androidx.compose.foundation.text.handwriting.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: StylusHandwriting.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", f = "StylusHandwriting.kt", i = {0, 1, 1, 1, 2, 2}, l = {116, 144, w.f117721q3}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown", "pass", "$this$awaitEachGesture", "firstDown"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"}, v = 1)
        @SourceDebugExtension({"SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingNode$suspendingPointerInputModifierNode$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,226:1\n65#2:227\n65#2:230\n69#2:235\n69#2:238\n60#3:228\n60#3:231\n85#3:234\n70#3:236\n70#3:239\n90#3:242\n23#4:229\n23#4:232\n23#4:237\n23#4:240\n54#5:233\n59#5:241\n118#6:243\n35#6,5:244\n119#6:249\n118#6:250\n35#6,5:251\n119#6:256\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingNode$suspendingPointerInputModifierNode$1$1\n*L\n125#1:227\n126#1:230\n127#1:235\n128#1:238\n125#1:228\n126#1:231\n126#1:234\n127#1:236\n128#1:239\n128#1:242\n125#1:229\n126#1:232\n127#1:237\n128#1:240\n126#1:233\n128#1:241\n147#1:243\n147#1:244,5\n147#1:249\n184#1:250\n184#1:251,5\n184#1:256\n*E\n"})
        static final class C0107a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f13684b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f13685c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f13686d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private /* synthetic */ Object f13687e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ l f13688f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0107a(l lVar, Continuation<? super C0107a> continuation) {
                super(2, continuation);
                this.f13688f = lVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0107a c0107a = new C0107a(this.f13688f, continuation);
                c0107a.f13687e = obj;
                return c0107a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
            
                if (r8 == r1) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x00eb, code lost:
            
                if (r9 != r1) goto L40;
             */
            /* JADX WARN: Code restructure failed: missing block: B:71:0x019e, code lost:
            
                if (r4 != r1) goto L73;
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x01a0, code lost:
            
                return r1;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00eb -> B:40:0x00ef). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x019e -> B:73:0x01a1). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                androidx.compose.ui.input.pointer.c cVar;
                Object objD;
                androidx.compose.ui.input.pointer.c cVar2;
                u uVar;
                f0 f0Var;
                Object objW8;
                androidx.compose.ui.input.pointer.c cVar3;
                f0 f0Var2;
                f0 f0Var3;
                androidx.compose.ui.input.pointer.c cVar4;
                f0 f0Var4;
                Object objW82;
                f0 f0Var5;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13686d;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    cVar = (androidx.compose.ui.input.pointer.c) this.f13687e;
                    u uVar2 = u.Initial;
                    this.f13687e = cVar;
                    this.f13686d = 1;
                    objD = j5.d(cVar, true, uVar2, this);
                } else if (i10 == 1) {
                    cVar = (androidx.compose.ui.input.pointer.c) this.f13687e;
                    ResultKt.n(obj);
                    objD = obj;
                } else if (i10 == 2) {
                    uVar = (u) this.f13685c;
                    f0Var = (f0) this.f13684b;
                    cVar2 = (androidx.compose.ui.input.pointer.c) this.f13687e;
                    ResultKt.n(obj);
                    objW8 = obj;
                    s sVar = (s) objW8;
                    List<f0> listE = sVar.e();
                    int size = listE.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            cVar3 = cVar2;
                            f0Var2 = null;
                            break;
                        }
                        f0Var2 = listE.get(i11);
                        f0 f0Var6 = f0Var2;
                        if (!f0Var6.J()) {
                            cVar3 = cVar2;
                            if (e0.d(f0Var6.u(), f0Var.u()) && f0Var6.z()) {
                                break;
                            }
                        } else {
                            cVar3 = cVar2;
                        }
                        i11++;
                        cVar2 = cVar3;
                    }
                    f0 f0Var7 = f0Var2;
                    if (f0Var7 == null || f0Var7.H() - f0Var.H() >= cVar3.c().j() || sVar.f() == 2) {
                        f0Var7 = null;
                    } else if (o0.g.m(o0.g.v(f0Var7.x(), f0Var.x())) <= cVar3.c().b()) {
                        cVar2 = cVar3;
                        this.f13687e = cVar2;
                        this.f13684b = f0Var;
                        this.f13685c = uVar;
                        this.f13686d = 2;
                        objW8 = cVar2.W8(uVar, this);
                    }
                    if (f0Var7 == null) {
                        return Unit.f107790a;
                    }
                    if (!this.f13688f.f13681t) {
                        q0.d(this.f13688f);
                    }
                    this.f13688f.sc().invoke();
                    f0Var7.a();
                    f0Var3 = f0Var;
                    cVar4 = cVar3;
                    u uVar3 = u.Initial;
                    this.f13687e = cVar4;
                    this.f13684b = f0Var3;
                    f0Var4 = null;
                    this.f13685c = null;
                    this.f13686d = 3;
                    objW82 = cVar4.W8(uVar3, this);
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    f0Var3 = (f0) this.f13684b;
                    cVar4 = (androidx.compose.ui.input.pointer.c) this.f13687e;
                    ResultKt.n(obj);
                    f0Var4 = null;
                    objW82 = obj;
                    List<f0> listE2 = ((s) objW82).e();
                    int size2 = listE2.size();
                    int i12 = 0;
                    while (true) {
                        if (i12 >= size2) {
                            f0Var5 = f0Var4;
                            break;
                        }
                        f0Var5 = listE2.get(i12);
                        f0 f0Var8 = f0Var5;
                        if (!f0Var8.J() && e0.d(f0Var8.u(), f0Var3.u()) && f0Var8.z()) {
                            break;
                        }
                        i12++;
                    }
                    f0 f0Var9 = f0Var5;
                    if (f0Var9 == null) {
                        return Unit.f107790a;
                    }
                    f0Var9.a();
                    u uVar32 = u.Initial;
                    this.f13687e = cVar4;
                    this.f13684b = f0Var3;
                    f0Var4 = null;
                    this.f13685c = null;
                    this.f13686d = 3;
                    objW82 = cVar4.W8(uVar32, this);
                }
                f0 f0Var10 = (f0) objD;
                int iG = f0Var10.G();
                t0.f33964b.getClass();
                if (iG != t0.f33968f && f0Var10.G() != t0.f33969g) {
                    return Unit.f107790a;
                }
                u uVar4 = (this.f13688f.f13681t || (Float.intBitsToFloat((int) (f0Var10.x() >> 32)) >= 0.0f && Float.intBitsToFloat((int) (f0Var10.x() >> 32)) < ((float) ((int) (cVar.b() >> 32))) && Float.intBitsToFloat((int) (f0Var10.x() & 4294967295L)) >= 0.0f && Float.intBitsToFloat((int) (f0Var10.x() & 4294967295L)) < ((float) ((int) (cVar.b() & 4294967295L))))) ? u.Initial : u.Main;
                cVar2 = cVar;
                uVar = uVar4;
                f0Var = f0Var10;
                this.f13687e = cVar2;
                this.f13684b = f0Var;
                this.f13685c = uVar;
                this.f13686d = 2;
                objW8 = cVar2.W8(uVar, this);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((C0107a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            Object objE = z2.e(n0Var, new C0107a(l.this, null), continuation);
            return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
        }
    }

    public l(@qd.l Function0<Unit> function0) {
        this.f13680s = function0;
        c1 c1VarA = a1.a(new a());
        gc(c1VarA);
        this.f13682u = c1VarA;
    }

    public final void L8() {
        this.f13682u.L8();
    }

    @Override // androidx.compose.ui.focus.m
    public void e0(@qd.l v0 v0Var) {
        this.f13681t = v0Var.a();
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l s sVar, @qd.l u uVar, long j10) {
        this.f13682u.f7(sVar, uVar, j10);
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        this.f13682u.s4();
    }

    @qd.l
    public final Function0<Unit> sc() {
        return this.f13680s;
    }

    public final void tc(@qd.l Function0<Unit> function0) {
        this.f13680s = function0;
    }

    @Override // androidx.compose.ui.node.f2
    public long u3() {
        return k.a().m(androidx.compose.ui.node.k.z(this).a());
    }
}