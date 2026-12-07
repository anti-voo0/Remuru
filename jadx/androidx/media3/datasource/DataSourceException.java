package androidx.media3.datasource;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class DataSourceException extends IOException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f49787b = 2008;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49788a;

    @androidx.media3.common.util.h1
    public DataSourceException(int i10) {
        this.f49788a = i10;
    }

    @androidx.media3.common.util.h1
    public static boolean a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f49788a == 2008) {
                return true;
            }
        }
        return false;
    }

    @androidx.media3.common.util.h1
    public DataSourceException(@androidx.annotation.q0 Throwable th, int i10) {
        super(th);
        this.f49788a = i10;
    }

    @androidx.media3.common.util.h1
    public DataSourceException(@androidx.annotation.q0 String str, int i10) {
        super(str);
        this.f49788a = i10;
    }

    @androidx.media3.common.util.h1
    public DataSourceException(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th, int i10) {
        super(str, th);
        this.f49788a = i10;
    }
}