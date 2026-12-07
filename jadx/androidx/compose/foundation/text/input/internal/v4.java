package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: CodepointTransformation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\r¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/input/internal/v4;", "Landroidx/compose/foundation/text/input/internal/s;", "<init>", "()V", "", "codepointIndex", "codepoint", "a", "(II)I", "", "toString", "()Ljava/lang/String;", "c", "I", "LINE_FEED", "d", "CARRIAGE_RETURN", "e", "WHITESPACE", "f", "ZERO_WIDTH_SPACE", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class v4 implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final v4 f14523b = new v4();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f14524c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f14525d = 13;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f14526e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f14527f = 65279;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f14528g = 0;

    private v4() {
    }

    @Override // androidx.compose.foundation.text.input.internal.s
    public int a(int i10, int i11) {
        if (i11 == 10) {
            return 32;
        }
        return i11 == 13 ? f14527f : i11;
    }

    @qd.l
    public String toString() {
        return "SingleLineCodepointTransformation";
    }
}