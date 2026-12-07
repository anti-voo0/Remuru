package d7;

import android.os.Trace;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.d;
import com.google.firebase.components.g;
import com.google.firebase.components.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ComponentMonitor.java */
/* JADX INFO: loaded from: classes5.dex */
public class b implements i {
    public static Object b(String str, com.google.firebase.components.c cVar, d dVar) {
        try {
            Trace.beginSection(str);
            return cVar.k().a(dVar);
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.google.firebase.components.i
    public List<com.google.firebase.components.c<?>> a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final com.google.firebase.components.c cVarZ : componentRegistrar.getComponents()) {
            final String strL = cVarZ.l();
            if (strL != null) {
                cVarZ = cVarZ.z(new g() { // from class: d7.a
                    @Override // com.google.firebase.components.g
                    public final Object a(d dVar) {
                        return b.b(strL, cVarZ, dVar);
                    }
                });
            }
            arrayList.add(cVarZ);
        }
        return arrayList;
    }
}