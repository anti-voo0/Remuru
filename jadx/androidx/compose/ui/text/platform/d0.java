package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.runtime.d9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidParagraphIntrinsics.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0010R\u0011\u0010\u0014\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/platform/d0;", "", "Landroidx/compose/runtime/d9;", "resolveResult", "next", "<init>", "(Landroidx/compose/runtime/d9;Landroidx/compose/ui/text/platform/d0;)V", "a", "Landroidx/compose/runtime/d9;", "b", "Landroidx/compose/ui/text/platform/d0;", "c", "Ljava/lang/Object;", "()Ljava/lang/Object;", "initial", "Landroid/graphics/Typeface;", "()Landroid/graphics/Typeface;", "typeface", "", "()Z", "isStaleResolvedFont", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d9<Object> f36919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final d0 f36920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f36921c;

    public d0(@qd.l d9<? extends Object> d9Var, @qd.m d0 d0Var) {
        this.f36919a = d9Var;
        this.f36920b = d0Var;
        this.f36921c = d9Var.getValue();
    }

    @qd.l
    public final Object a() {
        return this.f36921c;
    }

    @qd.l
    public final Typeface b() {
        Object obj = this.f36921c;
        Intrinsics.n(obj, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj;
    }

    public final boolean c() {
        if (this.f36919a.getValue() != this.f36921c) {
            return true;
        }
        d0 d0Var = this.f36920b;
        return d0Var != null && d0Var.c();
    }

    public /* synthetic */ d0(d9 d9Var, d0 d0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(d9Var, (i10 & 2) != 0 ? null : d0Var);
    }
}