package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplitPairFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0018R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010$R\u0011\u0010\u000b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\"\u0010$¨\u0006%"}, d2 = {"Landroidx/window/embedding/g4;", "", "Landroidx/window/core/a;", "_primaryActivityName", "_secondaryActivityName", "", "secondaryActivityIntentAction", "<init>", "(Landroidx/window/core/a;Landroidx/window/core/a;Ljava/lang/String;)V", "Landroid/content/ComponentName;", "primaryActivityName", "secondaryActivityName", "(Landroid/content/ComponentName;Landroid/content/ComponentName;Ljava/lang/String;)V", "Landroid/app/Activity;", "primaryActivity", "secondaryActivity", "", "e", "(Landroid/app/Activity;Landroid/app/Activity;)Z", "Landroid/content/Intent;", "secondaryActivityIntent", "d", "(Landroid/app/Activity;Landroid/content/Intent;)Z", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/window/core/a;", "b", "c", "Ljava/lang/String;", "()Landroid/content/ComponentName;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.a f64430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.a f64431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f64432c;

    public g4(@qd.l androidx.window.core.a _primaryActivityName, @qd.l androidx.window.core.a _secondaryActivityName, @qd.m String str) {
        Intrinsics.p(_primaryActivityName, "_primaryActivityName");
        Intrinsics.p(_secondaryActivityName, "_secondaryActivityName");
        this.f64430a = _primaryActivityName;
        this.f64431b = _secondaryActivityName;
        this.f64432c = str;
        x0 x0Var = x0.f64668a;
        x0Var.d(_primaryActivityName.b(), _primaryActivityName.a());
        x0Var.d(_secondaryActivityName.b(), _secondaryActivityName.a());
    }

    @qd.l
    public final ComponentName a() {
        return new ComponentName(this.f64430a.b(), this.f64430a.a());
    }

    @qd.m
    public final String b() {
        return this.f64432c;
    }

    @qd.l
    public final ComponentName c() {
        return new ComponentName(this.f64431b.b(), this.f64431b.a());
    }

    public final boolean d(@qd.l Activity primaryActivity, @qd.l Intent secondaryActivityIntent) {
        Intrinsics.p(primaryActivity, "primaryActivity");
        Intrinsics.p(secondaryActivityIntent, "secondaryActivityIntent");
        x0 x0Var = x0.f64668a;
        if (!x0Var.b(primaryActivity, this.f64430a) || !x0Var.c(secondaryActivityIntent, this.f64431b)) {
            return false;
        }
        String str = this.f64432c;
        return str == null || Intrinsics.g(str, secondaryActivityIntent.getAction());
    }

    public final boolean e(@qd.l Activity primaryActivity, @qd.l Activity secondaryActivity) {
        Intrinsics.p(primaryActivity, "primaryActivity");
        Intrinsics.p(secondaryActivity, "secondaryActivity");
        x0 x0Var = x0.f64668a;
        if (!x0Var.b(primaryActivity, this.f64430a) || !x0Var.b(secondaryActivity, this.f64431b)) {
            return false;
        }
        String str = this.f64432c;
        if (str == null) {
            return true;
        }
        Intent intent = secondaryActivity.getIntent();
        return Intrinsics.g(str, intent != null ? intent.getAction() : null);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!g4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.window.embedding.SplitPairFilter");
        g4 g4Var = (g4) obj;
        return Intrinsics.g(this.f64430a, g4Var.f64430a) && Intrinsics.g(this.f64431b, g4Var.f64431b) && Intrinsics.g(this.f64432c, g4Var.f64432c);
    }

    public int hashCode() {
        int iHashCode = (this.f64431b.hashCode() + (this.f64430a.hashCode() * 31)) * 31;
        String str = this.f64432c;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SplitPairFilter{primaryActivityName=");
        sb2.append(a());
        sb2.append(", secondaryActivityName=");
        sb2.append(c());
        sb2.append(", secondaryActivityAction=");
        return bc.a(sb2, this.f64432c, '}');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g4(@qd.l ComponentName primaryActivityName, @qd.l ComponentName secondaryActivityName, @qd.m String str) {
        this(new androidx.window.core.a(primaryActivityName), new androidx.window.core.a(secondaryActivityName), str);
        Intrinsics.p(primaryActivityName, "primaryActivityName");
        Intrinsics.p(secondaryActivityName, "secondaryActivityName");
    }
}