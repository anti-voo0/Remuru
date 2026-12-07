package w0;

import android.content.res.Resources;
import androidx.annotation.g1;
import androidx.annotation.t0;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j6;
import androidx.compose.runtime.q;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: StringResources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u000b\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\r\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u000f\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "id", "", "d", "(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;", "", "", "formatArgs", "e", "(I[Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Ljava/lang/String;", "c", "(ILandroidx/compose/runtime/h0;I)[Ljava/lang/String;", "count", "a", "(IILandroidx/compose/runtime/h0;I)Ljava/lang/String;", "b", "(II[Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Ljava/lang/String;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringResources.android.kt\nandroidx/compose/ui/res/StringResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,89:1\n75#2:90\n75#2:91\n75#2:92\n75#2:93\n75#2:94\n*S KotlinDebug\n*F\n+ 1 StringResources.android.kt\nandroidx/compose/ui/res/StringResources_androidKt\n*L\n35#1:90\n48#1:91\n60#1:92\n73#1:93\n87#1:94\n*E\n"})
public final class h {
    @k0(endOffset = 2140, key = 1784741530, startOffset = 2008)
    @l
    @j6
    @q
    public static final String a(@t0 int i10, int i11, @m h0 h0Var, int i12) {
        if (j0.G()) {
            j0.Q(1784741530, i12, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:71)");
        }
        String quantityString = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getQuantityString(i10, i11);
        if (j0.G()) {
            j0.P();
        }
        return quantityString;
    }

    @k0(endOffset = 2600, key = 523207213, startOffset = 2431)
    @l
    @j6
    @q
    public static final String b(@t0 int i10, int i11, @l Object[] objArr, @m h0 h0Var, int i12) {
        if (j0.G()) {
            j0.Q(523207213, i12, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:85)");
        }
        String quantityString = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getQuantityString(i10, i11, Arrays.copyOf(objArr, objArr.length));
        if (j0.G()) {
            j0.P();
        }
        return quantityString;
    }

    @k0(endOffset = 1805, key = 1562162650, startOffset = 1691)
    @l
    @j6
    @q
    public static final String[] c(@androidx.annotation.e int i10, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(1562162650, i11, -1, "androidx.compose.ui.res.stringArrayResource (StringResources.android.kt:58)");
        }
        String[] stringArray = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getStringArray(i10);
        if (j0.G()) {
            j0.P();
        }
        return stringArray;
    }

    @k0(endOffset = 1168, key = 1223887937, startOffset = 1070)
    @l
    @j6
    @q
    public static final String d(@g1 int i10, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(1223887937, i11, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:33)");
        }
        String string = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getString(i10);
        if (j0.G()) {
            j0.P();
        }
        return string;
    }

    @k0(endOffset = 1526, key = 2071230100, startOffset = 1391)
    @l
    @j6
    @q
    public static final String e(@g1 int i10, @l Object[] objArr, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(2071230100, i11, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:46)");
        }
        String string = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getString(i10, Arrays.copyOf(objArr, objArr.length));
        if (j0.G()) {
            j0.P();
        }
        return string;
    }
}