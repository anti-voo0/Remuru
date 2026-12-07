package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.e0;
import okhttp3.g0;
import retrofit2.f;
import retrofit2.t;

/* JADX INFO: compiled from: GsonConverterFactory.java */
/* JADX INFO: loaded from: classes8.dex */
public final class a extends f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f118304a;

    private a(Gson gson) {
        this.f118304a = gson;
    }

    public static a f() {
        return g(new Gson());
    }

    public static a g(Gson gson) {
        if (gson != null) {
            return new a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // retrofit2.f.a
    public f<?, e0> c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, t tVar) {
        return new b(this.f118304a, this.f118304a.getAdapter(TypeToken.get(type)));
    }

    @Override // retrofit2.f.a
    public f<g0, ?> d(Type type, Annotation[] annotationArr, t tVar) {
        return new c(this.f118304a, this.f118304a.getAdapter(TypeToken.get(type)));
    }
}