package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.g0;
import retrofit2.f;

/* JADX INFO: compiled from: GsonResponseBodyConverter.java */
/* JADX INFO: loaded from: classes8.dex */
final class c<T> implements f<g0, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f118309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAdapter<T> f118310b;

    c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f118309a = gson;
        this.f118310b = typeAdapter;
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public T a(g0 g0Var) throws IOException {
        JsonReader jsonReaderNewJsonReader = this.f118309a.newJsonReader(g0Var.d());
        try {
            T t10 = (T) this.f118310b.read(jsonReaderNewJsonReader);
            if (jsonReaderNewJsonReader.peek() == JsonToken.END_DOCUMENT) {
                return t10;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            g0Var.close();
        }
    }
}