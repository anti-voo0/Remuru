package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Ruler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB*\b\u0002\u0012\u001f\u0010\u0006\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tJ'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/layout/v;", "Landroidx/compose/ui/layout/d3;", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/t2$a;", "", "Lkotlin/ExtensionFunctionType;", "calculation", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "()V", "coordinate", "Landroidx/compose/ui/layout/j0;", "sourceCoordinates", "targetCoordinates", "a", "(FLandroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)F", "c", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nRuler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ruler.kt\nandroidx/compose/ui/layout/HorizontalRuler\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,164:1\n54#2:165\n85#3:166\n53#3,3:168\n70#3:172\n30#4:167\n69#5:171\n23#6:173\n*S KotlinDebug\n*F\n+ 1 Ruler.kt\nandroidx/compose/ui/layout/HorizontalRuler\n*L\n115#1:165\n115#1:166\n115#1:168,3\n116#1:172\n115#1:167\n116#1:171\n116#1:173\n*E\n"})
public final class v extends d3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f34327c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34328d = 0;

    /* JADX INFO: compiled from: Ruler.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\t\u0010\bJ;\u0010\u0012\u001a\u00020\u00052,\u0010\u0011\u001a(\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "<init>", "()V", "", "Landroidx/compose/ui/layout/v;", "rulers", "b", "([Landroidx/compose/ui/layout/v;)Landroidx/compose/ui/layout/v;", "c", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/t2$a;", "", "Lkotlin/ParameterName;", "name", "defaultValue", "Lkotlin/ExtensionFunctionType;", "calculation", "a", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/v;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.layout.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Ruler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "defaultValue", "d", "(Landroidx/compose/ui/layout/t2$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 1, 0})
        static final class C0252a extends Lambda implements Function2<t2.a, Float, Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v[] f34329b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0252a(v[] vVarArr) {
                super(2);
                this.f34329b = vVarArr;
            }

            public final Float d(t2.a aVar, float f10) {
                return Float.valueOf(e3.b(aVar, true, this.f34329b, f10));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Float invoke(t2.a aVar, Float f10) {
                return d(aVar, f10.floatValue());
            }
        }

        /* JADX INFO: compiled from: Ruler.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "defaultValue", "d", "(Landroidx/compose/ui/layout/t2$a;F)Ljava/lang/Float;"}, k = 3, mv = {2, 1, 0})
        static final class b extends Lambda implements Function2<t2.a, Float, Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ v[] f34330b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(v[] vVarArr) {
                super(2);
                this.f34330b = vVarArr;
            }

            public final Float d(t2.a aVar, float f10) {
                return Float.valueOf(e3.b(aVar, false, this.f34330b, f10));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Float invoke(t2.a aVar, Float f10) {
                return d(aVar, f10.floatValue());
            }
        }

        private a() {
        }

        @qd.l
        public final v a(@qd.l Function2<? super t2.a, ? super Float, Float> function2) {
            return new v(function2, null);
        }

        @qd.l
        public final v b(@qd.l v... vVarArr) {
            return new v(new C0252a(vVarArr), null);
        }

        @qd.l
        public final v c(@qd.l v... vVarArr) {
            return new v(new b(vVarArr), null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v() {
        super(null, 0 == true ? 1 : 0);
    }

    @Override // androidx.compose.ui.layout.d3
    public float a(float f10, @qd.l j0 j0Var, @qd.l j0 j0Var2) {
        return Float.intBitsToFloat((int) (j0Var2.w0(j0Var, (((long) Float.floatToRawIntBits(((int) (j0Var.b() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)) & 4294967295L));
    }

    private v(Function2<? super t2.a, ? super Float, Float> function2) {
        super(function2, null);
    }

    public v(Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        super(function2, null);
    }
}