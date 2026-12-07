package androidx.room;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InvalidationTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u0006H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0015\u0010\u0014R\u0018\u0010\u001a\u001a\u00060\u0016j\u0002`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u00060\u0016j\u0002`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0019R\u0016\u0010)\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b(\u0010$\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006*"}, d2 = {"Landroidx/room/x0;", "", "", "size", "<init>", "(I)V", "Lkotlin/Function1;", "", "Landroidx/room/x0$a;", "", "action", "k", "(Lkotlin/jvm/functions/Function1;)V", "", "tableIds", "", "i", "([I)Z", "j", "l", "()V", "h", "Ljava/util/concurrent/locks/ReentrantLock;", "Landroidx/room/concurrent/ReentrantLock;", "a", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "", "b", "[J", "tableObserversCount", "", "c", "[Z", "tableObservedState", "d", "Z", "needsSync", "e", "onSyncLock", "f", "inProgressSync", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInvalidationTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n+ 2 ReentrantLock.kt\nandroidx/room/concurrent/ReentrantLockKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,640:1\n28#2,3:641\n28#2,5:644\n32#2:649\n28#2,3:650\n32#2:655\n28#2,3:656\n32#2:661\n28#2,5:662\n28#2,5:667\n13493#3,2:653\n13493#3,2:659\n*S KotlinDebug\n*F\n+ 1 InvalidationTracker.kt\nandroidx/room/ObservedTableStates\n*L\n526#1:641,3\n529#1:644,5\n526#1:649\n563#1:650,3\n563#1:655\n581#1:656,3\n581#1:661\n595#1:662,5\n601#1:667,5\n565#1:653,2\n583#1:659,2\n*E\n"})
public final class x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("lock")
    private final long[] f62994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @androidx.annotation.b0("lock")
    private final boolean[] f62995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private volatile boolean f62996d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("onSyncLock")
    private volatile boolean f62998f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f62993a = new ReentrantLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ReentrantLock f62997e = new ReentrantLock();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/x0$a;", "", "<init>", "(Ljava/lang/String;I)V", "NO_OP", "ADD", "REMOVE", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a NO_OP = new a("NO_OP", 0);
        public static final a ADD = new a("ADD", 1);
        public static final a REMOVE = new a("REMOVE", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{NO_OP, ADD, REMOVE};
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

    public x0(int i10) {
        this.f62994b = new long[i10];
        this.f62995c = new boolean[i10];
    }

    public final void h() {
        ReentrantLock reentrantLock = this.f62993a;
        reentrantLock.lock();
        try {
            this.f62996d = true;
            Unit unit = Unit.f107790a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(@qd.l int[] tableIds) {
        Intrinsics.p(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f62993a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.f62994b;
                long j10 = jArr[i10];
                jArr[i10] = 1 + j10;
                if (j10 == 0) {
                    this.f62996d = true;
                    z11 = true;
                }
            }
            if (z11 || this.f62996d) {
                z10 = true;
            } else if (this.f62998f) {
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(@qd.l int[] tableIds) {
        Intrinsics.p(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f62993a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.f62994b;
                long j10 = jArr[i10];
                jArr[i10] = j10 - 1;
                if (j10 == 1) {
                    this.f62996d = true;
                    z11 = true;
                }
            }
            if (z11 || this.f62996d) {
                z10 = true;
            } else if (this.f62998f) {
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final void k(@qd.l Function1<? super a[], Unit> action) {
        Object[] objArr;
        a aVar;
        Intrinsics.p(action, "action");
        ReentrantLock reentrantLock = this.f62997e;
        reentrantLock.lock();
        try {
            this.f62998f = true;
            ReentrantLock reentrantLock2 = this.f62993a;
            reentrantLock2.lock();
            try {
                ?? r62 = 0;
                r62 = 0;
                if (this.f62996d) {
                    this.f62996d = false;
                    int length = this.f62994b.length;
                    a[] aVarArr = new a[length];
                    int i10 = 0;
                    Object[] objArr2 = false;
                    while (i10 < length) {
                        boolean z10 = this.f62994b[i10] > 0;
                        boolean[] zArr = this.f62995c;
                        if (z10 != zArr[i10]) {
                            zArr[i10] = z10;
                            aVar = z10 ? a.ADD : a.REMOVE;
                            objArr = true;
                        } else {
                            objArr = objArr2;
                            aVar = a.NO_OP;
                        }
                        aVarArr[i10] = aVar;
                        i10++;
                        objArr2 = objArr;
                    }
                    if (objArr2 != false) {
                        r62 = aVarArr;
                    }
                }
                if (r62 != 0) {
                    try {
                        if (r62.length != 0) {
                            action.invoke(r62);
                        }
                    } catch (Throwable th) {
                        this.f62998f = false;
                        throw th;
                    }
                }
                this.f62998f = false;
                Unit unit = Unit.f107790a;
                reentrantLock.unlock();
            } finally {
                reentrantLock2.unlock();
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void l() {
        ReentrantLock reentrantLock = this.f62993a;
        reentrantLock.lock();
        try {
            ArraysKt.X1(this.f62995c, false, 0, 0, 6, null);
            this.f62996d = true;
            Unit unit = Unit.f107790a;
        } finally {
            reentrantLock.unlock();
        }
    }
}