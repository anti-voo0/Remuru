package androidx.compose.ui.focus;

import androidx.compose.ui.platform.o1;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Focusability.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087@\u0018\u0000 \u00152\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/focus/d1;", "", "", "value", "f", "(I)I", "", "j", "(I)Ljava/lang/String;", "Landroidx/compose/ui/node/h;", "node", "", "e", "(ILandroidx/compose/ui/node/h;)Z", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nFocusability.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Focusability.kt\nandroidx/compose/ui/focus/Focusability\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
public final class d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32041b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f32042c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f32043d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f32044e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32045a;

    /* JADX INFO: compiled from: Focusability.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/focus/d1$a;", "", "<init>", "()V", "Landroidx/compose/ui/focus/d1;", "Always", "I", "a", "()I", "SystemDefined", "c", "Never", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return d1.f32042c;
        }

        public final int b() {
            return d1.f32044e;
        }

        public final int c() {
            return d1.f32043d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ d1(int i10) {
        this.f32045a = i10;
    }

    public static final /* synthetic */ d1 d(int i10) {
        return new d1(i10);
    }

    public static final boolean e(int i10, @qd.l androidx.compose.ui.node.h hVar) {
        if (i10 == f32042c) {
            return true;
        }
        if (i10 == f32043d) {
            int iB = ((r0.c) androidx.compose.ui.node.i.a(hVar, o1.t())).b();
            r0.a.f118246b.getClass();
            return !(iB == r0.a.f118247c);
        }
        if (i10 == f32044e) {
            return false;
        }
        throw new IllegalStateException("Unknown Focusability");
    }

    private static int f(int i10) {
        return i10;
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof d1) && i10 == ((d1) obj).f32045a;
    }

    public static final boolean h(int i10, int i11) {
        return i10 == i11;
    }

    public static int i(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String j(int i10) {
        if (i10 == f32042c) {
            return "Always";
        }
        if (i10 == f32043d) {
            return "SystemDefined";
        }
        if (i10 == f32044e) {
            return "Never";
        }
        throw new IllegalStateException("Unknown Focusability");
    }

    public boolean equals(Object obj) {
        return g(this.f32045a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f32045a);
    }

    public final /* synthetic */ int k() {
        return this.f32045a;
    }

    @qd.l
    public String toString() {
        return j(this.f32045a);
    }
}