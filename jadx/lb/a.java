package lb;

import android.text.TextUtils;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: ResumableInfo.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f111211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f111212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f111213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f111214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f111215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashSet<C1209a> f111216f = new HashSet<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f111217g;

    /* JADX INFO: renamed from: lb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ResumableInfo.java */
    public static class C1209a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f111218a;

        public C1209a(int i10) {
            this.f111218a = i10;
        }

        public boolean equals(Object obj) {
            return (obj instanceof C1209a) && ((C1209a) obj).f111218a == this.f111218a;
        }

        public int hashCode() {
            return this.f111218a;
        }
    }

    public boolean a() {
        int iCeil = (int) Math.ceil(this.f111212b / ((double) this.f111211a));
        for (int i10 = 1; i10 < iCeil + 1; i10++) {
            if (!this.f111216f.contains(new C1209a(i10))) {
                return false;
            }
        }
        File file = new File(this.f111217g);
        file.renameTo(new File(file.getAbsolutePath().substring(0, file.getAbsolutePath().length() - 5)));
        return true;
    }

    public boolean b() {
        return (this.f111211a < 0 || this.f111212b < 0 || TextUtils.isEmpty(this.f111213c) || TextUtils.isEmpty(this.f111214d) || TextUtils.isEmpty(this.f111215e)) ? false : true;
    }
}