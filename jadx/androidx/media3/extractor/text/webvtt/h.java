package androidx.media3.extractor.text.webvtt;

import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: WebvttParserUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f57159b = "WEBVTT";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f57158a = Pattern.compile("^NOTE([ \t].*)?$");

    private h() {
    }

    @q0
    public static Matcher a(s0 s0Var) {
        String strE;
        while (true) {
            s0Var.getClass();
            String strE2 = s0Var.E(StandardCharsets.UTF_8);
            if (strE2 == null) {
                return null;
            }
            if (f57158a.matcher(strE2).matches()) {
                do {
                    strE = s0Var.E(StandardCharsets.UTF_8);
                    if (strE != null) {
                    }
                } while (!strE.isEmpty());
            } else {
                Matcher matcher = e.f57107f.matcher(strE2);
                if (matcher.matches()) {
                    return matcher;
                }
            }
        }
    }

    public static boolean b(s0 s0Var) {
        s0Var.getClass();
        String strE = s0Var.E(StandardCharsets.UTF_8);
        return strE != null && strE.startsWith("WEBVTT");
    }

    public static float c(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long d(String str) {
        String[] strArrA2 = r1.A2(str, "\\.");
        long j10 = 0;
        for (String str2 : strArrA2[0].split(":", -1)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrA2.length == 2) {
            String strTrim = strArrA2[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(strTrim));
            }
            j11 += Long.parseLong(strTrim);
        }
        return j11 * 1000;
    }

    public static void e(s0 s0Var) throws ParserException {
        int iG = s0Var.g();
        if (b(s0Var)) {
            return;
        }
        s0Var.j0(iG);
        throw ParserException.a("Expected WEBVTT. Got " + s0Var.E(StandardCharsets.UTF_8), null);
    }
}