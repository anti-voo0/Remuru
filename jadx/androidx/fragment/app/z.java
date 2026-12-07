package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.c1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentHostCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\b\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fB!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\rB\u0011\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u000e¢\u0006\u0004\b\u000b\u0010\u000fJ9\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00028\u0000H&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010&J'\u0010*\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010+J1\u0010.\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/JS\u00105\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010(\u001a\u0002002\u0006\u0010)\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u00010'2\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0017¢\u0006\u0004\b5\u00106J-\u00108\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010)\u001a\u00020\tH\u0017¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\u0010H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001dH\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010C\u001a\u0004\u0018\u00010B2\u0006\u0010A\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u001dH\u0016¢\u0006\u0004\bE\u0010>R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\bC\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010QR\u0017\u0010V\u001a\u00020R8G¢\u0006\f\n\u0004\bH\u0010S\u001a\u0004\bT\u0010U¨\u0006W"}, d2 = {"Landroidx/fragment/app/z;", "H", "Landroidx/fragment/app/w;", "Landroid/app/Activity;", "activity", "Landroid/content/Context;", "context", "Landroid/os/Handler;", "handler", "", "windowAnimations", "<init>", "(Landroid/app/Activity;Landroid/content/Context;Landroid/os/Handler;I)V", "(Landroid/content/Context;Landroid/os/Handler;I)V", "Landroidx/fragment/app/FragmentActivity;", "(Landroidx/fragment/app/FragmentActivity;)V", "", "prefix", "Ljava/io/FileDescriptor;", "fd", "Ljava/io/PrintWriter;", "writer", "", "args", "", "i", "(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V", "Landroidx/fragment/app/Fragment;", "fragment", "", "o", "(Landroidx/fragment/app/Fragment;)Z", "Landroid/view/LayoutInflater;", "k", "()Landroid/view/LayoutInflater;", "j", "()Ljava/lang/Object;", "t", "()V", "Landroid/content/Intent;", "intent", "requestCode", "q", "(Landroidx/fragment/app/Fragment;Landroid/content/Intent;I)V", "Landroid/os/Bundle;", "options", "r", "(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V", "Landroid/content/IntentSender;", "fillInIntent", "flagsMask", "flagsValues", "extraFlags", "s", "(Landroidx/fragment/app/Fragment;Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V", "permissions", "n", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;I)V", "permission", "p", "(Ljava/lang/String;)Z", "m", "()Z", "l", "()I", "id", "Landroid/view/View;", "c", "(I)Landroid/view/View;", "d", "a", "Landroid/app/Activity;", "e", "()Landroid/app/Activity;", "b", "Landroid/content/Context;", "f", "()Landroid/content/Context;", "Landroid/os/Handler;", "h", "()Landroid/os/Handler;", "I", "Landroidx/fragment/app/FragmentManager;", "Landroidx/fragment/app/FragmentManager;", "g", "()Landroidx/fragment/app/FragmentManager;", "fragmentManager", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class z<H> extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Activity f46441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Context f46442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Handler f46443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f46444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final FragmentManager f46445e;

    public z(@qd.m Activity activity, @qd.l Context context, @qd.l Handler handler, int i10) {
        Intrinsics.p(context, "context");
        Intrinsics.p(handler, "handler");
        this.f46441a = activity;
        this.f46442b = context;
        this.f46443c = handler;
        this.f46444d = i10;
        this.f46445e = new k0();
    }

    @Override // androidx.fragment.app.w
    @qd.m
    public View c(int i10) {
        return null;
    }

    @Override // androidx.fragment.app.w
    public boolean d() {
        return true;
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY})
    public final Activity e() {
        return this.f46441a;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY})
    public final Context f() {
        return this.f46442b;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY})
    public final FragmentManager g() {
        return this.f46445e;
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY})
    public final Handler h() {
        return this.f46443c;
    }

    public void i(@qd.l String prefix, @qd.m FileDescriptor fileDescriptor, @qd.l PrintWriter writer, @qd.m String[] strArr) {
        Intrinsics.p(prefix, "prefix");
        Intrinsics.p(writer, "writer");
    }

    public abstract H j();

    @qd.l
    public LayoutInflater k() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f46442b);
        Intrinsics.o(layoutInflaterFrom, "from(context)");
        return layoutInflaterFrom;
    }

    public int l() {
        return this.f46444d;
    }

    public boolean m() {
        return true;
    }

    @Deprecated(message = "Have your FragmentHostCallback implement {@link ActivityResultRegistryOwner}\n      to allow Fragments to use\n      {@link Fragment#registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      with {@link RequestMultiplePermissions}. This method will still be called when Fragments\n      call the deprecated <code>requestPermissions()</code> method.")
    public void n(@qd.l Fragment fragment, @qd.l String[] permissions, int i10) {
        Intrinsics.p(fragment, "fragment");
        Intrinsics.p(permissions, "permissions");
    }

    public boolean o(@qd.l Fragment fragment) {
        Intrinsics.p(fragment, "fragment");
        return true;
    }

    public boolean p(@qd.l String permission) {
        Intrinsics.p(permission, "permission");
        return false;
    }

    public void q(@qd.l Fragment fragment, @qd.l Intent intent, int i10) {
        Intrinsics.p(fragment, "fragment");
        Intrinsics.p(intent, "intent");
        r(fragment, intent, i10, null);
    }

    public void r(@qd.l Fragment fragment, @qd.l Intent intent, int i10, @qd.m Bundle bundle) {
        Intrinsics.p(fragment, "fragment");
        Intrinsics.p(intent, "intent");
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.e.startActivity(this.f46442b, intent, bundle);
    }

    @Deprecated(message = "Have your FragmentHostCallback implement {@link ActivityResultRegistryOwner}\n      to allow Fragments to use\n      {@link Fragment#registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      with {@link StartIntentSenderForResult}. This method will still be called when Fragments\n      call the deprecated <code>startIntentSenderForResult()</code> method.")
    public void s(@qd.l Fragment fragment, @qd.l IntentSender intent, int i10, @qd.m Intent intent2, int i11, int i12, int i13, @qd.m Bundle bundle) throws IntentSender.SendIntentException {
        Intrinsics.p(fragment, "fragment");
        Intrinsics.p(intent, "intent");
        if (i10 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        Activity activity = this.f46441a;
        if (activity == null) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        activity.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13, bundle);
    }

    public void t() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(@qd.l Context context, @qd.l Handler handler, int i10) {
        this(context instanceof Activity ? (Activity) context : null, context, handler, i10);
        Intrinsics.p(context, "context");
        Intrinsics.p(handler, "handler");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public z(@qd.l FragmentActivity activity) {
        this(activity, activity, new Handler(), 0);
        Intrinsics.p(activity, "activity");
    }
}