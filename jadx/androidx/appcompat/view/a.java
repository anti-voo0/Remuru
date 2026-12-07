package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: ActionBarPolicy.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1924a;

    private a(Context context) {
        this.f1924a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    public boolean a() {
        return this.f1924a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f1924a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        Configuration configuration = this.f1924a.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600) {
            return 5;
        }
        if (i10 > 960 && i11 > 720) {
            return 5;
        }
        if (i10 > 720 && i11 > 960) {
            return 5;
        }
        if (i10 >= 500) {
            return 4;
        }
        if (i10 > 640 && i11 > 480) {
            return 4;
        }
        if (i10 <= 480 || i11 <= 640) {
            return i10 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public int e() {
        return this.f1924a.getResources().getDimensionPixelSize(a.e.f95722k);
    }

    public int f() {
        TypedArray typedArrayObtainStyledAttributes = this.f1924a.obtainStyledAttributes(null, a.m.f96103a, a.b.f95535f, 0);
        int layoutDimension = typedArrayObtainStyledAttributes.getLayoutDimension(a.m.f96227o, 0);
        Resources resources = this.f1924a.getResources();
        if (!g()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(a.e.f95720j));
        }
        typedArrayObtainStyledAttributes.recycle();
        return layoutDimension;
    }

    public boolean g() {
        return this.f1924a.getResources().getBoolean(a.c.f95648a);
    }

    public boolean h() {
        return true;
    }
}