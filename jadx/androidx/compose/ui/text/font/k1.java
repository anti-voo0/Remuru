package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.text.font.u0;
import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformTypefaces.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0010\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/text/font/k1;", "Landroidx/compose/ui/text/font/h1;", "<init>", "()V", "", "familyName", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "Landroid/graphics/Typeface;", "f", "(Ljava/lang/String;Landroidx/compose/ui/text/font/v0;I)Landroid/graphics/Typeface;", "genericFontFamily", "fontWeight", "fontStyle", "d", "b", "(Landroidx/compose/ui/text/font/v0;I)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/z0;", "name", "a", "(Landroidx/compose/ui/text/font/z0;Landroidx/compose/ui/text/font/v0;I)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "Landroid/content/Context;", "context", "c", "(Ljava/lang/String;Landroidx/compose/ui/text/font/v0;ILandroidx/compose/ui/text/font/u0$e;Landroid/content/Context;)Landroid/graphics/Typeface;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.m1
final class k1 implements h1 {
    private final Typeface d(String str, v0 v0Var, int i10) {
        q0.f36507b.getClass();
        if (i10 == q0.f36508c) {
            v0.f36556b.getClass();
            if (Intrinsics.g(v0Var, v0.f36570p) && (str == null || str.length() == 0)) {
                return Typeface.DEFAULT;
            }
        }
        int iC = j.c(v0Var, i10);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iC) : Typeface.create(str, iC);
    }

    static Typeface e(k1 k1Var, String str, v0 v0Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = null;
        }
        if ((i11 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i11 & 4) != 0) {
            q0.f36507b.getClass();
            i10 = q0.f36508c;
        }
        return k1Var.d(str, v0Var, i10);
    }

    private final Typeface f(String str, v0 v0Var, int i10) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceD = d(str, v0Var, i10);
        if (Intrinsics.g(typefaceD, Typeface.create(Typeface.DEFAULT, j.c(v0Var, i10))) || Intrinsics.g(typefaceD, d(null, v0Var, i10))) {
            return null;
        }
        return typefaceD;
    }

    @Override // androidx.compose.ui.text.font.h1
    @qd.l
    public Typeface a(@qd.l z0 z0Var, @qd.l v0 v0Var, int i10) {
        Typeface typefaceF = f(l1.b(z0Var.n(), v0Var), v0Var, i10);
        return typefaceF == null ? d(z0Var.n(), v0Var, i10) : typefaceF;
    }

    @Override // androidx.compose.ui.text.font.h1
    @qd.l
    public Typeface b(@qd.l v0 v0Var, int i10) {
        return d(null, v0Var, i10);
    }

    @Override // androidx.compose.ui.text.font.h1
    @qd.m
    public Typeface c(@qd.l String str, @qd.l v0 v0Var, int i10, @qd.l u0.e eVar, @qd.l Context context) {
        Typeface typefaceF;
        y.a aVar = y.f36592b;
        aVar.getClass();
        if (Intrinsics.g(str, y.f36595e.n())) {
            aVar.getClass();
            typefaceF = a(y.f36595e, v0Var, i10);
        } else {
            aVar.getClass();
            if (Intrinsics.g(str, y.f36596f.n())) {
                aVar.getClass();
                typefaceF = a(y.f36596f, v0Var, i10);
            } else {
                aVar.getClass();
                if (Intrinsics.g(str, y.f36597g.n())) {
                    aVar.getClass();
                    typefaceF = a(y.f36597g, v0Var, i10);
                } else {
                    aVar.getClass();
                    if (Intrinsics.g(str, y.f36598h.n())) {
                        aVar.getClass();
                        typefaceF = a(y.f36598h, v0Var, i10);
                    } else {
                        typefaceF = f(str, v0Var, i10);
                    }
                }
            }
        }
        return q1.f36511a.a(typefaceF, eVar, context);
    }
}