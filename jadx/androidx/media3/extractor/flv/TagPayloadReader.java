package androidx.media3.extractor.flv;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;

/* JADX INFO: loaded from: classes3.dex */
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a1 f55407a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(a1 a1Var) {
        this.f55407a = a1Var;
    }

    public final boolean a(s0 s0Var, long j10) throws ParserException {
        return b(s0Var) && c(s0Var, j10);
    }

    protected abstract boolean b(s0 s0Var) throws ParserException;

    protected abstract boolean c(s0 s0Var, long j10) throws ParserException;

    public abstract void d();
}