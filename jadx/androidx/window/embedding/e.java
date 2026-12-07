package androidx.window.embedding;

import android.os.Bundle;
import androidx.window.embedding.l0;
import androidx.window.extensions.embedding.ActivityStack;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityEmbeddingOptionsImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0019\u0010\tJ\u0015\u0010\u001b\u001a\u0004\u0018\u00010\u001a*\u00020\u0004H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010!R\u0014\u0010#\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010$\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0014\u0010%\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0014\u0010&\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010!R\u0014\u0010'\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010!R\u0014\u0010(\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0014\u0010*\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010!R\u0014\u0010,\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010!R\u0014\u0010.\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010!R\u0014\u00100\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b/\u0010!¨\u00061"}, d2 = {"Landroidx/window/embedding/e;", "", "<init>", "()V", "Landroid/os/Bundle;", "Landroidx/window/embedding/l0;", "embeddingBounds", "", "f", "(Landroid/os/Bundle;Landroidx/window/embedding/l0;)V", "b", "(Landroid/os/Bundle;)Landroidx/window/embedding/l0;", "", "key", "Landroidx/window/embedding/l0$c;", "a", "(Landroid/os/Bundle;Ljava/lang/String;)Landroidx/window/embedding/l0$c;", "dimension", "e", "(Landroid/os/Bundle;Ljava/lang/String;Landroidx/window/embedding/l0$c;)V", "options", "Landroidx/window/embedding/i1;", "overlayCreateParams", "h", "(Landroid/os/Bundle;Landroidx/window/embedding/i1;)V", "d", "Landroidx/window/embedding/y0;", "c", "(Landroid/os/Bundle;)Landroidx/window/embedding/y0;", "Landroidx/window/extensions/embedding/ActivityStack$Token;", "activityStackToken", "g", "(Landroid/os/Bundle;Landroidx/window/extensions/embedding/ActivityStack$Token;)V", "Ljava/lang/String;", "KEY_EMBEDDING_BOUNDS", "KEY_EMBEDDING_BOUNDS_ALIGNMENT", "KEY_EMBEDDING_BOUNDS_WIDTH", "KEY_EMBEDDING_BOUNDS_HEIGHT", "DIMENSION_TYPE_EXPANDED", "DIMENSION_TYPE_HINGE", "DIMENSION_TYPE_RATIO", "i", "DIMENSION_TYPE_PIXEL", "j", "KEY_EMBEDDING_BOUNDS_DIMENSION_TYPE", "k", "KEY_EMBEDDING_BOUNDS_DIMENSION_VALUE", "l", "KEY_ACTIVITY_STACK_ALIGNMENT", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f64378b = "androidx.window.embedding.EmbeddingBounds";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f64379c = "androidx.window.embedding.EmbeddingBounds.alignment";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f64380d = "androidx.window.embedding.EmbeddingBounds.width";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f64381e = "androidx.window.embedding.EmbeddingBounds.height";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final String f64382f = "expanded";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final String f64383g = "hinge";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final String f64384h = "ratio";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final String f64385i = "pixel";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final String f64386j = "androidx.window.embedding.EmbeddingBounds.dimension_type";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final String f64387k = "androidx.window.embedding.EmbeddingBounds.dimension_value";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final String f64388l = "androidx.window.embedding.ActivityStackAlignment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final e f64377a = new e();

    private e() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final l0.c a(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        Intrinsics.m(bundle2);
        String string = bundle2.getString("androidx.window.embedding.EmbeddingBounds.dimension_type");
        if (string != null) {
            switch (string.hashCode()) {
                case -1939100487:
                    if (string.equals("expanded")) {
                        return l0.c.f64568c;
                    }
                    break;
                case 99283243:
                    if (string.equals("hinge")) {
                        return l0.c.f64569d;
                    }
                    break;
                case 106680966:
                    if (string.equals("pixel")) {
                        l0.c.b bVar = l0.c.f64567b;
                        int i10 = bundle2.getInt("androidx.window.embedding.EmbeddingBounds.dimension_value");
                        bVar.getClass();
                        return new l0.c.C0633c(i10);
                    }
                    break;
                case 108285963:
                    if (string.equals("ratio")) {
                        l0.c.b bVar2 = l0.c.f64567b;
                        float f10 = bundle2.getFloat("androidx.window.embedding.EmbeddingBounds.dimension_value");
                        bVar2.getClass();
                        return new l0.c.d(f10);
                    }
                    break;
            }
        }
        throw new IllegalArgumentException(androidx.camera.camera2.internal.q2.a("Illegal type ", string));
    }

    private final l0 b(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("androidx.window.embedding.EmbeddingBounds");
        if (bundle2 == null) {
            return null;
        }
        return new l0(new l0.a(bundle2.getInt("androidx.window.embedding.EmbeddingBounds.alignment")), a(bundle2, "androidx.window.embedding.EmbeddingBounds.width"), a(bundle2, "androidx.window.embedding.EmbeddingBounds.height"));
    }

    private final void e(Bundle bundle, String str, l0.c cVar) {
        Bundle bundle2 = new Bundle();
        if (Intrinsics.g(cVar, l0.c.f64568c)) {
            bundle2.putString("androidx.window.embedding.EmbeddingBounds.dimension_type", "expanded");
        } else if (Intrinsics.g(cVar, l0.c.f64569d)) {
            bundle2.putString("androidx.window.embedding.EmbeddingBounds.dimension_type", "hinge");
        } else if (cVar instanceof l0.c.d) {
            bundle2.putString("androidx.window.embedding.EmbeddingBounds.dimension_type", "ratio");
            bundle2.putFloat("androidx.window.embedding.EmbeddingBounds.dimension_value", ((l0.c.d) cVar).d());
        } else if (cVar instanceof l0.c.C0633c) {
            bundle2.putString("androidx.window.embedding.EmbeddingBounds.dimension_type", "pixel");
            bundle2.putInt("androidx.window.embedding.EmbeddingBounds.dimension_value", ((l0.c.C0633c) cVar).e());
        }
        Unit unit = Unit.f107790a;
        bundle.putBundle(str, bundle2);
    }

    private final void f(Bundle bundle, l0 l0Var) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("androidx.window.embedding.EmbeddingBounds.alignment", l0Var.a().a());
        e eVar = f64377a;
        eVar.e(bundle2, "androidx.window.embedding.EmbeddingBounds.width", l0Var.e());
        eVar.e(bundle2, "androidx.window.embedding.EmbeddingBounds.height", l0Var.b());
        Unit unit = Unit.f107790a;
        bundle.putBundle("androidx.window.embedding.EmbeddingBounds", bundle2);
    }

    @qd.m
    public final y0 c(@qd.l Bundle bundle) {
        Intrinsics.p(bundle, "<this>");
        l0 l0VarB = b(bundle);
        if (l0VarB == null) {
            return null;
        }
        return new y0(l0VarB);
    }

    public final void d(@qd.l Bundle bundle, @qd.l l0 embeddingBounds) {
        Intrinsics.p(bundle, "<this>");
        Intrinsics.p(embeddingBounds, "embeddingBounds");
        bundle.putInt("androidx.window.embedding.ActivityStackAlignment", embeddingBounds.a().a());
    }

    @androidx.window.c(version = 5)
    public final void g(@qd.l Bundle options, @qd.l ActivityStack.Token activityStackToken) {
        Intrinsics.p(options, "options");
        Intrinsics.p(activityStackToken, "activityStackToken");
        options.putBundle("androidx.window.extensions.embedding.ActivityStackToken", activityStackToken.toBundle());
    }

    @androidx.window.c(version = 8)
    public final void h(@qd.l Bundle options, @qd.l i1 overlayCreateParams) {
        Intrinsics.p(options, "options");
        Intrinsics.p(overlayCreateParams, "overlayCreateParams");
        androidx.window.h.f64717b.a().e(8);
        options.putString("androidx.window.extensions.embedding.OverlayTag", overlayCreateParams.c());
        f(options, overlayCreateParams.b().a());
    }
}