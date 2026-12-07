package androidx.compose.ui.graphics;

import androidx.compose.runtime.a9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Brush.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/x1;", "", "<init>", "()V", "Lo0/n;", "size", "Landroidx/compose/ui/graphics/a4;", "p", "", "alpha", "", "a", "(JLandroidx/compose/ui/graphics/a4;F)V", "b", "J", "c", "()J", "intrinsicSize", "Landroidx/compose/ui/graphics/f5;", "Landroidx/compose/ui/graphics/l5;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f33459c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33460d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f33461b;

    /* JADX INFO: compiled from: Brush.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u000f\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018JY\u0010\u0019\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001d\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001d\u0010\u0018JY\u0010\u001e\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001e\u0010\u001aJY\u0010!\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b!\u0010\"J;\u0010#\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b#\u0010$JE\u0010%\u001a\u00020\u000e2*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004\"\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\u001f\u001a\u00020\tH\u0007¢\u0006\u0004\b%\u0010&J'\u0010'\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\b\b\u0002\u0010\u001f\u001a\u00020\tH\u0007¢\u0006\u0004\b'\u0010(J'\u0010-\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"Landroidx/compose/ui/graphics/x1$a;", "", "<init>", "()V", "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/h2;", "colorStops", "Lo0/g;", "start", "end", "Landroidx/compose/ui/graphics/q5;", "tileMode", "Landroidx/compose/ui/graphics/x1;", "g", "([Lkotlin/Pair;JJI)Landroidx/compose/ui/graphics/x1;", "", "colors", "f", "(Ljava/util/List;JJI)Landroidx/compose/ui/graphics/x1;", "startX", "endX", "b", "(Ljava/util/List;FFI)Landroidx/compose/ui/graphics/x1;", "c", "([Lkotlin/Pair;FFI)Landroidx/compose/ui/graphics/x1;", "startY", "endY", "r", "s", "center", "radius", "k", "([Lkotlin/Pair;JFI)Landroidx/compose/ui/graphics/x1;", "j", "(Ljava/util/List;JFI)Landroidx/compose/ui/graphics/x1;", "o", "([Lkotlin/Pair;J)Landroidx/compose/ui/graphics/x1;", "n", "(Ljava/util/List;J)Landroidx/compose/ui/graphics/x1;", "dstBrush", "srcBrush", "Landroidx/compose/ui/graphics/n1;", "blendMode", "a", "(Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;I)Landroidx/compose/ui/graphics/x1;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/Brush$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,872:1\n1#2:873\n30#3:874\n30#3:878\n30#3:882\n30#3:886\n30#3:890\n30#3:894\n53#4,3:875\n53#4,3:879\n53#4,3:883\n53#4,3:887\n53#4,3:891\n53#4,3:895\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/Brush$Companion\n*L\n153#1:874\n190#1:878\n191#1:882\n222#1:886\n259#1:890\n260#1:894\n153#1:875,3\n190#1:879,3\n191#1:883,3\n222#1:887,3\n259#1:891,3\n260#1:895,3\n*E\n"})
    public static final class a {
        private a() {
        }

        public static x1 d(a aVar, List list, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                q5.f32866b.getClass();
                i10 = q5.f32867c;
            }
            return aVar.b(list, f10, f11, i10);
        }

        public static x1 e(a aVar, Pair[] pairArr, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                q5.f32866b.getClass();
                i10 = q5.f32867c;
            }
            return aVar.c(pairArr, f10, f11, i10);
        }

        public static x1 h(a aVar, List list, long j10, long j11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                o0.g.f114490b.getClass();
                j10 = o0.g.f114491c;
            }
            long j12 = j10;
            if ((i11 & 4) != 0) {
                o0.g.f114490b.getClass();
                j11 = o0.g.f114492d;
            }
            long j13 = j11;
            if ((i11 & 8) != 0) {
                q5.f32866b.getClass();
                i10 = q5.f32867c;
            }
            return aVar.f(list, j12, j13, i10);
        }

        public static x1 i(a aVar, Pair[] pairArr, long j10, long j11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                o0.g.f114490b.getClass();
                j10 = o0.g.f114491c;
            }
            long j12 = j10;
            if ((i11 & 4) != 0) {
                o0.g.f114490b.getClass();
                j11 = o0.g.f114492d;
            }
            long j13 = j11;
            if ((i11 & 8) != 0) {
                q5.f32866b.getClass();
                i10 = q5.f32867c;
            }
            return aVar.g(pairArr, j12, j13, i10);
        }

        public static x1 l(a aVar, List list, long j10, float f10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                o0.g.f114490b.getClass();
                j10 = o0.g.f114493e;
            }
            long j11 = j10;
            if ((i11 & 4) != 0) {
                f10 = Float.POSITIVE_INFINITY;
            }
            float f11 = f10;
            if ((i11 & 8) != 0) {
                q5.f32866b.getClass();
                i10 = q5.f32867c;
            }
            return aVar.j(list, j11, f11, i10);
        }

        public static x1 m(a aVar, Pair[] pairArr, long j10, float f10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                o0.g.f114490b.getClass();
                j10 = o0.g.f114493e;
            }
            long j11 = j10;
            if ((i11 & 4) != 0) {
                f10 = Float.POSITIVE_INFINITY;
            }
            float f11 = f10;
            if ((i11 & 8) != 0) {
                q5.f32866b.getClass();
                i10 = q5.f32867c;
            }
            return aVar.k(pairArr, j11, f11, i10);
        }

        public static x1 p(a aVar, List list, long j10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                o0.g.f114490b.getClass();
                j10 = o0.g.f114493e;
            }
            return aVar.n(list, j10);
        }

        public static x1 q(a aVar, Pair[] pairArr, long j10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                o0.g.f114490b.getClass();
                j10 = o0.g.f114493e;
            }
            return aVar.o(pairArr, j10);
        }

        public static x1 t(a aVar, List list, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                q5.f32866b.getClass();
                i10 = q5.f32867c;
            }
            return aVar.r(list, f10, f11, i10);
        }

        public static x1 u(a aVar, Pair[] pairArr, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                q5.f32866b.getClass();
                i10 = q5.f32867c;
            }
            return aVar.s(pairArr, f10, f11, i10);
        }

        @a9
        @qd.l
        public final x1 a(@qd.l x1 x1Var, @qd.l x1 x1Var2, int i10) {
            return new x2(y1.f(x1Var), y1.f(x1Var2), i10, null);
        }

        @a9
        @qd.l
        public final x1 b(@qd.l List<h2> list, float f10, float f11, int i10) {
            return f(list, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), i10);
        }

        @a9
        @qd.l
        public final x1 c(@qd.l Pair<Float, h2>[] pairArr, float f10, float f11, int i10) {
            return g((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32), i10);
        }

        @a9
        @qd.l
        public final x1 f(@qd.l List<h2> list, long j10, long j11, int i10) {
            return new u3(list, null, j10, j11, i10, null);
        }

        @a9
        @qd.l
        public final x1 g(@qd.l Pair<Float, h2>[] pairArr, long j10, long j11, int i10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, h2> pair : pairArr) {
                arrayList.add(h2.n(pair.f().M()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, h2> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.e().floatValue()));
            }
            return new u3(arrayList, arrayList2, j10, j11, i10, null);
        }

        @a9
        @qd.l
        public final x1 j(@qd.l List<h2> list, long j10, float f10, int i10) {
            return new u4(list, null, j10, f10, i10, null);
        }

        @a9
        @qd.l
        public final x1 k(@qd.l Pair<Float, h2>[] pairArr, long j10, float f10, int i10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, h2> pair : pairArr) {
                arrayList.add(h2.n(pair.f().M()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, h2> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.e().floatValue()));
            }
            return new u4(arrayList, arrayList2, j10, f10, i10, null);
        }

        @a9
        @qd.l
        public final x1 n(@qd.l List<h2> list, long j10) {
            return new p5(j10, list, null, null);
        }

        @a9
        @qd.l
        public final x1 o(@qd.l Pair<Float, h2>[] pairArr, long j10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair<Float, h2> pair : pairArr) {
                arrayList.add(h2.n(pair.f().M()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair<Float, h2> pair2 : pairArr) {
                arrayList2.add(Float.valueOf(pair2.e().floatValue()));
            }
            return new p5(j10, arrayList, arrayList2, null);
        }

        @a9
        @qd.l
        public final x1 r(@qd.l List<h2> list, float f10, float f11, int i10) {
            return f(list, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), i10);
        }

        @a9
        @qd.l
        public final x1 s(@qd.l Pair<Float, h2>[] pairArr, float f10, float f11, int i10) {
            return g((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32), i10);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ x1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract void a(long j10, @qd.l a4 a4Var, float f10);

    public long c() {
        return this.f33461b;
    }

    private x1() {
        o0.n.f114514b.getClass();
        this.f33461b = o0.n.f114516d;
    }
}