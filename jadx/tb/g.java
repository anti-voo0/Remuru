package tb;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: Nonnull.java */
/* JADX INFO: loaded from: classes7.dex */
@vb.c
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface g {

    /* JADX INFO: compiled from: Nonnull.java */
    public static class a implements vb.f<g> {
        @Override // vb.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public vb.g a(g gVar, Object obj) {
            return obj == null ? vb.g.NEVER : vb.g.ALWAYS;
        }
    }

    vb.g when() default vb.g.ALWAYS;
}