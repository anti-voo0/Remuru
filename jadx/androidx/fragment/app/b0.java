package androidx.fragment.app;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Fragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001aQ\u0010\u000f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Landroidx/fragment/app/Fragment;", "", "requestKey", "Landroid/os/Bundle;", "result", "", "d", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/os/Bundle;)V", "b", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "bundle", "listener", "e", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "c", "fragment-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class b0 {
    public static void a(Function2 function2, String str, Bundle bundle) {
        function2.invoke(str, bundle);
    }

    public static final void b(@qd.l Fragment fragment, @qd.l String str) {
        fragment.getParentFragmentManager().d(str);
    }

    public static final void c(@qd.l Fragment fragment, @qd.l String str) {
        fragment.getParentFragmentManager().b(str);
    }

    public static final void d(@qd.l Fragment fragment, @qd.l String str, @qd.l Bundle bundle) {
        fragment.getParentFragmentManager().a(str, bundle);
    }

    public static final void e(@qd.l Fragment fragment, @qd.l String str, @qd.l final Function2<? super String, ? super Bundle, Unit> function2) {
        fragment.getParentFragmentManager().c(str, fragment, new q0() { // from class: androidx.fragment.app.a0
            @Override // androidx.fragment.app.q0
            public final void a(String str2, Bundle bundle) {
                function2.invoke(str2, bundle);
            }
        });
    }

    private static final void f(Function2 function2, String str, Bundle bundle) {
        function2.invoke(str, bundle);
    }
}