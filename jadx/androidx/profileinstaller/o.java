package androidx.profileinstaller;

import androidx.annotation.c1;
import java.util.Arrays;

/* JADX INFO: compiled from: ProfileVersion.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final byte[] f61252a = {48, 49, 53, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final byte[] f61253b = {48, 49, 48, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final byte[] f61254c = {48, 48, 57, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final byte[] f61255d = {48, 48, 53, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final byte[] f61256e = {48, 48, 49, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final byte[] f61257f = {48, 48, 49, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final byte[] f61258g = {48, 48, 50, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f61259h = 24;

    private o() {
    }

    static String a(byte[] bArr) {
        return (Arrays.equals(bArr, f61256e) || Arrays.equals(bArr, f61255d)) ? ":" : "!";
    }
}