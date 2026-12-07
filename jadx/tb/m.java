package tb;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: compiled from: RegEx.java */
/* JADX INFO: loaded from: classes7.dex */
@o("RegEx")
@vb.e
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface m {

    /* JADX INFO: compiled from: RegEx.java */
    public static class a implements vb.f<m> {
        @Override // vb.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public vb.g a(m mVar, Object obj) {
            if (!(obj instanceof String)) {
                return vb.g.NEVER;
            }
            try {
                Pattern.compile((String) obj);
                return vb.g.ALWAYS;
            } catch (PatternSyntaxException unused) {
                return vb.g.NEVER;
            }
        }
    }

    vb.g when() default vb.g.ALWAYS;
}