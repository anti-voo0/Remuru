package net.time4j.history.internal;

import java.io.ObjectStreamException;
import net.time4j.engine.q;
import net.time4j.format.d;

/* JADX INFO: compiled from: StdHistoricalElement.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends d<Integer> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q<Integer> f113947e = new c("YEAR_OF_DISPLAY", 0, 1, 9999);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient char f113948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient Integer f113949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Integer f113950d;

    protected c(String str, char c10, int i10, int i11) {
        super(str);
        this.f113948b = c10;
        this.f113949c = Integer.valueOf(i10);
        this.f113950d = Integer.valueOf(i11);
    }

    private Object readResolve() throws ObjectStreamException {
        return f113947e;
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public Integer y0() {
        return this.f113950d;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public Integer Y0() {
        return this.f113949c;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public final Class<Integer> getType() {
        return Integer.class;
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return this.f113948b;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }
}