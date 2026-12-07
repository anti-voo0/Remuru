package androidx.work;

import android.annotation.SuppressLint;
import androidx.work.z0;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkQuery.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u00162\u00020\u0001:\u0002\f\u0010BI\b\u0000\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0017"}, d2 = {"Landroidx/work/b1;", "", "", "Ljava/util/UUID;", "ids", "", "uniqueWorkNames", "tags", "Landroidx/work/z0$c;", "states", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "a", "Ljava/util/List;", "i", "()Ljava/util/List;", "b", "l", "c", "k", "d", "j", "e", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final b f64896e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<UUID> f64897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<String> f64898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<String> f64899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<z0.c> f64900d;

    /* JADX INFO: compiled from: WorkQuery.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u001b\u0010\r\u001a\u00020\u00002\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\r\u0010\bJ\u001b\u0010\u0010\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\u0004\b\u0010\u0010\bJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/work/b1$a;", "", "<init>", "()V", "", "Ljava/util/UUID;", "ids", "a", "(Ljava/util/List;)Landroidx/work/b1$a;", "", "uniqueWorkNames", "d", "tags", "c", "Landroidx/work/z0$c;", "states", "b", "Landroidx/work/b1;", "e", "()Landroidx/work/b1;", "", "Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final C0640a f64901e = new C0640a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<UUID> f64902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<String> f64903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final List<String> f64904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final List<z0.c> f64905d;

        /* JADX INFO: renamed from: androidx.work.b1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WorkQuery.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\f\u0010\tJ\u001d\u0010\u000e\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\tJ\u001d\u0010\u0011\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Landroidx/work/b1$a$a;", "", "<init>", "()V", "", "Ljava/util/UUID;", "ids", "Landroidx/work/b1$a;", "a", "(Ljava/util/List;)Landroidx/work/b1$a;", "", "uniqueWorkNames", "d", "tags", "c", "Landroidx/work/z0$c;", "states", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0640a {
            private C0640a() {
            }

            @JvmStatic
            @qd.l
            @SuppressLint({"BuilderSetStyle"})
            public final a a(@qd.l List<UUID> ids) {
                Intrinsics.p(ids, "ids");
                a aVar = new a(null);
                aVar.a(ids);
                return aVar;
            }

            @JvmStatic
            @qd.l
            @SuppressLint({"BuilderSetStyle"})
            public final a b(@qd.l List<? extends z0.c> states) {
                Intrinsics.p(states, "states");
                a aVar = new a(null);
                aVar.b(states);
                return aVar;
            }

            @JvmStatic
            @qd.l
            @SuppressLint({"BuilderSetStyle"})
            public final a c(@qd.l List<String> tags) {
                Intrinsics.p(tags, "tags");
                a aVar = new a(null);
                aVar.c(tags);
                return aVar;
            }

            @JvmStatic
            @qd.l
            @SuppressLint({"BuilderSetStyle"})
            public final a d(@qd.l List<String> uniqueWorkNames) {
                Intrinsics.p(uniqueWorkNames, "uniqueWorkNames");
                a aVar = new a(null);
                aVar.d(uniqueWorkNames);
                return aVar;
            }

            public C0640a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @qd.l
        @SuppressLint({"BuilderSetStyle"})
        public static final a f(@qd.l List<UUID> list) {
            return f64901e.a(list);
        }

        @JvmStatic
        @qd.l
        @SuppressLint({"BuilderSetStyle"})
        public static final a g(@qd.l List<? extends z0.c> list) {
            return f64901e.b(list);
        }

        @JvmStatic
        @qd.l
        @SuppressLint({"BuilderSetStyle"})
        public static final a h(@qd.l List<String> list) {
            return f64901e.c(list);
        }

        @JvmStatic
        @qd.l
        @SuppressLint({"BuilderSetStyle"})
        public static final a i(@qd.l List<String> list) {
            return f64901e.d(list);
        }

        @qd.l
        public final a a(@qd.l List<UUID> ids) {
            Intrinsics.p(ids, "ids");
            CollectionsKt.s0(this.f64902a, ids);
            return this;
        }

        @qd.l
        public final a b(@qd.l List<? extends z0.c> states) {
            Intrinsics.p(states, "states");
            CollectionsKt.s0(this.f64905d, states);
            return this;
        }

        @qd.l
        public final a c(@qd.l List<String> tags) {
            Intrinsics.p(tags, "tags");
            CollectionsKt.s0(this.f64904c, tags);
            return this;
        }

        @qd.l
        public final a d(@qd.l List<String> uniqueWorkNames) {
            Intrinsics.p(uniqueWorkNames, "uniqueWorkNames");
            CollectionsKt.s0(this.f64903b, uniqueWorkNames);
            return this;
        }

        @qd.l
        public final b1 e() {
            if (this.f64902a.isEmpty() && this.f64903b.isEmpty() && this.f64904c.isEmpty() && this.f64905d.isEmpty()) {
                throw new IllegalArgumentException("Must specify ids, uniqueNames, tags or states when building a WorkQuery");
            }
            return new b1(this.f64902a, this.f64903b, this.f64904c, this.f64905d);
        }

        private a() {
            this.f64902a = new ArrayList();
            this.f64903b = new ArrayList();
            this.f64904c = new ArrayList();
            this.f64905d = new ArrayList();
        }
    }

    /* JADX INFO: compiled from: WorkQuery.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\n\"\u00020\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\tJ#\u0010\u0010\u001a\u00020\u00072\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\n\"\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u00072\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\n\"\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\tJ\u001d\u0010\u0017\u001a\u00020\u00072\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\tJ#\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\n\"\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/work/b1$b;", "", "<init>", "()V", "", "Ljava/util/UUID;", "ids", "Landroidx/work/b1;", "a", "(Ljava/util/List;)Landroidx/work/b1;", "", "b", "([Ljava/util/UUID;)Landroidx/work/b1;", "", "tags", "e", "f", "([Ljava/lang/String;)Landroidx/work/b1;", "uniqueWorkNames", "h", "g", "Landroidx/work/z0$c;", "states", "c", "d", "([Landroidx/work/z0$c;)Landroidx/work/b1;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.l
        public final b1 a(@qd.l List<UUID> ids) {
            Intrinsics.p(ids, "ids");
            return new b1(ids, null, null, null, 14, null);
        }

        @JvmStatic
        @qd.l
        public final b1 b(@qd.l UUID... ids) {
            Intrinsics.p(ids, "ids");
            return new b1(ArraysKt.cz(ids), null, null, null, 14, null);
        }

        @JvmStatic
        @qd.l
        public final b1 c(@qd.l List<? extends z0.c> states) {
            Intrinsics.p(states, "states");
            return new b1(null, null, null, states, 7, null);
        }

        @JvmStatic
        @qd.l
        public final b1 d(@qd.l z0.c... states) {
            Intrinsics.p(states, "states");
            return new b1(null, null, null, ArraysKt.cz(states), 7, null);
        }

        @JvmStatic
        @qd.l
        public final b1 e(@qd.l List<String> tags) {
            Intrinsics.p(tags, "tags");
            return new b1(null, null, tags, null, 11, null);
        }

        @JvmStatic
        @qd.l
        public final b1 f(@qd.l String... tags) {
            Intrinsics.p(tags, "tags");
            return new b1(null, null, ArraysKt.cz(tags), null, 11, null);
        }

        @JvmStatic
        @qd.l
        public final b1 g(@qd.l List<String> uniqueWorkNames) {
            Intrinsics.p(uniqueWorkNames, "uniqueWorkNames");
            return new b1(null, uniqueWorkNames, null, null, 13, null);
        }

        @JvmStatic
        @qd.l
        public final b1 h(@qd.l String... uniqueWorkNames) {
            Intrinsics.p(uniqueWorkNames, "uniqueWorkNames");
            return new b1(null, ArraysKt.cz(uniqueWorkNames), null, null, 13, null);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public b1() {
        this(null, null, null, null, 15, null);
    }

    @JvmStatic
    @qd.l
    public static final b1 a(@qd.l List<UUID> list) {
        return f64896e.a(list);
    }

    @JvmStatic
    @qd.l
    public static final b1 b(@qd.l UUID... uuidArr) {
        return f64896e.b(uuidArr);
    }

    @JvmStatic
    @qd.l
    public static final b1 c(@qd.l List<? extends z0.c> list) {
        return f64896e.c(list);
    }

    @JvmStatic
    @qd.l
    public static final b1 d(@qd.l z0.c... cVarArr) {
        return f64896e.d(cVarArr);
    }

    @JvmStatic
    @qd.l
    public static final b1 e(@qd.l List<String> list) {
        return f64896e.e(list);
    }

    @JvmStatic
    @qd.l
    public static final b1 f(@qd.l String... strArr) {
        return f64896e.f(strArr);
    }

    @JvmStatic
    @qd.l
    public static final b1 g(@qd.l List<String> list) {
        return f64896e.g(list);
    }

    @JvmStatic
    @qd.l
    public static final b1 h(@qd.l String... strArr) {
        return f64896e.h(strArr);
    }

    @qd.l
    public final List<UUID> i() {
        return this.f64897a;
    }

    @qd.l
    public final List<z0.c> j() {
        return this.f64900d;
    }

    @qd.l
    public final List<String> k() {
        return this.f64899c;
    }

    @qd.l
    public final List<String> l() {
        return this.f64898b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b1(@qd.l List<UUID> ids, @qd.l List<String> uniqueWorkNames, @qd.l List<String> tags, @qd.l List<? extends z0.c> states) {
        Intrinsics.p(ids, "ids");
        Intrinsics.p(uniqueWorkNames, "uniqueWorkNames");
        Intrinsics.p(tags, "tags");
        Intrinsics.p(states, "states");
        this.f64897a = ids;
        this.f64898b = uniqueWorkNames;
        this.f64899c = tags;
        this.f64900d = states;
    }

    public b1(List list, List list2, List list3, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? EmptyList.f107855a : list, (i10 & 2) != 0 ? EmptyList.f107855a : list2, (i10 & 4) != 0 ? EmptyList.f107855a : list3, (i10 & 8) != 0 ? EmptyList.f107855a : list4);
    }
}