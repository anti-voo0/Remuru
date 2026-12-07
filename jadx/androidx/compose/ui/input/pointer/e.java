package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.z2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000bB1\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R$\u0010\f\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/input/pointer/e;", "", "", "uptimeMillis", "Lo0/g;", "position", "", "scaleFactor", "panOffset", "<init>", "(JJFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "originalEventPosition", "(JJFJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "a", "J", "e", "()J", "b", "c", "F", "d", "()F", "value", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f33827f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f33830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f33831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f33832e;

    private e(long j10, long j11, float f10, long j12, long j13) {
        this(j10, j11, f10, j12);
        this.f33832e = j13;
    }

    public final long a() {
        return this.f33832e;
    }

    public final long b() {
        return this.f33831d;
    }

    public final long c() {
        return this.f33829b;
    }

    public final float d() {
        return this.f33830c;
    }

    public final long e() {
        return this.f33828a;
    }

    @qd.l
    public String toString() {
        return "HistoricalChange(uptimeMillis=" + this.f33828a + ", position=" + ((Object) o0.g.z(this.f33829b)) + ", scaleFactor=" + this.f33830c + ", panOffset=" + ((Object) o0.g.z(this.f33831d)) + ')';
    }

    public /* synthetic */ e(long j10, long j11, float f10, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, f10, j12, j13);
    }

    public /* synthetic */ e(long j10, long j11, float f10, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, f10, j12);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ e(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    private e(long j10, long j11, float f10, long j12) {
        this.f33828a = j10;
        this.f33829b = j11;
        this.f33830c = f10;
        this.f33831d = j12;
        o0.g.f114490b.getClass();
        this.f33832e = o0.g.f114491c;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public e(long r9, long r11, float r13, long r14, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
        /*
            r8 = this;
            r0 = r16 & 4
            if (r0 == 0) goto L6
            r13 = 1065353216(0x3f800000, float:1.0)
        L6:
            r5 = r13
            r13 = r16 & 8
            if (r13 == 0) goto L19
            o0.g$a r13 = o0.g.f114490b
            r13.getClass()
            long r0 = o0.g.c()
            r6 = r0
            r3 = r11
            r0 = r8
            r1 = r9
            goto L1d
        L19:
            r6 = r14
            r0 = r8
            r1 = r9
            r3 = r11
        L1d:
            r0.<init>(r1, r3, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.e.<init>(long, long, float, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private e(long j10, long j11) {
        this(j10, j11, 1.0f, o0.g.f114491c);
        o0.g.f114490b.getClass();
    }
}