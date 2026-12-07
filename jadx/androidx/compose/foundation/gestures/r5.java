package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Transformable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/gestures/r5;", "", "<init>", "()V", "b", "c", "a", "Landroidx/compose/foundation/gestures/r5$a;", "Landroidx/compose/foundation/gestures/r5$b;", "Landroidx/compose/foundation/gestures/r5$c;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class r5 {

    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/r5$a;", "Landroidx/compose/foundation/gestures/r5;", "Lo0/g;", "centroid", "", "zoomChange", "panChange", "rotationChange", "<init>", "(JFJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "()J", "b", "F", "d", "()F", "c", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a extends r5 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f9025e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f9026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f9027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f9028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f9029d;

        public /* synthetic */ a(long j10, float f10, long j11, float f11, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, f10, j11, f11);
        }

        public final long a() {
            return this.f9026a;
        }

        public final long b() {
            return this.f9028c;
        }

        public final float c() {
            return this.f9029d;
        }

        public final float d() {
            return this.f9027b;
        }

        private a(long j10, float f10, long j11, float f11) {
            this.f9026a = j10;
            this.f9027b = f10;
            this.f9028c = j11;
            this.f9029d = f11;
        }
    }

    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/gestures/r5$b;", "Landroidx/compose/foundation/gestures/r5;", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class b extends r5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f9030a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f9031b = 0;

        private b() {
        }
    }

    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/gestures/r5$c;", "Landroidx/compose/foundation/gestures/r5;", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class c extends r5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final c f9032a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f9033b = 0;

        private c() {
        }
    }

    private r5() {
    }

    public r5(DefaultConstructorMarker defaultConstructorMarker) {
    }
}