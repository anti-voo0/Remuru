package androidx.core.os;

import android.content.res.Configuration;
import android.os.LocaleList;
import androidx.annotation.x0;

/* JADX INFO: compiled from: ConfigurationCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: compiled from: ConfigurationCompat.java */
    @x0(24)
    static class a {
        private a() {
        }

        static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }

        static void b(Configuration configuration, p pVar) {
            configuration.setLocales((LocaleList) pVar.n());
        }
    }

    private g() {
    }

    public static p a(Configuration configuration) {
        return p.o(configuration.getLocales());
    }

    public static void b(Configuration configuration, p pVar) {
        a.b(configuration, pVar);
    }
}