package androidx.media3.container;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: Mp4AlternateGroupData.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c implements g1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49512a;

    public c(int i10) {
        this.f49512a = i10;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f49512a == ((c) obj).f49512a;
    }

    public int hashCode() {
        return this.f49512a;
    }

    public String toString() {
        return "Mp4AlternateGroup: " + this.f49512a;
    }
}