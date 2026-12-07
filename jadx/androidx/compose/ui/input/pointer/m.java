package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.annotation.m1;
import androidx.collection.i1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MotionEventAdapter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r*\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\tJ9\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0000¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010)R \u00100\u001a\u00020+8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010,\u0012\u0004\b/\u0010\u0003\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u001b048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010:R\u0016\u0010=\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010<R\u0016\u0010>\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010<R\u0016\u0010@\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010?R\u0016\u0010A\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010B¨\u0006D"}, d2 = {"Landroidx/compose/ui/input/pointer/m;", "", "<init>", "()V", "", "m", "Landroid/view/MotionEvent;", "motionEvent", "a", "(Landroid/view/MotionEvent;)V", "l", "", "pointerId", "", "k", "(Landroid/view/MotionEvent;I)Z", "motionEventPointerId", "Landroidx/compose/ui/input/pointer/e0;", "h", "(I)J", "b", "Landroidx/compose/ui/input/pointer/u0;", "positionCalculator", "Lo0/g;", "rawPositionOverride", "index", "pressed", "Landroidx/compose/ui/input/pointer/i0;", "f", "(Landroidx/compose/ui/input/pointer/u0;Landroid/view/MotionEvent;Lo0/g;IZ)Landroidx/compose/ui/input/pointer/i0;", "Landroidx/compose/ui/input/pointer/h0;", "e", "(Landroid/view/MotionEvent;Landroidx/compose/ui/input/pointer/u0;)Landroidx/compose/ui/input/pointer/h0;", "Ls0/d;", "primaryDirectionalMotionAxisOverride", "Ls0/a;", "c", "(Landroid/view/MotionEvent;Ls0/d;)Ls0/a;", "g", "(I)V", "", "J", "nextId", "Landroid/util/SparseLongArray;", "Landroid/util/SparseLongArray;", "i", "()Landroid/util/SparseLongArray;", "j", "motionEventToComposePointerIdMap", "Landroid/util/SparseBooleanArray;", "Landroid/util/SparseBooleanArray;", "activeHoverIds", "", "d", "Ljava/util/List;", "pointers", "Landroidx/collection/i1;", "Landroidx/compose/ui/input/pointer/m$a;", "Landroidx/collection/i1;", "previousIndirectPointerEventData", "I", "previousToolType", "previousSource", "Z", "isInFakeFingerGesture", "isReinterpretingFakeFingerGesture", "Lo0/g;", "inferredCursorRawOffset", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMotionEventAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventAdapter\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n+ 5 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,681:1\n30#2:682\n30#2:686\n30#2:691\n30#2:695\n30#2:700\n30#2:705\n30#2:709\n30#2:713\n53#3,3:683\n53#3,3:687\n53#3,3:692\n53#3,3:696\n53#3,3:701\n53#3,3:706\n53#3,3:710\n53#3,3:714\n517#4:690\n139#5:699\n1#6:704\n*S KotlinDebug\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventAdapter\n*L\n238#1:682\n331#1:686\n507#1:691\n509#1:695\n551#1:700\n569#1:705\n611#1:709\n643#1:713\n238#1:683,3\n331#1:687,3\n507#1:692,3\n509#1:696,3\n551#1:701,3\n569#1:706,3\n611#1:710,3\n643#1:714,3\n339#1:690\n550#1:699\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f33908k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f33909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final SparseLongArray f33910b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final SparseBooleanArray f33911c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<i0> f33912d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final i1<a> f33913e = new i1<>(0, 1, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f33914f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f33915g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f33916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33917i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private o0.g f33918j;

    /* JADX INFO: compiled from: MotionEventAdapter.android.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0083@\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0016B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u000f\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\fR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\f\u0088\u0001\n\u0092\u0001\u00020\u0002¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/input/pointer/m$a;", "", "", "uptime", "Lo0/g;", "position", "", "down", "c", "(JJZ)J", "packedValue", "b", "(J)J", "", "k", "(J)Ljava/lang/String;", "", "j", "(J)I", "other", "d", "(JLjava/lang/Object;)Z", "a", "J", "g", "()J", "f", "(J)Z", "i", "h", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    @SourceDebugExtension({"SMAP\nMotionEventAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventAdapter$IndirectPointerEventData\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,681:1\n65#2:682\n69#2:685\n60#3:683\n70#3:686\n53#3,3:688\n23#4:684\n30#5:687\n*S KotlinDebug\n*F\n+ 1 MotionEventAdapter.android.kt\nandroidx/compose/ui/input/pointer/MotionEventAdapter$IndirectPointerEventData\n*L\n81#1:682\n81#1:685\n81#1:683\n81#1:686\n94#1:688,3\n81#1:684\n94#1:687\n*E\n"})
    private static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0245a f33919b = new C0245a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f33920a;

        /* JADX INFO: renamed from: androidx.compose.ui.input.pointer.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MotionEventAdapter.android.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/input/pointer/m$a$a;", "", "<init>", "()V", "", "val1", "val2", "", "d", "(SS)I", "value", "e", "(I)S", "f", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0245a {
            private C0245a() {
            }

            public static final short b(C0245a c0245a, int i10) {
                c0245a.getClass();
                return (short) (i10 >>> 16);
            }

            public static final short c(C0245a c0245a, int i10) {
                c0245a.getClass();
                return (short) (65535 & i10);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int d(short s10, short s11) {
                return (s10 << 16) | (s11 & UShort.f107783d);
            }

            private final short e(int i10) {
                return (short) (i10 >>> 16);
            }

            private final short f(int i10) {
                return (short) (i10 & 65535);
            }

            public C0245a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ a(long j10) {
            this.f33920a = j10;
        }

        public static final /* synthetic */ a a(long j10) {
            return new a(j10);
        }

        public static long b(long j10) {
            return j10;
        }

        public static long c(long j10, long j11, boolean z10) {
            return ((j10 & 2147483647L) << 1) | (z10 ? 1L : 0L) | (((long) f33919b.d((short) Float.intBitsToFloat((int) (j11 >> 32)), (short) Float.intBitsToFloat((int) (j11 & 4294967295L)))) << 32);
        }

        public static boolean d(long j10, Object obj) {
            return (obj instanceof a) && j10 == ((a) obj).f33920a;
        }

        public static final boolean e(long j10, long j11) {
            return j10 == j11;
        }

        public static final boolean f(long j10) {
            return (j10 & 1) != 0;
        }

        public static final long h(long j10) {
            int i10 = (int) (j10 >>> 32);
            C0245a c0245a = f33919b;
            float fB = C0245a.b(c0245a, i10);
            return (((long) Float.floatToRawIntBits(C0245a.c(c0245a, i10))) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32);
        }

        public static final long i(long j10) {
            return (j10 >> 1) & 2147483647L;
        }

        public static int j(long j10) {
            return Long.hashCode(j10);
        }

        public static String k(long j10) {
            return "IndirectPointerEventData(packedValue=" + j10 + ')';
        }

        public boolean equals(Object obj) {
            return d(this.f33920a, obj);
        }

        public final long g() {
            return this.f33920a;
        }

        public int hashCode() {
            return Long.hashCode(this.f33920a);
        }

        public final /* synthetic */ long l() {
            return this.f33920a;
        }

        public String toString() {
            return k(this.f33920a);
        }
    }

    private final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.f33910b.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.f33910b;
                long j10 = this.f33909a;
                this.f33909a = 1 + j10;
                sparseLongArray.put(pointerId, j10);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.f33910b.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.f33910b;
            long j11 = this.f33909a;
            this.f33909a = 1 + j11;
            sparseLongArray2.put(pointerId2, j11);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.f33911c.put(pointerId2, true);
            }
        }
    }

    private final void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.f33914f && source == this.f33915g) {
            return;
        }
        this.f33914f = toolType;
        this.f33915g = source;
        this.f33911c.clear();
        this.f33910b.clear();
    }

    public static /* synthetic */ s0.a d(m mVar, MotionEvent motionEvent, s0.d dVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            dVar = null;
        }
        return mVar.c(motionEvent, dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bc A[EDGE_INSN: B:91:0x01bc->B:66:0x01bc BREAK  A[LOOP:0: B:46:0x0115->B:65:0x01b6], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final i0 f(u0 u0Var, MotionEvent motionEvent, o0.g gVar, int i10, boolean z10) {
        char c10;
        long j10;
        long jG;
        long j11;
        long jO;
        int toolType;
        char c11;
        int i11;
        int historySize;
        int i12;
        float fFloatValue;
        long jFloatToRawIntBits;
        long j12;
        long jFloatToRawIntBits2;
        Float f10;
        long jFloatToRawIntBits3;
        long jH = h(motionEvent.getPointerId(i10));
        float pressure = motionEvent.getPressure(i10);
        long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(motionEvent.getY(i10))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX(i10))) << 32);
        if (i10 == 0) {
            if (gVar != null) {
                c10 = ' ';
                jG = gVar.B();
                j10 = 4294967295L;
            } else {
                c10 = ' ';
                j10 = 4294967295L;
                jG = (((long) Float.floatToRawIntBits(motionEvent.getRawX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY())) & 4294967295L);
            }
            jO = u0Var.o(jG);
        } else {
            c10 = ' ';
            j10 = 4294967295L;
            if (Build.VERSION.SDK_INT < 29) {
                jG = u0Var.G(jFloatToRawIntBits4);
                j11 = jFloatToRawIntBits4;
                long j13 = jG;
                toolType = motionEvent.getToolType(i10);
                if (toolType == 0) {
                    c11 = c10;
                    if (toolType != 1) {
                        if (toolType == 2) {
                            t0.f33964b.getClass();
                            i11 = t0.f33968f;
                        } else if (toolType == 3) {
                            t0.f33964b.getClass();
                            i11 = t0.f33967e;
                        } else if (toolType != 4) {
                            t0.f33964b.getClass();
                            i11 = t0.f33965c;
                        } else {
                            t0.f33964b.getClass();
                            i11 = t0.f33969g;
                        }
                    } else if (!androidx.compose.ui.l.f34034k) {
                        t0.f33964b.getClass();
                        i11 = t0.f33966d;
                    } else if ((motionEvent.isFromSource(8194) || motionEvent.isFromSource(androidx.core.view.h0.f43958p)) && (!this.f33916h || this.f33917i)) {
                        t0.f33964b.getClass();
                        i11 = t0.f33967e;
                    } else {
                        t0.f33964b.getClass();
                        i11 = t0.f33966d;
                    }
                } else {
                    c11 = c10;
                    t0.f33964b.getClass();
                    i11 = t0.f33965c;
                }
                ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                int i13 = i11;
                i12 = 0;
                while (true) {
                    if (i12 < historySize) {
                        break;
                    }
                    float historicalX = motionEvent.getHistoricalX(i10, i12);
                    float historicalY = motionEvent.getHistoricalY(i10, i12);
                    long j14 = jFloatToRawIntBits4;
                    if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) < 2139095040) {
                        long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(historicalX)) << c11) | (((long) Float.floatToRawIntBits(historicalY)) & j10);
                        long historicalEventTime = motionEvent.getHistoricalEventTime(i12);
                        Float fValueOf = Float.valueOf(motionEvent.getHistoricalAxisValue(52, i10, i12));
                        f10 = fValueOf.floatValue() > 0.0f ? fValueOf : null;
                        float fFloatValue2 = f10 != null ? f10.floatValue() : 1.0f;
                        if (Build.VERSION.SDK_INT < 29 || j.a(motionEvent) != 3) {
                            o0.g.f114490b.getClass();
                            jFloatToRawIntBits3 = o0.g.f114491c;
                        } else {
                            jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(50, i10, i12))) << c11) | (((long) Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(51, i10, i12))) & j10);
                        }
                        arrayList.add(new e(historicalEventTime, jFloatToRawIntBits5, fFloatValue2, jFloatToRawIntBits3, jFloatToRawIntBits5, (DefaultConstructorMarker) null));
                    }
                    i12++;
                    jFloatToRawIntBits4 = j14;
                }
                long j15 = jFloatToRawIntBits4;
                if (motionEvent.getActionMasked() != 8) {
                    jFloatToRawIntBits = (((long) Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f)) & j10) | (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(10))) << c11);
                } else {
                    o0.g.f114490b.getClass();
                    jFloatToRawIntBits = o0.g.f114491c;
                }
                if (androidx.compose.ui.l.f34034k && Build.VERSION.SDK_INT >= 29 && j.a(motionEvent) == 5) {
                    Float fValueOf2 = Float.valueOf(motionEvent.getAxisValue(52, i10));
                    f10 = fValueOf2.floatValue() > 0.0f ? fValueOf2 : null;
                    if (f10 != null) {
                        fFloatValue = f10.floatValue();
                    }
                }
                if (androidx.compose.ui.l.f34034k || Build.VERSION.SDK_INT < 29 || j.a(motionEvent) != 3) {
                    j12 = jFloatToRawIntBits;
                    o0.g.f114490b.getClass();
                    jFloatToRawIntBits2 = o0.g.f114491c;
                } else {
                    j12 = jFloatToRawIntBits;
                    jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(50, i10))) << c11) | (((long) Float.floatToRawIntBits(motionEvent.getAxisValue(51, i10))) & j10);
                }
                return new i0(jH, motionEvent.getEventTime(), j13, j11, z10, pressure, i13, this.f33911c.get(motionEvent.getPointerId(i10), false), arrayList, j12, fFloatValue, jFloatToRawIntBits2, j15, null);
            }
            jG = gVar != null ? gVar.B() : o.f33921a.a(motionEvent, i10);
            jO = u0Var.o(jG);
        }
        j11 = jO;
        long j132 = jG;
        toolType = motionEvent.getToolType(i10);
        if (toolType == 0) {
        }
        ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
        historySize = motionEvent.getHistorySize();
        int i132 = i11;
        i12 = 0;
        while (true) {
            if (i12 < historySize) {
            }
            i12++;
            jFloatToRawIntBits4 = j14;
        }
        long j152 = jFloatToRawIntBits4;
        if (motionEvent.getActionMasked() != 8) {
        }
        if (androidx.compose.ui.l.f34034k) {
            Float fValueOf22 = Float.valueOf(motionEvent.getAxisValue(52, i10));
            if (fValueOf22.floatValue() > 0.0f) {
            }
            if (f10 != null) {
            }
        }
        if (androidx.compose.ui.l.f34034k) {
            j12 = jFloatToRawIntBits;
            o0.g.f114490b.getClass();
            jFloatToRawIntBits2 = o0.g.f114491c;
        }
        return new i0(jH, motionEvent.getEventTime(), j132, j11, z10, pressure, i132, this.f33911c.get(motionEvent.getPointerId(i10), false), arrayList2, j12, fFloatValue, jFloatToRawIntBits2, j152, null);
    }

    private final long h(int i10) {
        int iIndexOfKey = this.f33910b.indexOfKey(i10);
        if (iIndexOfKey >= 0) {
            return this.f33910b.valueAt(iIndexOfKey);
        }
        long j10 = this.f33909a;
        this.f33909a = 1 + j10;
        this.f33910b.put(i10, j10);
        return j10;
    }

    @m1
    public static /* synthetic */ void j() {
    }

    private final boolean k(MotionEvent motionEvent, int i10) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            if (motionEvent.getPointerId(i11) == i10) {
                return true;
            }
        }
        return false;
    }

    private final void l(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.f33911c.get(pointerId, false)) {
                this.f33910b.delete(pointerId);
                this.f33911c.delete(pointerId);
            }
        }
        if (this.f33910b.size() > motionEvent.getPointerCount()) {
            for (int size = this.f33910b.size() - 1; -1 < size; size--) {
                int iKeyAt = this.f33910b.keyAt(size);
                if (!k(motionEvent, iKeyAt)) {
                    this.f33910b.removeAt(size);
                    this.f33911c.delete(iKeyAt);
                }
            }
        }
    }

    private final void m() {
        this.f33916h = false;
        this.f33917i = false;
        this.f33918j = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final s0.a c(@qd.l MotionEvent motionEvent, @qd.m s0.d dVar) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        b(motionEvent);
        if (actionMasked == 3) {
            this.f33910b.clear();
            this.f33911c.clear();
            return null;
        }
        a(motionEvent);
        int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        boolean z10 = actionMasked == 0 || actionMasked == 2 || actionMasked == 5;
        int pointerCount = motionEvent.getPointerCount();
        boolean z11 = false;
        ArrayList arrayList = new ArrayList(pointerCount);
        int i11 = 0;
        while (i11 < pointerCount) {
            long jH = h(motionEvent.getPointerId(i11));
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getY(i11))) & 4294967295L) | (((long) Float.floatToRawIntBits(motionEvent.getX(i11))) << 32);
            boolean z12 = i11 != actionIndex ? true : z11;
            a aVar = (a) this.f33913e.g(jH);
            if (i11 == actionIndex) {
                this.f33913e.p(jH);
            } else {
                if (z10) {
                    i10 = i11;
                    this.f33913e.m(jH, a.a(a.c(motionEvent.getEventTime(), jFloatToRawIntBits, true)));
                }
                int i12 = i10;
                arrayList.add(new s0.f(jH, motionEvent.getEventTime(), jFloatToRawIntBits, z12, motionEvent.getPressure(i12), aVar == null ? a.i(aVar.l()) : motionEvent.getEventTime(), aVar == null ? a.h(aVar.l()) : jFloatToRawIntBits, aVar == null ? a.f(aVar.l()) : false, null));
                i11 = i12 + 1;
                z11 = false;
            }
            i10 = i11;
            int i122 = i10;
            arrayList.add(new s0.f(jH, motionEvent.getEventTime(), jFloatToRawIntBits, z12, motionEvent.getPressure(i122), aVar == null ? a.i(aVar.l()) : motionEvent.getEventTime(), aVar == null ? a.h(aVar.l()) : jFloatToRawIntBits, aVar == null ? a.f(aVar.l()) : false, null));
            i11 = i122 + 1;
            z11 = false;
        }
        l(motionEvent);
        return new s0.a(arrayList, s0.b.c(actionMasked), dVar != null ? dVar.j() : s0.b.e(motionEvent), motionEvent, null);
    }

    @qd.m
    public final h0 e(@qd.l MotionEvent motionEvent, @qd.l u0 u0Var) {
        m mVar;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.f33910b.clear();
            this.f33911c.clear();
            m();
            return null;
        }
        b(motionEvent);
        a(motionEvent);
        boolean z10 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z11 = actionMasked == 8;
        if (z10) {
            this.f33911c.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        this.f33912d.clear();
        if (androidx.compose.ui.l.f34034k && motionEvent.getActionMasked() == 0) {
            boolean z12 = Build.VERSION.SDK_INT >= 34 && (j.a(motionEvent) == 3 || j.a(motionEvent) == 5);
            boolean z13 = motionEvent.getButtonState() == 0 && (motionEvent.isFromSource(8194) || motionEvent.isFromSource(androidx.core.view.h0.f43958p));
            if (z12 || z13) {
                this.f33916h = true;
            }
        }
        if (androidx.compose.ui.l.f34034k && Build.VERSION.SDK_INT >= 34 && j.a(motionEvent) == 3) {
            this.f33917i = true;
            if (motionEvent.getActionMasked() == 0) {
                this.f33918j = o0.g.d((((long) Float.floatToRawIntBits(l.a(motionEvent, 0))) & 4294967295L) | (((long) Float.floatToRawIntBits(k.a(motionEvent, 0))) << 32));
            }
            motionEvent2 = motionEvent;
            mVar = this;
            this.f33912d.add(f(u0Var, motionEvent2, this.f33918j, 0, false));
        } else {
            mVar = this;
            MotionEvent motionEvent3 = motionEvent;
            u0 u0Var2 = u0Var;
            mVar.f33917i = false;
            int pointerCount = motionEvent3.getPointerCount();
            int i10 = 0;
            while (i10 < pointerCount) {
                mVar.f33912d.add(mVar.f(u0Var2, motionEvent3, null, i10, (z10 || i10 == actionIndex || (z11 && motionEvent3.getButtonState() == 0)) ? false : true));
                i10++;
                motionEvent3 = motionEvent3;
                u0Var2 = u0Var2;
            }
            motionEvent2 = motionEvent3;
        }
        if (motionEvent2.getActionMasked() == 1) {
            m();
        }
        l(motionEvent2);
        return new h0(motionEvent2.getEventTime(), mVar.f33912d, motionEvent2);
    }

    public final void g(int i10) {
        this.f33911c.delete(i10);
        this.f33910b.delete(i10);
    }

    @qd.l
    public final SparseLongArray i() {
        return this.f33910b;
    }
}