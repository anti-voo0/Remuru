package com.google.android.material.color;

import androidx.annotation.c1;
import androidx.annotation.o0;
import com.google.android.material.color.utilities.t5;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k5.a;

/* JADX INFO: compiled from: MaterialColorUtilitiesHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t5 f78766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Integer, com.google.android.material.color.utilities.j> f78767b;

    static {
        t5 t5Var = new t5();
        f78766a = t5Var;
        HashMap map = new HashMap();
        map.put(Integer.valueOf(a.e.Qd), t5Var.R2());
        map.put(Integer.valueOf(a.e.Fd), t5Var.B2());
        map.put(Integer.valueOf(a.e.Sd), t5Var.p2());
        map.put(Integer.valueOf(a.e.Rd), t5Var.S2());
        map.put(Integer.valueOf(a.e.Gd), t5Var.C2());
        map.put(Integer.valueOf(a.e.Vd), t5Var.X2());
        map.put(Integer.valueOf(a.e.Hd), t5Var.F2());
        map.put(Integer.valueOf(a.e.Wd), t5Var.Y2());
        map.put(Integer.valueOf(a.e.Id), t5Var.G2());
        map.put(Integer.valueOf(a.e.je), t5Var.n3());
        map.put(Integer.valueOf(a.e.Md), t5Var.L2());
        map.put(Integer.valueOf(a.e.ke), t5Var.o3());
        map.put(Integer.valueOf(a.e.Nd), t5Var.M2());
        map.put(Integer.valueOf(a.e.f105141wd), t5Var.g2());
        map.put(Integer.valueOf(a.e.Cd), t5Var.y2());
        map.put(Integer.valueOf(a.e.Zd), t5Var.d3());
        map.put(Integer.valueOf(a.e.Jd), t5Var.J2());
        map.put(Integer.valueOf(a.e.ie), t5Var.m3());
        map.put(Integer.valueOf(a.e.Ld), t5Var.K2());
        map.put(Integer.valueOf(a.e.he), t5Var.q2());
        map.put(Integer.valueOf(a.e.Kd), t5Var.o2());
        map.put(Integer.valueOf(a.e.ae), t5Var.e3());
        map.put(Integer.valueOf(a.e.ge), t5Var.k3());
        map.put(Integer.valueOf(a.e.be), t5Var.f3());
        map.put(Integer.valueOf(a.e.ee), t5Var.i3());
        map.put(Integer.valueOf(a.e.ce), t5Var.g3());
        map.put(Integer.valueOf(a.e.fe), t5Var.j3());
        map.put(Integer.valueOf(a.e.f104856de), t5Var.h3());
        map.put(Integer.valueOf(a.e.Od), t5Var.P2());
        map.put(Integer.valueOf(a.e.Pd), t5Var.Q2());
        map.put(Integer.valueOf(a.e.Ad), t5Var.k2());
        map.put(Integer.valueOf(a.e.Dd), t5Var.z2());
        map.put(Integer.valueOf(a.e.Bd), t5Var.l2());
        map.put(Integer.valueOf(a.e.Ed), t5Var.A2());
        map.put(Integer.valueOf(a.e.xd), t5Var.h2());
        map.put(Integer.valueOf(a.e.zd), t5Var.j2());
        map.put(Integer.valueOf(a.e.yd), t5Var.i2());
        map.put(Integer.valueOf(a.e.me), t5Var.t3());
        map.put(Integer.valueOf(a.e.oe), t5Var.v3());
        map.put(Integer.valueOf(a.e.pe), t5Var.w3());
        map.put(Integer.valueOf(a.e.ne), t5Var.u3());
        map.put(Integer.valueOf(a.e.le), t5Var.s3());
        f78767b = Collections.unmodifiableMap(map);
    }

    private t() {
    }

    @o0
    public static Map<Integer, Integer> a(@o0 com.google.android.material.color.utilities.k kVar) {
        HashMap map = new HashMap();
        for (Map.Entry<Integer, com.google.android.material.color.utilities.j> entry : f78767b.entrySet()) {
            map.put(entry.getKey(), Integer.valueOf(entry.getValue().h(kVar)));
        }
        return Collections.unmodifiableMap(map);
    }
}