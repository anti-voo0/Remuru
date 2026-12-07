package androidx.camera.core.impl.utils;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.util.Objects;

/* JADX INFO: compiled from: ContextUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: compiled from: ContextUtil.java */
    @x0(30)
    private static class a {
        private a() {
        }

        @o0
        static Context a(@o0 Context context, @q0 String str) {
            return context.createAttributionContext(str);
        }

        @q0
        static String b(@o0 Context context) {
            return context.getAttributionTag();
        }
    }

    /* JADX INFO: compiled from: ContextUtil.java */
    @x0(34)
    private static class b {
        private b() {
        }

        @o0
        static Context a(@o0 Context context, int i10) {
            return context.createDeviceContext(i10);
        }

        static int b(@o0 Context context) {
            return context.getDeviceId();
        }
    }

    private h() {
    }

    @o0
    public static Context a(@o0 Context context) {
        int iB;
        Context applicationContext = context.getApplicationContext();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34 && (iB = b.b(context)) != b.b(applicationContext)) {
            applicationContext = b.a(applicationContext, iB);
        }
        if (i10 >= 30) {
            String strB = a.b(context);
            if (!Objects.equals(strB, a.b(applicationContext))) {
                return a.a(applicationContext, strB);
            }
        }
        return applicationContext;
    }

    @q0
    public static Application b(@o0 Context context) {
        for (Context contextA = a(context); contextA instanceof ContextWrapper; contextA = ((ContextWrapper) contextA).getBaseContext()) {
            if (contextA instanceof Application) {
                return (Application) contextA;
            }
        }
        return null;
    }
}