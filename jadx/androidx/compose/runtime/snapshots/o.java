package androidx.compose.runtime.snapshots;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SnapshotContextElement.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/snapshots/o;", "Lkotlin/coroutines/CoroutineContext$Element;", "N", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface o extends CoroutineContext.Element {

    @qd.l
    public static final b N = b.f31276a;

    /* JADX INFO: compiled from: SnapshotContextElement.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static <R> R a(@qd.l o oVar, R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(oVar, r10, function2);
        }

        @qd.m
        public static <E extends CoroutineContext.Element> E b(@qd.l o oVar, @qd.l CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(oVar, key);
        }

        @qd.l
        public static CoroutineContext c(@qd.l o oVar, @qd.l CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(oVar, key);
        }

        @qd.l
        public static CoroutineContext d(@qd.l o oVar, @qd.l CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(oVar, coroutineContext);
        }
    }

    /* JADX INFO: compiled from: SnapshotContextElement.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/snapshots/o$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/compose/runtime/snapshots/o;", "<init>", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements CoroutineContext.Key<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f31276a = new b();

        private b() {
        }
    }
}