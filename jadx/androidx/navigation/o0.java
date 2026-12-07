package androidx.navigation;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o0 {
    public static String a(String str) {
        String string = UUID.randomUUID().toString();
        Intrinsics.o(string, str);
        return string;
    }
}