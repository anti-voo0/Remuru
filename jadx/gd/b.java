package gd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.f0;
import nd.h;

/* JADX INFO: compiled from: InitializedFields.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@f0({})
@h
@Retention(RetentionPolicy.RUNTIME)
public @interface b {
    String[] value() default {};
}