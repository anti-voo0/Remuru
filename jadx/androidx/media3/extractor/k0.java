package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.collect.mb;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: GaplessInfoHolder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class k0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f55550c = "com.apple.iTunes";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f55551d = "iTunSMPB";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f55552e = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55553a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f55554b = -1;

    public static /* synthetic */ boolean b(androidx.media3.extractor.metadata.id3.k kVar) {
        return kVar.f55678b.equals("com.apple.iTunes") && kVar.f55679c.equals("iTunSMPB");
    }

    private boolean d(String str) {
        Matcher matcher = f55552e.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            r1.o(strGroup);
            int i10 = Integer.parseInt(strGroup, 16);
            int i11 = Integer.parseInt(matcher.group(2), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f55553a = i10;
            this.f55554b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean c() {
        return (this.f55553a == -1 || this.f55554b == -1) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean e(androidx.media3.common.g1 g1Var) {
        mb it = g1Var.i(androidx.media3.extractor.metadata.id3.e.class, new i0()).iterator();
        while (it.hasNext()) {
            if (d(((androidx.media3.extractor.metadata.id3.e) it.next()).f55649d)) {
                return true;
            }
        }
        mb it2 = g1Var.i(androidx.media3.extractor.metadata.id3.k.class, new j0()).iterator();
        while (it2.hasNext()) {
            if (d(((androidx.media3.extractor.metadata.id3.k) it2.next()).f55680d)) {
                return true;
            }
        }
        return false;
    }
}