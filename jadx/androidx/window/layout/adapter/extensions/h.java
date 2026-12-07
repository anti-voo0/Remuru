package androidx.window.layout.adapter.extensions;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.layout.DisplayFoldFeature;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.SupportedWindowFeatures;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.a0;
import androidx.window.layout.c;
import androidx.window.layout.d;
import androidx.window.layout.v;
import androidx.window.layout.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ExtensionsWindowLayoutInfoAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/window/layout/adapter/extensions/h;", "", "<init>", "()V", "Landroidx/window/layout/w;", "windowMetrics", "Landroidx/window/core/c;", "bounds", "", "e", "(Landroidx/window/layout/w;Landroidx/window/core/c;)Z", "Landroidx/window/extensions/layout/FoldingFeature;", "oemFeature", "Landroidx/window/layout/c;", "a", "(Landroidx/window/layout/w;Landroidx/window/extensions/layout/FoldingFeature;)Landroidx/window/layout/c;", "Landroid/content/Context;", "context", "Landroidx/window/extensions/layout/WindowLayoutInfo;", "info", "Landroidx/window/layout/v;", "b", "(Landroid/content/Context;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/v;", "c", "(Landroidx/window/layout/w;Landroidx/window/extensions/layout/WindowLayoutInfo;)Landroidx/window/layout/v;", "Landroidx/window/extensions/layout/SupportedWindowFeatures;", "features", "", "Landroidx/window/layout/m;", "d", "(Landroidx/window/extensions/layout/SupportedWindowFeatures;)Ljava/util/List;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensionsWindowLayoutInfoAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionsWindowLayoutInfoAdapter.kt\nandroidx/window/layout/adapter/extensions/ExtensionsWindowLayoutInfoAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1611#2,9:138\n1863#2:147\n1864#2:149\n1620#2:150\n1755#2,3:151\n1#3:148\n*S KotlinDebug\n*F\n+ 1 ExtensionsWindowLayoutInfoAdapter.kt\nandroidx/window/layout/adapter/extensions/ExtensionsWindowLayoutInfoAdapter\n*L\n87#1:138,9\n87#1:147\n87#1:149\n87#1:150\n98#1:151,3\n87#1:148\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final h f64738a = new h();

    private h() {
    }

    private final boolean e(w wVar, androidx.window.core.c cVar) {
        Rect rectA = wVar.a();
        if (cVar.i()) {
            return false;
        }
        if (cVar.g() != rectA.width() && cVar.c() != rectA.height()) {
            return false;
        }
        if (cVar.g() >= rectA.width() || cVar.c() >= rectA.height()) {
            return (cVar.g() == rectA.width() && cVar.c() == rectA.height()) ? false : true;
        }
        return false;
    }

    @m
    public final androidx.window.layout.c a(@l w windowMetrics, @l FoldingFeature oemFeature) {
        d.b bVar;
        c.C0638c c0638c;
        Intrinsics.p(windowMetrics, "windowMetrics");
        Intrinsics.p(oemFeature, "oemFeature");
        int type = oemFeature.getType();
        if (type == 1) {
            d.b.f64797b.getClass();
            bVar = d.b.f64798c;
        } else {
            if (type != 2) {
                return null;
            }
            d.b.f64797b.getClass();
            bVar = d.b.f64799d;
        }
        int state = oemFeature.getState();
        if (state == 1) {
            c0638c = c.C0638c.f64790c;
        } else {
            if (state != 2) {
                return null;
            }
            c0638c = c.C0638c.f64791d;
        }
        Rect bounds = oemFeature.getBounds();
        Intrinsics.o(bounds, "getBounds(...)");
        if (!e(windowMetrics, new androidx.window.core.c(bounds))) {
            return null;
        }
        Rect bounds2 = oemFeature.getBounds();
        Intrinsics.o(bounds2, "getBounds(...)");
        return new androidx.window.layout.d(new androidx.window.core.c(bounds2), bVar, c0638c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @l
    public final v b(@l Context context, @l WindowLayoutInfo info) {
        Intrinsics.p(context, "context");
        Intrinsics.p(info, "info");
        a0 a0Var = new a0(null, 1, 0 == true ? 1 : 0);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            return c(a0Var.c(context), info);
        }
        if (i10 < 29 || !(context instanceof Activity)) {
            throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
        }
        return c(a0Var.d((Activity) context), info);
    }

    @l
    public final v c(@l w windowMetrics, @l WindowLayoutInfo info) {
        Intrinsics.p(windowMetrics, "windowMetrics");
        Intrinsics.p(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        Intrinsics.o(displayFeatures, "getDisplayFeatures(...)");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            androidx.window.layout.c cVarA = foldingFeature instanceof FoldingFeature ? f64738a.a(windowMetrics, foldingFeature) : null;
            if (cVarA != null) {
                arrayList.add(cVarA);
            }
        }
        return new v(arrayList);
    }

    @l
    public final List<androidx.window.layout.m> d(@l SupportedWindowFeatures features) {
        Intrinsics.p(features, "features");
        List displayFoldFeatures = features.getDisplayFoldFeatures();
        Intrinsics.o(displayFoldFeatures, "getDisplayFoldFeatures(...)");
        List list = displayFoldFeatures;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((DisplayFoldFeature) it.next()).hasProperties(new int[]{1})) {
                    return CollectionsKt.l(androidx.window.layout.m.f64812c);
                }
            }
        }
        return EmptyList.f107855a;
    }
}