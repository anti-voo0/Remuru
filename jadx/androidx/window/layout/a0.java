package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowMetricsCalculatorCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/window/layout/a0;", "Landroidx/window/layout/z;", "Landroidx/window/layout/util/l;", "densityCompatHelper", "<init>", "(Landroidx/window/layout/util/l;)V", "Landroid/content/Context;", "context", "Landroidx/window/layout/w;", "c", "(Landroid/content/Context;)Landroidx/window/layout/w;", "Landroid/app/Activity;", "activity", "d", "(Landroid/app/Activity;)Landroidx/window/layout/w;", "e", "f", "b", "Landroidx/window/layout/util/l;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "g", "()Ljava/util/ArrayList;", "insetsTypeMasks", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a0 implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.window.layout.util.l f64720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final ArrayList<Integer> f64721c;

    /* JADX WARN: Multi-variable type inference failed */
    public a0() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.window.layout.z
    @qd.l
    public w c(@qd.l Context context) {
        Intrinsics.p(context, "context");
        return androidx.window.layout.util.u.f64853a.a().b(context, this.f64720b);
    }

    @Override // androidx.window.layout.z
    @qd.l
    public w d(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return androidx.window.layout.util.u.f64853a.a().c(activity, this.f64720b);
    }

    @Override // androidx.window.layout.z
    @qd.l
    public w e(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return androidx.window.layout.util.u.f64853a.a().d(activity, this.f64720b);
    }

    @Override // androidx.window.layout.z
    @qd.l
    public w f(@qd.l Context context) {
        Intrinsics.p(context, "context");
        return androidx.window.layout.util.u.f64853a.a().d(context, this.f64720b);
    }

    @qd.l
    public final ArrayList<Integer> g() {
        return this.f64721c;
    }

    public a0(@qd.l androidx.window.layout.util.l densityCompatHelper) {
        Intrinsics.p(densityCompatHelper, "densityCompatHelper");
        this.f64720b = densityCompatHelper;
        this.f64721c = CollectionsKt.t(1, 2, 4, 8, 16, 32, 64, 128);
    }

    public /* synthetic */ a0(androidx.window.layout.util.l lVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.window.layout.util.l.f64847a.a() : lVar);
    }
}