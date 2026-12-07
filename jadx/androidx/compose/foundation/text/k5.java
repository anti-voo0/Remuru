package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KeyboardActions.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0015Bµ\u0001\u0012\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R*\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R*\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R*\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R*\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R*\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/text/k5;", "", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/j5;", "", "Lkotlin/ExtensionFunctionType;", "onDone", "onGo", "onNext", "onPrevious", "onSearch", "onSend", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "c", "d", "e", "f", "g", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f14700h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function1<j5, Unit> f14702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Function1<j5, Unit> f14703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Function1<j5, Unit> f14704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Function1<j5, Unit> f14705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Function1<j5, Unit> f14706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Function1<j5, Unit> f14707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f14699g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final k5 f14701i = new k5(null, null, null, null, null, null, 63, null);

    /* JADX INFO: compiled from: KeyboardActions.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/k5$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/k5;", "Default", "Landroidx/compose/foundation/text/k5;", "a", "()Landroidx/compose/foundation/text/k5;", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void b() {
        }

        @qd.l
        public final k5 a() {
            return k5.f14701i;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public k5() {
        this(null, null, null, null, null, null, 63, null);
    }

    @qd.m
    public final Function1<j5, Unit> b() {
        return this.f14702a;
    }

    @qd.m
    public final Function1<j5, Unit> c() {
        return this.f14703b;
    }

    @qd.m
    public final Function1<j5, Unit> d() {
        return this.f14704c;
    }

    @qd.m
    public final Function1<j5, Unit> e() {
        return this.f14705d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5)) {
            return false;
        }
        k5 k5Var = (k5) obj;
        return this.f14702a == k5Var.f14702a && this.f14703b == k5Var.f14703b && this.f14704c == k5Var.f14704c && this.f14705d == k5Var.f14705d && this.f14706e == k5Var.f14706e && this.f14707f == k5Var.f14707f;
    }

    @qd.m
    public final Function1<j5, Unit> f() {
        return this.f14706e;
    }

    @qd.m
    public final Function1<j5, Unit> g() {
        return this.f14707f;
    }

    public int hashCode() {
        Function1<j5, Unit> function1 = this.f14702a;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1<j5, Unit> function12 = this.f14703b;
        int iHashCode2 = (iHashCode + (function12 != null ? function12.hashCode() : 0)) * 31;
        Function1<j5, Unit> function13 = this.f14704c;
        int iHashCode3 = (iHashCode2 + (function13 != null ? function13.hashCode() : 0)) * 31;
        Function1<j5, Unit> function14 = this.f14705d;
        int iHashCode4 = (iHashCode3 + (function14 != null ? function14.hashCode() : 0)) * 31;
        Function1<j5, Unit> function15 = this.f14706e;
        int iHashCode5 = (iHashCode4 + (function15 != null ? function15.hashCode() : 0)) * 31;
        Function1<j5, Unit> function16 = this.f14707f;
        return iHashCode5 + (function16 != null ? function16.hashCode() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k5(@qd.m Function1<? super j5, Unit> function1, @qd.m Function1<? super j5, Unit> function12, @qd.m Function1<? super j5, Unit> function13, @qd.m Function1<? super j5, Unit> function14, @qd.m Function1<? super j5, Unit> function15, @qd.m Function1<? super j5, Unit> function16) {
        this.f14702a = function1;
        this.f14703b = function12;
        this.f14704c = function13;
        this.f14705d = function14;
        this.f14706e = function15;
        this.f14707f = function16;
    }

    public /* synthetic */ k5(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function1, (i10 & 2) != 0 ? null : function12, (i10 & 4) != 0 ? null : function13, (i10 & 8) != 0 ? null : function14, (i10 & 16) != 0 ? null : function15, (i10 & 32) != 0 ? null : function16);
    }
}