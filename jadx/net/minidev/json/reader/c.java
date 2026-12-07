package net.minidev.json.reader;

import java.io.IOException;
import net.minidev.json.h;
import net.minidev.json.i;

/* JADX INFO: compiled from: BeansWriterASM.java */
/* JADX INFO: loaded from: classes7.dex */
public class c implements f<Object> {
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
                net.minidev.json.e.t(bVar.c(), objB, appendable, hVar);
            }
        }
        appendable.append('}');
    }
}