package lb;

import android.support.v4.media.c;
import com.sand.common.ServerCustom;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;

/* JADX INFO: compiled from: ResumableInfoStorage.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f111219b = c.a(new StringBuilder("/data/data/"), ServerCustom.PACKAGE_NAME, "/resumable.storage");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f111220c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, a> f111221a;

    private b() {
        this.f111221a = null;
        this.f111221a = c();
    }

    public static synchronized b b() {
        try {
            if (f111220c == null) {
                f111220c = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f111220c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.HashMap<java.lang.String, lb.a>] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ObjectInputStream] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    private HashMap<String, a> c() throws Throwable {
        ObjectInputStream objectInputStream;
        ?? file = new File(f111219b);
        if (!file.exists()) {
            return new HashMap<>();
        }
        ?? e10 = 0;
        e10 = 0;
        ObjectInputStream objectInputStream2 = null;
        try {
            try {
                try {
                    objectInputStream = new ObjectInputStream(new FileInputStream((File) file));
                } catch (IOException e11) {
                    e10 = e11;
                    e10.printStackTrace();
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            HashMap map = (HashMap) objectInputStream.readObject();
            objectInputStream.close();
            file = map;
        } catch (Exception e13) {
            e = e13;
            objectInputStream2 = objectInputStream;
            e.printStackTrace();
            HashMap map2 = new HashMap();
            objectInputStream2.close();
            file = map2;
            e10 = objectInputStream2;
        } catch (Throwable th2) {
            th = th2;
            e10 = objectInputStream;
            try {
                e10.close();
            } catch (IOException e14) {
                e14.printStackTrace();
            }
            throw th;
        }
        return file;
    }

    private void f(HashMap<String, a> map) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                try {
                    objectOutputStream = new ObjectOutputStream(new FileOutputStream(f111219b));
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            objectOutputStream.writeObject(map);
            objectOutputStream.close();
        } catch (Exception e12) {
            e = e12;
            objectOutputStream2 = objectOutputStream;
            e.printStackTrace();
            if (objectOutputStream2 != null) {
                objectOutputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream2 = objectOutputStream;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (Exception e13) {
                    e13.printStackTrace();
                }
            }
            throw th;
        }
    }

    public synchronized a a(int i10, long j10, String str, String str2, String str3, String str4) {
        a aVar;
        aVar = this.f111221a.get(str + str4);
        if (aVar == null) {
            aVar = new a();
            aVar.f111211a = i10;
            aVar.f111212b = j10;
            aVar.f111213c = str;
            aVar.f111214d = str2;
            aVar.f111215e = str3;
            aVar.f111217g = str4;
            this.f111221a.put(str + str4, aVar);
        }
        return aVar;
    }

    public void d(a aVar) {
        this.f111221a.remove(aVar.f111213c + aVar.f111217g);
    }

    public void e(a aVar) {
    }
}