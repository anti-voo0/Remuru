package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.g0;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import retrofit2.f;

/* JADX INFO: compiled from: OptionalConverterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
@IgnoreJRERequirement
final class n extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final f.a f118372a = new n();

    /* JADX INFO: compiled from: OptionalConverterFactory.java */
    @IgnoreJRERequirement
    static final class a<T> implements f<g0, Optional<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f<g0, T> f118373a;

        a(f<g0, T> fVar) {
            this.f118373a = fVar;
        }

        @Override // retrofit2.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Optional<T> a(g0 g0Var) throws IOException {
            return Optional.ofNullable(this.f118373a.a(g0Var));
        }
    }

    n() {
    }

    @Override // retrofit2.f.a
    @tb.h
    public f<g0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
        if (x.h(type) != Optional.class) {
            return null;
        }
        return new a(tVar.n(x.g(0, (ParameterizedType) type), annotationArr));
    }
}