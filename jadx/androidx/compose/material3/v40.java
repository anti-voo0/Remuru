package androidx.compose.material3;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/v40;", "", "<init>", "()V", "b", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public abstract class v40 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f28107a = 0;

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/v40$a;", "Landroidx/compose/material3/v40;", "Landroidx/compose/ui/e$b;", "alignment", "<init>", "(Landroidx/compose/ui/e$b;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "Landroidx/compose/ui/e$b;", "a", "()Landroidx/compose/ui/e$b;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a extends v40 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f28108c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final e.b f28109b;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @qd.l
        public final e.b a() {
            return this.f28109b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return Intrinsics.g(this.f28109b, ((a) obj).f28109b);
            }
            return false;
        }

        public int hashCode() {
            return this.f28109b.hashCode();
        }

        @qd.l
        public String toString() {
            return "Above(alignment=" + this.f28109b + ')';
        }

        public a(@qd.l e.b bVar) {
            super(null);
            this.f28109b = bVar;
        }

        public /* synthetic */ a(e.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? androidx.compose.ui.e.f31990a.u() : bVar);
        }
    }

    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/v40$b;", "Landroidx/compose/material3/v40;", "", "alwaysMinimize", "Landroidx/compose/ui/e$b;", "minimizedAlignment", "expandedAlignment", "<init>", "(ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "Z", "a", "()Z", "c", "Landroidx/compose/ui/e$b;", "()Landroidx/compose/ui/e$b;", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class b extends v40 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f28110e = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f28111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final e.b f28112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final e.b f28113d;

        public b() {
            this(false, null, null, 7, null);
        }

        public final boolean a() {
            return this.f28111b;
        }

        @qd.l
        public final e.b b() {
            return this.f28113d;
        }

        @qd.l
        public final e.b c() {
            return this.f28112c;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f28111b == bVar.f28111b && Intrinsics.g(this.f28112c, bVar.f28112c) && Intrinsics.g(this.f28113d, bVar.f28113d);
        }

        public int hashCode() {
            return this.f28113d.hashCode() + ((this.f28112c.hashCode() + (Boolean.hashCode(this.f28111b) * 31)) * 31);
        }

        @qd.l
        public String toString() {
            return "Attached(alwaysMinimize=" + this.f28111b + ", minimizedAlignment=" + this.f28112c + ", expandedAlignment=" + this.f28113d + ')';
        }

        public /* synthetic */ b(boolean z10, e.b bVar, e.b bVar2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? androidx.compose.ui.e.f31990a.u() : bVar, (i10 & 4) != 0 ? androidx.compose.ui.e.f31990a.u() : bVar2);
        }

        public b(boolean z10, @qd.l e.b bVar, @qd.l e.b bVar2) {
            super(null);
            this.f28111b = z10;
            this.f28112c = bVar;
            this.f28113d = bVar2;
        }
    }

    public /* synthetic */ v40(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private v40() {
    }
}