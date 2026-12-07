package androidx.paging;

import androidx.paging.b;
import androidx.paging.o1;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u0011&B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e\u0018\u00010\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u0005J\u0015\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0015¢\u0006\u0004\b \u0010\u0005J\u001f\u0010#\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00130%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)R&\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010-R\"\u00104\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, d2 = {"Landroidx/paging/b;", "", "Key", "Value", "<init>", "()V", "Landroidx/paging/r1;", "loadType", "Landroidx/paging/o1;", "h", "(Landroidx/paging/r1;)Landroidx/paging/o1;", "Landroidx/paging/q1;", "g", "()Landroidx/paging/q1;", "Landroidx/paging/y3;", "pagingState", "", "b", "(Landroidx/paging/r1;Landroidx/paging/y3;)Z", "Landroidx/paging/b$a;", "state", "", "l", "(Landroidx/paging/r1;Landroidx/paging/b$a;)V", "j", "()Landroidx/paging/y3;", "Lkotlin/Pair;", "i", "()Lkotlin/Pair;", "f", "d", "(Landroidx/paging/r1;)V", "c", "Landroidx/paging/o1$a;", "errorState", "m", "(Landroidx/paging/r1;Landroidx/paging/o1$a;)V", "", "a", "[Landroidx/paging/b$a;", "blockStates", "[Landroidx/paging/o1$a;", "errors", "Lkotlin/collections/ArrayDeque;", "Landroidx/paging/b$b;", "Lkotlin/collections/ArrayDeque;", "pendingRequests", "Z", "k", "()Z", "n", "(Z)V", "refreshAllowed", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteMediatorAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/AccessorState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,432:1\n1761#2,3:433\n295#2,2:436\n295#2,2:438\n295#2,2:440\n*S KotlinDebug\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/AccessorState\n*L\n116#1:433,3\n151#1:436,2\n197#1:438,2\n201#1:440,2\n*E\n"})
final class b<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a[] f59618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final o1.a[] f59619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<C0496b<Key, Value>> f59620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59621d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/paging/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "UNBLOCKED", "COMPLETED", "REQUIRES_REFRESH", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a UNBLOCKED = new a("UNBLOCKED", 0);
        public static final a COMPLETED = new a("COMPLETED", 1);
        public static final a REQUIRES_REFRESH = new a("REQUIRES_REFRESH", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{UNBLOCKED, COMPLETED, REQUIRES_REFRESH};
        }

        @qd.l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: androidx.paging.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B#\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/paging/b$b;", "", "Key", "Value", "Landroidx/paging/r1;", "loadType", "Landroidx/paging/y3;", "pagingState", "<init>", "(Landroidx/paging/r1;Landroidx/paging/y3;)V", "a", "Landroidx/paging/r1;", "()Landroidx/paging/r1;", "b", "Landroidx/paging/y3;", "()Landroidx/paging/y3;", "c", "(Landroidx/paging/y3;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0496b<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final r1 f59622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private y3<Key, Value> f59623b;

        public C0496b(@qd.l r1 loadType, @qd.l y3<Key, Value> pagingState) {
            Intrinsics.p(loadType, "loadType");
            Intrinsics.p(pagingState, "pagingState");
            this.f59622a = loadType;
            this.f59623b = pagingState;
        }

        @qd.l
        public final r1 a() {
            return this.f59622a;
        }

        @qd.l
        public final y3<Key, Value> b() {
            return this.f59623b;
        }

        public final void c(@qd.l y3<Key, Value> y3Var) {
            Intrinsics.p(y3Var, "<set-?>");
            this.f59623b = y3Var;
        }
    }

    /* JADX INFO: compiled from: RemoteMediatorAccessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f59625b;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f59624a = iArr;
            int[] iArr2 = new int[a.values().length];
            try {
                iArr2[a.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[a.REQUIRES_REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[a.UNBLOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f59625b = iArr2;
        }
    }

    public b() {
        int length = r1.values().length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            aVarArr[i10] = a.UNBLOCKED;
        }
        this.f59618a = aVarArr;
        int length2 = r1.values().length;
        o1.a[] aVarArr2 = new o1.a[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            aVarArr2[i11] = null;
        }
        this.f59619b = aVarArr2;
        this.f59620c = new ArrayDeque<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(r1 r1Var, C0496b it) {
        Intrinsics.p(it, "it");
        return it.a() == r1Var;
    }

    private final o1 h(r1 r1Var) {
        a aVar = this.f59618a[r1Var.ordinal()];
        ArrayDeque<C0496b<Key, Value>> arrayDeque = this.f59620c;
        if (arrayDeque == null || !arrayDeque.isEmpty()) {
            Iterator<C0496b<Key, Value>> it = arrayDeque.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().a() == r1Var) {
                    if (aVar != a.REQUIRES_REFRESH) {
                        return o1.b.f60529b;
                    }
                }
            }
        }
        o1.a aVar2 = this.f59619b[r1Var.ordinal()];
        if (aVar2 != null) {
            return aVar2;
        }
        int i10 = c.f59625b[aVar.ordinal()];
        if (i10 == 1) {
            if (c.f59624a[r1Var.ordinal()] == 1) {
                o1.c.f60530b.getClass();
                return o1.c.f60532d;
            }
            o1.c.f60530b.getClass();
            return o1.c.f60531c;
        }
        if (i10 == 2) {
            o1.c.f60530b.getClass();
            return o1.c.f60532d;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        o1.c.f60530b.getClass();
        return o1.c.f60532d;
    }

    public final boolean b(@qd.l r1 loadType, @qd.l y3<Key, Value> pagingState) {
        C0496b<Key, Value> next;
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(pagingState, "pagingState");
        Iterator<C0496b<Key, Value>> it = this.f59620c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.a() == loadType) {
                break;
            }
        }
        C0496b<Key, Value> c0496b = next;
        if (c0496b != null) {
            c0496b.c(pagingState);
            return false;
        }
        a aVar = this.f59618a[loadType.ordinal()];
        if (aVar == a.REQUIRES_REFRESH && loadType != r1.REFRESH) {
            this.f59620c.addLast(new C0496b<>(loadType, pagingState));
            return false;
        }
        if (aVar != a.UNBLOCKED && loadType != r1.REFRESH) {
            return false;
        }
        r1 r1Var = r1.REFRESH;
        if (loadType == r1Var) {
            m(r1Var, null);
        }
        if (this.f59619b[loadType.ordinal()] != null) {
            return false;
        }
        this.f59620c.addLast(new C0496b<>(loadType, pagingState));
        return true;
    }

    public final void c() {
        int length = this.f59619b.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f59619b[i10] = null;
        }
    }

    public final void d(@qd.l final r1 loadType) {
        Intrinsics.p(loadType, "loadType");
        CollectionsKt.N0(this.f59620c, new Function1() { // from class: androidx.paging.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(b.e(loadType, (b.C0496b) obj));
            }
        });
    }

    public final void f() {
        this.f59620c.clear();
    }

    @qd.l
    public final q1 g() {
        return new q1(h(r1.REFRESH), h(r1.PREPEND), h(r1.APPEND));
    }

    @qd.m
    public final Pair<r1, y3<Key, Value>> i() {
        C0496b<Key, Value> next;
        Iterator<C0496b<Key, Value>> it = this.f59620c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C0496b<Key, Value> c0496b = next;
            if (c0496b.a() != r1.REFRESH && this.f59618a[c0496b.a().ordinal()] == a.UNBLOCKED) {
                break;
            }
        }
        C0496b<Key, Value> c0496b2 = next;
        if (c0496b2 != null) {
            return new Pair<>(c0496b2.a(), c0496b2.b());
        }
        return null;
    }

    @qd.m
    public final y3<Key, Value> j() {
        C0496b<Key, Value> next;
        Iterator<C0496b<Key, Value>> it = this.f59620c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.a() == r1.REFRESH) {
                break;
            }
        }
        C0496b<Key, Value> c0496b = next;
        if (c0496b != null) {
            return c0496b.b();
        }
        return null;
    }

    public final boolean k() {
        return this.f59621d;
    }

    public final void l(@qd.l r1 loadType, @qd.l a state) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(state, "state");
        this.f59618a[loadType.ordinal()] = state;
    }

    public final void m(@qd.l r1 loadType, @qd.m o1.a aVar) {
        Intrinsics.p(loadType, "loadType");
        this.f59619b[loadType.ordinal()] = aVar;
    }

    public final void n(boolean z10) {
        this.f59621d = z10;
    }
}