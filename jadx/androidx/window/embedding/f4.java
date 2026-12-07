package androidx.window.embedding;

import android.app.Activity;
import android.os.IBinder;
import androidx.annotation.c1;
import androidx.window.extensions.embedding.SplitInfo;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: SplitInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B5\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB)\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\rB)\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u000eB!\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0083\u0004¢\u0006\f\n\u0004\b#\u0010*\u0012\u0004\b%\u0010+R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010,¨\u0006-"}, d2 = {"Landroidx/window/embedding/f4;", "", "Landroidx/window/embedding/h;", "primaryActivityStack", "secondaryActivityStack", "Landroidx/window/embedding/z3;", "splitAttributes", "Landroid/os/IBinder;", "binder", "Landroidx/window/extensions/embedding/SplitInfo$Token;", "token", "<init>", "(Landroidx/window/embedding/h;Landroidx/window/embedding/h;Landroidx/window/embedding/z3;Landroid/os/IBinder;Landroidx/window/extensions/embedding/SplitInfo$Token;)V", "(Landroidx/window/embedding/h;Landroidx/window/embedding/h;Landroidx/window/embedding/z3;Landroidx/window/extensions/embedding/SplitInfo$Token;)V", "(Landroidx/window/embedding/h;Landroidx/window/embedding/h;Landroidx/window/embedding/z3;Landroid/os/IBinder;)V", "(Landroidx/window/embedding/h;Landroidx/window/embedding/h;Landroidx/window/embedding/z3;)V", "c", "()Landroid/os/IBinder;", "g", "()Landroidx/window/extensions/embedding/SplitInfo$Token;", "Landroid/app/Activity;", "activity", "", "a", "(Landroid/app/Activity;)Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/window/embedding/h;", "d", "()Landroidx/window/embedding/h;", "b", "e", "Landroidx/window/embedding/z3;", "f", "()Landroidx/window/embedding/z3;", "Landroid/os/IBinder;", "()V", "Landroidx/window/extensions/embedding/SplitInfo$Token;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h f64411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h f64412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final z3 f64413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final IBinder f64414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final SplitInfo.Token f64415e;

    private f4(h hVar, h hVar2, z3 z3Var, IBinder iBinder, SplitInfo.Token token) {
        this.f64411a = hVar;
        this.f64412b = hVar2;
        this.f64413c = z3Var;
        this.f64414d = iBinder;
        this.f64415e = token;
    }

    @Deprecated(message = "Use [token] instead", replaceWith = @ReplaceWith(expression = "SplitInfo.token", imports = {"androidx.window.embedding.SplitInfo"}))
    private static /* synthetic */ void b() {
    }

    public final boolean a(@qd.l Activity activity) {
        Intrinsics.p(activity, "activity");
        return this.f64411a.a(activity) || this.f64412b.a(activity);
    }

    @androidx.window.c(version = 3)
    @qd.l
    public final IBinder c() {
        androidx.window.h.f64717b.a().f(new IntRange(3, 4, 1));
        IBinder iBinder = this.f64414d;
        if (iBinder != null) {
            return iBinder;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    @qd.l
    public final h d() {
        return this.f64411a;
    }

    @qd.l
    public final h e() {
        return this.f64412b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f4)) {
            return false;
        }
        f4 f4Var = (f4) obj;
        return Intrinsics.g(this.f64411a, f4Var.f64411a) && Intrinsics.g(this.f64412b, f4Var.f64412b) && Intrinsics.g(this.f64413c, f4Var.f64413c) && Intrinsics.g(this.f64415e, f4Var.f64415e) && Intrinsics.g(this.f64414d, f4Var.f64414d);
    }

    @qd.l
    public final z3 f() {
        return this.f64413c;
    }

    @androidx.window.c(version = 5)
    @qd.l
    public final SplitInfo.Token g() {
        androidx.window.h.f64717b.a().e(5);
        SplitInfo.Token token = this.f64415e;
        if (token != null) {
            return token;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public int hashCode() {
        int iHashCode = (this.f64413c.hashCode() + ((this.f64412b.hashCode() + (this.f64411a.hashCode() * 31)) * 31)) * 31;
        SplitInfo.Token token = this.f64415e;
        int iHashCode2 = (iHashCode + (token != null ? token.hashCode() : 0)) * 31;
        IBinder iBinder = this.f64414d;
        return iHashCode2 + (iBinder != null ? iBinder.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SplitInfo:{");
        sb2.append("primaryActivityStack=" + this.f64411a + ", ");
        sb2.append("secondaryActivityStack=" + this.f64412b + ", ");
        sb2.append("splitAttributes=" + this.f64413c + ", ");
        if (this.f64415e != null) {
            sb2.append("token=" + this.f64415e);
        }
        if (this.f64414d != null) {
            sb2.append("binder=" + this.f64414d);
        }
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.window.c(version = 5)
    public f4(@qd.l h primaryActivityStack, @qd.l h secondaryActivityStack, @qd.l z3 splitAttributes, @qd.l SplitInfo.Token token) {
        this(primaryActivityStack, secondaryActivityStack, splitAttributes, null, token);
        Intrinsics.p(primaryActivityStack, "primaryActivityStack");
        Intrinsics.p(secondaryActivityStack, "secondaryActivityStack");
        Intrinsics.p(splitAttributes, "splitAttributes");
        Intrinsics.p(token, "token");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.window.c(version = 3)
    public f4(@qd.l h primaryActivityStack, @qd.l h secondaryActivityStack, @qd.l z3 splitAttributes, @qd.l IBinder binder) {
        this(primaryActivityStack, secondaryActivityStack, splitAttributes, binder, null);
        Intrinsics.p(primaryActivityStack, "primaryActivityStack");
        Intrinsics.p(secondaryActivityStack, "secondaryActivityStack");
        Intrinsics.p(splitAttributes, "splitAttributes");
        Intrinsics.p(binder, "binder");
        androidx.window.h.f64717b.a().f(new IntRange(3, 4, 1));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public f4(@qd.l h primaryActivityStack, @qd.l h secondaryActivityStack, @qd.l z3 splitAttributes) {
        this(primaryActivityStack, secondaryActivityStack, splitAttributes, null, null);
        Intrinsics.p(primaryActivityStack, "primaryActivityStack");
        Intrinsics.p(secondaryActivityStack, "secondaryActivityStack");
        Intrinsics.p(splitAttributes, "splitAttributes");
    }
}