package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: compiled from: LibraryLoader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f49094d = "LibraryLoader";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f49095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f49096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f49097c;

    public y(String... strArr) {
        this.f49095a = strArr;
    }

    public synchronized boolean a() {
        if (this.f49096b) {
            return this.f49097c;
        }
        this.f49096b = true;
        try {
            for (String str : this.f49095a) {
                b(str);
            }
            this.f49097c = true;
        } catch (UnsatisfiedLinkError e10) {
            c0.o("LibraryLoader", "Failed to load " + Arrays.toString(this.f49095a), e10);
        }
        return this.f49097c;
    }

    protected abstract void b(String str);

    public synchronized void c(String... strArr) {
        com.google.common.base.j0.h0(!this.f49096b, "Cannot set libraries after loading");
        this.f49095a = strArr;
    }
}