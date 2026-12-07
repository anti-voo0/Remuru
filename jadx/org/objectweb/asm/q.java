package org.objectweb.asm;

/* JADX INFO: compiled from: Handler.java */
/* JADX INFO: loaded from: classes7.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final r f117541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r f117542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final r f117543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f117544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f117545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    q f117546f;

    q(r rVar, r rVar2, r rVar3, int i10, String str) {
        this.f117541a = rVar;
        this.f117542b = rVar2;
        this.f117543c = rVar3;
        this.f117544d = i10;
        this.f117545e = str;
    }

    static int a(q qVar) {
        int i10 = 0;
        while (qVar != null) {
            i10++;
            qVar = qVar.f117546f;
        }
        return i10;
    }

    static int b(q qVar) {
        return (a(qVar) * 8) + 2;
    }

    static void c(q qVar, d dVar) {
        dVar.k(a(qVar));
        while (qVar != null) {
            dVar.k(qVar.f117541a.f117563e).k(qVar.f117542b.f117563e).k(qVar.f117543c.f117563e).k(qVar.f117544d);
            qVar = qVar.f117546f;
        }
    }

    static q d(q qVar, r rVar, r rVar2) {
        if (qVar == null) {
            return null;
        }
        q qVarD = d(qVar.f117546f, rVar, rVar2);
        qVar.f117546f = qVarD;
        r rVar3 = qVar.f117541a;
        int i10 = rVar3.f117563e;
        r rVar4 = qVar.f117542b;
        int i11 = rVar4.f117563e;
        int i12 = rVar.f117563e;
        int i13 = rVar2 == null ? Integer.MAX_VALUE : rVar2.f117563e;
        if (i12 >= i11 || i13 <= i10) {
            return qVar;
        }
        if (i12 <= i10) {
            return i13 >= i11 ? qVarD : new q(qVar, rVar2, rVar4);
        }
        if (i13 >= i11) {
            return new q(qVar, rVar3, rVar);
        }
        qVar.f117546f = new q(qVar, rVar2, rVar4);
        return new q(qVar, qVar.f117541a, rVar);
    }

    q(q qVar, r rVar, r rVar2) {
        this(rVar, rVar2, qVar.f117543c, qVar.f117544d, qVar.f117545e);
        this.f117546f = qVar.f117546f;
    }
}