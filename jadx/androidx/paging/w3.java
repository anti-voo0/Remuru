package androidx.paging;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PagingSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u0017&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\u0005J\u001b\u0010\n\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\f\u0010\u000bJ*\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH¦@¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0011\u0010%\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b$\u0010 ¨\u0006'"}, d2 = {"Landroidx/paging/w3;", "", "Key", "Value", "<init>", "()V", "", "h", "Lkotlin/Function0;", "onInvalidatedCallback", "k", "(Lkotlin/jvm/functions/Function0;)V", "l", "Landroidx/paging/w3$a;", "params", "Landroidx/paging/w3$b;", "j", "(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/y3;", "state", "g", "(Landroidx/paging/y3;)Ljava/lang/Object;", "Landroidx/paging/w0;", "a", "Landroidx/paging/w0;", "invalidateCallbackTracker", "", "d", "()I", "invalidateCallbackCount", "", "e", "()Z", "jumpingSupported", "f", "keyReuseSupported", "c", "invalid", "b", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingSource.kt\nandroidx/paging/PagingSource\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,402:1\n33#2,10:403\n*S KotlinDebug\n*F\n+ 1 PagingSource.kt\nandroidx/paging/PagingSource\n*L\n337#1:403,10\n*E\n"})
public abstract class w3<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final w0<Function0<Unit>> f60803a = new w0<>(new v3(), null, 2, 0 == true ? 1 : 0);

    /* JADX INFO: compiled from: PagingSource.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001:\u0004\u0012\t\u000e\u000bB\u0019\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u0004\u0018\u00018\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0010\u0082\u0001\u0003\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Landroidx/paging/w3$a;", "", "Key", "", "loadSize", "", "placeholdersEnabled", "<init>", "(IZ)V", "a", "I", "b", "()I", "Z", "c", "()Z", "()Ljava/lang/Object;", "key", "d", "Landroidx/paging/w3$a$a;", "Landroidx/paging/w3$a$c;", "Landroidx/paging/w3$a$d;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class a<Key> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        public static final b f60804c = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f60806b;

        /* JADX INFO: renamed from: androidx.paging.w3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PagingSource.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00030\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00028\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/w3$a$a;", "", "Key", "Landroidx/paging/w3$a;", "key", "", "loadSize", "", "placeholdersEnabled", "<init>", "(Ljava/lang/Object;IZ)V", "d", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0539a<Key> extends a<Key> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @qd.l
            private final Key f60807d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0539a(@qd.l Key key, int i10, boolean z10) {
                super(i10, z10, null);
                Intrinsics.p(key, "key");
                this.f60807d = key;
            }

            @Override // androidx.paging.w3.a
            @qd.l
            public Key a() {
                return this.f60807d;
            }
        }

        /* JADX INFO: compiled from: PagingSource.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00030\f\"\b\b\u0003\u0010\u0004*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u00032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/w3$a$b;", "", "<init>", "()V", "Key", "Landroidx/paging/r1;", "loadType", "key", "", "loadSize", "", "placeholdersEnabled", "Landroidx/paging/w3$a;", "a", "(Landroidx/paging/r1;Ljava/lang/Object;IZ)Landroidx/paging/w3$a;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingSource.kt\nandroidx/paging/PagingSource$LoadParams$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,402:1\n1#2:403\n*E\n"})
        public static final class b {

            /* JADX INFO: renamed from: androidx.paging.w3$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PagingSource.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final /* synthetic */ class C0540a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f60808a;

                static {
                    int[] iArr = new int[r1.values().length];
                    try {
                        iArr[r1.REFRESH.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[r1.PREPEND.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[r1.APPEND.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f60808a = iArr;
                }
            }

            private b() {
            }

            @qd.l
            public final <Key> a<Key> a(@qd.l r1 loadType, @qd.m Key key, int i10, boolean z10) {
                Intrinsics.p(loadType, "loadType");
                int i11 = C0540a.f60808a[loadType.ordinal()];
                if (i11 == 1) {
                    return new d(key, i10, z10);
                }
                if (i11 == 2) {
                    if (key != null) {
                        return new c(key, i10, z10);
                    }
                    throw new IllegalArgumentException("key cannot be null for prepend");
                }
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (key != null) {
                    return new C0539a(key, i10, z10);
                }
                throw new IllegalArgumentException("key cannot be null for append");
            }

            public b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX INFO: compiled from: PagingSource.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00030\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00028\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/w3$a$c;", "", "Key", "Landroidx/paging/w3$a;", "key", "", "loadSize", "", "placeholdersEnabled", "<init>", "(Ljava/lang/Object;IZ)V", "d", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c<Key> extends a<Key> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @qd.l
            private final Key f60809d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@qd.l Key key, int i10, boolean z10) {
                super(i10, z10, null);
                Intrinsics.p(key, "key");
                this.f60809d = key;
            }

            @Override // androidx.paging.w3.a
            @qd.l
            public Key a() {
                return this.f60809d;
            }
        }

        /* JADX INFO: compiled from: PagingSource.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00030\u0003B!\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00018\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/w3$a$d;", "", "Key", "Landroidx/paging/w3$a;", "key", "", "loadSize", "", "placeholdersEnabled", "<init>", "(Ljava/lang/Object;IZ)V", "d", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class d<Key> extends a<Key> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @qd.m
            private final Key f60810d;

            public d(@qd.m Key key, int i10, boolean z10) {
                super(i10, z10, null);
                this.f60810d = key;
            }

            @Override // androidx.paging.w3.a
            @qd.m
            public Key a() {
                return this.f60810d;
            }
        }

        public /* synthetic */ a(int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, z10);
        }

        @qd.m
        public abstract Key a();

        public final int b() {
            return this.f60805a;
        }

        public final boolean c() {
            return this.f60806b;
        }

        private a(int i10, boolean z10) {
            this.f60805a = i10;
            this.f60806b = z10;
        }
    }

    /* JADX INFO: compiled from: PagingSource.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001:\u0003\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Landroidx/paging/w3$b;", "", "Key", "Value", "<init>", "()V", "a", "b", "c", "Landroidx/paging/w3$b$a;", "Landroidx/paging/w3$b$b;", "Landroidx/paging/w3$b$c;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b<Key, Value> {

        /* JADX INFO: compiled from: PagingSource.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000*\b\b\u0004\u0010\u0002*\u00020\u0001*\b\b\u0005\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\r¨\u0006\u001a"}, d2 = {"Landroidx/paging/w3$b$a;", "", "Key", "Value", "Landroidx/paging/w3$b;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "b", "()Ljava/lang/Throwable;", "c", "(Ljava/lang/Throwable;)Landroidx/paging/w3$b$a;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Throwable;", "i", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a<Key, Value> extends b<Key, Value> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final Throwable f60811a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@qd.l Throwable throwable) {
                super(null);
                Intrinsics.p(throwable, "throwable");
                this.f60811a = throwable;
            }

            public static /* synthetic */ a e(a aVar, Throwable th, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    th = aVar.f60811a;
                }
                return aVar.c(th);
            }

            @qd.l
            public final Throwable b() {
                return this.f60811a;
            }

            @qd.l
            public final a<Key, Value> c(@qd.l Throwable throwable) {
                Intrinsics.p(throwable, "throwable");
                return new a<>(throwable);
            }

            public boolean equals(@qd.m Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.g(this.f60811a, ((a) obj).f60811a);
            }

            public int hashCode() {
                return this.f60811a.hashCode();
            }

            @qd.l
            public final Throwable i() {
                return this.f60811a;
            }

            @qd.l
            public String toString() {
                return StringsKt.x("LoadResult.Error(\n                    |   throwable: " + this.f60811a + "\n                    |) ", null, 1, null);
            }
        }

        /* JADX INFO: renamed from: androidx.paging.w3$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PagingSource.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000*\b\b\u0004\u0010\u0002*\u00020\u0001*\b\b\u0005\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/paging/w3$b$b;", "", "Key", "Value", "Landroidx/paging/w3$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0541b<Key, Value> extends b<Key, Value> {
            public C0541b() {
                super(null);
            }

            @qd.l
            public String toString() {
                return "LoadResult.Invalid";
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }

        /* JADX INFO: compiled from: PagingSource.kt */
        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000 0*\b\b\u0004\u0010\u0002*\u00020\u0001*\b\b\u0005\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00042\b\u0012\u0004\u0012\u00028\u00050\u0005:\u0001%B=\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00050\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0004\u0012\b\b\u0003\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eB+\b\u0016\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00050\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0004¢\u0006\u0004\b\r\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00050\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00050\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00018\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00018\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJX\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00002\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00050\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00018\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00018\u00042\b\b\u0003\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\f\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010\u001cJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00050\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00018\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0019R\u0019\u0010\t\u001a\u0004\u0018\u00018\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010)\u001a\u0004\b+\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001cR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010-\u001a\u0004\b/\u0010\u001c¨\u00061"}, d2 = {"Landroidx/paging/w3$b$c;", "", "Key", "Value", "Landroidx/paging/w3$b;", "", "", "data", "prevKey", "nextKey", "", "itemsBefore", "itemsAfter", "<init>", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;II)V", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;)V", "", "iterator", "()Ljava/util/Iterator;", "", "toString", "()Ljava/lang/String;", "c", "()Ljava/util/List;", "e", "()Ljava/lang/Object;", "i", "j", "()I", "l", "m", "(Ljava/util/List;Ljava/lang/Object;Ljava/lang/Object;II)Landroidx/paging/w3$b$c;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "o", "b", "Ljava/lang/Object;", "w", "t", "d", "I", "s", "q", "f", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c<Key, Value> extends b<Key, Value> implements Iterable<Value>, KMappedMarker {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final int f60813g = Integer.MIN_VALUE;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final List<Value> f60815a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.m
            private final Key f60816b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @qd.m
            private final Key f60817c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final int f60818d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final int f60819e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @qd.l
            public static final a f60812f = new a();

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            @qd.l
            private static final c f60814h = new c(EmptyList.f107855a, null, null, 0, 0);

            /* JADX INFO: compiled from: PagingSource.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0006\u0012\u0004\u0012\u00028\u00070\u0006\"\b\b\u0006\u0010\u0004*\u00020\u0001\"\b\b\u0007\u0010\u0005*\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\bR,\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00068\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/paging/w3$b$c$a;", "", "<init>", "()V", "Key", "Value", "Landroidx/paging/w3$b$c;", "a", "()Landroidx/paging/w3$b$c;", "", "EMPTY", "Landroidx/paging/w3$b$c;", "b", "c", "", "COUNT_UNDEFINED", "I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class a {
                private a() {
                }

                public static /* synthetic */ void c() {
                }

                @qd.l
                public final <Key, Value> c<Key, Value> a() {
                    c<Key, Value> cVar = c.f60814h;
                    Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>");
                    return cVar;
                }

                @qd.l
                public final c b() {
                    return c.f60814h;
                }

                public a(DefaultConstructorMarker defaultConstructorMarker) {
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(@qd.l List<? extends Value> data, @qd.m Key key, @qd.m Key key2, @androidx.annotation.g0(from = -2147483648L) int i10, @androidx.annotation.g0(from = -2147483648L) int i11) {
                super(null);
                Intrinsics.p(data, "data");
                this.f60815a = data;
                this.f60816b = key;
                this.f60817c = key2;
                this.f60818d = i10;
                this.f60819e = i11;
                if (i10 != Integer.MIN_VALUE && i10 < 0) {
                    throw new IllegalArgumentException("itemsBefore cannot be negative");
                }
                if (i11 != Integer.MIN_VALUE && i11 < 0) {
                    throw new IllegalArgumentException("itemsAfter cannot be negative");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ c n(c cVar, List list, Object obj, Object obj2, int i10, int i11, int i12, Object obj3) {
                if ((i12 & 1) != 0) {
                    list = cVar.f60815a;
                }
                if ((i12 & 2) != 0) {
                    obj = cVar.f60816b;
                }
                if ((i12 & 4) != 0) {
                    obj2 = cVar.f60817c;
                }
                if ((i12 & 8) != 0) {
                    i10 = cVar.f60818d;
                }
                if ((i12 & 16) != 0) {
                    i11 = cVar.f60819e;
                }
                int i13 = i11;
                Object obj4 = obj2;
                return cVar.m(list, obj, obj4, i10, i13);
            }

            @qd.l
            public final List<Value> c() {
                return this.f60815a;
            }

            @qd.m
            public final Key e() {
                return this.f60816b;
            }

            public boolean equals(@qd.m Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return false;
                }
                c cVar = (c) obj;
                return Intrinsics.g(this.f60815a, cVar.f60815a) && Intrinsics.g(this.f60816b, cVar.f60816b) && Intrinsics.g(this.f60817c, cVar.f60817c) && this.f60818d == cVar.f60818d && this.f60819e == cVar.f60819e;
            }

            public int hashCode() {
                int iHashCode = this.f60815a.hashCode() * 31;
                Key key = this.f60816b;
                int iHashCode2 = (iHashCode + (key == null ? 0 : key.hashCode())) * 31;
                Key key2 = this.f60817c;
                return Integer.hashCode(this.f60819e) + androidx.compose.animation.core.r1.a(this.f60818d, (iHashCode2 + (key2 != null ? key2.hashCode() : 0)) * 31, 31);
            }

            @qd.m
            public final Key i() {
                return this.f60817c;
            }

            @Override // java.lang.Iterable
            @qd.l
            public Iterator<Value> iterator() {
                return this.f60815a.listIterator();
            }

            public final int j() {
                return this.f60818d;
            }

            public final int l() {
                return this.f60819e;
            }

            @qd.l
            public final c<Key, Value> m(@qd.l List<? extends Value> data, @qd.m Key key, @qd.m Key key2, @androidx.annotation.g0(from = -2147483648L) int i10, @androidx.annotation.g0(from = -2147483648L) int i11) {
                Intrinsics.p(data, "data");
                return new c<>(data, key, key2, i10, i11);
            }

            @qd.l
            public final List<Value> o() {
                return this.f60815a;
            }

            public final int q() {
                return this.f60819e;
            }

            public final int s() {
                return this.f60818d;
            }

            @qd.m
            public final Key t() {
                return this.f60817c;
            }

            @qd.l
            public String toString() {
                StringBuilder sb2 = new StringBuilder("LoadResult.Page(\n                    |   data size: ");
                sb2.append(this.f60815a.size());
                sb2.append("\n                    |   first Item: ");
                sb2.append(CollectionsKt.L2(this.f60815a));
                sb2.append("\n                    |   last Item: ");
                sb2.append(CollectionsKt.A3(this.f60815a));
                sb2.append("\n                    |   nextKey: ");
                sb2.append(this.f60817c);
                sb2.append("\n                    |   prevKey: ");
                sb2.append(this.f60816b);
                sb2.append("\n                    |   itemsBefore: ");
                sb2.append(this.f60818d);
                sb2.append("\n                    |   itemsAfter: ");
                return StringsKt.x(android.support.v4.media.b.a(sb2, this.f60819e, "\n                    |) "), null, 1, null);
            }

            @qd.m
            public final Key w() {
                return this.f60816b;
            }

            public /* synthetic */ c(List list, Object obj, Object obj2, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, obj, obj2, (i12 & 8) != 0 ? Integer.MIN_VALUE : i10, (i12 & 16) != 0 ? Integer.MIN_VALUE : i11);
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public c(@qd.l List<? extends Value> data, @qd.m Key key, @qd.m Key key2) {
                this(data, key, key2, Integer.MIN_VALUE, Integer.MIN_VALUE);
                Intrinsics.p(data, "data");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Function0 it) {
        Intrinsics.p(it, "it");
        it.invoke();
        return Unit.f107790a;
    }

    public final boolean c() {
        return this.f60803a.b();
    }

    @androidx.annotation.m1
    public final int d() {
        return this.f60803a.a();
    }

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    @qd.m
    public abstract Key g(@qd.l y3<Key, Value> y3Var);

    public final void h() {
        if (this.f60803a.c() && t3.f60761a.a(3)) {
            String message = "Invalidated PagingSource " + this;
            Intrinsics.p(message, "message");
        }
    }

    @qd.m
    public abstract Object j(@qd.l a<Key> aVar, @qd.l Continuation<? super b<Key, Value>> continuation);

    public final void k(@qd.l Function0<Unit> onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60803a.d(onInvalidatedCallback);
    }

    public final void l(@qd.l Function0<Unit> onInvalidatedCallback) {
        Intrinsics.p(onInvalidatedCallback, "onInvalidatedCallback");
        this.f60803a.e(onInvalidatedCallback);
    }
}