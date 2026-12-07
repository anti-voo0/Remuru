package net.minidev.json.reader;

import java.io.IOException;
import net.minidev.json.h;
import net.minidev.json.j;

/* JADX INFO: compiled from: ArrayWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements f<Object> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.minidev.json.reader.f
    public <E> void a(E e10, Appendable appendable, h hVar) throws IOException {
        hVar.c(appendable);
        boolean z10 = false;
        for (Object obj : (Object[]) e10) {
            if (z10) {
                hVar.n(appendable);
            } else {
                z10 = true;
            }
            j.O(obj, appendable, hVar);
        }
        hVar.d(appendable);
    }
}