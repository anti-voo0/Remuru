package ib;

import com.sand.server.http.query.f;
import java.util.Map;

/* JADX INFO: compiled from: PathHandlerFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.mortbay.http.a f98581a = new org.mortbay.http.a();

    private Class<c> c(String str) {
        Map.Entry entryA = this.f98581a.a(str);
        if (entryA == null) {
            return null;
        }
        return (Class) entryA.getValue();
    }

    private c d(Class<c> cls) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // ib.d
    public final c a(f fVar) {
        return d(c(fVar.getPath()));
    }

    public void b(String str, Class<? extends c> cls) {
        this.f98581a.put(str, cls);
    }
}