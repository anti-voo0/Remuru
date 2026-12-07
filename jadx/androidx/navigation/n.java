package androidx.navigation;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n {
    public static boolean a(Bundle bundle, String str, String str2, String str3, String str4) {
        Intrinsics.p(bundle, str);
        Intrinsics.p(str2, str3);
        return bundle.containsKey(str4);
    }
}