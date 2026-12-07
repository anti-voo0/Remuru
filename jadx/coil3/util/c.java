package coil3.util;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: compiled from: CoilUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcoil3/util/c;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)V", "Lcoil3/request/l;", "b", "(Landroid/view/View;)Lcoil3/request/l;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f69621a = new c();

    private c() {
    }

    @JvmStatic
    public static final void a(@qd.l View view) {
        coil3.request.x.a(view).a();
    }

    @JvmStatic
    @qd.m
    public static final coil3.request.l b(@qd.l View view) {
        return coil3.request.x.a(view).c();
    }
}