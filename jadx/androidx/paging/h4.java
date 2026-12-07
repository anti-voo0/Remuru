package androidx.paging;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteMediator.kt */
/* JADX INFO: loaded from: classes3.dex */
@k0
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u0010\u000eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\bH¦@¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/paging/h4;", "", "Key", "Value", "<init>", "()V", "Landroidx/paging/r1;", "loadType", "Landroidx/paging/y3;", "state", "Landroidx/paging/h4$b;", "c", "(Landroidx/paging/r1;Landroidx/paging/y3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/h4$a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class h4<Key, Value> {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: RemoteMediator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/paging/h4$a;", "", "<init>", "(Ljava/lang/String;I)V", "LAUNCH_INITIAL_REFRESH", "SKIP_INITIAL_REFRESH", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a LAUNCH_INITIAL_REFRESH = new a("LAUNCH_INITIAL_REFRESH", 0);
        public static final a SKIP_INITIAL_REFRESH = new a("SKIP_INITIAL_REFRESH", 1);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{LAUNCH_INITIAL_REFRESH, SKIP_INITIAL_REFRESH};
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

    /* JADX INFO: compiled from: RemoteMediator.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Landroidx/paging/h4$b;", "", "<init>", "()V", "a", "b", "Landroidx/paging/h4$b$a;", "Landroidx/paging/h4$b$b;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b {

        /* JADX INFO: compiled from: RemoteMediator.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/paging/h4$b$a;", "Landroidx/paging/h4$b;", "", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final Throwable f60187a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@qd.l Throwable throwable) {
                super(null);
                Intrinsics.p(throwable, "throwable");
                this.f60187a = throwable;
            }

            @qd.l
            public final Throwable a() {
                return this.f60187a;
            }
        }

        /* JADX INFO: renamed from: androidx.paging.h4$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RemoteMediator.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/paging/h4$b$b;", "Landroidx/paging/h4$b;", "", "endOfPaginationReached", "<init>", "(Z)V", "a", "Z", "()Z", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0512b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final boolean f60188a;

            public C0512b(boolean z10) {
                super(null);
                this.f60188a = z10;
            }

            @JvmName(name = "endOfPaginationReached")
            public final boolean a() {
                return this.f60188a;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @qd.m
    public Object a(@qd.l Continuation<? super a> continuation) {
        return a.LAUNCH_INITIAL_REFRESH;
    }

    @qd.m
    public abstract Object c(@qd.l r1 r1Var, @qd.l y3<Key, Value> y3Var, @qd.l Continuation<? super b> continuation);
}