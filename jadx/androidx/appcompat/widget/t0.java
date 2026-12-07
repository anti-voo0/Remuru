package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.c1;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: DrawableUtils.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f3032a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f3033b = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f3034c = new Rect();

    /* JADX INFO: compiled from: DrawableUtils.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final boolean f3035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Method f3036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Field f3037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Field f3038d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Field f3039e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Field f3040f;

        /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z10;
            Class<?> cls;
            try {
                cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
            } catch (ClassNotFoundException unused) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused2) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused3) {
                method = null;
                field = null;
            }
            try {
                field = cls.getField("left");
                try {
                    field2 = cls.getField("top");
                    try {
                        field3 = cls.getField("right");
                        try {
                            field4 = cls.getField("bottom");
                            z10 = true;
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused4) {
                            field4 = null;
                            z10 = false;
                        }
                    } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused5) {
                        field3 = null;
                    }
                } catch (ClassNotFoundException unused6) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                    }
                } catch (NoSuchFieldException unused7) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                    }
                } catch (NoSuchMethodException unused8) {
                    field2 = null;
                    field3 = field2;
                    field4 = null;
                    z10 = false;
                    if (z10) {
                    }
                }
            } catch (ClassNotFoundException unused9) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z10 = false;
                if (z10) {
                }
            } catch (NoSuchFieldException unused10) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z10 = false;
                if (z10) {
                }
            } catch (NoSuchMethodException unused11) {
                field = null;
                field2 = field;
                field3 = field2;
                field4 = null;
                z10 = false;
                if (z10) {
                }
            }
            if (z10) {
                f3036b = method;
                f3037c = field;
                f3038d = field2;
                f3039e = field3;
                f3040f = field4;
                f3035a = true;
                return;
            }
            f3036b = null;
            f3037c = null;
            f3038d = null;
            f3039e = null;
            f3040f = null;
            f3035a = false;
        }

        private a() {
        }

        @androidx.annotation.o0
        static Rect a(@androidx.annotation.o0 Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f3035a) {
                try {
                    Object objInvoke = f3036b.invoke(drawable, null);
                    if (objInvoke != null) {
                        return new Rect(f3037c.getInt(objInvoke), f3038d.getInt(objInvoke), f3039e.getInt(objInvoke), f3040f.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return t0.f3034c;
        }
    }

    /* JADX INFO: compiled from: DrawableUtils.java */
    @androidx.annotation.x0(29)
    static class b {
        private b() {
        }

        @androidx.annotation.u
        static Insets a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    private t0() {
    }

    @Deprecated
    public static boolean a(@androidx.annotation.o0 Drawable drawable) {
        return true;
    }

    static void b(@androidx.annotation.o0 Drawable drawable) {
        String name = drawable.getClass().getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || i10 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        c(drawable);
    }

    private static void c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f3032a);
        } else {
            drawable.setState(f3033b);
        }
        drawable.setState(state);
    }

    @androidx.annotation.o0
    public static Rect d(@androidx.annotation.o0 Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return a.a(androidx.core.graphics.drawable.c.q(drawable));
        }
        Insets insetsA = b.a(drawable);
        return new Rect(insetsA.left, insetsA.top, insetsA.right, insetsA.bottom);
    }

    public static PorterDuff.Mode e(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}