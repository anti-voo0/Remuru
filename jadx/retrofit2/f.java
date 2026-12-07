package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.e0;
import okhttp3.g0;

/* JADX INFO: compiled from: Converter.java */
/* JADX INFO: loaded from: classes8.dex */
public interface f<F, T> {

    /* JADX INFO: compiled from: Converter.java */
    public static abstract class a {
        protected static Type a(int i10, ParameterizedType parameterizedType) {
            return x.g(i10, parameterizedType);
        }

        protected static Class<?> b(Type type) {
            return x.h(type);
        }

        @tb.h
        public f<?, e0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, t tVar) {
            return null;
        }

        @tb.h
        public f<g0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
            return null;
        }

        @tb.h
        public f<?, String> e(Type type, Annotation[] annotationArr, t tVar) {
            return null;
        }
    }

    @tb.h
    T a(F f10) throws IOException;
}