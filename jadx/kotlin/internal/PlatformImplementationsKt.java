package kotlin.internal;

import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.internal.jdk8.JDK8PlatformImplementations;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: PlatformImplementations.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a$\u0010\u0003\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0083\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, d2 = {"", "T", "instance", "b", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "major", "minor", "patch", "", "a", "(III)Z", "Lkotlin/internal/PlatformImplementations;", "Lkotlin/internal/PlatformImplementations;", "IMPLEMENTATIONS", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PlatformImplementationsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    @JvmField
    public static final PlatformImplementations f108073a = new JDK8PlatformImplementations();

    @SinceKotlin(version = "1.2")
    @PublishedApi
    public static final boolean a(int i10, int i11, int i12) {
        return KotlinVersion.f107734g.f(i10, i11, i12);
    }

    @InlineOnly
    private static final <T> T b(Object obj) {
        try {
            Intrinsics.P();
            throw null;
        } catch (ClassCastException unused) {
            obj.getClass().getClassLoader();
            Intrinsics.P();
            throw null;
        }
    }
}