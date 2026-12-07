package kotlinx.serialization.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\r2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR,\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R*\u0010\u0015\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, d2 = {"Lkotlinx/serialization/internal/z;", "T", "Lkotlinx/serialization/internal/x2;", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/j;", "compute", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "key", "a", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;", "", "b", "(Lkotlin/reflect/KClass;)Z", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lkotlinx/serialization/internal/m;", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "kotlinx-serialization-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCaching.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapCache\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n72#2,2:220\n1#3:222\n*S KotlinDebug\n*F\n+ 1 Caching.kt\nkotlinx/serialization/internal/ConcurrentHashMapCache\n*L\n142#1:220,2\n142#1:222\n*E\n"})
final class z<T> implements x2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<KClass<?>, kotlinx.serialization.j<T>> f111109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final ConcurrentHashMap<Class<?>, m<T>> f111110b;

    /* JADX WARN: Multi-variable type inference failed */
    public z(@qd.l Function1<? super KClass<?>, ? extends kotlinx.serialization.j<T>> compute) {
        Intrinsics.p(compute, "compute");
        this.f111109a = compute;
        this.f111110b = new ConcurrentHashMap<>();
    }

    @Override // kotlinx.serialization.internal.x2
    @qd.m
    public kotlinx.serialization.j<T> a(@qd.l KClass<Object> key) {
        m<T> mVarPutIfAbsent;
        Intrinsics.p(key, "key");
        ConcurrentHashMap<Class<?>, m<T>> concurrentHashMap = this.f111110b;
        Class<?> clsE = JvmClassMappingKt.e(key);
        m<T> mVar = concurrentHashMap.get(clsE);
        if (mVar == null && (mVarPutIfAbsent = concurrentHashMap.putIfAbsent(clsE, (mVar = new m<>((kotlinx.serialization.j) this.f111109a.invoke(key))))) != null) {
            mVar = mVarPutIfAbsent;
        }
        return mVar.f111018a;
    }

    @Override // kotlinx.serialization.internal.x2
    public boolean b(@qd.l KClass<?> key) {
        Intrinsics.p(key, "key");
        return this.f111110b.containsKey(JvmClassMappingKt.e(key));
    }
}