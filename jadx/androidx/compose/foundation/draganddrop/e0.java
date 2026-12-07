package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.w2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LegacyDragAndDropSourceWithDefaultPainter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@w2
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B0\u0012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nRC\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002¢\u0006\u0002\b\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/draganddrop/e0;", "Landroidx/compose/ui/node/m;", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/r;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "dragAndDropSourceHandler", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "s", "Lkotlin/jvm/functions/Function2;", "tc", "()Lkotlin/jvm/functions/Function2;", "uc", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e0 extends androidx.compose.ui.node.m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function2<? super r, ? super Continuation<? super Unit>, ? extends Object> f8093s;

    /* JADX INFO: compiled from: LegacyDragAndDropSourceWithDefaultPainter.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/draganddrop/r;", "", "<anonymous>", "(Landroidx/compose/foundation/draganddrop/r;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.draganddrop.LegacyDragSourceNodeWithDefaultPainter$2", f = "LegacyDragAndDropSourceWithDefaultPainter.android.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8095b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = e0.this.new a(continuation);
            aVar.f8095b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8094a;
            if (i10 == 0) {
                ResultKt.n(obj);
                r rVar = (r) this.f8095b;
                Function2<r, Continuation<? super Unit>, Object> function2Tc = e0.this.tc();
                this.f8094a = 1;
                if (function2Tc.invoke(rVar, this) == coroutineSingletons) {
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
        public final Object invoke(r rVar, Continuation<? super Unit> continuation) {
            return ((a) create(rVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LegacyDragAndDropSourceWithDefaultPainter.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<androidx.compose.ui.draw.k, androidx.compose.ui.draw.r> {
        b(Object obj) {
            super(1, obj, e.class, "cachePicture", "cachePicture(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.draw.r invoke(androidx.compose.ui.draw.k kVar) {
            return ((e) this.receiver).c(kVar);
        }
    }

    public e0(@qd.l Function2<? super r, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f8093s = function2;
        final e eVar = new e();
        gc(androidx.compose.ui.draw.q.a(new b(eVar)));
        gc(new b0(new Function1() { // from class: androidx.compose.foundation.draganddrop.d0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                eVar.f((androidx.compose.ui.graphics.drawscope.f) obj);
                return Unit.f107790a;
            }
        }, new a(null)));
    }

    public static Unit rc(e eVar, androidx.compose.ui.graphics.drawscope.f fVar) {
        eVar.f(fVar);
        return Unit.f107790a;
    }

    private static final Unit sc(e eVar, androidx.compose.ui.graphics.drawscope.f fVar) {
        eVar.f(fVar);
        return Unit.f107790a;
    }

    @qd.l
    public final Function2<r, Continuation<? super Unit>, Object> tc() {
        return this.f8093s;
    }

    public final void uc(@qd.l Function2<? super r, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f8093s = function2;
    }
}