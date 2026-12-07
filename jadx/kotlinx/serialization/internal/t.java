package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR/\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, d2 = {"Lkotlinx/serialization/internal/t;", "T", "Lkotlinx/serialization/internal/x2;", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/j;", "compute", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "key", "a", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;", "", "b", "(Lkotlin/reflect/KClass;)Z", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "Lkotlinx/serialization/internal/v;", "Lkotlinx/serialization/internal/m;", "Lkotlinx/serialization/internal/v;", "classValue", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n84#2,3:220\n89#2:224\n1#3:223\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n*L\n52#1:220,3\n52#1:224\n52#1:223\n*E\n"})
final class t<T> implements x2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<KClass<?>, kotlinx.serialization.j<T>> f111058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final v<m<T>> f111059b;

    /* JADX INFO: compiled from: Caching.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ClassValueReferences$getOrSet$2\n+ 2 Caching.kt\nkotlinx/serialization/internal/ClassValueCache\n*L\n1#1,89:1\n52#2:90\n*E\n"})
    public static final class a implements Function0<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ KClass f111061b;

        public a(KClass kClass) {
            this.f111061b = kClass;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            return (T) new m((kotlinx.serialization.j) t.this.c().invoke(this.f111061b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(@qd.l Function1<? super KClass<?>, ? extends kotlinx.serialization.j<T>> compute) {
        Intrinsics.p(compute, "compute");
        this.f111058a = compute;
        this.f111059b = new v<>();
    }

    @Override // kotlinx.serialization.internal.x2
    @qd.m
    public kotlinx.serialization.j<T> a(@qd.l KClass<Object> key) {
        Intrinsics.p(key, "key");
        Object obj = this.f111059b.get(JvmClassMappingKt.e(key));
        Intrinsics.o(obj, "get(...)");
        p1 p1Var = (p1) obj;
        T t10 = p1Var.f111042a.get();
        if (t10 == null) {
            t10 = (T) p1Var.a(new a(key));
        }
        return t10.f111018a;
    }

    @Override // kotlinx.serialization.internal.x2
    public boolean b(@qd.l KClass<?> key) {
        Intrinsics.p(key, "key");
        return this.f111059b.c(JvmClassMappingKt.e(key));
    }

    @qd.l
    public final Function1<KClass<?>, kotlinx.serialization.j<T>> c() {
        return this.f111058a;
    }
}