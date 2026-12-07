package cd;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.f0;
import nd.h;
import nd.h0;
import nd.i0;
import nd.k0;

/* JADX INFO: compiled from: Signed.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@f0({f.class})
@Retention(RetentionPolicy.RUNTIME)
@h
@Documented
@nd.e(typeKinds = {h0.BYTE, h0.INT, h0.LONG, h0.SHORT, h0.FLOAT, h0.DOUBLE}, types = {Byte.class, Integer.class, Long.class, Short.class, Float.class, Double.class}, value = {i0.EXCEPTION_PARAMETER})
@k0(typeKinds = {h0.FLOAT, h0.DOUBLE}, types = {Float.class, Double.class})
public @interface b {
}