package androidx.core.os;

import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Profiling.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \t2\u00020\u0001:\u0003\u0006\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\u000b\f¨\u0006\r"}, d2 = {"Landroidx/core/os/a;", "", "", "value", "<init>", "(I)V", "a", "I", "()I", "b", "c", "Landroidx/core/os/a$b;", "Landroidx/core/os/a$c;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(api = 35)
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final C0347a f43205b = new C0347a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final a f43206c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final a f43207d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f43208a;

    /* JADX INFO: renamed from: androidx.core.os.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Profiling.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/core/os/a$a;", "", "<init>", "()V", "Landroidx/core/os/a;", "DISCARD", "Landroidx/core/os/a;", "RING_BUFFER", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0347a {
        private C0347a() {
        }

        public C0347a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Profiling.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/core/os/a$b;", "Landroidx/core/os/a;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class b extends a {
        public b() {
            super(1, null);
        }
    }

    /* JADX INFO: compiled from: Profiling.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/core/os/a$c;", "Landroidx/core/os/a;", "<init>", "()V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class c extends a {
        public c() {
            super(2, null);
        }
    }

    public /* synthetic */ a(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    public final int a() {
        return this.f43208a;
    }

    private a(int i10) {
        this.f43208a = i10;
    }
}