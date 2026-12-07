package androidx.compose.ui;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MotionDurationScale.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/h0;", "Lkotlin/coroutines/CoroutineContext$Element;", "", "g0", "()F", "scaleFactor", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "P", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface h0 extends CoroutineContext.Element {

    @qd.l
    public static final b P = b.f33501a;

    /* JADX INFO: compiled from: MotionDurationScale.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static <R> R a(@qd.l h0 h0Var, R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(h0Var, r10, function2);
        }

        @qd.m
        public static <E extends CoroutineContext.Element> E b(@qd.l h0 h0Var, @qd.l CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(h0Var, key);
        }

        @qd.l
        public static CoroutineContext c(@qd.l h0 h0Var, @qd.l CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(h0Var, key);
        }

        @qd.l
        public static CoroutineContext d(@qd.l h0 h0Var, @qd.l CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(h0Var, coroutineContext);
        }
    }

    /* JADX INFO: compiled from: MotionDurationScale.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/h0$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/compose/ui/h0;", "<init>", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements CoroutineContext.Key<h0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f33501a = new b();

        private b() {
        }
    }

    float g0();

    @Override // kotlin.coroutines.CoroutineContext.Element
    @qd.l
    default CoroutineContext.Key<?> getKey() {
        return P;
    }
}