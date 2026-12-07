package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x {
    public static Iterator a(Iterable iterable, String str, Function1 function1, String str2) {
        Intrinsics.p(iterable, str);
        Intrinsics.p(function1, str2);
        return iterable.iterator();
    }
}