package a8;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RomUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\rJ\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0015"}, d2 = {"La8/f;", "", "<init>", "()V", "", "g", "()D", "", "propName", "h", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "()Z", "d", "c", "a", "e", "f", "Ljava/lang/String;", "TAG", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f59b = "RomUtils--->";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final f f58a = new f();

    private f() {
    }

    @JvmStatic
    public static final double g() throws Throwable {
        try {
            String strH = h("ro.build.version.emui");
            Intrinsics.m(strH);
            String strSubstring = strH.substring(StringsKt.J3(strH, "_", 0, false, 6, null) + 1);
            Intrinsics.o(strSubstring, "(this as java.lang.String).substring(startIndex)");
            return Double.parseDouble(strSubstring);
        } catch (Exception e10) {
            e10.printStackTrace();
            return 4.0d;
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0035: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:54), block:B:8:0x0035 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @JvmStatic
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String h(@l String propName) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Intrinsics.p(propName, "propName");
        BufferedReader bufferedReader3 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(Intrinsics.C("getprop ", propName)).getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    Intrinsics.o(line, "input.readLine()");
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                    } catch (IOException unused) {
                    }
                    return line;
                } catch (Exception unused2) {
                    Intrinsics.C("Unable to read sysprop ", propName);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader3 = bufferedReader2;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader3 != null) {
            }
            throw th;
        }
    }

    public final boolean a() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.o(MANUFACTURER, "MANUFACTURER");
        if (StringsKt.n3(MANUFACTURER, "QiKU", false, 2, null)) {
            return true;
        }
        Intrinsics.o(MANUFACTURER, "MANUFACTURER");
        return StringsKt.n3(MANUFACTURER, "360", false, 2, null);
    }

    public final boolean b() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.o(MANUFACTURER, "MANUFACTURER");
        return StringsKt.n3(MANUFACTURER, "HUAWEI", false, 2, null);
    }

    public final boolean c() throws Throwable {
        String strH = h("ro.build.display.id");
        if (TextUtils.isEmpty(strH)) {
            return false;
        }
        Intrinsics.m(strH);
        if (StringsKt.n3(strH, "flyme", false, 2, null)) {
            return true;
        }
        String lowerCase = strH.toLowerCase();
        Intrinsics.o(lowerCase, "(this as java.lang.String).toLowerCase()");
        return StringsKt.n3(lowerCase, "flyme", false, 2, null);
    }

    public final boolean d() {
        return !TextUtils.isEmpty(h("ro.miui.ui.version.name"));
    }

    public final boolean e() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.o(MANUFACTURER, "MANUFACTURER");
        if (StringsKt.n3(MANUFACTURER, "OPPO", false, 2, null)) {
            return true;
        }
        Intrinsics.o(MANUFACTURER, "MANUFACTURER");
        return StringsKt.n3(MANUFACTURER, "oppo", false, 2, null);
    }

    public final boolean f() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.o(MANUFACTURER, "MANUFACTURER");
        if (StringsKt.n3(MANUFACTURER, "VIVO", false, 2, null)) {
            return true;
        }
        Intrinsics.o(MANUFACTURER, "MANUFACTURER");
        return StringsKt.n3(MANUFACTURER, "vivo", false, 2, null);
    }
}