package net.time4j.format.expert;

import java.lang.reflect.Array;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import net.time4j.engine.r;

/* JADX INFO: compiled from: MultiFormatParser.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T extends net.time4j.engine.r<T>> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c<T>[] f113774a;

    private s(c<T>[] cVarArr) {
        this.f113774a = cVarArr;
        for (c<T> cVar : cVarArr) {
            if (cVar == null) {
                throw new NullPointerException("Null format cannot be set.");
            }
        }
    }

    public static <T extends net.time4j.engine.r<T>> s<T> a(List<c<T>> list) {
        return new s<>((c[]) list.toArray((c[]) Array.newInstance((Class<?>) c.class, list.size())));
    }

    @SafeVarargs
    public static <T extends net.time4j.engine.r<T>> s<T> b(c<T>... cVarArr) {
        return new s<>((c[]) Arrays.copyOf(cVarArr, cVarArr.length));
    }

    public T c(CharSequence charSequence) throws ParseException {
        w wVar = new w(0);
        for (int i10 = 0; i10 < this.f113774a.length; i10++) {
            wVar.k();
            wVar.m(0);
            T t10 = (T) this.f113774a[i10].X(charSequence, wVar);
            if (t10 != null && !wVar.i() && (this.f113774a[i10].K() || wVar.f() == charSequence.length())) {
                return t10;
            }
        }
        throw new ParseException("Not matched by any format: " + ((Object) charSequence), charSequence.length());
    }

    public T d(CharSequence charSequence, w wVar) {
        int iF = wVar.f();
        for (int i10 = 0; i10 < this.f113774a.length; i10++) {
            wVar.k();
            wVar.m(iF);
            T t10 = (T) this.f113774a[i10].X(charSequence, wVar);
            if (t10 != null && !wVar.i()) {
                return t10;
            }
        }
        wVar.l(wVar.c(), "Not matched by any format: " + ((Object) charSequence));
        return null;
    }

    @Override // net.time4j.format.expert.d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public T g(CharSequence charSequence, w wVar, net.time4j.engine.d dVar) {
        int iF = wVar.f();
        for (int i10 = 0; i10 < this.f113774a.length; i10++) {
            wVar.k();
            wVar.m(iF);
            T t10 = (T) this.f113774a[i10].g(charSequence, wVar, dVar);
            if (t10 != null && !wVar.i()) {
                return t10;
            }
        }
        wVar.l(wVar.c(), "Not matched by any format: " + ((Object) charSequence));
        return null;
    }
}