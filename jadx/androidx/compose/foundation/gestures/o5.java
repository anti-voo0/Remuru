package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DragGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/foundation/gestures/o5;", "", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Lo0/g;", "initialPositionChange", "<init>", "(Landroidx/compose/foundation/gestures/u3;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "touchSlop", "a", "(F)J", "g", "(J)F", "b", "positionChange", "", "shouldCommit", "d", "(JFZ)J", "initialPositionAccumulator", "", "h", "(J)V", "delta", "f", "(J)Z", "Landroidx/compose/foundation/gestures/u3;", "c", "()Landroidx/compose/foundation/gestures/u3;", "j", "(Landroidx/compose/foundation/gestures/u3;)V", "J", "totalPositionChange", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/TouchSlopDetector\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1156:1\n65#2:1157\n69#2:1160\n69#2:1162\n65#2:1165\n65#2:1167\n69#2:1170\n60#3:1158\n70#3:1161\n70#3:1163\n60#3:1166\n60#3:1168\n70#3:1171\n53#3,3:1174\n53#3,3:1178\n23#4:1159\n23#4:1164\n23#4:1169\n23#4:1172\n30#5:1173\n30#5:1177\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/TouchSlopDetector\n*L\n955#1:1157\n955#1:1160\n957#1:1162\n957#1:1165\n1012#1:1167\n1013#1:1170\n955#1:1158\n955#1:1161\n957#1:1163\n957#1:1166\n1012#1:1168\n1013#1:1171\n1039#1:1174,3\n1041#1:1178,3\n955#1:1159\n957#1:1164\n1012#1:1169\n1013#1:1172\n1039#1:1173\n1041#1:1177\n*E\n"})
public final class o5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8958c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private u3 f8959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8960b;

    /* JADX INFO: compiled from: DragGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8961a;

        static {
            int[] iArr = new int[u3.values().length];
            try {
                iArr[u3.Horizontal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u3.Vertical.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8961a = iArr;
        }
    }

    public /* synthetic */ o5(u3 u3Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(u3Var, j10);
    }

    private final long a(float f10) {
        if (this.f8959a == null) {
            long j10 = this.f8960b;
            return o0.g.v(this.f8960b, o0.g.y(o0.g.j(j10, o0.g.m(j10)), f10));
        }
        float fG = g(this.f8960b) - (Math.signum(g(this.f8960b)) * f10);
        float fB = b(this.f8960b);
        if (this.f8959a == u3.Horizontal) {
            return (((long) Float.floatToRawIntBits(fG)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L);
    }

    public static /* synthetic */ long e(o5 o5Var, long j10, float f10, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return o5Var.d(j10, f10, z10);
    }

    public static void i(o5 o5Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114491c;
        }
        o5Var.f8960b = j10;
    }

    public final float b(long j10) {
        return Float.intBitsToFloat((int) (this.f8959a == u3.Horizontal ? j10 & 4294967295L : j10 >> 32));
    }

    @qd.m
    public final u3 c() {
        return this.f8959a;
    }

    public final long d(long j10, float f10, boolean z10) {
        long jW;
        if (z10) {
            jW = o0.g.w(this.f8960b, j10);
            this.f8960b = jW;
        } else {
            jW = o0.g.w(this.f8960b, j10);
        }
        if ((this.f8959a == null ? o0.g.m(jW) : Math.abs(g(jW))) >= f10) {
            return a(f10);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    public final boolean f(long j10) {
        long jW = o0.g.w(this.f8960b, j10);
        double dAtan2 = ((double) (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (jW & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jW >> 32))))) * org.objectweb.asm.w.f117711o3)) / 3.141592653589793d;
        u3 u3Var = this.f8959a;
        int i10 = u3Var == null ? -1 : a.f8961a[u3Var.ordinal()];
        return i10 != 1 ? i10 == 2 && dAtan2 > 30.0d : dAtan2 < 30.0d;
    }

    public final float g(long j10) {
        return Float.intBitsToFloat((int) (this.f8959a == u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    public final void h(long j10) {
        this.f8960b = j10;
    }

    public final void j(@qd.m u3 u3Var) {
        this.f8959a = u3Var;
    }

    private o5(u3 u3Var, long j10) {
        this.f8959a = u3Var;
        this.f8960b = j10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public o5(u3 u3Var, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        u3Var = (i10 & 1) != 0 ? null : u3Var;
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114491c;
        }
        this(u3Var, j10);
    }
}