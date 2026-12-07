package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.metadata.g;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: QueueFileLogStore.java */
/* JADX INFO: loaded from: classes5.dex */
class h implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f88716d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f88717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f88719c;

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    class a implements g.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f88720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f88721b;

        a(byte[] bArr, int[] iArr) {
            this.f88720a = bArr;
            this.f88721b = iArr;
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.g.d
        public void a(InputStream inputStream, int i10) throws IOException {
            try {
                inputStream.read(this.f88720a, this.f88721b[0], i10);
                int[] iArr = this.f88721b;
                iArr[0] = iArr[0] + i10;
            } finally {
                inputStream.close();
            }
        }
    }

    /* JADX INFO: compiled from: QueueFileLogStore.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f88723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f88724b;

        b(byte[] bArr, int i10) {
            this.f88723a = bArr;
            this.f88724b = i10;
        }
    }

    h(File file, int i10) {
        this.f88717a = file;
        this.f88718b = i10;
    }

    private void f(long j10, String str) {
        if (this.f88719c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i10 = this.f88718b / 4;
            if (str.length() > i10) {
                str = "..." + str.substring(str.length() - i10);
            }
            this.f88719c.e(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f88716d));
            while (!this.f88719c.p() && this.f88719c.N() > this.f88718b) {
                this.f88719c.C();
            }
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().e("There was a problem writing to the Crashlytics log.", e10);
        }
    }

    private b g() {
        if (!this.f88717a.exists()) {
            return null;
        }
        h();
        g gVar = this.f88719c;
        if (gVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[gVar.N()];
        try {
            this.f88719c.i(new a(bArr, iArr));
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().e("A problem occurred while reading the Crashlytics log file.", e10);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.f88719c == null) {
            try {
                this.f88719c = new g(this.f88717a);
            } catch (IOException e10) {
                com.google.firebase.crashlytics.internal.g.f().e("Could not open log file: " + this.f88717a, e10);
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.c
    public byte[] a() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i10 = bVarG.f88724b;
        byte[] bArr = new byte[i10];
        System.arraycopy(bVarG.f88723a, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.c
    public void b() {
        d();
        this.f88717a.delete();
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.c
    public void c(long j10, String str) {
        h();
        f(j10, str);
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.c
    public void d() {
        com.google.firebase.crashlytics.internal.common.k.f(this.f88719c, "There was a problem closing the Crashlytics log file.");
        this.f88719c = null;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.c
    public String e() {
        byte[] bArrA = a();
        if (bArrA != null) {
            return new String(bArrA, f88716d);
        }
        return null;
    }
}