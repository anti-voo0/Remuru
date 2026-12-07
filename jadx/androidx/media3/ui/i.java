package androidx.media3.ui;

import android.graphics.Color;
import androidx.media3.common.util.r1;

/* JADX INFO: compiled from: HtmlUtils.java */
/* JADX INFO: loaded from: classes3.dex */
final class i {
    private i() {
    }

    public static String a(String str) {
        return androidx.camera.camera2.internal.compat.f0.a(".", str, ",.", str, " *");
    }

    public static String b(@androidx.annotation.l int i10) {
        return r1.V("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i10)), Integer.valueOf(Color.green(i10)), Integer.valueOf(Color.blue(i10)), Double.valueOf(((double) Color.alpha(i10)) / 255.0d));
    }
}