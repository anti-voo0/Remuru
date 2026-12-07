package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u0000 \n2\u00020\u0001:\u0002\n\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/g8;", "", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/i;", "b", "(Landroidx/compose/ui/unit/x;)F", "d", "()F", "c", "a", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface g8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f9994a = b.f10000a;

    /* JADX INFO: compiled from: Padding.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u0012\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u0012\u0004\b\u001f\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u0012\u0004\b \u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b!\u0010\u001c\u0012\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/g8$a;", "Landroidx/compose/foundation/layout/g8;", "Landroidx/compose/ui/unit/i;", "left", "top", "right", "bottom", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/x;", "layoutDirection", "b", "(Landroidx/compose/ui/unit/x;)F", "d", "()F", "c", "a", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "F", "f", "()V", "h", "g", "e", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValues$Absolute\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,520:1\n93#2,4:521\n118#3:525\n118#3:526\n118#3:527\n118#3:528\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValues$Absolute\n*L\n208#1:521,4\n201#1:525\n202#1:526\n203#1:527\n204#1:528\n*E\n"})
    public static final class a implements g8 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f9995f = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f9996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f9997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f9998d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f9999e;

        public a(float f10, float f11, float f12, float f13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0 : f10, (i10 & 2) != 0 ? 0 : f11, (i10 & 4) != 0 ? 0 : f12, (i10 & 8) != 0 ? 0 : f13);
        }

        @androidx.compose.runtime.a9
        private static /* synthetic */ void e() {
        }

        @androidx.compose.runtime.a9
        private static /* synthetic */ void f() {
        }

        @androidx.compose.runtime.a9
        private static /* synthetic */ void g() {
        }

        @androidx.compose.runtime.a9
        private static /* synthetic */ void h() {
        }

        @Override // androidx.compose.foundation.layout.g8
        public float a() {
            return this.f9999e;
        }

        @Override // androidx.compose.foundation.layout.g8
        public float b(@qd.l androidx.compose.ui.unit.x xVar) {
            return this.f9996b;
        }

        @Override // androidx.compose.foundation.layout.g8
        public float c(@qd.l androidx.compose.ui.unit.x xVar) {
            return this.f9998d;
        }

        @Override // androidx.compose.foundation.layout.g8
        public float d() {
            return this.f9997c;
        }

        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return androidx.compose.ui.unit.i.l(this.f9996b, aVar.f9996b) && androidx.compose.ui.unit.i.l(this.f9997c, aVar.f9997c) && androidx.compose.ui.unit.i.l(this.f9998d, aVar.f9998d) && androidx.compose.ui.unit.i.l(this.f9999e, aVar.f9999e);
        }

        public int hashCode() {
            return Float.hashCode(this.f9999e) + androidx.compose.animation.v0.a(this.f9998d, androidx.compose.animation.v0.a(this.f9997c, Float.hashCode(this.f9996b) * 31, 31), 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("PaddingValues.Absolute(left=");
            androidx.compose.foundation.j1.a(this.f9996b, sb2, ", top=");
            androidx.compose.foundation.j1.a(this.f9997c, sb2, ", right=");
            androidx.compose.foundation.j1.a(this.f9998d, sb2, ", bottom=");
            sb2.append((Object) androidx.compose.ui.unit.i.s(this.f9999e));
            sb2.append(')');
            return sb2.toString();
        }

        public /* synthetic */ a(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
            this(f10, f11, f12, f13);
        }

        private a(float f10, float f11, float f12, float f13) {
            this.f9996b = f10;
            this.f9997c = f11;
            this.f9998d = f12;
            this.f9999e = f13;
            if (!((f10 >= 0.0f) & (f11 >= 0.0f) & (f12 >= 0.0f)) || !(f13 >= 0.0f)) {
                w.a.f("Padding must be non-negative");
            }
        }
    }

    /* JADX INFO: compiled from: Padding.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0005\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/layout/g8$b;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/g8;", "b", "Landroidx/compose/foundation/layout/g8;", "a", "()Landroidx/compose/foundation/layout/g8;", "Zero", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f10000a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final g8 f10001b = new a(0.0f, 0.0f, 0.0f, 0.0f, 15, null);

        private b() {
        }

        @androidx.compose.runtime.a9
        public static /* synthetic */ void b() {
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final g8 a() {
            return f10001b;
        }
    }

    float a();

    float b(@qd.l androidx.compose.ui.unit.x xVar);

    float c(@qd.l androidx.compose.ui.unit.x xVar);

    float d();
}