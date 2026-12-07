package androidx.media3.container;

import androidx.annotation.q0;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.material3.ob;
import androidx.fragment.app.v0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import com.google.common.base.a0;
import com.google.common.base.j0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MdtaMetadataEntry.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements g1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f49494e = "com.android.capture.fps";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f49495f = "auxiliary.tracks.offset";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f49496g = "auxiliary.tracks.length";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f49497h = "auxiliary.tracks.map";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f49498i = "auxiliary.tracks.interleaved";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte f49499j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final byte f49500k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f49501l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f49502m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f49503n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f49504o = 23;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f49505p = 67;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f49506q = 75;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f49507r = 78;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f49509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f49510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f49511d;

    public b(String str, byte[] bArr, int i10) {
        this(str, bArr, 0, i10);
    }

    private static String e(List<Integer> list) {
        StringBuilder sbA = ob.a("track types = ");
        a0.o(StringUtil.COMMA).f(sbA, list);
        return sbA.toString();
    }

    private static void f(String str, byte[] bArr, int i10) {
        boolean z10;
        byte b10;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i10 == 23 && bArr.length == 4) {
                    z10 = true;
                }
                j0.d(z10);
                break;
            case "auxiliary.tracks.interleaved":
                if (i10 == 75 && bArr.length == 1 && ((b10 = bArr[0]) == 0 || b10 == 1)) {
                    z10 = true;
                }
                j0.d(z10);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i10 == 78 && bArr.length == 8) {
                    z10 = true;
                }
                j0.d(z10);
                break;
            case "auxiliary.tracks.map":
                j0.d(i10 == 0);
                break;
        }
    }

    public List<Integer> d() {
        j0.h0(this.f49508a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte b10 = this.f49509b[1];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < b10; i10++) {
            arrayList.add(Integer.valueOf(this.f49509b[i10 + 2]));
        }
        return arrayList;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f49508a.equals(bVar.f49508a) && Arrays.equals(this.f49509b, bVar.f49509b) && this.f49510c == bVar.f49510c && this.f49511d == bVar.f49511d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((Arrays.hashCode(this.f49509b) + k0.a(this.f49508a, 527, 31)) * 31) + this.f49510c) * 31) + this.f49511d;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String strE;
        int i10 = this.f49511d;
        if (i10 != 0) {
            strE = i10 != 1 ? i10 != 23 ? i10 != 67 ? i10 != 75 ? i10 != 78 ? r1.L2(this.f49509b) : String.valueOf(new s0(this.f49509b).b0()) : String.valueOf(Byte.toUnsignedInt(this.f49509b[0])) : String.valueOf(com.google.common.primitives.l.k(this.f49509b)) : String.valueOf(Float.intBitsToFloat(com.google.common.primitives.l.k(this.f49509b))) : r1.W(this.f49509b);
        } else if (this.f49508a.equals("auxiliary.tracks.map")) {
            strE = e(d());
        }
        return v0.a(new StringBuilder("mdta: key="), this.f49508a, ", value=", strE);
    }

    public b(String str, byte[] bArr, int i10, int i11) {
        f(str, bArr, i11);
        this.f49508a = str;
        this.f49509b = bArr;
        this.f49510c = i10;
        this.f49511d = i11;
    }
}