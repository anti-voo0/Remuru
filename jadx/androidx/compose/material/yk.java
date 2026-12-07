package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.material.xk;
import androidx.compose.material.yg;
import androidx.compose.ui.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Strings.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material/xk;", "string", "", "a", "(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,42:1\n75#2:43\n75#2:44\n*S KotlinDebug\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n*L\n27#1:43\n28#1:44\n*E\n"})
public final class yk {
    @androidx.compose.runtime.internal.k0(endOffset = 1765, key = -726638443, startOffset = v.b.f39388o)
    @qd.l
    @androidx.compose.runtime.q
    public static final String a(int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        String string;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-726638443, i11, -1, "androidx.compose.material.getString (Strings.android.kt:25)");
        }
        h0Var.f0(AndroidCompositionLocals_androidKt.b());
        Resources resources = ((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())).getResources();
        xk.a aVar = xk.f19830b;
        aVar.getClass();
        if (i10 == xk.f19831c) {
            string = resources.getString(i0.c.f33545i);
        } else {
            aVar.getClass();
            if (i10 == xk.f19832d) {
                string = resources.getString(i0.c.f33538b);
            } else {
                aVar.getClass();
                if (i10 == xk.f19833e) {
                    string = resources.getString(i0.c.f33539c);
                } else {
                    aVar.getClass();
                    if (i10 == xk.f19834f) {
                        string = resources.getString(i0.c.f33540d);
                    } else {
                        aVar.getClass();
                        if (i10 == xk.f19835g) {
                            string = resources.getString(i0.c.f33542f);
                        } else {
                            aVar.getClass();
                            if (i10 == xk.f19836h) {
                                string = resources.getString(i0.c.f33548l);
                            } else {
                                aVar.getClass();
                                if (i10 == xk.f19837i) {
                                    string = resources.getString(i0.c.f33547k);
                                } else {
                                    aVar.getClass();
                                    string = i10 == xk.f19838j ? resources.getString(yg.a.f19928a) : "";
                                }
                            }
                        }
                    }
                }
            }
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return string;
    }
}