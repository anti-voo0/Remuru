package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ/\u0010\r\u001a\u00028\u00002\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u00062\u000e\b\u0004\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"Lkotlinx/serialization/internal/v;", "T", "Ljava/lang/ClassValue;", "Lkotlinx/serialization/internal/p1;", "<init>", "()V", "Ljava/lang/Class;", "type", "a", "(Ljava/lang/Class;)Lkotlinx/serialization/internal/p1;", "key", "Lkotlin/Function0;", "factory", "b", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "", "c", "(Ljava/lang/Class;)Z", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@d3
@SourceDebugExtension({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
final class v<T> extends ClassValue<p1<T>> {

    /* JADX INFO: compiled from: Caching.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a implements Function0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<T> f111078a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends T> function0) {
            this.f111078a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            return (T) this.f111078a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ClassValue
    @qd.l
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public p1<T> computeValue(@qd.l Class<?> type) {
        Intrinsics.p(type, "type");
        return new p1<>();
    }

    public final T b(@qd.l Class<?> key, @qd.l Function0<? extends T> factory) {
        Intrinsics.p(key, "key");
        Intrinsics.p(factory, "factory");
        Object objA = s.a(this, key);
        Intrinsics.o(objA, "get(...)");
        p1 p1Var = (p1) objA;
        T t10 = (T) p1Var.f111042a.get();
        return t10 != null ? t10 : (T) p1Var.a(new a(factory));
    }

    public final boolean c(@qd.l Class<?> key) {
        Intrinsics.p(key, "key");
        return ((p1) s.a(this, key)).f111042a.get() != null;
    }
}