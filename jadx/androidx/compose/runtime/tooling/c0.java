package androidx.compose.runtime.tooling;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SourceInformation.kt */
/* JADX INFO: loaded from: classes2.dex */
@g
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/tooling/c0;", "", "", "sortedIndex", "", "name", "inlineClass", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "a", "I", "c", "()I", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31377d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f31379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f31380c;

    public c0(int i10, @qd.m String str, @qd.m String str2) {
        this.f31378a = i10;
        this.f31379b = str;
        this.f31380c = str2;
    }

    @qd.m
    public final String a() {
        return this.f31380c;
    }

    @qd.m
    public final String b() {
        return this.f31379b;
    }

    public final int c() {
        return this.f31378a;
    }

    public /* synthetic */ c0(int i10, String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2);
    }
}