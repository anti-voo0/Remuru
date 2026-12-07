package net.minidev.json.reader;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minidev.json.h;
import net.minidev.json.i;

/* JADX INFO: compiled from: BeansWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class b implements f<Object> {
    @Override // net.minidev.json.reader.f
    public <E> void a(E e10, Appendable appendable, h hVar) throws IOException {
        Method declaredMethod;
        Object objInvoke;
        Class<?> type;
        try {
            hVar.o(appendable);
            boolean z10 = false;
            for (Class<?> superclass = e10.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
                for (Field field : superclass.getDeclaredFields()) {
                    int modifiers = field.getModifiers();
                    if ((modifiers & 152) <= 0) {
                        if ((modifiers & 1) > 0) {
                            objInvoke = field.get(e10);
                        } else {
                            try {
                                declaredMethod = superclass.getDeclaredMethod(i.c(field.getName()), null);
                            } catch (Exception unused) {
                                declaredMethod = null;
                            }
                            if (declaredMethod == null && ((type = field.getType()) == Boolean.TYPE || type == Boolean.class)) {
                                declaredMethod = superclass.getDeclaredMethod(i.d(field.getName()), null);
                            }
                            if (declaredMethod != null) {
                                objInvoke = declaredMethod.invoke(e10, null);
                            }
                        }
                        if (objInvoke != null || !hVar.g()) {
                            if (z10) {
                                hVar.n(appendable);
                            } else {
                                z10 = true;
                            }
                            e.k(field.getName(), objInvoke, appendable, hVar);
                        }
                    }
                }
            }
            hVar.p(appendable);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}