package androidx.core.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Pools.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Landroidx/core/util/s;", "", "<init>", "()V", "a", "b", "c", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class s {

    /* JADX INFO: compiled from: Pools.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/core/util/s$a;", "", "T", "a", "()Ljava/lang/Object;", "instance", "", "b", "(Ljava/lang/Object;)Z", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a<T> {
        @qd.m
        T a();

        boolean b(@qd.l T t10);
    }

    /* JADX INFO: compiled from: Pools.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000bR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/core/util/s$b;", "", "T", "Landroidx/core/util/s$a;", "", "maxPoolSize", "<init>", "(I)V", "instance", "", "c", "(Ljava/lang/Object;)Z", "a", "()Ljava/lang/Object;", "b", "", "[Ljava/lang/Object;", "pool", "I", "poolSize", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPools.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pools.kt\nandroidx/core/util/Pools$SimplePool\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
    public static class b<T> implements a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Object[] f43689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f43690b;

        public b(@androidx.annotation.g0(from = 1) int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f43689a = new Object[i10];
        }

        private final boolean c(T t10) {
            int i10 = this.f43690b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f43689a[i11] == t10) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.core.util.s.a
        @qd.m
        public T a() {
            int i10 = this.f43690b;
            if (i10 <= 0) {
                return null;
            }
            int i11 = i10 - 1;
            T t10 = (T) this.f43689a[i11];
            Intrinsics.n(t10, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
            this.f43689a[i11] = null;
            this.f43690b--;
            return t10;
        }

        @Override // androidx.core.util.s.a
        public boolean b(@qd.l T instance) {
            Intrinsics.p(instance, "instance");
            if (c(instance)) {
                throw new IllegalStateException("Already in the pool!");
            }
            int i10 = this.f43690b;
            Object[] objArr = this.f43689a;
            if (i10 >= objArr.length) {
                return false;
            }
            objArr[i10] = instance;
            this.f43690b = i10 + 1;
            return true;
        }
    }

    /* JADX INFO: compiled from: Pools.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/core/util/s$c;", "", "T", "Landroidx/core/util/s$b;", "", "maxPoolSize", "<init>", "(I)V", "a", "()Ljava/lang/Object;", "instance", "", "b", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/Object;", "lock", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class c<T> extends b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final Object f43691c;

        public c(int i10) {
            super(i10);
            this.f43691c = new Object();
        }

        @Override // androidx.core.util.s.b, androidx.core.util.s.a
        @qd.m
        public T a() {
            T t10;
            synchronized (this.f43691c) {
                t10 = (T) super.a();
            }
            return t10;
        }

        @Override // androidx.core.util.s.b, androidx.core.util.s.a
        public boolean b(@qd.l T instance) {
            boolean zB;
            Intrinsics.p(instance, "instance");
            synchronized (this.f43691c) {
                zB = super.b(instance);
            }
            return zB;
        }
    }

    private s() {
    }
}