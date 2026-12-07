package androidx.compose.runtime.tooling;

import androidx.compose.runtime.internal.y0;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SourceInformation.kt */
/* JADX INFO: loaded from: classes2.dex */
@g
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0011\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u0015\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/tooling/h0;", "", "", "isCall", "isInline", "", "functionName", "sourceFile", "", "Landroidx/compose/runtime/tooling/c0;", "parameters", "packageHash", "Landroidx/compose/runtime/tooling/z;", "locations", "rawData", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "a", "Z", "g", "()Z", "b", "h", "c", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "f", "e", "Ljava/util/List;", "()Ljava/util/List;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class h0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f31401i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f31402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f31403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f31404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final String f31405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<c0> f31406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final String f31407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<z> f31408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final String f31409h;

    public h0(boolean z10, boolean z11, @qd.m String str, @qd.m String str2, @qd.l List<c0> list, @qd.m String str3, @qd.l List<z> list2, @qd.l String str4) {
        this.f31402a = z10;
        this.f31403b = z11;
        this.f31404c = str;
        this.f31405d = str2;
        this.f31406e = list;
        this.f31407f = str3;
        this.f31408g = list2;
        this.f31409h = str4;
    }

    @qd.m
    public final String a() {
        return this.f31404c;
    }

    @qd.l
    public final List<z> b() {
        return this.f31408g;
    }

    @qd.m
    public final String c() {
        return this.f31407f;
    }

    @qd.l
    public final List<c0> d() {
        return this.f31406e;
    }

    @qd.l
    public final String e() {
        return this.f31409h;
    }

    @qd.m
    public final String f() {
        return this.f31405d;
    }

    public final boolean g() {
        return this.f31402a;
    }

    public final boolean h() {
        return this.f31403b;
    }
}