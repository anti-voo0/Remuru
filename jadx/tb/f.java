package tb;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: Nonnegative.java */
/* JADX INFO: loaded from: classes7.dex */
@vb.c(applicableTo = Number.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface f {

    /* JADX INFO: compiled from: Nonnegative.java */
    public static class a implements vb.f<f> {
        @Override // vb.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public vb.g a(f fVar, Object obj) {
            if (!(obj instanceof Number)) {
                return vb.g.NEVER;
            }
            Number number = (Number) obj;
            return (!(number instanceof Long) ? !(!(number instanceof Double) ? !(!(number instanceof Float) ? number.intValue() < 0 : number.floatValue() < 0.0f) : number.doubleValue() < 0.0d) : number.longValue() < 0) ? vb.g.ALWAYS : vb.g.NEVER;
        }
    }

    vb.g when() default vb.g.ALWAYS;
}