package f4;

import android.annotation.SuppressLint;
import android.view.Window;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PresentationWindowCompatUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lf4/a;", "", "<init>", "()V", "Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;", "extensionPresentation", "Ljava/lang/reflect/Method;", "b", "(Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;)Ljava/lang/reflect/Method;", "Landroid/view/Window;", "a", "(Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;)Landroid/view/Window;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPresentationWindowCompatUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationWindowCompatUtils.kt\nandroidx/window/area/utils/PresentationWindowCompatUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,42:1\n1310#2,2:43\n*S KotlinDebug\n*F\n+ 1 PresentationWindowCompatUtils.kt\nandroidx/window/area/utils/PresentationWindowCompatUtils\n*L\n37#1:43,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f96726a = new a();

    private a() {
    }

    private final Method b(ExtensionWindowAreaPresentation extensionWindowAreaPresentation) {
        Method[] methods = extensionWindowAreaPresentation.getClass().getMethods();
        Intrinsics.o(methods, "getMethods(...)");
        int length = methods.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                return null;
            }
            Method method = methods[i10];
            if (Intrinsics.g(method != null ? method.getName() : null, "getWindow") && Intrinsics.g(method.getReturnType(), Window.class)) {
                return method;
            }
            i10++;
        }
    }

    @m
    @SuppressLint({"BanUncheckedReflection"})
    public final Window a(@l ExtensionWindowAreaPresentation extensionPresentation) {
        Intrinsics.p(extensionPresentation, "extensionPresentation");
        Method methodB = b(extensionPresentation);
        if (methodB == null) {
            return null;
        }
        return (Window) methodB.invoke(extensionPresentation, null);
    }
}