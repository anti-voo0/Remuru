package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.h3;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0001\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0014\u0010\u000fR\u0012\u0010\u0019\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\f\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/j;", "", "", "key", "objectKey", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "handle", "nodes", "index", "<init>", "(ILjava/lang/Object;JII)V", "a", "I", "e", "()I", "b", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "c", "J", "()J", "d", "f", "address", "joinedKey", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30076f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f30077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f30078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f30079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30081e;

    public j(int i10, @qd.m Object obj, long j10, int i11, int i12) {
        this.f30077a = i10;
        this.f30078b = obj;
        this.f30079c = j10;
        this.f30080d = i11;
        this.f30081e = i12;
    }

    public final int a() {
        return (int) this.f30079c;
    }

    public final long b() {
        return this.f30079c;
    }

    public final int c() {
        return this.f30081e;
    }

    @qd.l
    public final Object d() {
        return this.f30078b != null ? new h3(Integer.valueOf(this.f30077a), this.f30078b) : Integer.valueOf(this.f30077a);
    }

    public final int e() {
        return this.f30077a;
    }

    public final int f() {
        return this.f30080d;
    }

    @qd.m
    public final Object g() {
        return this.f30078b;
    }
}