package tb;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MatchesPattern.java */
/* JADX INFO: loaded from: classes7.dex */
@vb.c(applicableTo = String.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface e {

    /* JADX INFO: compiled from: MatchesPattern.java */
    public static class a implements vb.f<e> {
        @Override // vb.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public vb.g a(e eVar, Object obj) {
            return Pattern.compile(eVar.value(), eVar.flags()).matcher((String) obj).matches() ? vb.g.ALWAYS : vb.g.NEVER;
        }
    }

    int flags() default 0;

    @m
    String value();
}