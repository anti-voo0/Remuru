package p8;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: PublicFieldScanner.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: p8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PublicFieldScanner.java */
    public interface InterfaceC1296a {
        void a(Field field, String key, Object value) throws Exception;
    }

    public void a(Object object, InterfaceC1296a callback) throws Exception {
        for (Field field : object.getClass().getFields()) {
            int modifiers = field.getModifiers();
            if (Modifier.isPublic(modifiers) && !Modifier.isStatic(modifiers)) {
                callback.a(field, field.getName(), field.get(object));
            }
        }
    }
}