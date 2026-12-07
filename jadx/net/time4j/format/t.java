package net.time4j.format;

import java.text.ParseException;
import java.util.Locale;

/* JADX INFO: compiled from: TemporalFormatter.java */
/* JADX INFO: loaded from: classes7.dex */
public interface t<T> {
    t<T> a(Locale locale);

    String b(T t10);

    net.time4j.engine.d c();

    T d(CharSequence charSequence, r rVar) throws ParseException;

    t<T> e(g gVar);

    t<T> f(net.time4j.tz.k kVar);

    t<T> h(String str);

    String i(T t10);

    T j(CharSequence charSequence) throws ParseException;
}