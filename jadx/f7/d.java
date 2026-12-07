package f7;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: LoopTranslation.java */
/* JADX INFO: loaded from: classes5.dex */
@Target({ElementType.LOCAL_VARIABLE})
@Retention(RetentionPolicy.SOURCE)
public @interface d {

    /* JADX INFO: compiled from: LoopTranslation.java */
    public enum a {
        JAVA_ITERATOR,
        FAST_ENUMERATION
    }

    a value();
}