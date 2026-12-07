package fb;

import android.app.Application;
import android.content.Context;
import com.sand.oaid.impl.f;
import com.sand.oaid.impl.h;
import com.sand.oaid.impl.i;
import com.sand.oaid.impl.k;
import com.sand.oaid.impl.l;
import com.sand.oaid.impl.n;
import com.sand.oaid.impl.p;
import com.sand.oaid.impl.q;
import com.sand.oaid.impl.s;
import com.sand.oaid.impl.t;
import com.sand.oaid.impl.v;
import com.sand.oaid.impl.x;
import com.sand.oaid.impl.y;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static eb.b f96731a;

    private a() {
    }

    private static eb.b a(Context context) {
        if (c.i() || c.l()) {
            return new n(context);
        }
        if (c.j()) {
            return new p(context);
        }
        if (c.m()) {
            return new s(context);
        }
        if (c.s() || c.k() || c.b()) {
            return new y(context);
        }
        if (c.q()) {
            return new v(context);
        }
        if (c.r()) {
            return new x(context);
        }
        if (c.a()) {
            return new com.sand.oaid.impl.a(context);
        }
        if (c.g()) {
            k kVar = new k(context);
            if (kVar.a()) {
                return kVar;
            }
        }
        if (c.h() || c.e()) {
            return new l(context);
        }
        if (c.o() || c.n()) {
            return new t(context);
        }
        if (c.c(context)) {
            return new com.sand.oaid.impl.c(context);
        }
        if (c.d()) {
            return new com.sand.oaid.impl.e(context);
        }
        if (c.f()) {
            return new h(context);
        }
        return null;
    }

    private static eb.b b(Context context) {
        q qVar = new q(context);
        if (qVar.a()) {
            b.b("Mobile Security Alliance has been found: ".concat(q.class.getName()));
            return qVar;
        }
        i iVar = new i(context);
        if (iVar.a()) {
            b.b("Google Play Service has been found: ".concat(i.class.getName()));
            return iVar;
        }
        f fVar = new f();
        b.b("OAID/AAID was not supported: ".concat(f.class.getName()));
        return fVar;
    }

    public static eb.b c(Context context) {
        eb.b bVar = f96731a;
        if (bVar != null) {
            return bVar;
        }
        if (context != null && !(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        eb.b bVarA = a(context);
        f96731a = bVarA;
        if (bVarA != null && bVarA.a()) {
            b.b("Manufacturer interface has been found: ".concat(f96731a.getClass().getName()));
            return f96731a;
        }
        eb.b bVarB = b(context);
        f96731a = bVarB;
        return bVarB;
    }
}