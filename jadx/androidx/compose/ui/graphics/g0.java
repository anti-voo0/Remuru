package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.ui.graphics.s4;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidCanvas.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001eJ\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001aH\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010\u001eJ\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J7\u00100\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\t2\u0006\u00103\u001a\u0002022\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u000206*\u00020.¢\u0006\u0004\b7\u00108J'\u0010;\u001a\u00020\t2\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b;\u0010<J7\u0010=\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b=\u0010>JG\u0010A\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bA\u0010BJ7\u0010C\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bC\u0010>J'\u0010F\u001a\u00020\t2\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010GJO\u0010L\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u001a2\u0006\u0010H\u001a\u00020\u001a2\u0006\u0010I\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020J2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\t2\u0006\u00103\u001a\u0002022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bN\u0010OJ'\u0010S\u001a\u00020\t2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bS\u0010TJ?\u0010[\u001a\u00020\t2\u0006\u0010Q\u001a\u00020P2\u0006\u0010V\u001a\u00020U2\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020U2\u0006\u0010Z\u001a\u00020W2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b[\u0010\\J-\u0010_\u001a\u00020\t2\u0006\u0010^\u001a\u00020]2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\tH\u0016¢\u0006\u0004\ba\u0010\u0003J\u000f\u0010b\u001a\u00020\tH\u0016¢\u0006\u0004\bb\u0010\u0003J'\u0010c\u001a\u00020\t2\u0006\u0010^\u001a\u00020]2\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bc\u0010dJ'\u0010i\u001a\u00020\t2\u0006\u0010f\u001a\u00020e2\u0006\u0010h\u001a\u00020g2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bi\u0010jR(\u0010r\u001a\u00020k8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010l\u0012\u0004\bq\u0010\u0003\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0018\u0010u\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010t¨\u0006w"}, d2 = {"Landroidx/compose/ui/graphics/g0;", "Landroidx/compose/ui/graphics/z1;", "<init>", "()V", "", "Lo0/g;", "points", "Landroidx/compose/ui/graphics/a4;", "paint", "", "Q", "(Ljava/util/List;Landroidx/compose/ui/graphics/a4;)V", "", "stepBy", "a", "(Ljava/util/List;Landroidx/compose/ui/graphics/a4;I)V", "", "S", "([FLandroidx/compose/ui/graphics/a4;I)V", "R", "I", "x", "Lo0/j;", "bounds", "L", "(Lo0/j;Landroidx/compose/ui/graphics/a4;)V", "", "dx", "dy", "c", "(FF)V", "sx", "sy", "s", "degrees", "F", "(F)V", "H", "Landroidx/compose/ui/graphics/v3;", "matrix", "J", "([F)V", "left", "top", "right", "bottom", "Landroidx/compose/ui/graphics/g2;", "clipOp", "b", "(FFFFI)V", "Landroidx/compose/ui/graphics/d4;", "path", "d", "(Landroidx/compose/ui/graphics/d4;I)V", "Landroid/graphics/Region$Op;", "W", "(I)Landroid/graphics/Region$Op;", "p1", "p2", "D", "(JJLandroidx/compose/ui/graphics/a4;)V", "t", "(FFFFLandroidx/compose/ui/graphics/a4;)V", "radiusX", "radiusY", "P", "(FFFFFFLandroidx/compose/ui/graphics/a4;)V", "u", "center", "radius", "M", "(JFLandroidx/compose/ui/graphics/a4;)V", "startAngle", "sweepAngle", "", "useCenter", "n", "(FFFFFFZLandroidx/compose/ui/graphics/a4;)V", "K", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/l3;", "image", "topLeftOffset", "w", "(Landroidx/compose/ui/graphics/l3;JLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/unit/r;", "srcOffset", "Landroidx/compose/ui/unit/v;", "srcSize", "dstOffset", "dstSize", "h", "(Landroidx/compose/ui/graphics/l3;JJJJLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/s4;", "pointMode", "g", "(ILjava/util/List;Landroidx/compose/ui/graphics/a4;)V", "A", "p", "i", "(I[FLandroidx/compose/ui/graphics/a4;)V", "Landroidx/compose/ui/graphics/w5;", "vertices", "Landroidx/compose/ui/graphics/n1;", "blendMode", "k", "(Landroidx/compose/ui/graphics/w5;ILandroidx/compose/ui/graphics/a4;)V", "Landroid/graphics/Canvas;", "Landroid/graphics/Canvas;", "T", "()Landroid/graphics/Canvas;", "V", "(Landroid/graphics/Canvas;)V", "U", "internalCanvas", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "srcRect", "dstRect", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@PublishedApi
@SourceDebugExtension({"SMAP\nAndroidCanvas.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,368:1\n36#2,5:369\n36#2,5:384\n65#3:374\n69#3:377\n65#3:379\n69#3:382\n65#3:389\n69#3:392\n65#3:406\n69#3:409\n65#3:412\n69#3:415\n60#4:375\n70#4:378\n60#4:380\n70#4:383\n60#4:390\n70#4:393\n85#4:396\n90#4:398\n85#4:400\n90#4:402\n60#4:407\n70#4:410\n60#4:413\n70#4:416\n23#5:376\n23#5:381\n23#5:391\n23#5:394\n23#5:408\n23#5:414\n54#6:395\n59#6:397\n54#6:399\n59#6:401\n35#7,3:403\n39#7:411\n*S KotlinDebug\n*F\n+ 1 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/AndroidCanvas\n*L\n132#1:369,5\n195#1:384,5\n143#1:374\n143#1:377\n168#1:379\n168#1:382\n202#1:389\n203#1:392\n267#1:406\n267#1:409\n289#1:412\n289#1:415\n143#1:375\n143#1:378\n168#1:380\n168#1:383\n202#1:390\n203#1:393\n229#1:396\n230#1:398\n235#1:400\n236#1:402\n267#1:407\n267#1:410\n289#1:413\n289#1:416\n143#1:376\n168#1:381\n202#1:391\n203#1:394\n267#1:408\n289#1:414\n229#1:395\n230#1:397\n235#1:399\n236#1:401\n266#1:403,3\n266#1:411\n*E\n"})
public final class g0 implements z1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f32482d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private Canvas f32483a = h0.f32493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Rect f32484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Rect f32485c;

    private final void Q(List<o0.g> list, a4 a4Var) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            long jB = list.get(i10).B();
            this.f32483a.drawPoint(Float.intBitsToFloat((int) (jB >> 32)), Float.intBitsToFloat((int) (jB & 4294967295L)), u0.h(a4Var));
        }
    }

    private final void R(float[] fArr, a4 a4Var, int i10) {
        if (fArr.length < 4 || fArr.length % 2 != 0) {
            return;
        }
        Paint paintH = u0.h(a4Var);
        int i11 = 0;
        while (i11 < fArr.length - 3) {
            this.f32483a.drawLine(fArr[i11], fArr[i11 + 1], fArr[i11 + 2], fArr[i11 + 3], paintH);
            i11 += i10 * 2;
        }
    }

    private final void S(float[] fArr, a4 a4Var, int i10) {
        if (fArr.length % 2 == 0) {
            Paint paintH = u0.h(a4Var);
            int i11 = 0;
            while (i11 < fArr.length - 1) {
                this.f32483a.drawPoint(fArr[i11], fArr[i11 + 1], paintH);
                i11 += i10;
            }
        }
    }

    @PublishedApi
    public static /* synthetic */ void U() {
    }

    private final void a(List<o0.g> list, a4 a4Var, int i10) {
        if (list.size() >= 2) {
            Paint paintH = u0.h(a4Var);
            int i11 = 0;
            while (i11 < list.size() - 1) {
                long jB = list.get(i11).B();
                long jB2 = list.get(i11 + 1).B();
                this.f32483a.drawLine(Float.intBitsToFloat((int) (jB >> 32)), Float.intBitsToFloat((int) (jB & 4294967295L)), Float.intBitsToFloat((int) (jB2 >> 32)), Float.intBitsToFloat((int) (jB2 & 4294967295L)), paintH);
                i11 += i10;
            }
        }
    }

    @Override // androidx.compose.ui.graphics.z1
    public void A() {
        c2.f32218a.a(this.f32483a, true);
    }

    @Override // androidx.compose.ui.graphics.z1
    public void D(long j10, long j11, @qd.l a4 a4Var) {
        this.f32483a.drawLine(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void F(float f10) {
        this.f32483a.rotate(f10);
    }

    @Override // androidx.compose.ui.graphics.z1
    public void H(float f10, float f11) {
        this.f32483a.skew(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.z1
    public void I() {
        this.f32483a.save();
    }

    @Override // androidx.compose.ui.graphics.z1
    public void J(@qd.l float[] fArr) {
        if (w3.b(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        s0.a(matrix, fArr);
        this.f32483a.concat(matrix);
    }

    @Override // androidx.compose.ui.graphics.z1
    public void K(@qd.l d4 d4Var, @qd.l a4 a4Var) {
        Canvas canvas = this.f32483a;
        if (!(d4Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((v0) d4Var).Y(), u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void L(@qd.l o0.j jVar, @qd.l a4 a4Var) {
        this.f32483a.saveLayer(jVar.t(), jVar.B(), jVar.x(), jVar.j(), u0.h(a4Var), 31);
    }

    @Override // androidx.compose.ui.graphics.z1
    public void M(long j10, float f10, @qd.l a4 a4Var) {
        this.f32483a.drawCircle(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f10, u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void P(float f10, float f11, float f12, float f13, float f14, float f15, @qd.l a4 a4Var) {
        this.f32483a.drawRoundRect(f10, f11, f12, f13, f14, f15, u0.h(a4Var));
    }

    @qd.l
    public final Canvas T() {
        return this.f32483a;
    }

    public final void V(@qd.l Canvas canvas) {
        this.f32483a = canvas;
    }

    @qd.l
    public final Region.Op W(int i10) {
        g2.f32486b.getClass();
        return i10 == g2.f32487c ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }

    @Override // androidx.compose.ui.graphics.z1
    public void b(float f10, float f11, float f12, float f13, int i10) {
        this.f32483a.clipRect(f10, f11, f12, f13, W(i10));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void c(float f10, float f11) {
        this.f32483a.translate(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.z1
    public void d(@qd.l d4 d4Var, int i10) {
        Canvas canvas = this.f32483a;
        if (!(d4Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((v0) d4Var).Y(), W(i10));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void g(int i10, @qd.l List<o0.g> list, @qd.l a4 a4Var) {
        s4.a aVar = s4.f32897b;
        aVar.getClass();
        if (i10 == s4.f32899d) {
            a(list, a4Var, 2);
            return;
        }
        aVar.getClass();
        if (i10 == s4.f32900e) {
            a(list, a4Var, 1);
            return;
        }
        aVar.getClass();
        if (i10 == s4.f32898c) {
            Q(list, a4Var);
        }
    }

    @Override // androidx.compose.ui.graphics.z1
    public void h(@qd.l l3 l3Var, long j10, long j11, long j12, long j13, @qd.l a4 a4Var) {
        if (this.f32484b == null) {
            this.f32484b = new Rect();
            this.f32485c = new Rect();
        }
        Canvas canvas = this.f32483a;
        Bitmap bitmapB = r0.b(l3Var);
        Rect rect = this.f32484b;
        Intrinsics.m(rect);
        int i10 = (int) (j10 >> 32);
        rect.left = i10;
        int i11 = (int) (j10 & 4294967295L);
        rect.top = i11;
        rect.right = i10 + ((int) (j11 >> 32));
        rect.bottom = i11 + ((int) (j11 & 4294967295L));
        Unit unit = Unit.f107790a;
        Rect rect2 = this.f32485c;
        Intrinsics.m(rect2);
        int i12 = (int) (j12 >> 32);
        rect2.left = i12;
        int i13 = (int) (j12 & 4294967295L);
        rect2.top = i13;
        rect2.right = i12 + ((int) (j13 >> 32));
        rect2.bottom = i13 + ((int) (j13 & 4294967295L));
        canvas.drawBitmap(bitmapB, rect, rect2, u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void i(int i10, @qd.l float[] fArr, @qd.l a4 a4Var) {
        if (fArr.length % 2 != 0) {
            throw new IllegalArgumentException("points must have an even number of values");
        }
        s4.a aVar = s4.f32897b;
        aVar.getClass();
        if (i10 == s4.f32899d) {
            R(fArr, a4Var, 2);
            return;
        }
        aVar.getClass();
        if (i10 == s4.f32900e) {
            R(fArr, a4Var, 1);
            return;
        }
        aVar.getClass();
        if (i10 == s4.f32898c) {
            S(fArr, a4Var, 2);
        }
    }

    @Override // androidx.compose.ui.graphics.z1
    public void k(@qd.l w5 w5Var, int i10, @qd.l a4 a4Var) {
        this.f32483a.drawVertices(k1.a(w5Var.g()), w5Var.e().length, w5Var.e(), 0, w5Var.f(), 0, w5Var.c(), 0, w5Var.d(), 0, w5Var.d().length, u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void n(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, @qd.l a4 a4Var) {
        this.f32483a.drawArc(f10, f11, f12, f13, f14, f15, z10, u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void p() {
        c2.f32218a.a(this.f32483a, false);
    }

    @Override // androidx.compose.ui.graphics.z1
    public void s(float f10, float f11) {
        this.f32483a.scale(f10, f11);
    }

    @Override // androidx.compose.ui.graphics.z1
    public void t(float f10, float f11, float f12, float f13, @qd.l a4 a4Var) {
        this.f32483a.drawRect(f10, f11, f12, f13, u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void u(float f10, float f11, float f12, float f13, @qd.l a4 a4Var) {
        this.f32483a.drawOval(f10, f11, f12, f13, u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void w(@qd.l l3 l3Var, long j10, @qd.l a4 a4Var) {
        this.f32483a.drawBitmap(r0.b(l3Var), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), u0.h(a4Var));
    }

    @Override // androidx.compose.ui.graphics.z1
    public void x() {
        this.f32483a.restore();
    }
}