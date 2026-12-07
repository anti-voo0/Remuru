package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class j {
    public static Iterator a(Sequence sequence, String str, Function1 function1, String str2) {
        Intrinsics.p(sequence, str);
        Intrinsics.p(function1, str2);
        return sequence.iterator();
    }
}