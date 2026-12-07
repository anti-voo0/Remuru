package androidx.media3.datasource.cache;

import androidx.annotation.q0;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SimpleCacheSpan.java */
/* JADX INFO: loaded from: classes3.dex */
final class t extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f50047g = ".exo";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f50048h = ".v3.exo";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f50049i = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f50050j = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f50051k = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    private t(String str, long j10, long j11, long j12, @q0 File file) {
        super(str, j10, j11, j12, file);
    }

    @q0
    public static t e(File file, long j10, long j11, k kVar) {
        long j12;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = j(file, kVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = f50051k.matcher(name);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strJ = kVar.j(Integer.parseInt(strGroup));
        if (strJ == null) {
            return null;
        }
        if (j10 == -1) {
            j10 = file2.length();
        }
        long j13 = j10;
        if (j13 == 0) {
            return null;
        }
        String strGroup2 = matcher.group(2);
        strGroup2.getClass();
        long j14 = Long.parseLong(strGroup2);
        if (j11 == -9223372036854775807L) {
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            j12 = Long.parseLong(strGroup3);
        } else {
            j12 = j11;
        }
        return new t(strJ, j14, j13, j12, file2);
    }

    @q0
    public static t f(File file, long j10, k kVar) {
        return e(file, j10, -9223372036854775807L, kVar);
    }

    public static t g(String str, long j10, long j11) {
        return new t(str, j10, j11, -9223372036854775807L, null);
    }

    public static t h(String str, long j10) {
        return new t(str, j10, -1L, -9223372036854775807L, null);
    }

    public static File i(File file, int i10, long j10, long j11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(".");
        sb2.append(j10);
        sb2.append(".");
        return new File(file, android.support.v4.media.session.b.a(sb2, j11, ".v3.exo"));
    }

    @q0
    private static File j(File file, k kVar) {
        String strGroup;
        String name = file.getName();
        Matcher matcher = f50050j.matcher(name);
        if (matcher.matches()) {
            String strGroup2 = matcher.group(1);
            strGroup2.getClass();
            strGroup = r1.P2(strGroup2);
        } else {
            matcher = f50049i.matcher(name);
            if (matcher.matches()) {
                strGroup = matcher.group(1);
                strGroup.getClass();
            } else {
                strGroup = null;
            }
        }
        if (strGroup != null) {
            File parentFile = file.getParentFile();
            parentFile.getClass();
            int iE = kVar.e(strGroup);
            String strGroup3 = matcher.group(2);
            strGroup3.getClass();
            long j10 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(3);
            strGroup4.getClass();
            File fileI = i(parentFile, iE, j10, Long.parseLong(strGroup4));
            if (file.renameTo(fileI)) {
                return fileI;
            }
        }
        return null;
    }

    public t d(File file, long j10) {
        j0.g0(this.f49963d);
        return new t(this.f49960a, this.f49961b, this.f49962c, j10, file);
    }
}