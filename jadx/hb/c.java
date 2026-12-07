package hb;

import com.sand.server.http.handlers.annotation.f;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: HMethodParser.java */
/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: compiled from: HMethodParser.java */
    public interface a {
        void a(String str, int i10, boolean z10);

        void b(String str, String str2, boolean z10);

        void c(String str, long j10, boolean z10);
    }

    public void a(Method method, a aVar) {
        if (method == null || !method.isAnnotationPresent(com.sand.server.http.handlers.annotation.b.class)) {
            throw new IllegalStateException("NOT HMethod annotationed.");
        }
        for (com.sand.server.http.handlers.annotation.d[] dVarArr : method.getParameterAnnotations()) {
            if (dVarArr != null) {
                for (com.sand.server.http.handlers.annotation.d dVar : dVarArr) {
                    Class<? extends Annotation> clsAnnotationType = dVar.annotationType();
                    if (clsAnnotationType == com.sand.server.http.handlers.annotation.d.class) {
                        com.sand.server.http.handlers.annotation.d dVar2 = dVar;
                        aVar.a(dVar2.key(), dVar2.def(), dVar2.fn());
                    } else if (clsAnnotationType == com.sand.server.http.handlers.annotation.e.class) {
                        com.sand.server.http.handlers.annotation.e eVar = (com.sand.server.http.handlers.annotation.e) dVar;
                        aVar.c(eVar.key(), eVar.def(), eVar.fn());
                    } else if (clsAnnotationType == f.class) {
                        f fVar = (f) dVar;
                        aVar.b(fVar.key(), fVar.def(), fVar.fn());
                    }
                }
            }
        }
    }
}