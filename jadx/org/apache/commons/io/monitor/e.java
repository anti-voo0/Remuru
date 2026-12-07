package org.apache.commons.io.monitor;

import java.io.File;
import java.io.Serializable;

/* JADX INFO: compiled from: FileEntry.java */
/* JADX INFO: loaded from: classes7.dex */
public class e implements Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final e[] f116277i = new e[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f116278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e[] f116279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f116280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f116281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f116282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f116283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f116284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f116285h;

    public e(File file) {
        this(null, file);
    }

    public e[] a() {
        e[] eVarArr = this.f116279b;
        return eVarArr != null ? eVarArr : f116277i;
    }

    public File b() {
        return this.f116280c;
    }

    public long c() {
        return this.f116284g;
    }

    public long d() {
        return this.f116285h;
    }

    public int e() {
        e eVar = this.f116278a;
        if (eVar == null) {
            return 0;
        }
        return eVar.e() + 1;
    }

    public String f() {
        return this.f116281d;
    }

    public e g() {
        return this.f116278a;
    }

    public boolean h() {
        return this.f116283f;
    }

    public boolean i() {
        return this.f116282e;
    }

    public e j(File file) {
        return new e(this, file);
    }

    public boolean k(File file) {
        boolean z10 = this.f116282e;
        long j10 = this.f116284g;
        boolean z11 = this.f116283f;
        long j11 = this.f116285h;
        this.f116281d = file.getName();
        boolean zExists = file.exists();
        this.f116282e = zExists;
        this.f116283f = zExists ? file.isDirectory() : false;
        long length = 0;
        this.f116284g = this.f116282e ? file.lastModified() : 0L;
        if (this.f116282e && !this.f116283f) {
            length = file.length();
        }
        this.f116285h = length;
        return (this.f116282e == z10 && this.f116284g == j10 && this.f116283f == z11 && length == j11) ? false : true;
    }

    public void l(e[] eVarArr) {
        this.f116279b = eVarArr;
    }

    public void m(boolean z10) {
        this.f116283f = z10;
    }

    public void n(boolean z10) {
        this.f116282e = z10;
    }

    public void o(long j10) {
        this.f116284g = j10;
    }

    public void p(long j10) {
        this.f116285h = j10;
    }

    public void q(String str) {
        this.f116281d = str;
    }

    public e(e eVar, File file) {
        if (file == null) {
            throw new IllegalArgumentException("File is missing");
        }
        this.f116280c = file;
        this.f116278a = eVar;
        this.f116281d = file.getName();
    }
}