package androidx.window.embedding;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DividerAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b&\u0018\u0000 \u000e2\u00020\u0001:\u0004\u000f\u0010\u000e\fB\u001d\b\u0002\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/window/embedding/l;", "", "", "widthDp", "color", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "()I", "c", "e", "d", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f64532d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f64534f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f64535g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f64536h = -1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f64537i = -16777216;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final b f64531c = new b(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l f64533e = new a();

    /* JADX INFO: compiled from: DividerAttributes.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/window/embedding/l$a", "Landroidx/window/embedding/l;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends l {
        /* JADX WARN: Illegal instructions before constructor call */
        a() {
            int i10 = 0;
            super(i10, i10, 3, null);
        }

        public int hashCode() {
            return 1252392571;
        }

        @Override // androidx.window.embedding.l
        public String toString() {
            return "NO_DIVIDER";
        }
    }

    /* JADX INFO: compiled from: DividerAttributes.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0013\u0010\u000b\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0014\u0010 \u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010!\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b#\u0010\u001c¨\u0006$"}, d2 = {"Landroidx/window/embedding/l$b;", "", "<init>", "()V", "", "widthDp", "", "f", "(I)V", "color", "e", "c", "(I)I", "type", "", "dragRangeMinRatio", "dragRangeMaxRatio", "", "isDraggingToFullscreenAllowed", "Landroidx/window/embedding/l;", "d", "(IIIFFZ)Landroidx/window/embedding/l;", "hasDragRangeMinRatio", "hasDragRangeMaxRatio", "hasIsDraggingToFullscreenAllowed", "g", "(IZZZ)V", "WIDTH_SYSTEM_DEFAULT", "I", "NO_DIVIDER", "Landroidx/window/embedding/l;", "TYPE_VALUE_FIXED", "TYPE_VALUE_DRAGGABLE", "DRAG_RANGE_VALUE_UNSPECIFIED", "F", "COLOR_SYSTEM_DEFAULT", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int c(int i10) {
            return i10 >>> 24;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(@androidx.annotation.l int i10) {
            if ((i10 >>> 24) != 255) {
                throw new IllegalArgumentException(androidx.camera.core.processing.util.d.a(i10, new StringBuilder("Divider color must be opaque. Got: ")).toString());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(int i10) {
            if (i10 != -1 && i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("widthDp must be greater than or equal to 0 or WIDTH_SYSTEM_DEFAULT. Got: ", i10).toString());
            }
        }

        @qd.l
        public final l d(int i10, int i11, int i12, float f10, float f11, boolean z10) {
            if (i10 == 0) {
                e.a aVar = new e.a();
                aVar.c(i11);
                aVar.b(i12);
                return aVar.a();
            }
            if (i10 != 1) {
                throw new IllegalArgumentException(androidx.compose.animation.core.z.a("Got unknown divider type ", i10, '!'));
            }
            d.a aVar2 = new d.a();
            aVar2.e(i11);
            aVar2.b(i12);
            aVar2.d(z10);
            if (f10 == -1.0f || f11 == -1.0f) {
                aVar2.c(c.f64541b);
            } else {
                aVar2.c(new c.C0631c(f10, f11));
            }
            return aVar2.a();
        }

        public final void g(int i10, boolean z10, boolean z11, boolean z12) {
            if (i10 == 1) {
                return;
            }
            if (z10) {
                throw new IllegalArgumentException("Fixed divider does not allow attribute dragRangeMinRatio!");
            }
            if (z11) {
                throw new IllegalArgumentException("Fixed divider does not allow attribute dragRangeMaxRatio!");
            }
            if (z12) {
                throw new IllegalArgumentException("Fixed divider does not allow attribute isDraggingToFullscreenAllowed!");
            }
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: DividerAttributes.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b&\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Landroidx/window/embedding/l$c;", "", "<init>", "()V", "a", "c", "b", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f64540a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f64541b = new a(null);

        /* JADX INFO: compiled from: DividerAttributes.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/window/embedding/l$c$a", "Landroidx/window/embedding/l$c;", "", "toString", "()Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a extends c {
            a() {
                super(null);
            }

            public String toString() {
                return "DRAG_RANGE_SYSTEM_DEFAULT";
            }
        }

        /* JADX INFO: compiled from: DividerAttributes.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/embedding/l$c$b;", "", "<init>", "()V", "Landroidx/window/embedding/l$c;", "DRAG_RANGE_SYSTEM_DEFAULT", "Landroidx/window/embedding/l$c;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class b {
            private b() {
            }

            public b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX INFO: renamed from: androidx.window.embedding.l$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DividerAttributes.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/window/embedding/l$c$c;", "Landroidx/window/embedding/l$c;", "", "minRatio", "maxRatio", "<init>", "(FF)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "c", "F", "b", "()F", "d", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0631c extends c {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final float f64542c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final float f64543d;

            public C0631c(@androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f10, @androidx.annotation.x(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f11) {
                super(null);
                this.f64542c = f10;
                this.f64543d = f11;
                if (f10 <= 0.0d || f10 >= 1.0d) {
                    throw new IllegalArgumentException("minRatio must be in the interval (0.0, 1.0)");
                }
                if (f11 <= 0.0d || f11 >= 1.0d) {
                    throw new IllegalArgumentException("maxRatio must be in the interval (0.0, 1.0)");
                }
                if (f10 > f11) {
                    throw new IllegalArgumentException("minRatio must be less than or equal to maxRatio");
                }
            }

            public final float a() {
                return this.f64543d;
            }

            public final float b() {
                return this.f64542c;
            }

            public boolean equals(@qd.m Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0631c)) {
                    return false;
                }
                C0631c c0631c = (C0631c) obj;
                return this.f64542c == c0631c.f64542c && this.f64543d == c0631c.f64543d;
            }

            public int hashCode() {
                return Float.hashCode(this.f64543d) + (Float.hashCode(this.f64542c) * 31);
            }

            @qd.l
            public String toString() {
                StringBuilder sb2 = new StringBuilder("SplitRatioDragRange[");
                sb2.append(this.f64542c);
                sb2.append(", ");
                return androidx.compose.animation.e.a(sb2, this.f64543d, ']');
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: DividerAttributes.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u001cB1\b\u0003\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/window/embedding/l$d;", "Landroidx/window/embedding/l;", "", "widthDp", "color", "Landroidx/window/embedding/l$c;", "dragRange", "", "isDraggingToFullscreenAllowed", "<init>", "(IILandroidx/window/embedding/l$c;Z)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "j", "Landroidx/window/embedding/l$c;", "c", "()Landroidx/window/embedding/l$c;", "k", "Z", "d", "()Z", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends l {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private final c f64544j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final boolean f64545k;

        public /* synthetic */ d(int i10, int i11, c cVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, i11, cVar, z10);
        }

        @qd.l
        public final c c() {
            return this.f64544j;
        }

        public final boolean d() {
            return this.f64545k;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return b() == dVar.b() && a() == dVar.a() && Intrinsics.g(this.f64544j, dVar.f64544j) && this.f64545k == dVar.f64545k;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f64545k) + ((this.f64544j.hashCode() + ((a() + (b() * 31)) * 31)) * 31);
        }

        @Override // androidx.window.embedding.l
        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(d.class.getSimpleName());
            sb2.append("{width=");
            sb2.append(b());
            sb2.append(", color=");
            sb2.append(a());
            sb2.append(", primaryContainerDragRange=");
            sb2.append(this.f64544j);
            sb2.append(", isDraggingToFullscreenAllowed=");
            return androidx.camera.core.impl.r3.a(sb2, this.f64545k, '}');
        }

        /* synthetic */ d(int i10, int i11, c cVar, boolean z10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? -1 : i10, (i12 & 2) != 0 ? -16777216 : i11, (i12 & 4) != 0 ? c.f64541b : cVar, (i12 & 8) != 0 ? false : z10);
        }

        /* JADX INFO: compiled from: DividerAttributes.kt */
        @androidx.window.c(version = 6)
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/window/embedding/l$d$a;", "", "<init>", "()V", "Landroidx/window/embedding/l$d;", "original", "(Landroidx/window/embedding/l$d;)V", "", "widthDp", "e", "(I)Landroidx/window/embedding/l$d$a;", "color", "b", "Landroidx/window/embedding/l$c;", "dragRange", "c", "(Landroidx/window/embedding/l$c;)Landroidx/window/embedding/l$d$a;", "", "allowed", "d", "(Z)Landroidx/window/embedding/l$d$a;", "a", "()Landroidx/window/embedding/l$d;", "I", "Landroidx/window/embedding/l$c;", "Z", "isDraggingToFullscreenAllowed", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @androidx.annotation.g0(from = -1)
            private int f64546a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @androidx.annotation.l
            private int f64547b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @qd.l
            private c f64548c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f64549d;

            public a() {
                this.f64546a = -1;
                this.f64547b = -16777216;
                this.f64548c = c.f64541b;
            }

            @androidx.window.c(version = 6)
            @qd.l
            public final d a() {
                return new d(this.f64546a, this.f64547b, this.f64548c, this.f64549d, null);
            }

            @androidx.window.c(version = 6)
            @qd.l
            public final a b(@androidx.annotation.l int i10) {
                l.f64531c.e(i10);
                this.f64547b = i10;
                return this;
            }

            @androidx.window.c(version = 6)
            @qd.l
            public final a c(@qd.l c dragRange) {
                Intrinsics.p(dragRange, "dragRange");
                this.f64548c = dragRange;
                return this;
            }

            @androidx.window.c(version = 7)
            @qd.l
            public final a d(boolean z10) {
                this.f64549d = z10;
                return this;
            }

            @androidx.window.c(version = 6)
            @qd.l
            public final a e(@androidx.annotation.g0(from = -1) int i10) {
                l.f64531c.f(i10);
                this.f64546a = i10;
                return this;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @androidx.window.c(version = 6)
            public a(@qd.l d original) {
                this();
                Intrinsics.p(original, "original");
                this.f64546a = original.b();
                this.f64548c = original.c();
                this.f64547b = original.a();
                this.f64549d = original.d();
            }
        }

        @androidx.window.c(version = 6)
        private d(@androidx.annotation.g0(from = -1) int i10, @androidx.annotation.l int i11, c cVar, boolean z10) {
            super(i10, i11, null);
            this.f64544j = cVar;
            this.f64545k = z10;
        }
    }

    /* JADX INFO: compiled from: DividerAttributes.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000eB\u001d\b\u0003\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/window/embedding/l$e;", "Landroidx/window/embedding/l;", "", "widthDp", "color", "<init>", "(II)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e extends l {
        @androidx.window.c(version = 6)
        private e(@androidx.annotation.g0(from = -1) int i10, @androidx.annotation.l int i11) {
            super(i10, i11, null);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return b() == eVar.b() && a() == eVar.a();
        }

        public int hashCode() {
            return a() + (b() * 31);
        }

        e(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            super((i12 & 1) != 0 ? -1 : i10, (i12 & 2) != 0 ? -16777216 : i11, null);
        }

        /* JADX INFO: compiled from: DividerAttributes.kt */
        @androidx.window.c(version = 6)
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/window/embedding/l$e$a;", "", "<init>", "()V", "Landroidx/window/embedding/l$e;", "original", "(Landroidx/window/embedding/l$e;)V", "", "widthDp", "c", "(I)Landroidx/window/embedding/l$e$a;", "color", "b", "a", "()Landroidx/window/embedding/l$e;", "I", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @androidx.annotation.g0(from = -1)
            private int f64550a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @androidx.annotation.l
            private int f64551b;

            public a() {
                this.f64550a = -1;
                this.f64551b = -16777216;
            }

            @androidx.window.c(version = 6)
            @qd.l
            public final e a() {
                return new e(this.f64550a, this.f64551b, null);
            }

            @androidx.window.c(version = 6)
            @qd.l
            public final a b(@androidx.annotation.l int i10) {
                l.f64531c.e(i10);
                this.f64551b = i10;
                return this;
            }

            @androidx.window.c(version = 6)
            @qd.l
            public final a c(@androidx.annotation.g0(from = -1) int i10) {
                l.f64531c.f(i10);
                this.f64550a = i10;
                return this;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            @androidx.window.c(version = 6)
            public a(@qd.l e original) {
                this();
                Intrinsics.p(original, "original");
                this.f64550a = original.b();
                this.f64551b = original.a();
            }
        }

        public e(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            super(i10, i11, null);
        }
    }

    public /* synthetic */ l(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11);
    }

    public final int a() {
        return this.f64539b;
    }

    public final int b() {
        return this.f64538a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(l.class.getSimpleName());
        sb2.append("{width=");
        sb2.append(this.f64538a);
        sb2.append(", color=");
        return androidx.collection.j0.a(sb2, this.f64539b, '}');
    }

    private l(@androidx.annotation.g0(from = -1) int i10, @androidx.annotation.l int i11) {
        this.f64538a = i10;
        this.f64539b = i11;
    }

    /* synthetic */ l(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? -1 : i10, (i12 & 2) != 0 ? -16777216 : i11);
    }
}