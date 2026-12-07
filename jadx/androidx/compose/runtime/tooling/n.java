package androidx.compose.runtime.tooling;

import androidx.compose.runtime.e3;
import androidx.compose.runtime.internal.y0;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CompositionErrorContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/tooling/n;", "Landroidx/compose/runtime/tooling/l;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "Lkotlin/coroutines/CoroutineContext$Element;", "Landroidx/compose/runtime/e3;", "composer", "<init>", "(Landroidx/compose/runtime/e3;)V", "", "", "composeNode", "", "j", "(Ljava/lang/Throwable;Ljava/lang/Object;)Z", "", "currentOffset", "", "Landroidx/compose/runtime/tooling/d;", "l", "(Ljava/lang/Integer;)Ljava/util/List;", "a", "Landroidx/compose/runtime/e3;", "c", "()Z", "sourceInformationEnabled", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class n implements l, androidx.compose.runtime.composer.gapbuffer.changelist.h, CoroutineContext.Element {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f31414b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31415c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e3 f31416a;

    /* JADX INFO: compiled from: CompositionErrorContext.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/tooling/n$a;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/compose/runtime/tooling/n;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements CoroutineContext.Key<n> {
        private a() {
        }

        @qd.l
        public String toString() {
            return "CompositionErrorContext";
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public n(@qd.l e3 e3Var) {
        this.f31416a = e3Var;
    }

    public static androidx.compose.runtime.tooling.a m(n nVar, Object obj) {
        return nVar.f31416a.Q0(obj);
    }

    private static final androidx.compose.runtime.tooling.a n(n nVar, Object obj) {
        return nVar.f31416a.Q0(obj);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @qd.l
    public /* bridge */ CoroutineContext P(@qd.l CoroutineContext coroutineContext) {
        return CoroutineContext.Element.DefaultImpls.d(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.l
    public /* bridge */ CoroutineContext a(@qd.l CoroutineContext.Key<?> key) {
        return CoroutineContext.Element.DefaultImpls.c(this, key);
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.h
    public boolean c() {
        return this.f31416a.K0();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.m
    public /* bridge */ <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
        return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @qd.l
    public CoroutineContext.Key<?> getKey() {
        return f31414b;
    }

    @Override // androidx.compose.runtime.tooling.l
    public boolean j(@qd.l Throwable th, @qd.l final Object obj) {
        return e.f(th, new Function0() { // from class: androidx.compose.runtime.tooling.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return n.m(this.f31412a, obj);
            }
        });
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.h
    @qd.l
    public List<d> l(@qd.m Integer num) {
        return this.f31416a.N0();
    }
}