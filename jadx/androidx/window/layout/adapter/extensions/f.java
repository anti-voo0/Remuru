package androidx.window.layout.adapter.extensions;

import androidx.window.extensions.layout.SupportedWindowFeatures;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.layout.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ExtensionWindowBackendApi6.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.c(version = 6)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/window/layout/adapter/extensions/f;", "Landroidx/window/layout/adapter/extensions/e;", "Landroidx/window/extensions/layout/WindowLayoutComponent;", "component", "Landroidx/window/core/e;", "adapter", "<init>", "(Landroidx/window/extensions/layout/WindowLayoutComponent;Landroidx/window/core/e;)V", "", "Landroidx/window/layout/m;", "c", "()Ljava/util/List;", "supportedPostures", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class f extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@l WindowLayoutComponent component, @l androidx.window.core.e adapter) {
        super(component, adapter);
        Intrinsics.p(component, "component");
        Intrinsics.p(adapter, "adapter");
    }

    @Override // androidx.window.layout.adapter.extensions.c, h4.a
    @l
    public List<m> c() {
        h hVar = h.f64738a;
        SupportedWindowFeatures supportedWindowFeatures = i().getSupportedWindowFeatures();
        Intrinsics.o(supportedWindowFeatures, "getSupportedWindowFeatures(...)");
        return hVar.d(supportedWindowFeatures);
    }
}