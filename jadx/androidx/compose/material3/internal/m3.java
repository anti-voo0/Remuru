package androidx.compose.material3.internal;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.runtime.j6;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Strings.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00022\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material3/internal/l3;", "string", "", "b", "(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;", "", "", "formatArgs", "c", "(I[Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Ljava/lang/String;", "a", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material3/internal/Strings_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,273:1\n75#2:274\n75#2:275\n75#2:276\n*S KotlinDebug\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material3/internal/Strings_androidKt\n*L\n32#1:274\n33#1:275\n42#1:276\n*E\n"})
public final class m3 {
    @qd.l
    public static final String a(@qd.l String str, @qd.l Object... objArr) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    @j6
    @qd.l
    @androidx.compose.runtime.q
    public static final String b(int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-907677715, i11, -1, "androidx.compose.material3.internal.getString (Strings.android.kt:30)");
        }
        h0Var.f0(AndroidCompositionLocals_androidKt.b());
        String string = ((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())).getResources().getString(i10);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return string;
    }

    @j6
    @qd.l
    @androidx.compose.runtime.q
    public static final String c(int i10, @qd.l Object[] objArr, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1427268608, i11, -1, "androidx.compose.material3.internal.getString (Strings.android.kt:38)");
        }
        String strB = b(i10, h0Var, i11 & 14);
        Locale localeD = androidx.core.os.g.a((Configuration) h0Var.f0(AndroidCompositionLocals_androidKt.b())).d(0);
        if (localeD == null) {
            localeD = Locale.getDefault();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str = String.format(localeD, strB, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return str;
    }
}