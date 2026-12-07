package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ContentMetadataMutations.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f50021a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f50022b = new ArrayList();

    @y5.a
    private m a(String str, Object obj) {
        Map<String, Object> map = this.f50021a;
        str.getClass();
        obj.getClass();
        map.put(str, obj);
        this.f50022b.remove(str);
        return this;
    }

    public static m h(m mVar, long j10) {
        return mVar.e("exo_len", j10);
    }

    public static m i(m mVar, @q0 Uri uri) {
        return uri == null ? mVar.d("exo_redir") : mVar.f("exo_redir", uri.toString());
    }

    public Map<String, Object> b() {
        HashMap map = new HashMap(this.f50021a);
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                entry.setValue(Arrays.copyOf(bArr, bArr.length));
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public List<String> c() {
        return Collections.unmodifiableList(new ArrayList(this.f50022b));
    }

    @y5.a
    public m d(String str) {
        this.f50022b.add(str);
        this.f50021a.remove(str);
        return this;
    }

    @y5.a
    public m e(String str, long j10) {
        a(str, Long.valueOf(j10));
        return this;
    }

    @y5.a
    public m f(String str, String str2) {
        a(str, str2);
        return this;
    }

    @y5.a
    public m g(String str, byte[] bArr) {
        a(str, Arrays.copyOf(bArr, bArr.length));
        return this;
    }
}