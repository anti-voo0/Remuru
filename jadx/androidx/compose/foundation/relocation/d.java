package androidx.compose.foundation.relocation;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.m;

/* JADX INFO: compiled from: BringIntoViewRequester.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/relocation/d;", "Landroidx/compose/foundation/relocation/a;", "<init>", "()V", "Lo0/j;", "rect", "", "b", "(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/foundation/relocation/h;", "a", "Landroidx/compose/runtime/collection/d;", "e", "()Landroidx/compose/runtime/collection/d;", "nodes", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,161:1\n1107#2:162\n1085#2,2:163\n424#3,8:165\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n*L\n99#1:162\n99#1:163,2\n102#1:165,8\n*E\n"})
final class d implements androidx.compose.foundation.relocation.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<h> f12737a = new androidx.compose.runtime.collection.d<>(new h[16], 0);

    /* JADX INFO: compiled from: BringIntoViewRequester.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", f = "BringIntoViewRequester.kt", i = {0, 0, 0, 0}, l = {102}, m = "bringIntoView", n = {"rect", "content$iv", "i$iv", "size$iv"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f12738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f12739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f12742e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f12744g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f12742e = obj;
            this.f12744g |= Integer.MIN_VALUE;
            return d.this.b(null, this);
        }
    }

    public static o0.j c(o0.j jVar) {
        return jVar;
    }

    private static final o0.j d(o0.j jVar) {
        return jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0067 -> B:19:0x006a). Please report as a decompilation issue!!! */
    @Override // androidx.compose.foundation.relocation.a
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@m o0.j jVar, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        final o0.j jVar2;
        int i10;
        Object[] objArr;
        int i11;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i12 = aVar.f12744g;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aVar.f12744g = i12 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f12742e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = aVar.f12744g;
        if (i13 == 0) {
            ResultKt.n(obj);
            androidx.compose.runtime.collection.d<h> dVar = this.f12737a;
            h[] hVarArr = dVar.f29587a;
            int iJ = dVar.J();
            jVar2 = jVar;
            i10 = iJ;
            objArr = hVarArr;
            i11 = 0;
            if (i11 < i10) {
            }
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = aVar.f12741d;
            i11 = aVar.f12740c;
            objArr = (Object[]) aVar.f12739b;
            o0.j jVar3 = (o0.j) aVar.f12738a;
            ResultKt.n(obj);
            jVar2 = jVar3;
            i11++;
            if (i11 < i10) {
                h hVar = (h) objArr[i11];
                Function0 function0 = new Function0() { // from class: androidx.compose.foundation.relocation.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return jVar2;
                    }
                };
                aVar.f12738a = jVar2;
                aVar.f12739b = objArr;
                aVar.f12740c = i11;
                aVar.f12741d = i10;
                aVar.f12744g = 1;
                if (androidx.compose.ui.relocation.b.a(hVar, function0, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i11++;
                if (i11 < i10) {
                    return Unit.f107790a;
                }
            }
        }
    }

    @qd.l
    public final androidx.compose.runtime.collection.d<h> e() {
        return this.f12737a;
    }
}