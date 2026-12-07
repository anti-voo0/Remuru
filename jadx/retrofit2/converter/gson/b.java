package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.e0;
import okhttp3.x;
import okio.l;
import retrofit2.f;

/* JADX INFO: compiled from: GsonRequestBodyConverter.java */
/* JADX INFO: loaded from: classes8.dex */
final class b<T> implements f<T, e0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x f118305c = x.h("application/json; charset=UTF-8");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f118306d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Gson f118307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypeAdapter<T> f118308b;

    b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f118307a = gson;
        this.f118308b = typeAdapter;
    }

    @Override // retrofit2.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 a(T t10) throws IOException {
        l lVar = new l();
        JsonWriter jsonWriterNewJsonWriter = this.f118307a.newJsonWriter(new OutputStreamWriter(lVar.M4(), f118306d));
        this.f118308b.write(jsonWriterNewJsonWriter, t10);
        jsonWriterNewJsonWriter.close();
        return e0.f114707a.e(f118305c, lVar.j2());
    }
}