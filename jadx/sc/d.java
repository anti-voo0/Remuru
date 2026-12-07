package sc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: HasSubsequence.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.FIELD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface d {
    @nd.r
    String from();

    @nd.r
    String subsequence();

    @nd.r
    String to();
}