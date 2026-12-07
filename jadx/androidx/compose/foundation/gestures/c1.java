package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/gestures/c1;", "", "<init>", "()V", "a", "c", "b", "d", "Landroidx/compose/foundation/gestures/c1$a;", "Landroidx/compose/foundation/gestures/c1$b;", "Landroidx/compose/foundation/gestures/c1$c;", "Landroidx/compose/foundation/gestures/c1$d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class c1 {

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/c1$a;", "Landroidx/compose/foundation/gestures/c1;", "Landroidx/compose/foundation/gestures/c1$a$a;", "awaitTouchSlop", "", "consumedOnInitial", "<init>", "(Landroidx/compose/foundation/gestures/c1$a$a;Z)V", "a", "Landroidx/compose/foundation/gestures/c1$a$a;", "()Landroidx/compose/foundation/gestures/c1$a$a;", "c", "(Landroidx/compose/foundation/gestures/c1$a$a;)V", "b", "Z", "()Z", "d", "(Z)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a extends c1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f8359c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private EnumC0060a f8360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f8361b;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.c1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Draggable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/gestures/c1$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "Yes", "No", "NotInitialized", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class EnumC0060a {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ EnumC0060a[] $VALUES;
            public static final EnumC0060a Yes = new EnumC0060a("Yes", 0);
            public static final EnumC0060a No = new EnumC0060a("No", 1);
            public static final EnumC0060a NotInitialized = new EnumC0060a("NotInitialized", 2);

            static {
                EnumC0060a[] enumC0060aArrA = a();
                $VALUES = enumC0060aArrA;
                $ENTRIES = EnumEntriesKt.c(enumC0060aArrA);
            }

            private EnumC0060a(String str, int i10) {
            }

            private static final /* synthetic */ EnumC0060a[] a() {
                return new EnumC0060a[]{Yes, No, NotInitialized};
            }

            @qd.l
            public static EnumEntries<EnumC0060a> b() {
                return $ENTRIES;
            }

            public static EnumC0060a valueOf(String str) {
                return (EnumC0060a) Enum.valueOf(EnumC0060a.class, str);
            }

            public static EnumC0060a[] values() {
                return (EnumC0060a[]) $VALUES.clone();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        @qd.l
        public final EnumC0060a a() {
            return this.f8360a;
        }

        public final boolean b() {
            return this.f8361b;
        }

        public final void c(@qd.l EnumC0060a enumC0060a) {
            this.f8360a = enumC0060a;
        }

        public final void d(boolean z10) {
            this.f8361b = z10;
        }

        public a(@qd.l EnumC0060a enumC0060a, boolean z10) {
            super(null);
            this.f8360a = enumC0060a;
            this.f8361b = z10;
        }

        public /* synthetic */ a(EnumC0060a enumC0060a, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? EnumC0060a.NotInitialized : enumC0060a, (i10 & 2) != 0 ? false : z10);
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/gestures/c1$b;", "Landroidx/compose/foundation/gestures/c1;", "Landroidx/compose/ui/input/pointer/f0;", "initialDown", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "Landroidx/compose/foundation/gestures/o5;", "touchSlopDetector", "<init>", "(Landroidx/compose/ui/input/pointer/f0;JLandroidx/compose/foundation/gestures/o5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/input/pointer/f0;", "()Landroidx/compose/ui/input/pointer/f0;", "d", "(Landroidx/compose/ui/input/pointer/f0;)V", "b", "J", "()J", "e", "(J)V", "c", "Landroidx/compose/foundation/gestures/o5;", "()Landroidx/compose/foundation/gestures/o5;", "f", "(Landroidx/compose/foundation/gestures/o5;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class b extends c1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f8362d = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private androidx.compose.ui.input.pointer.f0 f8363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f8364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private o5 f8365c;

        public b(androidx.compose.ui.input.pointer.f0 f0Var, long j10, o5 o5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : f0Var, (i10 & 2) != 0 ? Long.MAX_VALUE : j10, (i10 & 4) != 0 ? null : o5Var);
        }

        @qd.m
        public final androidx.compose.ui.input.pointer.f0 a() {
            return this.f8363a;
        }

        public final long b() {
            return this.f8364b;
        }

        @qd.m
        public final o5 c() {
            return this.f8365c;
        }

        public final void d(@qd.m androidx.compose.ui.input.pointer.f0 f0Var) {
            this.f8363a = f0Var;
        }

        public final void e(long j10) {
            this.f8364b = j10;
        }

        public final void f(@qd.m o5 o5Var) {
            this.f8365c = o5Var;
        }

        public /* synthetic */ b(androidx.compose.ui.input.pointer.f0 f0Var, long j10, o5 o5Var, DefaultConstructorMarker defaultConstructorMarker) {
            this(f0Var, j10, o5Var);
        }

        private b(androidx.compose.ui.input.pointer.f0 f0Var, long j10, o5 o5Var) {
            super(null);
            this.f8363a = f0Var;
            this.f8364b = j10;
            this.f8365c = o5Var;
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/gestures/c1$c;", "Landroidx/compose/foundation/gestures/c1;", "Landroidx/compose/ui/input/pointer/f0;", "initialDown", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "", "verifyConsumptionInFinalPass", "<init>", "(Landroidx/compose/ui/input/pointer/f0;JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/input/pointer/f0;", "()Landroidx/compose/ui/input/pointer/f0;", "d", "(Landroidx/compose/ui/input/pointer/f0;)V", "b", "J", "()J", "e", "(J)V", "c", "Z", "()Z", "f", "(Z)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class c extends c1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f8366d = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private androidx.compose.ui.input.pointer.f0 f8367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f8368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f8369c;

        public c(androidx.compose.ui.input.pointer.f0 f0Var, long j10, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : f0Var, (i10 & 2) != 0 ? Long.MAX_VALUE : j10, (i10 & 4) != 0 ? false : z10);
        }

        @qd.m
        public final androidx.compose.ui.input.pointer.f0 a() {
            return this.f8367a;
        }

        public final long b() {
            return this.f8368b;
        }

        public final boolean c() {
            return this.f8369c;
        }

        public final void d(@qd.m androidx.compose.ui.input.pointer.f0 f0Var) {
            this.f8367a = f0Var;
        }

        public final void e(long j10) {
            this.f8368b = j10;
        }

        public final void f(boolean z10) {
            this.f8369c = z10;
        }

        public /* synthetic */ c(androidx.compose.ui.input.pointer.f0 f0Var, long j10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(f0Var, j10, z10);
        }

        private c(androidx.compose.ui.input.pointer.f0 f0Var, long j10, boolean z10) {
            super(null);
            this.f8367a = f0Var;
            this.f8368b = j10;
            this.f8369c = z10;
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/gestures/c1$d;", "Landroidx/compose/foundation/gestures/c1;", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "()J", "b", "(J)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class d extends c1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f8370b = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f8371a;

        public d(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? Long.MAX_VALUE : j10);
        }

        public final long a() {
            return this.f8371a;
        }

        public final void b(long j10) {
            this.f8371a = j10;
        }

        public /* synthetic */ d(long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10);
        }

        private d(long j10) {
            super(null);
            this.f8371a = j10;
        }
    }

    public /* synthetic */ c1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private c1() {
    }
}