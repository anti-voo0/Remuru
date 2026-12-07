package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: IntIntervalTree.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0006\u0010\b\"\u0014\u0010\u000b\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\b\"\u0014\u0010\r\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\b\"\u0014\u0010\u000f\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\b\"\u0014\u0010\u0011\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\b\"\u0014\u0010\u0013\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\b*\f\b\u0000\u0010\u0015\"\u00020\u00142\u00020\u0014*\f\b\u0000\u0010\u0016\"\u00020\u00002\u00020\u0000¨\u0006\u0017"}, d2 = {"", "lStart", "lEnd", "rStart", "rEnd", "", "a", "(IIII)Z", "I", "TreeColorRed", "b", "TreeColorBlack", "c", "TreeColorDeleted", "d", "Unvisited", "e", "LeftVisited", "f", "RightVisited", "Landroidx/collection/y1;", "NodeList", "TreeColor", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f14559a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f14560b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14561c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14562d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f14563e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14564f = 2;

    public static final boolean a(int i10, int i11, int i12, int i13) {
        return ((i10 < i13) & (i12 < i11)) | (((i10 == i11) | (i12 == i13)) & (i10 == i12));
    }
}