package androidx.work.impl;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartStopToken.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Landroidx/work/impl/a0;", "", "Landroidx/work/impl/model/p;", "id", "Landroidx/work/impl/z;", "e", "(Landroidx/work/impl/model/p;)Landroidx/work/impl/z;", "c", "", "workSpecId", "", "remove", "(Ljava/lang/String;)Ljava/util/List;", "", "b", "(Landroidx/work/impl/model/p;)Z", "Landroidx/work/impl/model/x;", "spec", "d", "(Landroidx/work/impl/model/x;)Landroidx/work/impl/z;", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f65055a = a.f65056a;

    /* JADX INFO: compiled from: StartStopToken.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/a0$a;", "", "<init>", "()V", "", "synchronized", "Landroidx/work/impl/a0;", "b", "(Z)Landroidx/work/impl/a0;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f65056a = new a();

        private a() {
        }

        public static /* synthetic */ a0 c(a aVar, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = true;
            }
            return aVar.b(z10);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final a0 a() {
            return c(this, false, 1, null);
        }

        @JvmStatic
        @JvmOverloads
        @qd.l
        public final a0 b(boolean z10) {
            b0 b0Var = new b0();
            return z10 ? new c0(b0Var) : b0Var;
        }
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    static a0 create() {
        return f65055a.a();
    }

    @JvmStatic
    @JvmOverloads
    @qd.l
    static a0 f(boolean z10) {
        return f65055a.b(z10);
    }

    @qd.m
    default z a(@qd.l androidx.work.impl.model.x spec) {
        Intrinsics.p(spec, "spec");
        return c(androidx.work.impl.model.d0.a(spec));
    }

    boolean b(@qd.l androidx.work.impl.model.p pVar);

    @qd.m
    z c(@qd.l androidx.work.impl.model.p pVar);

    @qd.l
    default z d(@qd.l androidx.work.impl.model.x spec) {
        Intrinsics.p(spec, "spec");
        return e(androidx.work.impl.model.d0.a(spec));
    }

    @qd.l
    z e(@qd.l androidx.work.impl.model.p pVar);

    @qd.l
    List<z> remove(@qd.l String str);
}