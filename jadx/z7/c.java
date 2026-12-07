package z7;

import a8.d;
import a8.e;
import a8.f;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import com.lzf.easyfloat.interfaces.g;
import com.lzf.easyfloat.utils.h;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: PermissionUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001c8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010 ¨\u0006\""}, d2 = {"Lz7/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)Z", "Landroid/app/Activity;", "activity", "Lcom/lzf/easyfloat/interfaces/g;", "onPermissionResult", "", "j", "(Landroid/app/Activity;Lcom/lzf/easyfloat/interfaces/g;)V", "e", "g", "f", "i", "h", "d", "Landroid/app/Fragment;", "fragment", "b", "(Landroid/app/Fragment;)V", "c", "k", "", "I", "requestCode", "", "Ljava/lang/String;", "TAG", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f119904b = 199;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final String f119905c = "PermissionUtils--->";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final c f119903a = new c();

    private c() {
    }

    @JvmStatic
    public static final boolean a(@l Context context) {
        Intrinsics.p(context, "context");
        return f119903a.d(context);
    }

    private final void b(Fragment fragment) {
        if (f.f58a.c()) {
            a8.b.a(fragment);
            return;
        }
        try {
            c(fragment);
        } catch (Exception e10) {
            h hVar = h.f92979a;
            String stackTraceString = Log.getStackTraceString(e10);
            Intrinsics.o(stackTraceString, "getStackTraceString(e)");
            hVar.d("PermissionUtils--->", stackTraceString);
        }
    }

    @JvmStatic
    public static final void c(@l Fragment fragment) {
        Intrinsics.p(fragment, "fragment");
        try {
            Field declaredField = Settings.class.getDeclaredField("ACTION_MANAGE_OVERLAY_PERMISSION");
            Intrinsics.o(declaredField, "clazz.getDeclaredField(\"…NAGE_OVERLAY_PERMISSION\")");
            Intent intent = new Intent(declaredField.get(null).toString());
            intent.setData(Uri.parse(Intrinsics.C("package:", fragment.getActivity().getPackageName())));
            fragment.startActivityForResult(intent, 199);
        } catch (Exception e10) {
            h.f92979a.d("PermissionUtils--->", String.valueOf(e10));
        }
    }

    private final boolean d(Context context) {
        if (f.f58a.c()) {
            return a8.b.b(context);
        }
        try {
            Method declaredMethod = Settings.class.getDeclaredMethod("canDrawOverlays", Context.class);
            Intrinsics.o(declaredMethod, "clazz.getDeclaredMethod(…ys\", Context::class.java)");
            Object objInvoke = declaredMethod.invoke(null, context);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Exception e10) {
            Log.getStackTraceString(e10);
            return true;
        }
    }

    private final boolean e(Context context) {
        return a8.a.b(context);
    }

    private final boolean f(Context context) {
        return a8.b.b(context);
    }

    private final boolean g(Context context) {
        return a8.c.b(context);
    }

    private final boolean h(Context context) {
        return d.b(context);
    }

    private final boolean i(Context context) {
        return e.b(context);
    }

    @JvmStatic
    public static final void j(@l Activity activity, @l g onPermissionResult) {
        Intrinsics.p(activity, "activity");
        Intrinsics.p(onPermissionResult, "onPermissionResult");
        b.f119901a.a(activity, onPermissionResult);
    }

    public final void k(@l Fragment fragment) {
        Intrinsics.p(fragment, "fragment");
        b(fragment);
    }
}