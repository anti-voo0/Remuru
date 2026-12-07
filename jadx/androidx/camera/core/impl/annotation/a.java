package androidx.camera.core.impl.annotation;

import androidx.annotation.c1;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: ExecutedBy.java */
/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@c1({c1.a.LIBRARY_GROUP})
@Retention(RetentionPolicy.SOURCE)
public @interface a {
    String value();
}