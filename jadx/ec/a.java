package ec;

import java.io.IOException;
import java.text.ParsePosition;
import net.time4j.engine.ChronoException;
import net.time4j.engine.p;
import net.time4j.engine.r;
import net.time4j.format.j;
import net.time4j.format.v;

/* JADX INFO: compiled from: DualFormatElement.java */
/* JADX INFO: loaded from: classes7.dex */
public interface a extends v<Integer> {
    public static final net.time4j.engine.c<Integer> W1 = net.time4j.format.a.e("COUNT_OF_PATTERN_SYMBOLS", Integer.class);

    void D0(p pVar, Appendable appendable, net.time4j.engine.d dVar, j jVar, char c10, int i10, int i11) throws IOException, ChronoException;

    Integer F(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar, r<?> rVar);
}