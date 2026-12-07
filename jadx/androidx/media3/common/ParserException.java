package androidx.media3.common;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class ParserException extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f47523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47524b;

    protected ParserException(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th, boolean z10, int i10) {
        super(str, th);
        this.f47523a = z10;
        this.f47524b = i10;
    }

    public static ParserException a(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th) {
        return new ParserException(str, th, true, 1);
    }

    public static ParserException b(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th) {
        return new ParserException(str, th, true, 0);
    }

    public static ParserException c(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th) {
        return new ParserException(str, th, true, 4);
    }

    public static ParserException d(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th) {
        return new ParserException(str, th, true, 8);
    }

    public static ParserException e(@androidx.annotation.q0 String str, @androidx.annotation.q0 Throwable th) {
        return new ParserException(str, th, false, 4);
    }

    public static ParserException f(@androidx.annotation.q0 String str) {
        return new ParserException(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(message != null ? message.concat(" ") : "");
        sb2.append("{contentIsMalformed=");
        sb2.append(this.f47523a);
        sb2.append(", dataType=");
        return android.support.v4.media.b.a(sb2, this.f47524b, "}");
    }
}