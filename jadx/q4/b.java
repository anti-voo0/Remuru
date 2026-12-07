package q4;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.u0;
import androidx.compose.material3.bb;
import coil3.decode.j;
import coil3.size.a;
import coil3.size.f;
import coil3.size.i;
import coil3.util.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RoundedCornersTransformation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0013\b\u0016\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, d2 = {"Lq4/b;", "Lq4/c;", "", "topLeft", "topRight", "bottomLeft", "bottomRight", "<init>", "(FFFF)V", "radius", "(F)V", "Landroid/graphics/Bitmap;", "input", "Lcoil3/size/i;", "size", "Lcoil3/util/t;", "c", "(Landroid/graphics/Bitmap;Lcoil3/size/i;)J", "b", "(Landroid/graphics/Bitmap;Lcoil3/size/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "F", "d", "", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "cacheKey", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundedCornersTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedCornersTransformation.kt\ncoil3/transform/RoundedCornersTransformation\n+ 2 collections.kt\ncoil3/util/CollectionsKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Dimension.kt\ncoil3/size/DimensionKt\n*L\n1#1,118:1\n23#2,3:119\n95#3:122\n43#3,2:123\n45#3:126\n1#4:125\n43#5:127\n43#5:128\n*S KotlinDebug\n*F\n+ 1 RoundedCornersTransformation.kt\ncoil3/transform/RoundedCornersTransformation\n*L\n59#1:119,3\n61#1:122\n62#1:123,2\n62#1:126\n109#1:127\n110#1:128\n*E\n"})
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f118220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f118221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f118222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f118223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final String f118224e;

    public b() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
    }

    private final long c(Bitmap bitmap, i iVar) {
        if (Intrinsics.g(iVar, i.f69563d)) {
            return t.b(bitmap.getWidth(), bitmap.getHeight());
        }
        coil3.size.a aVarA = iVar.a();
        coil3.size.a aVarB = iVar.b();
        if ((aVarA instanceof a.C0700a) && (aVarB instanceof a.C0700a)) {
            return t.b(((a.C0700a) aVarA).h(), ((a.C0700a) aVarB).h());
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        coil3.size.a aVarF = iVar.f();
        int iH = aVarF instanceof a.C0700a ? ((a.C0700a) aVarF).h() : Integer.MIN_VALUE;
        coil3.size.a aVarE = iVar.e();
        double d10 = j.d(width, height, iH, aVarE instanceof a.C0700a ? ((a.C0700a) aVarE).h() : Integer.MIN_VALUE, f.FILL);
        return t.b(MathKt.K0(((double) bitmap.getWidth()) * d10), MathKt.K0(d10 * ((double) bitmap.getHeight())));
    }

    @Override // q4.c
    @l
    public String a() {
        return this.f118224e;
    }

    @Override // q4.c
    @m
    public Object b(@l Bitmap bitmap, @l i iVar, @l Continuation<? super Bitmap> continuation) {
        Paint paint = new Paint(3);
        long jC = c(bitmap, iVar);
        int i10 = (int) (jC >> 32);
        int i11 = (int) (jC & 4294967295L);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, coil3.util.b.d(bitmap));
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
        Matrix matrix = new Matrix();
        float fD = (float) j.d(bitmap.getWidth(), bitmap.getHeight(), i10, i11, f.FILL);
        float f10 = 2;
        matrix.setTranslate((i10 - (bitmap.getWidth() * fD)) / f10, bb.a(fD, bitmap.getHeight(), i11, f10));
        matrix.preScale(fD, fD);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        float f11 = this.f118220a;
        float f12 = this.f118221b;
        float f13 = this.f118223d;
        float f14 = this.f118222c;
        float[] fArr = {f11, f11, f12, f12, f13, f13, f14, f14};
        RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paint);
        return bitmapCreateBitmap;
    }

    public /* synthetic */ b(float f10, float f11, float f12, float f13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11, (i10 & 4) != 0 ? 0.0f : f12, (i10 & 8) != 0 ? 0.0f : f13);
    }

    public b(@u0 float f10, @u0 float f11, @u0 float f12, @u0 float f13) {
        this.f118220a = f10;
        this.f118221b = f11;
        this.f118222c = f12;
        this.f118223d = f13;
        if (f10 >= 0.0f && f11 >= 0.0f && f12 >= 0.0f && f13 >= 0.0f) {
            this.f118224e = ((ClassReference) Reflection.d(b.class)).l() + '-' + f10 + ',' + f11 + ',' + f12 + ',' + f13;
            return;
        }
        throw new IllegalArgumentException("All radii must be >= 0.");
    }

    public b(@u0 float f10) {
        this(f10, f10, f10, f10);
    }
}