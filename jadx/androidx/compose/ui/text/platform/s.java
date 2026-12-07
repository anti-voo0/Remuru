package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.font.v0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTypefaceWrapper.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/platform/s;", "Landroidx/compose/ui/text/platform/q;", "Landroid/graphics/Typeface;", "typeface", "<init>", "(Landroid/graphics/Typeface;)V", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "synthesis", "b", "(Landroidx/compose/ui/text/font/v0;II)Landroid/graphics/Typeface;", "a", "Landroid/graphics/Typeface;", "c", "()Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/y;", "Landroidx/compose/ui/text/font/y;", "()Landroidx/compose/ui/text/font/y;", "fontFamily", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class s implements q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36958c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Typeface f36959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.text.font.y f36960b;

    public s(@qd.l Typeface typeface) {
        this.f36959a = typeface;
    }

    @Override // androidx.compose.ui.text.font.o1
    @qd.m
    public androidx.compose.ui.text.font.y a() {
        return this.f36960b;
    }

    @Override // androidx.compose.ui.text.platform.q
    @qd.l
    public Typeface b(@qd.l v0 v0Var, int i10, int i11) {
        return this.f36959a;
    }

    @qd.l
    public final Typeface c() {
        return this.f36959a;
    }
}