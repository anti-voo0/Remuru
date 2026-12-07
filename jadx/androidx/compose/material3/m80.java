package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimePicker.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/g80;", "a", "(Landroidx/compose/runtime/h0;I)I", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.android.kt\nandroidx/compose/material3/TimePicker_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,34:1\n75#2:35\n*S KotlinDebug\n*F\n+ 1 TimePicker.android.kt\nandroidx/compose/material3/TimePicker_androidKt\n*L\n27#1:35\n*E\n"})
public final class m80 {
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public static final int a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        int iB;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-721362352, i10, -1, "androidx.compose.material3.defaultTimePickerLayoutType (TimePicker.android.kt:26)");
        }
        Configuration configuration = (Configuration) h0Var.f0(AndroidCompositionLocals_androidKt.b());
        if (configuration.screenHeightDp < configuration.screenWidthDp) {
            g80.f22188b.getClass();
            iB = g80.a();
        } else {
            g80.f22188b.getClass();
            iB = g80.b();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return iB;
    }
}