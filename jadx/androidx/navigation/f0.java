package androidx.navigation;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavAction.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/navigation/f0;", "", "", "destinationId", "Landroidx/navigation/y2;", "navOptions", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "defaultArguments", "<init>", "(ILandroidx/navigation/y2;Landroid/os/Bundle;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "Landroidx/navigation/y2;", "c", "()Landroidx/navigation/y2;", "e", "(Landroidx/navigation/y2;)V", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "d", "(Landroid/os/Bundle;)V", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavAction.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavAction.android.kt\nandroidx/navigation/NavAction\n+ 2 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n*L\n1#1,86:1\n90#2:87\n90#2:88\n*S KotlinDebug\n*F\n+ 1 NavAction.android.kt\nandroidx/navigation/NavAction\n*L\n63#1:87\n69#1:88\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.d0
    private final int f58968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private y2 f58969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Bundle f58970c;

    @JvmOverloads
    public f0(@androidx.annotation.d0 int i10) {
        this(i10, null, null, 6, null);
    }

    @qd.m
    public final Bundle a() {
        return this.f58970c;
    }

    public final int b() {
        return this.f58968a;
    }

    @qd.m
    public final y2 c() {
        return this.f58969b;
    }

    public final void d(@qd.m Bundle bundle) {
        this.f58970c = bundle;
    }

    public final void e(@qd.m y2 y2Var) {
        this.f58969b = y2Var;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (this.f58968a != f0Var.f58968a || !Intrinsics.g(this.f58969b, f0Var.f58969b)) {
            return false;
        }
        Bundle bundle = this.f58970c;
        Bundle bundle2 = f0Var.f58970c;
        if (Intrinsics.g(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !androidx.savedstate.f.d(bundle, bundle2)) ? false : true;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f58968a) * 31;
        y2 y2Var = this.f58969b;
        int iHashCode2 = iHashCode + (y2Var != null ? y2Var.hashCode() : 0);
        Bundle bundle = this.f58970c;
        if (bundle != null) {
            return androidx.savedstate.f.e(bundle) + (iHashCode2 * 31);
        }
        return iHashCode2;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f0.class.getSimpleName());
        sb2.append("(0x");
        sb2.append(Integer.toHexString(this.f58968a));
        sb2.append(")");
        if (this.f58969b != null) {
            sb2.append(" navOptions=");
            sb2.append(this.f58969b);
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    public f0(@androidx.annotation.d0 int i10, @qd.m y2 y2Var) {
        this(i10, y2Var, null, 4, null);
    }

    @JvmOverloads
    public f0(@androidx.annotation.d0 int i10, @qd.m y2 y2Var, @qd.m Bundle bundle) {
        this.f58968a = i10;
        this.f58969b = y2Var;
        this.f58970c = bundle;
    }

    public /* synthetic */ f0(int i10, y2 y2Var, Bundle bundle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : y2Var, (i11 & 4) != 0 ? null : bundle);
    }
}