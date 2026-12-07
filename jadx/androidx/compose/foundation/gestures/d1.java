package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Draggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/gestures/d1;", "", "<init>", "()V", "c", "d", "a", "b", "Landroidx/compose/foundation/gestures/d1$a;", "Landroidx/compose/foundation/gestures/d1$b;", "Landroidx/compose/foundation/gestures/d1$c;", "Landroidx/compose/foundation/gestures/d1$d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f8386a = 0;

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/gestures/d1$a;", "Landroidx/compose/foundation/gestures/d1;", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a extends d1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f8387b = new a(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f8388c = 0;

        private a() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/gestures/d1$b;", "Landroidx/compose/foundation/gestures/d1;", "Lo0/g;", "delta", "", "isIndirectPointerEvent", "<init>", "(JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "J", "a", "()J", "c", "Z", "()Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class b extends d1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f8389d = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8391c;

        public /* synthetic */ b(long j10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, z10);
        }

        public final long a() {
            return this.f8390b;
        }

        public final boolean b() {
            return this.f8391c;
        }

        private b(long j10, boolean z10) {
            super(null);
            this.f8390b = j10;
            this.f8391c = z10;
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/gestures/d1$c;", "Landroidx/compose/foundation/gestures/d1;", "Lo0/g;", "startPoint", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "J", "a", "()J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class c extends d1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f8392c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8393b;

        public /* synthetic */ c(long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10);
        }

        public final long a() {
            return this.f8393b;
        }

        private c(long j10) {
            super(null);
            this.f8393b = j10;
        }
    }

    /* JADX INFO: compiled from: Draggable.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/gestures/d1$d;", "Landroidx/compose/foundation/gestures/d1;", "Landroidx/compose/ui/unit/d0;", "velocity", "", "isIndirectPointerEvent", "<init>", "(JZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "J", "a", "()J", "c", "Z", "()Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class d extends d1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f8394d = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f8396c;

        public /* synthetic */ d(long j10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, z10);
        }

        public final long a() {
            return this.f8395b;
        }

        public final boolean b() {
            return this.f8396c;
        }

        private d(long j10, boolean z10) {
            super(null);
            this.f8395b = j10;
            this.f8396c = z10;
        }
    }

    public /* synthetic */ d1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private d1() {
    }
}