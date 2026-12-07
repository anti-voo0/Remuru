package androidx.compose.ui.graphics;

import android.graphics.Path;
import android.graphics.PathMeasure;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidPathMeasure.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010!\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/graphics/a1;", "Landroidx/compose/ui/graphics/l4;", "Landroid/graphics/PathMeasure;", "internalPathMeasure", "<init>", "(Landroid/graphics/PathMeasure;)V", "", "startDistance", "stopDistance", "Landroidx/compose/ui/graphics/d4;", "destination", "", "startWithMoveTo", "b", "(FFLandroidx/compose/ui/graphics/d4;Z)Z", "path", "forceClosed", "", "d", "(Landroidx/compose/ui/graphics/d4;Z)V", "distance", "Lo0/g;", "e", "(F)J", "a", "Landroid/graphics/PathMeasure;", "", "[F", "positionArray", "c", "tangentArray", "getLength", "()F", "length", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidPathMeasure.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPathMeasure.android.kt\nandroidx/compose/ui/graphics/AndroidPathMeasure\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,81:1\n36#2,5:82\n36#2,5:87\n30#3:92\n30#3:96\n53#4,3:93\n53#4,3:97\n*S KotlinDebug\n*F\n+ 1 AndroidPathMeasure.android.kt\nandroidx/compose/ui/graphics/AndroidPathMeasure\n*L\n42#1:82,5\n48#1:87,5\n60#1:92\n75#1:96\n60#1:93,3\n75#1:97,3\n*E\n"})
public final class a1 implements l4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f32188d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final PathMeasure f32189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private float[] f32190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private float[] f32191c;

    public a1(@qd.l PathMeasure pathMeasure) {
        this.f32189a = pathMeasure;
    }

    @Override // androidx.compose.ui.graphics.l4
    public long a(float f10) {
        if (this.f32190b == null) {
            this.f32190b = new float[2];
        }
        if (this.f32191c == null) {
            this.f32191c = new float[2];
        }
        if (!this.f32189a.getPosTan(f10, this.f32190b, this.f32191c)) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        float[] fArr = this.f32191c;
        Intrinsics.m(fArr);
        float f11 = fArr[0];
        float[] fArr2 = this.f32191c;
        Intrinsics.m(fArr2);
        float f12 = fArr2[1];
        return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.l4
    public boolean b(float f10, float f11, @qd.l d4 d4Var, boolean z10) {
        PathMeasure pathMeasure = this.f32189a;
        if (d4Var instanceof v0) {
            return pathMeasure.getSegment(f10, f11, ((v0) d4Var).Y(), z10);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.l4
    public void d(@qd.m d4 d4Var, boolean z10) {
        Path pathY;
        PathMeasure pathMeasure = this.f32189a;
        if (d4Var == null) {
            pathY = null;
        } else {
            if (!(d4Var instanceof v0)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            pathY = ((v0) d4Var).Y();
        }
        pathMeasure.setPath(pathY, z10);
    }

    @Override // androidx.compose.ui.graphics.l4
    public long e(float f10) {
        if (this.f32190b == null) {
            this.f32190b = new float[2];
        }
        if (this.f32191c == null) {
            this.f32191c = new float[2];
        }
        if (!this.f32189a.getPosTan(f10, this.f32190b, this.f32191c)) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        float[] fArr = this.f32190b;
        Intrinsics.m(fArr);
        float f11 = fArr[0];
        float[] fArr2 = this.f32190b;
        Intrinsics.m(fArr2);
        float f12 = fArr2[1];
        return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.l4
    public float getLength() {
        return this.f32189a.getLength();
    }
}