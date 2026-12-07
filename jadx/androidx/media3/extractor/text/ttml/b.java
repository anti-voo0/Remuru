package androidx.media3.extractor.text.ttml;

import android.text.TextUtils;
import androidx.annotation.q0;
import com.google.common.collect.o7;
import com.google.common.collect.y6;
import com.google.common.collect.y9;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TextEmphasis.java */
/* JADX INFO: loaded from: classes3.dex */
final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f56852d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f56853e = -2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f56854f = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final y6<String> f56855g = y6.O("auto", "none");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final y6<String> f56856h = y6.Q("dot", "sesame", "circle");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final y6<String> f56857i = y6.O("filled", "open");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final y6<String> f56858j = y6.Q("after", "before", "outside");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56861c;

    /* JADX INFO: compiled from: TextEmphasis.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private b(int i10, int i11, int i12) {
        this.f56859a = i10;
        this.f56860b = i11;
        this.f56861c = i12;
    }

    @q0
    public static b a(@q0 String str) {
        if (str == null) {
            return null;
        }
        String strG = com.google.common.base.c.g(str.trim());
        if (strG.isEmpty()) {
            return null;
        }
        return b(y6.F(TextUtils.split(strG, f56854f)));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static b b(y6<String> y6Var) {
        byte b10;
        int i10;
        int iHashCode;
        String str = (String) o7.I(y9.n(f56858j, y6Var).iterator(), "outside");
        int iHashCode2 = str.hashCode();
        int i11 = -1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                b10 = (iHashCode2 == 92734940 && str.equals("after")) ? (byte) 0 : (byte) -1;
            } else if (str.equals("outside")) {
                b10 = 1;
            }
        } else if (str.equals("before")) {
            b10 = 2;
        }
        int i12 = b10 != 0 ? b10 != 1 ? 1 : -2 : 2;
        y9.m mVarN = y9.n(f56855g, y6Var);
        if (!mVarN.isEmpty()) {
            String str2 = (String) mVarN.iterator().next();
            int iHashCode3 = str2.hashCode();
            if (iHashCode3 == 3005871) {
                str2.equals("auto");
            } else if (iHashCode3 == 3387192 && str2.equals("none")) {
                i11 = 0;
            }
            return new b(i11, 0, i12);
        }
        y9.m mVarN2 = y9.n(f56857i, y6Var);
        y9.m mVarN3 = y9.n(f56856h, y6Var);
        if (mVarN2.isEmpty() && mVarN3.isEmpty()) {
            return new b(-1, 0, i12);
        }
        String str3 = (String) o7.I(mVarN2.iterator(), "filled");
        int iHashCode4 = str3.hashCode();
        if (iHashCode4 != -1274499742) {
            if (iHashCode4 == 3417674 && str3.equals("open")) {
                i10 = 2;
            }
            String str4 = (String) o7.I(mVarN3.iterator(), "circle");
            iHashCode = str4.hashCode();
            if (iHashCode == -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 && str4.equals("dot")) {
                        i11 = 0;
                    }
                } else if (str4.equals("sesame")) {
                    i11 = 1;
                }
            } else if (str4.equals("circle")) {
                i11 = 2;
            }
            return new b(i11 != 0 ? i11 != 1 ? 1 : 3 : 2, i10, i12);
        }
        str3.equals("filled");
        i10 = 1;
        String str42 = (String) o7.I(mVarN3.iterator(), "circle");
        iHashCode = str42.hashCode();
        if (iHashCode == -1360216880) {
        }
        return new b(i11 != 0 ? i11 != 1 ? 1 : 3 : 2, i10, i12);
    }
}