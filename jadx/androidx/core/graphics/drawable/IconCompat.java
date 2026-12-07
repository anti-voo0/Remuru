package androidx.core.graphics.drawable;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.m1;
import androidx.annotation.v;
import androidx.annotation.x0;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f42918l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f42919m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f42920n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f42921o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f42922p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f42923q = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f42924r = 6;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f42925s = 0.25f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f42926t = 0.6666667f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float f42927u = 0.9166667f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final float f42928v = 0.010416667f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final float f42929w = 0.020833334f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f42930x = 61;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f42931y = 30;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int f42933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Object f42934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public byte[] f42935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public Parcelable f42936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public int f42937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public int f42938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public ColorStateList f42939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f42940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public String f42941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public String f42942j;

    @m1
    static final String A = "obj";

    @m1
    static final String B = "int1";

    @m1
    static final String C = "int2";

    @m1
    static final String D = "tint_list";

    @m1
    static final String E = "tint_mode";

    @m1
    static final String F = "string1";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @m1
    static final String f42932z = "type";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f42917k = "IconCompat";
    static final PorterDuff.Mode G = PorterDuff.Mode.SRC_IN;

    @x0(23)
    static class a {
        private a() {
        }

        static IconCompat a(Context context, Icon icon) {
            int iE = e(icon);
            if (iE == 2) {
                String strD = d(icon);
                try {
                    return IconCompat.w(IconCompat.A(context, strD), strD, c(icon));
                } catch (Resources.NotFoundException unused) {
                    throw new IllegalArgumentException("Icon resource cannot be found");
                }
            }
            if (iE == 4) {
                return IconCompat.s(f(icon));
            }
            if (iE == 6) {
                return IconCompat.p(f(icon));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f42934b = icon;
            return iconCompat;
        }

        static IconCompat b(Object obj) {
            obj.getClass();
            int iE = e(obj);
            if (iE == 2) {
                return IconCompat.w(null, d(obj), c(obj));
            }
            if (iE == 4) {
                return IconCompat.s(f(obj));
            }
            if (iE == 6) {
                return IconCompat.p(f(obj));
            }
            IconCompat iconCompat = new IconCompat(-1);
            iconCompat.f42934b = obj;
            return iconCompat;
        }

        @d0
        @v
        static int c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        }

        static String d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        static int e(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException unused) {
                Objects.toString(obj);
                return -1;
            } catch (NoSuchMethodException unused2) {
                Objects.toString(obj);
                return -1;
            } catch (InvocationTargetException unused3) {
                Objects.toString(obj);
                return -1;
            }
        }

        static Uri f(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        static Drawable g(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        static Icon h(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f42933a) {
                case -1:
                    return (Icon) iconCompat.f42934b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f42934b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.z(), iconCompat.f42937e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f42934b, iconCompat.f42937e, iconCompat.f42938f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f42934b);
                    break;
                case 5:
                    iconCreateWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.f42934b);
                    break;
                case 6:
                    if (Build.VERSION.SDK_INT >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.C());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.C());
                        }
                        InputStream inputStreamD = iconCompat.D(context);
                        if (inputStreamD == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.C());
                        }
                        iconCreateWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(inputStreamD));
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f42939g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f42940h;
            if (mode != IconCompat.G) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    @x0(26)
    static class b {
        private b() {
        }

        static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    @x0(28)
    static class c {
        private c() {
        }

        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    @x0(30)
    static class d {
        private d() {
        }

        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @c1({c1.a.LIBRARY})
    public IconCompat() {
        this.f42933a = -1;
        this.f42935c = null;
        this.f42936d = null;
        this.f42937e = 0;
        this.f42938f = 0;
        this.f42939g = null;
        this.f42940h = G;
        this.f42941i = null;
    }

    static Resources A(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            String.format("Unable to find pkg=%s for icon", str);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Drawable F(Context context) {
        switch (this.f42933a) {
            case 1:
                return new BitmapDrawable(context.getResources(), (Bitmap) this.f42934b);
            case 2:
                String strZ = z();
                if (TextUtils.isEmpty(strZ)) {
                    strZ = context.getPackageName();
                }
                try {
                    return androidx.core.content.res.i.g(A(context, strZ), this.f42937e, context.getTheme());
                } catch (RuntimeException unused) {
                    String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(this.f42937e), this.f42934b);
                }
                break;
            case 3:
                return new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) this.f42934b, this.f42937e, this.f42938f));
            case 4:
                InputStream inputStreamD = D(context);
                if (inputStreamD != null) {
                    return new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamD));
                }
                return null;
            case 5:
                return new BitmapDrawable(context.getResources(), n((Bitmap) this.f42934b, false));
            case 6:
                InputStream inputStreamD2 = D(context);
                if (inputStreamD2 != null) {
                    return new AdaptiveIconDrawable(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamD2)));
                }
                return null;
            default:
                return null;
        }
    }

    private static String L(int i10) {
        switch (i10) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public static IconCompat e(Bundle bundle) {
        int i10 = bundle.getInt("type");
        IconCompat iconCompat = new IconCompat(i10);
        iconCompat.f42937e = bundle.getInt("int1");
        iconCompat.f42938f = bundle.getInt("int2");
        iconCompat.f42942j = bundle.getString("string1");
        if (bundle.containsKey("tint_list")) {
            iconCompat.f42939g = (ColorStateList) bundle.getParcelable("tint_list");
        }
        if (bundle.containsKey("tint_mode")) {
            iconCompat.f42940h = PorterDuff.Mode.valueOf(bundle.getString("tint_mode"));
        }
        switch (i10) {
            case -1:
            case 1:
            case 5:
                iconCompat.f42934b = bundle.getParcelable("obj");
                break;
            case 2:
            case 4:
            case 6:
                iconCompat.f42934b = bundle.getString("obj");
                break;
            case 3:
                iconCompat.f42934b = bundle.getByteArray("obj");
                break;
        }
        return iconCompat;
    }

    @x0(23)
    public static IconCompat k(Context context, Icon icon) {
        icon.getClass();
        return a.a(context, icon);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(23)
    public static IconCompat l(Icon icon) {
        return a.b(icon);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @x0(23)
    public static IconCompat m(Icon icon) {
        if (a.e(icon) == 2 && a.c(icon) == 0) {
            return null;
        }
        return a.b(icon);
    }

    @m1
    static Bitmap n(Bitmap bitmap, boolean z10) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * f42926t);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f10 = iMin;
        float f11 = 0.5f * f10;
        float f12 = f42927u * f11;
        if (z10) {
            float f13 = f42928v * f10;
            paint.setColor(0);
            paint.setShadowLayer(f13, 0.0f, f10 * f42929w, 1023410176);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.setShadowLayer(f13, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f11, f11, f12, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f11, f11, f12, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat o(Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.f42934b = bitmap;
        return iconCompat;
    }

    public static IconCompat p(Uri uri) {
        uri.getClass();
        return q(uri.toString());
    }

    public static IconCompat q(String str) {
        str.getClass();
        IconCompat iconCompat = new IconCompat(6);
        iconCompat.f42934b = str;
        return iconCompat;
    }

    public static IconCompat r(Bitmap bitmap) {
        bitmap.getClass();
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f42934b = bitmap;
        return iconCompat;
    }

    public static IconCompat s(Uri uri) {
        uri.getClass();
        return t(uri.toString());
    }

    public static IconCompat t(String str) {
        str.getClass();
        IconCompat iconCompat = new IconCompat(4);
        iconCompat.f42934b = str;
        return iconCompat;
    }

    public static IconCompat u(byte[] bArr, int i10, int i11) {
        bArr.getClass();
        IconCompat iconCompat = new IconCompat(3);
        iconCompat.f42934b = bArr;
        iconCompat.f42937e = i10;
        iconCompat.f42938f = i11;
        return iconCompat;
    }

    public static IconCompat v(Context context, @v int i10) {
        context.getClass();
        return w(context.getResources(), context.getPackageName(), i10);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static IconCompat w(Resources resources, String str, @v int i10) {
        str.getClass();
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f42937e = i10;
        if (resources != null) {
            try {
                iconCompat.f42934b = resources.getResourceName(i10);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f42934b = str;
        }
        iconCompat.f42942j = str;
        return iconCompat;
    }

    public int B() {
        int i10 = this.f42933a;
        return i10 == -1 ? a.e(this.f42934b) : i10;
    }

    public Uri C() {
        int i10 = this.f42933a;
        if (i10 == -1) {
            return a.f(this.f42934b);
        }
        if (i10 == 4 || i10 == 6) {
            return Uri.parse((String) this.f42934b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public InputStream D(Context context) {
        Uri uriC = C();
        String scheme = uriC.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriC);
            } catch (Exception unused) {
                uriC.toString();
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f42934b));
        } catch (FileNotFoundException unused2) {
            uriC.toString();
            return null;
        }
    }

    public Drawable E(Context context) {
        d(context);
        return K(context).loadDrawable(context);
    }

    public IconCompat G(@androidx.annotation.l int i10) {
        return H(ColorStateList.valueOf(i10));
    }

    public IconCompat H(ColorStateList colorStateList) {
        this.f42939g = colorStateList;
        return this;
    }

    public IconCompat I(PorterDuff.Mode mode) {
        this.f42940h = mode;
        return this;
    }

    @x0(23)
    @Deprecated
    public Icon J() {
        return K(null);
    }

    @x0(23)
    public Icon K(Context context) {
        return a.h(this, context);
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void a() {
        this.f42940h = PorterDuff.Mode.valueOf(this.f42941i);
        switch (this.f42933a) {
            case -1:
                Parcelable parcelable = this.f42936d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f42934b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f42936d;
                if (parcelable2 != null) {
                    this.f42934b = parcelable2;
                    return;
                }
                byte[] bArr = this.f42935c;
                this.f42934b = bArr;
                this.f42933a = 3;
                this.f42937e = 0;
                this.f42938f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f42935c, Charset.forName("UTF-16"));
                this.f42934b = str;
                if (this.f42933a == 2 && this.f42942j == null) {
                    this.f42942j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f42934b = this.f42935c;
                return;
        }
    }

    @Override // androidx.versionedparcelable.CustomVersionedParcelable
    public void b(boolean z10) {
        this.f42941i = this.f42940h.name();
        switch (this.f42933a) {
            case -1:
                if (z10) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f42936d = (Parcelable) this.f42934b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z10) {
                    this.f42936d = (Parcelable) this.f42934b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f42934b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f42935c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f42935c = ((String) this.f42934b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f42935c = (byte[]) this.f42934b;
                return;
            case 4:
            case 6:
                this.f42935c = this.f42934b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void c(Intent intent, Drawable drawable, Context context) {
        Bitmap bitmapCopy;
        d(context);
        int i10 = this.f42933a;
        if (i10 == 1) {
            bitmapCopy = (Bitmap) this.f42934b;
            if (drawable != null) {
                bitmapCopy = bitmapCopy.copy(bitmapCopy.getConfig(), true);
            }
        } else if (i10 == 2) {
            try {
                Context contextCreatePackageContext = context.createPackageContext(z(), 0);
                if (drawable == null) {
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(contextCreatePackageContext, this.f42937e));
                    return;
                }
                Drawable drawable2 = androidx.core.content.e.getDrawable(contextCreatePackageContext, this.f42937e);
                if (drawable2.getIntrinsicWidth() <= 0 || drawable2.getIntrinsicHeight() <= 0) {
                    int launcherLargeIconSize = ((ActivityManager) contextCreatePackageContext.getSystemService("activity")).getLauncherLargeIconSize();
                    bitmapCopy = Bitmap.createBitmap(launcherLargeIconSize, launcherLargeIconSize, Bitmap.Config.ARGB_8888);
                } else {
                    bitmapCopy = Bitmap.createBitmap(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                }
                drawable2.setBounds(0, 0, bitmapCopy.getWidth(), bitmapCopy.getHeight());
                drawable2.draw(new Canvas(bitmapCopy));
            } catch (PackageManager.NameNotFoundException e10) {
                throw new IllegalArgumentException("Can't find package " + this.f42934b, e10);
            }
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException("Icon type not supported for intent shortcuts");
            }
            bitmapCopy = n((Bitmap) this.f42934b, true);
        }
        if (drawable != null) {
            int width = bitmapCopy.getWidth();
            int height = bitmapCopy.getHeight();
            drawable.setBounds(width / 2, height / 2, width, height);
            drawable.draw(new Canvas(bitmapCopy));
        }
        intent.putExtra("android.intent.extra.shortcut.ICON", bitmapCopy);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void d(Context context) {
        Object obj;
        int identifier;
        if (this.f42933a != 2 || (obj = this.f42934b) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(":")) {
            String str2 = str.split(":", -1)[1];
            String str3 = str2.split("/", -1)[0];
            String str4 = str2.split("/", -1)[1];
            String str5 = str.split(":", -1)[0];
            if ("0_resource_name_obfuscated".equals(str4) || this.f42937e == (identifier = A(context, z()).getIdentifier(str4, str3, str5))) {
                return;
            }
            this.f42937e = identifier;
        }
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        switch (this.f42933a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f42934b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f42934b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f42934b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f42934b);
                break;
        }
        bundle.putInt("type", this.f42933a);
        bundle.putInt("int1", this.f42937e);
        bundle.putInt("int2", this.f42938f);
        bundle.putString("string1", this.f42942j);
        ColorStateList colorStateList = this.f42939g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f42940h;
        if (mode != G) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    public String toString() {
        if (this.f42933a == -1) {
            return String.valueOf(this.f42934b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(L(this.f42933a));
        switch (this.f42933a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f42934b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f42934b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f42942j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(y())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f42937e);
                if (this.f42938f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f42938f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f42934b);
                break;
        }
        if (this.f42939g != null) {
            sb2.append(" tint=");
            sb2.append(this.f42939g);
        }
        if (this.f42940h != G) {
            sb2.append(" mode=");
            sb2.append(this.f42940h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public Bitmap x() {
        int i10 = this.f42933a;
        if (i10 == -1) {
            Object obj = this.f42934b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i10 == 1) {
            return (Bitmap) this.f42934b;
        }
        if (i10 == 5) {
            return n((Bitmap) this.f42934b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    @v
    public int y() {
        int i10 = this.f42933a;
        if (i10 == -1) {
            return a.c(this.f42934b);
        }
        if (i10 == 2) {
            return this.f42937e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String z() {
        int i10 = this.f42933a;
        if (i10 == -1) {
            return a.d(this.f42934b);
        }
        if (i10 == 2) {
            String str = this.f42942j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f42934b).split(":", -1)[0] : this.f42942j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    IconCompat(int i10) {
        this.f42935c = null;
        this.f42936d = null;
        this.f42937e = 0;
        this.f42938f = 0;
        this.f42939g = null;
        this.f42940h = G;
        this.f42941i = null;
        this.f42933a = i10;
    }
}