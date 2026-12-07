package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidPreloadedFont.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH ¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R$\u0010\u001f\u001a\u0004\u0018\u00010\f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d\"\u0004\b\u001b\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010!\u0082\u0001\u0003#$%¨\u0006&"}, d2 = {"Landroidx/compose/ui/text/font/k;", "Landroidx/compose/ui/text/font/d;", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "<init>", "(Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;)V", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", "f", "(Landroid/content/Context;)Landroid/graphics/Typeface;", "i", "g", "Landroidx/compose/ui/text/font/v0;", "b", "()Landroidx/compose/ui/text/font/v0;", "h", "I", "d", "()I", "", "Z", "didInitWithContext", "j", "Landroid/graphics/Typeface;", "()Landroid/graphics/Typeface;", "(Landroid/graphics/Typeface;)V", "typeface", "", "()Ljava/lang/String;", "cacheKey", "Landroidx/compose/ui/text/font/a;", "Landroidx/compose/ui/text/font/b;", "Landroidx/compose/ui/text/font/c;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class k extends d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f36418k = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final v0 f36419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f36421i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private Typeface f36422j;

    public /* synthetic */ k(v0 v0Var, int i10, u0.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(v0Var, i10, eVar);
    }

    @Override // androidx.compose.ui.text.font.x
    @qd.l
    public final v0 b() {
        return this.f36419g;
    }

    @Override // androidx.compose.ui.text.font.x
    public final int d() {
        return this.f36420h;
    }

    @qd.m
    public abstract Typeface f(@qd.m Context context);

    @qd.m
    public abstract String g();

    @qd.m
    public final Typeface h() {
        return this.f36422j;
    }

    @qd.m
    public final Typeface i(@qd.l Context context) {
        if (!this.f36421i && this.f36422j == null) {
            this.f36422j = f(context);
        }
        this.f36421i = true;
        return this.f36422j;
    }

    public final void j(@qd.m Typeface typeface) {
        this.f36422j = typeface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private k(v0 v0Var, int i10, u0.e eVar) {
        super(o0.f36496c, l.f36425a, eVar, null);
        o0.f36495b.getClass();
        this.f36419g = v0Var;
        this.f36420h = i10;
    }
}