package androidx.compose.ui.text.font;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidPreloadedFont.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u0014R\u001a\u0010%\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b$\u0010\u0014¨\u0006&"}, d2 = {"Landroidx/compose/ui/text/font/a;", "Landroidx/compose/ui/text/font/k;", "Landroid/content/res/AssetManager;", "assetManager", "", "path", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "<init>", "(Landroid/content/res/AssetManager;Ljava/lang/String;Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", "f", "(Landroid/content/Context;)Landroid/graphics/Typeface;", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "l", "Landroid/content/res/AssetManager;", "k", "()Landroid/content/res/AssetManager;", "m", "Ljava/lang/String;", "n", "g", "cacheKey", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class a extends k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f36367o = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final AssetManager f36368l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final String f36369m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final String f36370n;

    public /* synthetic */ a(AssetManager assetManager, String str, v0 v0Var, int i10, u0.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(assetManager, str, v0Var, i10, eVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f36369m, aVar.f36369m) && Intrinsics.g(e(), aVar.e());
    }

    @Override // androidx.compose.ui.text.font.k
    @qd.m
    public Typeface f(@qd.m Context context) {
        return p1.f36502a.a(this.f36368l, this.f36369m, context, e());
    }

    @Override // androidx.compose.ui.text.font.k
    @qd.l
    public String g() {
        return this.f36370n;
    }

    public int hashCode() {
        return e().hashCode() + (this.f36369m.hashCode() * 31);
    }

    @qd.l
    public final AssetManager k() {
        return this.f36368l;
    }

    @qd.l
    public final String l() {
        return this.f36369m;
    }

    @qd.l
    public String toString() {
        return "Font(assetManager, path=" + this.f36369m + ", weight=" + b() + ", style=" + ((Object) q0.i(d())) + ')';
    }

    private a(AssetManager assetManager, String str, v0 v0Var, int i10, u0.e eVar) {
        super(v0Var, i10, eVar, null);
        this.f36368l = assetManager;
        this.f36369m = str;
        j(f(null));
        this.f36370n = "asset:" + str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(AssetManager assetManager, String str, v0 v0Var, int i10, u0.e eVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 4) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        v0 v0Var2 = v0Var;
        if ((i11 & 8) != 0) {
            q0.f36507b.getClass();
            i10 = q0.f36508c;
        }
        this(assetManager, str, v0Var2, i10, eVar);
    }
}