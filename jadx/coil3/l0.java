package coil3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Uri.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001BK\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u0019\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u001b\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcoil3/l0;", "", "", "data", "separator", "scheme", "authority", "path", "query", "fragment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "f", "c", "e", "d", "g", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f69241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f69242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f69243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final String f69244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final String f69245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final String f69246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final String f69247g;

    public l0(@qd.l String str, @qd.l String str2, @qd.m String str3, @qd.m String str4, @qd.m String str5, @qd.m String str6, @qd.m String str7) {
        this.f69241a = str;
        this.f69242b = str2;
        this.f69243c = str3;
        this.f69244d = str4;
        this.f69245e = str5;
        this.f69246f = str6;
        this.f69247g = str7;
    }

    @qd.m
    public final String a() {
        return this.f69244d;
    }

    @qd.m
    public final String b() {
        return this.f69247g;
    }

    @qd.m
    public final String c() {
        return this.f69245e;
    }

    @qd.m
    public final String d() {
        return this.f69246f;
    }

    @qd.m
    public final String e() {
        return this.f69243c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && Intrinsics.g(((l0) obj).f69241a, this.f69241a);
    }

    @qd.l
    public final String f() {
        return this.f69242b;
    }

    public int hashCode() {
        return this.f69241a.hashCode();
    }

    @qd.l
    public String toString() {
        return this.f69241a;
    }
}