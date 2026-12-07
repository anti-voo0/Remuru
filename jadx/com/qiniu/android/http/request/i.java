package com.qiniu.android.http.request;

/* JADX INFO: compiled from: UploadRequestState.java */
/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f93979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f93980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f93981c;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i clone() {
        i iVar = new i();
        iVar.f93980b = this.f93980b;
        iVar.f93981c = this.f93981c;
        return iVar;
    }

    public boolean b() {
        return this.f93979a;
    }

    public boolean c() {
        return this.f93980b;
    }

    boolean d() {
        return this.f93981c;
    }

    void e(boolean z10) {
        this.f93979a = z10;
    }

    public void f(boolean z10) {
        this.f93980b = z10;
    }

    void g(boolean z10) {
        this.f93981c = z10;
    }
}