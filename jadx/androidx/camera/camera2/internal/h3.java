package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.camera2.internal.f1;
import androidx.camera.core.impl.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CaptureCallbackConverter.java */
/* JADX INFO: loaded from: classes.dex */
final class h3 {
    private h3() {
    }

    static CameraCaptureSession.CaptureCallback a(androidx.camera.core.impl.r rVar) {
        if (rVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(rVar, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : new f1.a(arrayList);
    }

    static void b(androidx.camera.core.impl.r rVar, List<CameraCaptureSession.CaptureCallback> list) {
        if (rVar instanceof s.a) {
            Iterator<androidx.camera.core.impl.r> it = ((s.a) rVar).f().iterator();
            while (it.hasNext()) {
                b(it.next(), list);
            }
        } else if (rVar instanceof g3) {
            list.add(((g3) rVar).g());
        } else {
            list.add(new f3(rVar));
        }
    }
}