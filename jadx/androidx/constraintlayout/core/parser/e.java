package androidx.constraintlayout.core.parser;

import androidx.annotation.o0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: CLElement.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static int f39551f = 80;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static int f39552g = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f39553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f39554b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f39555c = Long.MAX_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected c f39556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39557e;

    public e(char[] cArr) {
        this.f39553a = cArr;
    }

    public void B(c cVar) {
        this.f39556d = cVar;
    }

    public void E(long j10) {
        if (this.f39555c != Long.MAX_VALUE) {
            return;
        }
        this.f39555c = j10;
        if (i.f39562d) {
            System.out.println("closing " + hashCode() + " -> " + this);
        }
        c cVar = this.f39556d;
        if (cVar != null) {
            cVar.Q(this);
        }
    }

    public void G(int i10) {
        this.f39557e = i10;
    }

    public void J(long j10) {
        this.f39554b = j10;
    }

    protected String M(int i10, int i11) {
        return "";
    }

    protected String O() {
        return "";
    }

    protected void b(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append(StringUtil.SPACE);
        }
    }

    @Override // 
    @o0
    /* JADX INFO: renamed from: c */
    public e clone() {
        try {
            return (e) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public String e() {
        String str = new String(this.f39553a);
        if (str.length() < 1) {
            return "";
        }
        long j10 = this.f39555c;
        if (j10 != Long.MAX_VALUE) {
            long j11 = this.f39554b;
            if (j10 >= j11) {
                return str.substring((int) j11, ((int) j10) + 1);
            }
        }
        long j12 = this.f39554b;
        return str.substring((int) j12, ((int) j12) + 1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f39554b == eVar.f39554b && this.f39555c == eVar.f39555c && this.f39557e == eVar.f39557e && Arrays.equals(this.f39553a, eVar.f39553a)) {
            return Objects.equals(this.f39556d, eVar.f39556d);
        }
        return false;
    }

    public e f() {
        return this.f39556d;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f39553a) * 31;
        long j10 = this.f39554b;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f39555c;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        c cVar = this.f39556d;
        return ((i11 + (cVar != null ? cVar.hashCode() : 0)) * 31) + this.f39557e;
    }

    protected String i() {
        return i.f39562d ? android.support.v4.media.c.a(new StringBuilder(), q(), " -> ") : "";
    }

    public long j() {
        return this.f39555c;
    }

    public float l() {
        if (this instanceof g) {
            return ((g) this).l();
        }
        return Float.NaN;
    }

    public int m() {
        if (this instanceof g) {
            return ((g) this).m();
        }
        return 0;
    }

    public int n() {
        return this.f39557e;
    }

    public long o() {
        return this.f39554b;
    }

    protected String q() {
        String string = getClass().toString();
        return string.substring(string.lastIndexOf(46) + 1);
    }

    public boolean s() {
        char[] cArr = this.f39553a;
        return cArr != null && cArr.length >= 1;
    }

    public boolean t() {
        return this.f39555c != Long.MAX_VALUE;
    }

    public String toString() {
        long j10 = this.f39554b;
        long j11 = this.f39555c;
        if (j10 > j11 || j11 == Long.MAX_VALUE) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getClass());
            sb2.append(" (INVALID, ");
            sb2.append(this.f39554b);
            sb2.append("-");
            return android.support.v4.media.session.b.a(sb2, this.f39555c, ")");
        }
        String strSubstring = new String(this.f39553a).substring((int) this.f39554b, ((int) this.f39555c) + 1);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(q());
        sb3.append(" (");
        sb3.append(this.f39554b);
        sb3.append(" : ");
        d.a(sb3, this.f39555c, ") <<", strSubstring);
        sb3.append(">>");
        return sb3.toString();
    }

    public boolean w() {
        return this.f39554b > -1;
    }

    public boolean x() {
        return this.f39554b == -1;
    }
}