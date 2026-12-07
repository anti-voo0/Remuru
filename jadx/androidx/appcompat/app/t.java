package androidx.appcompat.app;

import android.os.LocaleList;
import androidx.annotation.x0;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleOverlayHelper.java */
/* JADX INFO: loaded from: classes.dex */
@x0(24)
final class t {
    private t() {
    }

    private static androidx.core.os.p a(androidx.core.os.p pVar, androidx.core.os.p pVar2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < pVar2.l() + pVar.l()) {
            Locale localeD = i10 < pVar.l() ? pVar.d(i10) : pVar2.d(i10 - pVar.l());
            if (localeD != null) {
                linkedHashSet.add(localeD);
            }
            i10++;
        }
        return androidx.core.os.p.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    static androidx.core.os.p b(LocaleList localeList, LocaleList localeList2) {
        return (localeList == null || localeList.isEmpty()) ? androidx.core.os.p.g() : a(androidx.core.os.p.o(localeList), androidx.core.os.p.o(localeList2));
    }

    static androidx.core.os.p c(androidx.core.os.p pVar, androidx.core.os.p pVar2) {
        return (pVar == null || pVar.j()) ? androidx.core.os.p.g() : a(pVar, pVar2);
    }
}