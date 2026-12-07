package androidx.window.layout.adapter.sidecar;

import android.app.Activity;
import androidx.window.layout.v;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: ExtensionInterfaceCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Landroidx/window/layout/adapter/sidecar/a;", "", "", "a", "()Z", "Landroidx/window/layout/adapter/sidecar/a$a;", "extensionCallback", "", "b", "(Landroidx/window/layout/adapter/sidecar/a$a;)V", "Landroid/app/Activity;", "activity", "c", "(Landroid/app/Activity;)V", "d", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: androidx.window.layout.adapter.sidecar.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExtensionInterfaceCompat.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/window/layout/adapter/sidecar/a$a;", "", "Landroid/app/Activity;", "activity", "Landroidx/window/layout/v;", "newLayout", "", "a", "(Landroid/app/Activity;Landroidx/window/layout/v;)V", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface InterfaceC0636a {
        void a(@l Activity activity, @l v vVar);
    }

    boolean a();

    void b(@l InterfaceC0636a interfaceC0636a);

    void c(@l Activity activity);

    void d(@l Activity activity);
}