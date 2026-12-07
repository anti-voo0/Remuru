package androidx.window.core;

import androidx.annotation.g0;
import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ExtensionsUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/window/core/h;", "", "<init>", "()V", "", "b", "Ljava/lang/String;", "TAG", "", "a", "()I", "safeVendorApiLevel", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final h f64296a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private static final String f64297b = ((ClassReference) Reflection.d(h.class)).V();

    private h() {
    }

    @g0(from = 0)
    public final int a() {
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            d.f64282a.a();
            o oVar = o.LOG;
            return 0;
        } catch (NullPointerException unused2) {
            d.f64282a.a();
            o oVar2 = o.LOG;
            return 0;
        } catch (UnsupportedOperationException unused3) {
            d.f64282a.a();
            o oVar3 = o.LOG;
            return 0;
        }
    }
}