package h8;

import com.qiniu.android.http.d;

/* JADX INFO: compiled from: Configuration.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f98360b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f98359a = "https://pipeline.qiniu.com";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f98361c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f98362d = 10;

    public static a b(a aVar) {
        if (aVar == null) {
            return new a();
        }
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException unused) {
            return new a();
        }
    }

    public a a() throws CloneNotSupportedException {
        return (a) super.clone();
    }

    public Object clone() throws CloneNotSupportedException {
        return (a) super.clone();
    }
}