package net.minidev.json.reader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.minidev.json.h;
import net.minidev.json.i;

/* JADX INFO: compiled from: BeansWriterASMRemap.java */
/* JADX INFO: loaded from: classes7.dex */
public class d implements f<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f112443a = new HashMap();

    private String b(String str) {
        String str2 = this.f112443a.get(str);
        return str2 != null ? str2 : str;
    }

    @Override // net.minidev.json.reader.f
    public <E> void a(E e10, Appendable appendable, h hVar) throws IOException {
        net.minidev.asm.d dVarE = net.minidev.asm.d.e(e10.getClass(), i.f112371a);
        appendable.append('{');
        boolean z10 = false;
        for (net.minidev.asm.b bVar : dVarE.f()) {
            Object objB = dVarE.b(e10, bVar.b());
            if (objB != null || !hVar.g()) {
                if (z10) {
                    appendable.append(',');
                } else {
                    z10 = true;
                }
                net.minidev.json.e.t(b(bVar.c()), objB, appendable, hVar);
            }
        }
        appendable.append('}');
    }

    public void c(String str, String str2) {
        this.f112443a.put(str, str2);
    }
}