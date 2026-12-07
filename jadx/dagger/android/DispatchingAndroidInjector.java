package dagger.android;

import dagger.android.d;
import dagger.internal.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class DispatchingAndroidInjector<T> implements d<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f96450b = "No injector factory bound for Class<%s>";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f96451c = "No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, wb.c<d.b<?>>> f96452a;

    public static final class InvalidInjectorBindingException extends RuntimeException {
        InvalidInjectorBindingException(String message, ClassCastException cause) {
            super(message, cause);
        }
    }

    @wb.a
    DispatchingAndroidInjector(Map<Class<?>, wb.c<d.b<?>>> injectorFactoriesWithClassKeys, Map<String, wb.c<d.b<?>>> injectorFactoriesWithStringKeys) {
        this.f96452a = n(injectorFactoriesWithClassKeys, injectorFactoriesWithStringKeys);
    }

    private String l(T instance) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = instance.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (this.f96452a.containsKey(superclass.getCanonicalName())) {
                arrayList.add(superclass.getCanonicalName());
            }
        }
        return arrayList.isEmpty() ? String.format("No injector factory bound for Class<%s>", instance.getClass().getCanonicalName()) : String.format("No injector factory bound for Class<%1$s>. Injector factories were bound for supertypes of %1$s: %2$s. Did you mean to bind an injector factory for the subtype?", instance.getClass().getCanonicalName(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <C, V> Map<String, wb.c<d.b<?>>> n(Map<Class<? extends C>, V> classKeyedMap, Map<String, V> stringKeyedMap) {
        if (classKeyedMap.isEmpty()) {
            return stringKeyedMap;
        }
        LinkedHashMap linkedHashMapD = dagger.internal.d.d(stringKeyedMap.size() + classKeyedMap.size());
        linkedHashMapD.putAll(stringKeyedMap);
        for (Map.Entry<Class<? extends C>, V> entry : classKeyedMap.entrySet()) {
            linkedHashMapD.put(entry.getKey().getName(), entry.getValue());
        }
        return Collections.unmodifiableMap(linkedHashMapD);
    }

    @Override // dagger.android.d
    public void k(T instance) {
        if (!m(instance)) {
            throw new IllegalArgumentException(l(instance));
        }
    }

    @y5.a
    public boolean m(T instance) {
        wb.c<d.b<?>> cVar = this.f96452a.get(instance.getClass().getName());
        if (cVar == null) {
            return false;
        }
        d.b<?> bVar = cVar.get();
        try {
            d<?> dVarCreate = bVar.create(instance);
            s.d(dVarCreate, "%s.create(I) should not return null.", bVar.getClass());
            dVarCreate.k(instance);
            return true;
        } catch (ClassCastException e10) {
            throw new InvalidInjectorBindingException(String.format("%s does not implement AndroidInjector.Factory<%s>", bVar.getClass().getCanonicalName(), instance.getClass().getCanonicalName()), (Throwable) e10);
        }
    }
}