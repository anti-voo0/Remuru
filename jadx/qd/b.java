package qd;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: Async.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: compiled from: Async.java */
    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.PARAMETER})
    @Retention(RetentionPolicy.CLASS)
    public @interface a {
    }

    /* JADX INFO: renamed from: qd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Async.java */
    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.PARAMETER})
    @Retention(RetentionPolicy.CLASS)
    public @interface InterfaceC1300b {
    }

    private b() {
        throw new AssertionError("Async should not be instantiated");
    }
}