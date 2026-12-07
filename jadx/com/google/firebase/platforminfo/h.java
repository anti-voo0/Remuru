package com.google.firebase.platforminfo;

import android.content.Context;
import com.google.firebase.components.c;
import com.google.firebase.components.q;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: compiled from: LibraryVersionComponent.java */
    public interface a<T> {
        String a(T t10);
    }

    private h() {
    }

    public static f a(String str, a aVar, com.google.firebase.components.d dVar) {
        return new com.google.firebase.platforminfo.a(str, aVar.a((Context) dVar.get(Context.class)));
    }

    public static com.google.firebase.components.c<?> b(String str, String str2) {
        return com.google.firebase.components.c.p(new com.google.firebase.platforminfo.a(str, str2), f.class);
    }

    public static com.google.firebase.components.c<?> c(final String str, final a<Context> aVar) {
        c.b bVarR = com.google.firebase.components.c.r(f.class);
        bVarR.b(q.m(Context.class));
        bVarR.f(new com.google.firebase.components.g() { // from class: com.google.firebase.platforminfo.g
            @Override // com.google.firebase.components.g
            public final Object a(com.google.firebase.components.d dVar) {
                return h.a(str, aVar, dVar);
            }
        });
        return bVarR.d();
    }
}