package androidx.window.layout.adapter.extensions;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ExtensionWindowBackendApi9.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.c(version = 9)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/window/layout/adapter/extensions/g;", "Landroidx/window/layout/adapter/extensions/f;", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "component", "Landroidx/window/core/e;", "adapter", "<init>", "(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V", "Landroid/content/Context;", "context", "Landroidx/window/layout/v;", "b", "(Landroid/content/Context;)Landroidx/window/layout/v;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class g extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@l WindowLayoutComponent component, @l androidx.window.core.e adapter) {
        super(component, adapter);
        Intrinsics.p(component, "component");
        Intrinsics.p(adapter, "adapter");
    }

    @Override // androidx.window.layout.adapter.extensions.c, h4.a
    @l
    public v b(@l Context context) {
        Intrinsics.p(context, "context");
        h hVar = h.f64738a;
        WindowLayoutInfo currentWindowLayoutInfo = i().getCurrentWindowLayoutInfo(context);
        Intrinsics.o(currentWindowLayoutInfo, "getCurrentWindowLayoutInfo(...)");
        return hVar.b(context, currentWindowLayoutInfo);
    }
}