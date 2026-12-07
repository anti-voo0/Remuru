package org.greenrobot.eventbus.meta;

import org.greenrobot.eventbus.n;

/* JADX INFO: compiled from: SimpleSubscriberInfo.java */
/* JADX INFO: loaded from: classes7.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e[] f116486d;

    public b(Class cls, boolean z10, e[] eVarArr) {
        super(cls, null, z10);
        this.f116486d = eVarArr;
    }

    @Override // org.greenrobot.eventbus.meta.c
    public synchronized n[] a() throws Throwable {
        try {
            try {
                int length = this.f116486d.length;
                n[] nVarArr = new n[length];
                for (int i10 = 0; i10 < length; i10++) {
                    e eVar = this.f116486d[i10];
                    nVarArr[i10] = g(eVar.f116487a, eVar.f116489c, eVar.f116488b, eVar.f116490d, eVar.f116491e);
                }
                return nVarArr;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }
}