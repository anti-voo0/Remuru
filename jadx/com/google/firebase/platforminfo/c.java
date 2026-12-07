package com.google.firebase.platforminfo;

import com.google.firebase.components.c;
import com.google.firebase.components.q;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DefaultUserAgentPublisher.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f90099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f90100b;

    c(Set<f> set, d dVar) {
        this.f90099a = d(set);
        this.f90100b = dVar;
    }

    public static /* synthetic */ i b(com.google.firebase.components.d dVar) {
        return new c(dVar.c(f.class), d.a());
    }

    public static com.google.firebase.components.c<i> c() {
        c.b bVarH = com.google.firebase.components.c.h(i.class);
        bVarH.b(q.q(f.class));
        bVarH.f(new b());
        return bVarH.d();
    }

    private static String d(Set<f> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<f> it = set.iterator();
        while (it.hasNext()) {
            f next = it.next();
            sb2.append(next.b());
            sb2.append('/');
            sb2.append(next.c());
            if (it.hasNext()) {
                sb2.append(StringUtil.SPACE);
            }
        }
        return sb2.toString();
    }

    @Override // com.google.firebase.platforminfo.i
    public String a() {
        if (this.f90100b.b().isEmpty()) {
            return this.f90099a;
        }
        return this.f90099a + StringUtil.SPACE + d(this.f90100b.b());
    }
}