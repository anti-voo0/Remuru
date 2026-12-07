package okio;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GzipSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0005\n\u0002\b\n\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0014\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\t\"\u0014\u0010\u000b\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\t\"\u0014\u0010\r\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\t\"\u0014\u0010\u000f\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\t\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012\"\u0014\u0010\u0017\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012\"\u0014\u0010\u0019\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012¨\u0006\u001a"}, d2 = {"", "bit", "", "a", "(II)Z", "Lokio/c1;", "Lokio/b0;", "b", "(Lokio/c1;)Lokio/b0;", "I", "FHCRC", "FEXTRA", "c", "FNAME", "d", "FCOMMENT", "", "e", "B", "SECTION_HEADER", "f", "SECTION_BODY", "g", "SECTION_TRAILER", "h", "SECTION_DONE", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-GzipSourceExtensions")
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f115752a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f115753b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f115754c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f115755d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte f115756e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte f115757f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte f115758g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte f115759h = 3;

    private static final boolean a(int i10, int i11) {
        return ((i10 >> i11) & 1) == 1;
    }

    @qd.l
    public static final b0 b(@qd.l c1 c1Var) {
        Intrinsics.p(c1Var, "<this>");
        return new b0(c1Var);
    }
}