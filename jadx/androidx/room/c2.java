package androidx.room;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoomOpenDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b'\u0018\u00002\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0012\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\rJ\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/room/c2;", "Landroidx/room/d2;", "", "version", "", "identityHash", "legacyIdentityHash", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "Lu3/c;", "connection", "", "f", "(Lu3/c;)V", "i", "Landroidx/room/c2$a;", "j", "(Lu3/c;)Landroidx/room/c2$a;", "h", "g", "a", "b", "I", "e", "()I", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "d", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c2 implements d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f62035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f62036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f62037c;

    /* JADX INFO: compiled from: RoomOpenDelegate.kt */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/room/c2$a;", "", "", "isValid", "", "expectedFoundMsg", "<init>", "(ZLjava/lang/String;)V", "a", "Z", "b", "Ljava/lang/String;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final boolean f62038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        @JvmField
        public final String f62039b;

        public a(boolean z10, @qd.m String str) {
            this.f62038a = z10;
            this.f62039b = str;
        }
    }

    public c2(int i10, @qd.l String identityHash, @qd.l String legacyIdentityHash) {
        Intrinsics.p(identityHash, "identityHash");
        Intrinsics.p(legacyIdentityHash, "legacyIdentityHash");
        this.f62035a = i10;
        this.f62036b = identityHash;
        this.f62037c = legacyIdentityHash;
    }

    public abstract void a(@qd.l u3.c cVar);

    public abstract void b(@qd.l u3.c cVar);

    @qd.l
    public final String c() {
        return this.f62036b;
    }

    @qd.l
    public final String d() {
        return this.f62037c;
    }

    public final int e() {
        return this.f62035a;
    }

    public abstract void f(@qd.l u3.c cVar);

    public abstract void g(@qd.l u3.c cVar);

    public abstract void h(@qd.l u3.c cVar);

    public abstract void i(@qd.l u3.c cVar);

    @qd.l
    public abstract a j(@qd.l u3.c cVar);
}