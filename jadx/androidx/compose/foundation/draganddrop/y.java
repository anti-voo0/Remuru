package androidx.compose.foundation.draganddrop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* JADX INFO: compiled from: DragAndDropSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001BJ\u0012+\u0010\t\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002j\u0002`\u0007¢\u0006\u0002\b\b\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016Ru\u0010\t\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002j\u0002`\u0007¢\u0006\u0002\b\b2+\u0010\u0018\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002j\u0002`\u0007¢\u0006\u0002\b\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c*\u0004\b\u001d\u0010\u001eRG\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"*\u0004\b#\u0010\u001e¨\u0006$"}, d2 = {"Landroidx/compose/foundation/draganddrop/y;", "Landroidx/compose/ui/node/m;", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/t;", "Lkotlin/coroutines/Continuation;", "", "", "Landroidx/compose/foundation/draganddrop/DragAndDropStartDetector;", "Lkotlin/ExtensionFunctionType;", "detectDragStart", "Lkotlin/Function1;", "Lo0/g;", "Landroidx/compose/ui/draganddrop/l;", "transferData", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/draganddrop/e;", "s", "Landroidx/compose/foundation/draganddrop/e;", "cacheDrawScopeDragShadowCallback", "Landroidx/compose/foundation/draganddrop/q;", "t", "Landroidx/compose/foundation/draganddrop/q;", "dragAndDropModifierNode", "<set-?>", "tc", "()Lkotlin/jvm/functions/Function2;", "xc", "(Lkotlin/jvm/functions/Function2;)V", "getDetectDragStart$delegate", "(Landroidx/compose/foundation/draganddrop/y;)Ljava/lang/Object;", "vc", "()Lkotlin/jvm/functions/Function1;", "yc", "(Lkotlin/jvm/functions/Function1;)V", "getTransferData$delegate", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y extends androidx.compose.ui.node.m {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final e f8135s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final q f8136t;

    /* JADX INFO: compiled from: DragAndDropSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<androidx.compose.ui.draw.k, androidx.compose.ui.draw.r> {
        a(Object obj) {
            super(1, obj, e.class, "cachePicture", "cachePicture(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.ui.draw.r invoke(androidx.compose.ui.draw.k kVar) {
            return ((e) this.receiver).c(kVar);
        }
    }

    public y(@qd.l Function2<? super t, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function1) {
        e eVar = new e();
        gc(androidx.compose.ui.draw.q.a(new a(eVar)));
        this.f8135s = eVar;
        q qVar = new q(new Function1() { // from class: androidx.compose.foundation.draganddrop.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return y.sc(this.f8134a, (androidx.compose.ui.graphics.drawscope.f) obj);
            }
        }, function2, function1);
        gc(qVar);
        this.f8136t = qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sc(y yVar, androidx.compose.ui.graphics.drawscope.f fVar) {
        yVar.f8135s.f(fVar);
        return Unit.f107790a;
    }

    private static Object uc(y yVar) {
        return new MutablePropertyReference0Impl(yVar.f8136t, q.class, "detectDragStart", "getDetectDragStart()Lkotlin/jvm/functions/Function2;", 0);
    }

    private static Object wc(y yVar) {
        return new MutablePropertyReference0Impl(yVar.f8136t, q.class, "transferData", "getTransferData()Lkotlin/jvm/functions/Function1;", 0);
    }

    @qd.l
    public final Function2<t, Continuation<? super Unit>, Object> tc() {
        return this.f8136t.uc();
    }

    @qd.l
    public final Function1<o0.g, androidx.compose.ui.draganddrop.l> vc() {
        return this.f8136t.wc();
    }

    public final void xc(@qd.l Function2<? super t, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f8136t.xc(function2);
    }

    public final void yc(@qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function1) {
        this.f8136t.zc(function1);
    }
}