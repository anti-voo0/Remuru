package androidx.camera.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b1 {
    public static /* synthetic */ List a(Object[] objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        int length = objArr.length;
        int iA = 0;
        while (iA < length) {
            Object obj = objArr[iA];
            iA = g1.a(obj, arrayList, obj, iA, 1);
        }
        return Collections.unmodifiableList(arrayList);
    }
}