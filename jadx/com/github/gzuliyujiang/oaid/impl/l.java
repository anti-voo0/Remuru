package com.github.gzuliyujiang.oaid.impl;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: OAIDFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.github.gzuliyujiang.oaid.f f77189a;

    private l() {
    }

    public static com.github.gzuliyujiang.oaid.f a(Context context) {
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        com.github.gzuliyujiang.oaid.f fVar = f77189a;
        if (fVar != null) {
            return fVar;
        }
        com.github.gzuliyujiang.oaid.f fVarB = b(context);
        f77189a = fVarB;
        if (fVarB != null && fVarB.a()) {
            com.github.gzuliyujiang.oaid.g.b("Manufacturer interface has been found: ".concat(f77189a.getClass().getName()));
            return f77189a;
        }
        com.github.gzuliyujiang.oaid.f fVarC = c(context);
        f77189a = fVarC;
        return fVarC;
    }

    private static com.github.gzuliyujiang.oaid.f b(Context context) {
        if (com.github.gzuliyujiang.oaid.h.h() || com.github.gzuliyujiang.oaid.h.k()) {
            return new h(context);
        }
        if (com.github.gzuliyujiang.oaid.h.i()) {
            return new i(context);
        }
        if (com.github.gzuliyujiang.oaid.h.l()) {
            return new k(context);
        }
        if (com.github.gzuliyujiang.oaid.h.r() || com.github.gzuliyujiang.oaid.h.j() || com.github.gzuliyujiang.oaid.h.b()) {
            return new q(context);
        }
        if (com.github.gzuliyujiang.oaid.h.p()) {
            return new o(context);
        }
        if (com.github.gzuliyujiang.oaid.h.q()) {
            return new p(context);
        }
        if (com.github.gzuliyujiang.oaid.h.a()) {
            return new a(context);
        }
        if (com.github.gzuliyujiang.oaid.h.g() || com.github.gzuliyujiang.oaid.h.e()) {
            return new g(context);
        }
        if (com.github.gzuliyujiang.oaid.h.n() || com.github.gzuliyujiang.oaid.h.m()) {
            return new n(context);
        }
        if (com.github.gzuliyujiang.oaid.h.c(context)) {
            return new b(context);
        }
        if (com.github.gzuliyujiang.oaid.h.d()) {
            return new c(context);
        }
        if (com.github.gzuliyujiang.oaid.h.f()) {
            return new e(context);
        }
        return null;
    }

    private static com.github.gzuliyujiang.oaid.f c(Context context) {
        j jVar = new j(context);
        if (jVar.a()) {
            com.github.gzuliyujiang.oaid.g.b("Mobile Security Alliance has been found: ".concat(j.class.getName()));
            return jVar;
        }
        f fVar = new f(context);
        if (fVar.a()) {
            com.github.gzuliyujiang.oaid.g.b("Google Play Service has been found: ".concat(f.class.getName()));
            return fVar;
        }
        d dVar = new d();
        com.github.gzuliyujiang.oaid.g.b("OAID/AAID was not supported: ".concat(d.class.getName()));
        return dVar;
    }
}