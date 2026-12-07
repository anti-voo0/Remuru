package androidx.media3.extractor.metadata.id3;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: PrivFrame.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class m extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f55687d = "PRIV";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f55688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f55689c;

    public m(String str, byte[] bArr) {
        super("PRIV");
        this.f55688b = str;
        this.f55689c = bArr;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (Objects.equals(this.f55688b, mVar.f55688b) && Arrays.equals(this.f55689c, mVar.f55689c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f55688b;
        return Arrays.hashCode(this.f55689c) + ((527 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // androidx.media3.extractor.metadata.id3.i
    public String toString() {
        return this.f55675a + ": owner=" + this.f55688b;
    }
}