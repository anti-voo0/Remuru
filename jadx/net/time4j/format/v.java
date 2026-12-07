package net.time4j.format;

import java.io.IOException;
import java.text.ParsePosition;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: TextElement.java */
/* JADX INFO: loaded from: classes7.dex */
public interface v<V> extends net.time4j.engine.q<V> {
    void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException;

    V z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar);
}