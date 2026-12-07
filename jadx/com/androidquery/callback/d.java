package com.androidquery.callback;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.media.ExifInterface;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.androidquery.util.g;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: BitmapAjaxCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends a<Bitmap, d> {
    private static int L2 = 20;
    private static int M2 = 20;
    private static int N2 = 2500;
    private static int O2 = 160000;
    private static int P2 = 1000000;
    private static boolean Q2 = false;
    private static Map<String, Bitmap> R2 = null;
    private static Map<String, Bitmap> S2 = null;
    private static Map<String, Bitmap> T2 = null;
    private static HashMap<String, WeakHashMap<ImageView, d>> U2 = new HashMap<>();
    private static Bitmap V2 = null;
    private static Bitmap W2 = null;
    private static final int X2 = 300;
    private int A2;
    private File B2;
    private Bitmap C2;
    private int D2;
    private Bitmap E2;
    private float F2;
    private int G2;
    private boolean H2 = true;
    private float I2 = Float.MAX_VALUE;
    private boolean J2;
    private boolean K2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private WeakReference<ImageView> f72831y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private int f72832z2;

    static {
        Bitmap.Config config = Bitmap.Config.ALPHA_8;
        V2 = Bitmap.createBitmap(1, 1, config);
        W2 = Bitmap.createBitmap(1, 1, config);
    }

    public d() {
        b1(Bitmap.class).q0(true).D(true).d1("");
    }

    private static Bitmap C1(View view, Bitmap bitmap, int i10) {
        if (bitmap != null && bitmap.getWidth() == 1 && bitmap.getHeight() == 1 && bitmap != V2) {
            bitmap = null;
        }
        if (bitmap != null) {
            view.setVisibility(0);
            return bitmap;
        }
        if (i10 == -2) {
            view.setVisibility(8);
            return bitmap;
        }
        if (i10 == -1) {
            view.setVisibility(4);
        }
        return bitmap;
    }

    private static Map<String, Bitmap> D1() {
        if (S2 == null) {
            S2 = Collections.synchronizedMap(new com.androidquery.util.b(M2, O2, P2));
        }
        return S2;
    }

    public static Bitmap E1() {
        return V2;
    }

    private Bitmap F1() {
        ImageView imageView = this.f72831y2.get();
        if (imageView == null) {
            return null;
        }
        String string = Integer.toString(this.A2);
        Bitmap bitmapR0 = r0(string);
        if (bitmapR0 != null) {
            return bitmapR0;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(imageView.getResources(), this.A2);
        if (bitmapDecodeResource != null) {
            s0(string, bitmapDecodeResource);
        }
        return bitmapDecodeResource;
    }

    private static Map<String, Bitmap> G1() {
        if (T2 == null) {
            T2 = Collections.synchronizedMap(new com.androidquery.util.b(100, O2, 250000));
        }
        return T2;
    }

    private static String H1(String str, int i10, int i11) {
        if (i10 > 0) {
            str = str + "#" + i10;
        }
        if (i11 <= 0) {
            return str;
        }
        return str + "#" + i11;
    }

    public static Bitmap I1(Context context, int i10) {
        String string = Integer.toString(i10);
        Bitmap bitmapT1 = T1(string, 0, 0);
        if (bitmapT1 != null) {
            return bitmapT1;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i10);
        if (bitmapDecodeResource != null) {
            U1(string, 0, 0, bitmapDecodeResource, false);
        }
        return bitmapDecodeResource;
    }

    public static Bitmap J1(String str, int i10) {
        return T1(str, i10, 0);
    }

    public static Bitmap K1(String str, byte[] bArr, int i10, boolean z10, int i11) {
        return L1(str, bArr, i10, z10, i11, false);
    }

    public static Bitmap L1(String str, byte[] bArr, int i10, boolean z10, int i11, boolean z11) {
        BitmapFactory.Options options;
        Bitmap bitmapW1 = null;
        if (str == null && bArr == null) {
            return null;
        }
        if (i10 > 0) {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = true;
            w1(str, bArr, options2, z11);
            int iMax = options2.outWidth;
            if (!z10) {
                iMax = Math.max(iMax, options2.outHeight);
            }
            int iC2 = c2(iMax, i10);
            options = new BitmapFactory.Options();
            options.inSampleSize = iC2;
        } else {
            options = null;
        }
        try {
            bitmapW1 = w1(str, bArr, options, z11);
        } catch (OutOfMemoryError e10) {
            u1();
            com.androidquery.util.a.R(e10);
        }
        return i11 > 0 ? N1(bitmapW1, i11) : bitmapW1;
    }

    private static Matrix M1(int i10) {
        Matrix matrix = new Matrix();
        switch (i10) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
        }
        return matrix;
    }

    private static Bitmap N1(Bitmap bitmap, int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        float f10 = i10;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f10, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    private static Map<String, Bitmap> O1() {
        if (R2 == null) {
            R2 = Collections.synchronizedMap(new com.androidquery.util.b(L2, N2, 250000));
        }
        return R2;
    }

    public static boolean Q1(String str) {
        return D1().containsKey(str) || O1().containsKey(str) || G1().containsKey(str);
    }

    private static Drawable R1(ImageView imageView, Bitmap bitmap, float f10, float f11) {
        return f10 > 0.0f ? new g(imageView.getResources(), bitmap, imageView, f10, f11) : new BitmapDrawable(imageView.getResources(), bitmap);
    }

    private static Bitmap T1(String str, int i10, int i11) {
        String strH1 = H1(str, i10, i11);
        Bitmap bitmap = D1().get(strH1);
        if (bitmap == null) {
            bitmap = O1().get(strH1);
        }
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmap2 = G1().get(strH1);
        if (bitmap2 == null || a.U() != 200) {
            return bitmap2;
        }
        T2 = null;
        return null;
    }

    private static void U1(String str, int i10, int i11, Bitmap bitmap, boolean z10) {
        if (bitmap == null) {
            return;
        }
        Map<String, Bitmap> mapG1 = z10 ? G1() : bitmap.getHeight() * bitmap.getWidth() <= N2 ? O1() : D1();
        if (i10 <= 0 && i11 <= 0) {
            mapG1.put(str, bitmap);
            return;
        }
        mapG1.put(H1(str, i10, i11), bitmap);
        if (mapG1.containsKey(str)) {
            return;
        }
        mapG1.put(str, null);
    }

    private void X1(String str, ImageView imageView) {
        if (str.equals(imageView.getTag(com.androidquery.util.d.f72922v)) && this.E2 == null) {
            return;
        }
        imageView.setTag(com.androidquery.util.d.f72922v, str);
        if (this.E2 == null || k(imageView.getContext())) {
            imageView.setImageDrawable(null);
        } else {
            d2(str, imageView, this.E2, true);
        }
    }

    private static Bitmap Z1(String str, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int attributeInt = 1;
        try {
            attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
        } catch (Exception e10) {
            com.androidquery.util.a.k(e10);
        }
        if (attributeInt <= 0) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), M1(attributeInt), true);
        com.androidquery.util.a.j("before", bitmap.getWidth() + ":" + bitmap.getHeight());
        com.androidquery.util.a.j("after", bitmapCreateBitmap.getWidth() + ":" + bitmapCreateBitmap.getHeight());
        if (bitmap != bitmapCreateBitmap) {
            bitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    private static int c2(int i10, int i11) {
        int i12 = 1;
        for (int i13 = 0; i13 < 10 && i10 >= i11 * 2; i13++) {
            i10 /= 2;
            i12 *= 2;
        }
        return i12;
    }

    private void d2(String str, ImageView imageView, Bitmap bitmap, boolean z10) {
        if (bitmap == null) {
            imageView.setImageDrawable(null);
            return;
        }
        if (z10) {
            imageView.setImageDrawable(R1(imageView, bitmap, this.F2, this.I2));
            return;
        }
        c cVar = this.f72792q;
        if (cVar != null) {
            e2(imageView, bitmap, this.E2, this.A2, this.D2, this.F2, this.I2, cVar.z());
        }
    }

    private static void e2(ImageView imageView, Bitmap bitmap, Bitmap bitmap2, int i10, int i11, float f10, float f11, int i12) {
        Animation animationLoadAnimation;
        Bitmap bitmapC1 = C1(imageView, bitmap, i10);
        if (bitmapC1 == null) {
            imageView.setImageBitmap(null);
            return;
        }
        Drawable drawableR1 = R1(imageView, bitmapC1, f10, f11);
        if (!y1(i11, i12)) {
            animationLoadAnimation = i11 > 0 ? AnimationUtils.loadAnimation(imageView.getContext(), i11) : null;
        } else if (bitmap2 == null) {
            animationLoadAnimation = new AlphaAnimation(0.0f, 1.0f);
            animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
            animationLoadAnimation.setDuration(300L);
        } else {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{R1(imageView, bitmap2, f10, f11), drawableR1});
            transitionDrawable.setCrossFadeEnabled(true);
            transitionDrawable.startTransition(300);
            drawableR1 = transitionDrawable;
        }
        imageView.setImageDrawable(drawableR1);
        if (animationLoadAnimation == null) {
            imageView.setAnimation(null);
        } else {
            animationLoadAnimation.setStartTime(AnimationUtils.currentAnimationTimeMillis());
            imageView.startAnimation(animationLoadAnimation);
        }
    }

    public static void f2(int i10) {
        M2 = i10;
        u1();
    }

    public static void g2(boolean z10) {
        Q2 = z10;
    }

    public static void h2(int i10) {
        L2 = i10;
        u1();
    }

    public static void i2(int i10) {
        P2 = i10;
        u1();
    }

    public static void j2(int i10) {
        O2 = i10;
        u1();
    }

    private void k1(String str, ImageView imageView) {
        WeakHashMap<ImageView, d> weakHashMap = U2.get(str);
        if (weakHashMap != null) {
            weakHashMap.put(imageView, this);
        } else {
            if (!U2.containsKey(str)) {
                U2.put(str, null);
                return;
            }
            WeakHashMap<ImageView, d> weakHashMap2 = new WeakHashMap<>();
            weakHashMap2.put(imageView, this);
            U2.put(str, weakHashMap2);
        }
    }

    public static void k2(int i10) {
        N2 = i10;
        u1();
    }

    public static void n1(Activity activity, Context context, ImageView imageView, String str, Object obj, com.androidquery.auth.a aVar, e eVar, HttpHost httpHost, String str2) {
        o1(activity, context, imageView, str, eVar.f72833a, eVar.f72834b, eVar.f72837e, eVar.f72838f, eVar.f72835c, eVar.f72839g, eVar.f72840h, eVar.f72842j, obj, aVar, eVar.f72836d, eVar.f72841i, httpHost, str2);
    }

    public static void o1(Activity activity, Context context, ImageView imageView, String str, boolean z10, boolean z11, int i10, int i11, Bitmap bitmap, int i12, float f10, float f11, Object obj, com.androidquery.auth.a aVar, int i13, int i14, HttpHost httpHost, String str2) {
        Bitmap bitmapT1 = z10 ? T1(str, i10, i14) : null;
        if (bitmapT1 != null) {
            imageView.setTag(com.androidquery.util.d.f72922v, str);
            com.androidquery.util.c.R(obj, str, false);
            e2(imageView, bitmapT1, bitmap, i11, i12, f10, f11, 4);
            return;
        }
        d dVar = new d();
        dVar.d1(str);
        dVar.P1(imageView);
        dVar.f72794s = z10;
        dVar.f72793r = z11;
        dVar.m2(i10);
        dVar.z1(i11);
        dVar.W1(bitmap);
        dVar.m1(i12);
        dVar.Y1(f10);
        dVar.l1(f11);
        dVar.H0(obj);
        dVar.h(aVar);
        dVar.E0(i13);
        dVar.b2(i14).y0(str2);
        if (httpHost != null) {
            dVar.I0(httpHost.getHostName(), httpHost.getPort());
        }
        if (activity != null) {
            dVar.e(activity);
        } else {
            dVar.f(context);
        }
    }

    private Bitmap q1(String str, byte[] bArr) {
        return L1(str, bArr, this.f72832z2, this.H2, this.G2, this.K2);
    }

    private void t1(d dVar, String str, ImageView imageView, Bitmap bitmap, c cVar) {
        if (imageView == null || dVar == null) {
            return;
        }
        if (str.equals(imageView.getTag(com.androidquery.util.d.f72922v))) {
            dVar.s1(str, imageView, bitmap, cVar);
        }
        dVar.U0(false);
    }

    public static void u1() {
        S2 = null;
        R2 = null;
        T2 = null;
    }

    protected static void v1() {
        U2.clear();
    }

    private static Bitmap w1(String str, byte[] bArr, BitmapFactory.Options options, boolean z10) {
        Bitmap bitmapX1 = str != null ? x1(str, options, z10) : bArr != null ? BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options) : null;
        if (bitmapX1 == null && options != null && !options.inJustDecodeBounds) {
            com.androidquery.util.a.j("decode image failed", str);
        }
        return bitmapX1;
    }

    private static Bitmap x1(String str, BitmapFactory.Options options, boolean z10) throws Throwable {
        Bitmap bitmap;
        FileInputStream fileInputStream;
        if (options == null) {
            options = new BitmapFactory.Options();
        }
        options.inInputShareable = true;
        options.inPurgeable = true;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (IOException e10) {
                e = e10;
                bitmap = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileInputStream.getFD(), null, options);
            if (bitmapDecodeFileDescriptor != null && z10) {
                bitmapDecodeFileDescriptor = Z1(str, bitmapDecodeFileDescriptor);
            }
            com.androidquery.util.a.f(fileInputStream);
            return bitmapDecodeFileDescriptor;
        } catch (IOException e11) {
            e = e11;
            bitmap = null;
            fileInputStream2 = fileInputStream;
            com.androidquery.util.a.R(e);
            com.androidquery.util.a.f(fileInputStream2);
            return bitmap;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            com.androidquery.util.a.f(fileInputStream2);
            throw th;
        }
    }

    private static boolean y1(int i10, int i11) {
        if (i10 != -3) {
            if (i10 != -2) {
                return i10 == -1;
            }
        } else if (i11 == 3) {
            return true;
        }
        return i11 == 1;
    }

    public d A1(File file) {
        this.B2 = file;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.androidquery.callback.a
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public Bitmap E(String str, File file, c cVar) {
        return q1(file.getAbsolutePath(), null);
    }

    public d P1(ImageView imageView) {
        this.f72831y2 = new WeakReference<>(imageView);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.androidquery.callback.a
    /* JADX INFO: renamed from: S1, reason: merged with bridge method [inline-methods] */
    public Bitmap r0(String str) {
        Bitmap bitmap = this.C2;
        if (bitmap != null) {
            return bitmap;
        }
        if (this.f72794s) {
            return T1(str, this.f72832z2, this.G2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.androidquery.callback.a
    /* JADX INFO: renamed from: V1, reason: merged with bridge method [inline-methods] */
    public void s0(String str, Bitmap bitmap) {
        U1(str, this.f72832z2, this.G2, bitmap, this.J2);
    }

    public d W1(Bitmap bitmap) {
        this.E2 = bitmap;
        return this;
    }

    public d Y1(float f10) {
        this.F2 = f10;
        return this;
    }

    public d a2(boolean z10) {
        this.K2 = z10;
        return this;
    }

    public d b2(int i10) {
        this.G2 = i10;
        return this;
    }

    @Override // com.androidquery.callback.a
    protected File c(File file, String str) {
        File file2 = this.B2;
        return (file2 == null || !file2.exists()) ? super.c(file, str) : this.B2;
    }

    @Override // com.androidquery.callback.a
    public void f(Context context) {
        String strC0 = c0();
        ImageView imageView = this.f72831y2.get();
        if (strC0 == null) {
            U0(false);
            imageView.setImageDrawable(null);
            return;
        }
        Bitmap bitmapR0 = r0(strC0);
        if (bitmapR0 != null) {
            imageView.setTag(com.androidquery.util.d.f72922v, strC0);
            c cVar = new c();
            cVar.I(4);
            cVar.g();
            this.f72792q = cVar;
            m(strC0, bitmapR0, cVar);
            return;
        }
        X1(strC0, imageView);
        if (U2.containsKey(strC0)) {
            U0(true);
            k1(strC0, imageView);
        } else {
            k1(strC0, imageView);
            super.f(imageView.getContext());
        }
    }

    public d l1(float f10) {
        this.I2 = f10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.androidquery.callback.a
    /* JADX INFO: renamed from: l2, reason: merged with bridge method [inline-methods] */
    public void V0(String str, Bitmap bitmap, c cVar) {
        U2.remove(str);
    }

    public d m1(int i10) {
        this.D2 = i10;
        return this;
    }

    public d m2(int i10) {
        this.f72832z2 = i10;
        return this;
    }

    @Override // com.androidquery.callback.a
    /* JADX INFO: renamed from: n2, reason: merged with bridge method [inline-methods] */
    public Bitmap Z0(String str, byte[] bArr, c cVar) {
        File fileR = cVar.r();
        Bitmap bitmapQ1 = q1(fileR != null ? fileR.getAbsolutePath() : null, bArr);
        if (bitmapQ1 == null) {
            int i10 = this.A2;
            if (i10 > 0) {
                bitmapQ1 = F1();
            } else if (i10 == -2 || i10 == -1) {
                bitmapQ1 = W2;
            } else if (i10 == -3) {
                bitmapQ1 = this.E2;
            }
            if (cVar.l() != 200) {
                this.J2 = true;
            }
        }
        return bitmapQ1;
    }

    @Override // com.androidquery.callback.a
    protected boolean o0() {
        return !Q2;
    }

    public d p1(Bitmap bitmap) {
        this.C2 = bitmap;
        return this;
    }

    @Override // com.androidquery.callback.a
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public final void m(String str, Bitmap bitmap, c cVar) {
        String str2;
        Bitmap bitmap2;
        c cVar2;
        ImageView imageView = this.f72831y2.get();
        WeakHashMap<ImageView, d> weakHashMapRemove = U2.remove(str);
        if (weakHashMapRemove == null || !weakHashMapRemove.containsKey(imageView)) {
            str2 = str;
            bitmap2 = bitmap;
            cVar2 = cVar;
            t1(this, str2, imageView, bitmap2, cVar2);
        } else {
            str2 = str;
            bitmap2 = bitmap;
            cVar2 = cVar;
        }
        if (weakHashMapRemove != null) {
            for (ImageView imageView2 : weakHashMapRemove.keySet()) {
                d dVar = weakHashMapRemove.get(imageView2);
                dVar.f72792q = cVar2;
                Bitmap bitmap3 = bitmap2;
                c cVar3 = cVar2;
                t1(dVar, str2, imageView2, bitmap3, cVar3);
                bitmap2 = bitmap3;
                cVar2 = cVar3;
            }
        }
    }

    protected void s1(String str, ImageView imageView, Bitmap bitmap, c cVar) {
        d2(str, imageView, bitmap, false);
    }

    public d z1(int i10) {
        this.A2 = i10;
        return this;
    }
}