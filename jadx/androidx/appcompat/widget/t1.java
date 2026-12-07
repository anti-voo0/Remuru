package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.c1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: TintContextWrapper.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class t1 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f3041c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList<WeakReference<t1>> f3042d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f3043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f3044b;

    private t1(@androidx.annotation.o0 Context context) {
        super(context);
        j2.d();
        this.f3043a = new v1(this, context.getResources());
        this.f3044b = null;
    }

    private static boolean a(@androidx.annotation.o0 Context context) {
        if (!(context instanceof t1) && !(context.getResources() instanceof v1) && !(context.getResources() instanceof j2)) {
            j2.d();
        }
        return false;
    }

    public static Context b(@androidx.annotation.o0 Context context) {
        a(context);
        return context;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f3043a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f3043a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f3044b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i10) {
        Resources.Theme theme = this.f3044b;
        if (theme == null) {
            super.setTheme(i10);
        } else {
            theme.applyStyle(i10, true);
        }
    }
}