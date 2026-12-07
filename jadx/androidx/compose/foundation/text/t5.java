package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.interaction.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LinkStateInteractionSourceObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/t5;", "", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "<init>", "(Landroidx/compose/foundation/interaction/h;)V", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/foundation/interaction/h;", "", "b", "I", "Focused", "c", "Hovered", "d", "Pressed", "Landroidx/compose/runtime/c5;", "Landroidx/compose/runtime/c5;", "interactionState", "", "f", "()Z", "isFocused", "g", "isHovered", "h", "isPressed", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLinkStateInteractionSourceObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n*L\n1#1,70:1\n1516#2:71\n*S KotlinDebug\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver\n*L\n36#1:71\n*E\n"})
public final class t5 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f15839f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.h f15840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15841b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15842c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15843d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f15844e = androidx.compose.runtime.b8.b(0);

    /* JADX INFO: compiled from: LinkStateInteractionSourceObserver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLinkStateInteractionSourceObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver$collectInteractionsForLinks$2\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,70:1\n287#2,6:71\n*S KotlinDebug\n*F\n+ 1 LinkStateInteractionSourceObserver.kt\nandroidx/compose/foundation/text/LinkStateInteractionSourceObserver$collectInteractionsForLinks$2\n*L\n50#1:71,6\n*E\n"})
    static final class a<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.collection.n2<androidx.compose.foundation.interaction.g> f15845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t5 f15846b;

        a(androidx.collection.n2<androidx.compose.foundation.interaction.g> n2Var, t5 t5Var) {
            this.f15845a = n2Var;
            this.f15846b = t5Var;
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
            int i10;
            if ((gVar instanceof e.a) || (gVar instanceof c.a) || (gVar instanceof l.b)) {
                this.f15845a.a0(gVar);
            } else if (gVar instanceof e.b) {
                this.f15845a.C0(((e.b) gVar).a());
            } else if (gVar instanceof c.b) {
                this.f15845a.C0(((c.b) gVar).a());
            } else if (gVar instanceof l.c) {
                this.f15845a.C0(((l.c) gVar).a());
            } else if (gVar instanceof l.a) {
                this.f15845a.C0(((l.a) gVar).a());
            }
            androidx.collection.n2<androidx.compose.foundation.interaction.g> n2Var = this.f15845a;
            t5 t5Var = this.f15846b;
            Object[] objArr = n2Var.f6297a;
            int i11 = n2Var.f6298b;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                androidx.compose.foundation.interaction.g gVar2 = (androidx.compose.foundation.interaction.g) objArr[i13];
                if (gVar2 instanceof e.a) {
                    i10 = t5Var.f15842c;
                } else if (gVar2 instanceof c.a) {
                    i10 = t5Var.f15841b;
                } else if (gVar2 instanceof l.b) {
                    i10 = t5Var.f15843d;
                }
                i12 |= i10;
            }
            this.f15846b.f15844e.o(i12);
            return Unit.f107790a;
        }
    }

    public t5(@qd.l androidx.compose.foundation.interaction.h hVar) {
        this.f15840a = hVar;
    }

    @qd.m
    public final Object e(@qd.l Continuation<? super Unit> continuation) {
        Object objCollect = this.f15840a.c().collect(new a(new androidx.collection.n2(0, 1, null), this), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    public final boolean f() {
        return (this.f15844e.h() & this.f15841b) != 0;
    }

    public final boolean g() {
        return (this.f15844e.h() & this.f15842c) != 0;
    }

    public final boolean h() {
        return (this.f15844e.h() & this.f15843d) != 0;
    }
}