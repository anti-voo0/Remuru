package androidx.compose.material.ripple;

import androidx.collection.r2;
import androidx.compose.foundation.interaction.l;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.o2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: CommonRipple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0015*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/material/ripple/g;", "Landroidx/compose/material/ripple/u;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/o2;", "color", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "<init>", "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/l$b;", "interaction", "Lo0/n;", "size", "", "targetRadius", "", "lc", "(Landroidx/compose/foundation/interaction/l$b;JF)V", "tc", "(Landroidx/compose/foundation/interaction/l$b;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "mc", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "Qb", "()V", "Landroidx/collection/r2;", "Landroidx/compose/material/ripple/m;", "B", "Landroidx/collection/r2;", "ripples", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nCommonRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonRipple.kt\nandroidx/compose/material/ripple/CommonRippleNode\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n357#2,4:174\n329#2,6:178\n339#2,3:185\n342#2,9:189\n361#2:198\n357#2,4:199\n329#2,6:203\n339#2,3:210\n342#2,2:214\n345#2,6:217\n361#2:223\n1399#3:184\n1270#3:188\n1399#3:209\n1270#3:213\n1#4:216\n*S KotlinDebug\n*F\n+ 1 CommonRipple.kt\nandroidx/compose/material/ripple/CommonRippleNode\n*L\n75#1:174,4\n75#1:178,6\n75#1:185,3\n75#1:189,9\n75#1:198\n98#1:199,4\n98#1:203,6\n98#1:210,3\n98#1:214,2\n98#1:217,6\n98#1:223\n75#1:184\n75#1:188\n98#1:209\n98#1:213\n*E\n"})
public final class g extends u {
    public static final int C = 8;

    @qd.l
    private final r2<l.b, m> B;

    /* JADX INFO: compiled from: CommonRipple.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ripple.CommonRippleNode$addRipple$2", f = "CommonRipple.kt", i = {}, l = {org.objectweb.asm.w.f117739u1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f19109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f19110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l.b f19111d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar, g gVar, l.b bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19109b = mVar;
            this.f19110c = gVar;
            this.f19111d = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f19109b, this.f19110c, this.f19111d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19108a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    m mVar = this.f19109b;
                    this.f19108a = 1;
                    if (mVar.f(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                this.f19110c.B.l0(this.f19111d);
                androidx.compose.ui.node.u.b(this.f19110c);
                return Unit.f107790a;
            } catch (Throwable th) {
                this.f19110c.B.l0(this.f19111d);
                androidx.compose.ui.node.u.b(this.f19110c);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ g(androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, o2 o2Var, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, z10, f10, o2Var, function0);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.B.K();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    @Override // androidx.compose.material.ripple.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lc(@qd.l l.b bVar, long j10, float f10) {
        r2<l.b, m> r2Var = this.B;
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j11 = jArr[i10];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j11) < 128) {
                            int i13 = (i10 << 3) + i12;
                            ((m) objArr2[i13]).j();
                        }
                        j11 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        m mVar = new m(nc() ? o0.g.d(bVar.a()) : null, f10, nc(), null);
        this.B.q0(bVar, mVar);
        kotlinx.coroutines.k.f(Bb(), null, null, new a(mVar, this, bVar, null), 3, null);
        androidx.compose.ui.node.u.b(this);
    }

    @Override // androidx.compose.material.ripple.u
    public void mc(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        float f10;
        int i10;
        int i11;
        int i12;
        float f11;
        float fD = oc().invoke().d();
        if (fD == 0.0f) {
            return;
        }
        r2<l.b, m> r2Var = this.B;
        Object[] objArr = r2Var.f6001b;
        Object[] objArr2 = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i13 = 0;
        while (true) {
            long j10 = jArr[i13];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8;
                int i15 = 8 - ((~(i13 - length)) >>> 31);
                long j11 = j10;
                int i16 = 0;
                while (i16 < i15) {
                    if ((j11 & 255) < 128) {
                        int i17 = (i13 << 3) + i16;
                        i10 = i16;
                        i11 = i15;
                        i12 = i14;
                        f11 = fD;
                        ((m) objArr2[i17]).g(fVar, h2.w(pc(), fD, 0.0f, 0.0f, 0.0f, 14, null));
                    } else {
                        i10 = i16;
                        i11 = i15;
                        i12 = i14;
                        f11 = fD;
                    }
                    j11 >>= i12;
                    i16 = i10 + 1;
                    fD = f11;
                    i15 = i11;
                    i14 = i12;
                }
                int i18 = i15;
                f10 = fD;
                if (i18 != i14) {
                    return;
                }
            } else {
                f10 = fD;
            }
            if (i13 == length) {
                return;
            }
            i13++;
            fD = f10;
        }
    }

    @Override // androidx.compose.material.ripple.u
    public void tc(@qd.l l.b bVar) {
        m mVar = (m) this.B.p(bVar);
        if (mVar != null) {
            mVar.j();
        }
    }

    private g(androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, o2 o2Var, Function0<l> function0) {
        super(hVar, z10, f10, o2Var, function0, null);
        this.B = new r2<>(0, 1, null);
    }
}