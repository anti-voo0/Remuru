package com.amap.api.services.help;

import android.content.Context;
import com.amap.api.col.s.d0;
import com.amap.api.services.core.AMapException;
import java.util.List;
import t4.g;

/* JADX INFO: compiled from: Inputtips.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f72064a;

    /* JADX INFO: renamed from: com.amap.api.services.help.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Inputtips.java */
    public interface InterfaceC0717a {
        void a(List<Tip> list, int i10);
    }

    public a(Context context, InterfaceC0717a interfaceC0717a) {
        this.f72064a = null;
        try {
            this.f72064a = new d0(context, interfaceC0717a);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public final b a() {
        g gVar = this.f72064a;
        if (gVar != null) {
            return gVar.a();
        }
        return null;
    }

    public final List<Tip> b() throws AMapException {
        g gVar = this.f72064a;
        if (gVar != null) {
            return gVar.d();
        }
        return null;
    }

    public final void c(String str, String str2) throws AMapException {
        g gVar = this.f72064a;
        if (gVar != null) {
            gVar.b(str, str2);
        }
    }

    public final void d(String str, String str2, String str3) throws AMapException {
        g gVar = this.f72064a;
        if (gVar != null) {
            gVar.c(str, str2, str3);
        }
    }

    public final void e() {
        g gVar = this.f72064a;
        if (gVar != null) {
            gVar.g();
        }
    }

    public final void f(InterfaceC0717a interfaceC0717a) {
        g gVar = this.f72064a;
        if (gVar != null) {
            gVar.e(interfaceC0717a);
        }
    }

    public final void g(b bVar) {
        g gVar = this.f72064a;
        if (gVar != null) {
            gVar.f(bVar);
        }
    }

    public a(Context context, b bVar) {
        this.f72064a = null;
        try {
            this.f72064a = new d0(context, bVar);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}