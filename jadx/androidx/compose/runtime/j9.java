package androidx.compose.runtime;

import android.os.Trace;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TracingContext.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u000fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/runtime/j9;", "Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlinx/coroutines/n3;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "j", "(Lkotlin/coroutines/CoroutineContext;)V", "oldState", "c", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/Unit;)V", "a", "Ljava/lang/String;", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class j9 implements CoroutineContext.Element, kotlinx.coroutines.n3<Unit> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f30811b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30812c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f30813a;

    /* JADX INFO: compiled from: TracingContext.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/runtime/j9$a;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/compose/runtime/j9;", "<init>", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements CoroutineContext.Key<j9> {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public j9(@qd.l String str) {
        this.f30813a = str;
    }

    @Override // kotlinx.coroutines.n3
    public /* bridge */ /* synthetic */ Unit E0(CoroutineContext coroutineContext) {
        j(coroutineContext);
        return Unit.f107790a;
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

    @Override // kotlinx.coroutines.n3
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void D(@qd.l CoroutineContext coroutineContext, @qd.l Unit unit) {
        androidx.compose.runtime.internal.d1 d1Var = androidx.compose.runtime.internal.d1.f30517a;
        Unit unit2 = Unit.f107790a;
        d1Var.getClass();
        Trace.endSection();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @qd.m
    public /* bridge */ <E extends CoroutineContext.Element> E e(@qd.l CoroutineContext.Key<E> key) {
        return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @qd.l
    public CoroutineContext.Key<?> getKey() {
        return f30811b;
    }

    public void j(@qd.l CoroutineContext coroutineContext) {
        androidx.compose.runtime.internal.d1 d1Var = androidx.compose.runtime.internal.d1.f30517a;
        String str = this.f30813a;
        d1Var.getClass();
        Trace.beginSection(str);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public /* bridge */ <R> R k(R r10, @qd.l Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
    }
}