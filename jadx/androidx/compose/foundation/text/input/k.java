package androidx.compose.foundation.text.input;

import androidx.camera.camera2.internal.i1;
import androidx.camera.camera2.internal.o3;
import androidx.compose.foundation.text.input.internal.n4;
import androidx.compose.foundation.text.input.internal.q4;
import androidx.compose.foundation.w2;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u0;
import androidx.compose.ui.text.u4;
import androidx.compose.ui.text.z3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\r\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\\B3\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\u0014J;\u0010)\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u001a\b\u0002\u0010(\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020&0%j\u0002`'\u0018\u00010$H\u0000¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0000¢\u0006\u0004\b-\u0010\u0012J\u000f\u0010.\u001a\u00020\u0010H\u0000¢\u0006\u0004\b.\u0010\u0014J%\u00101\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J;\u00105\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u00100\u001a\u00020/2\b\b\u0002\u00103\u001a\u00020\f2\b\b\u0002\u00104\u001a\u00020\fH\u0000¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u00020/H\u0000¢\u0006\u0004\b8\u00109J\u001d\u0010:\u001a\u00060\u0001j\u0002`\u00022\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b:\u0010;J-\u0010:\u001a\u00060\u0001j\u0002`\u00022\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b:\u0010<J\u001b\u0010:\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b:\u0010?J\u0015\u0010@\u001a\u00020=2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b@\u0010AJ\u000f\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020/¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u0010¢\u0006\u0004\bG\u0010\u0014J\u0015\u0010H\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\bJ\u0010IJ]\u0010O\u001a\u00020\u00032\b\b\u0002\u0010K\u001a\u00020\u001b2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u001b2\u001a\b\u0002\u0010M\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020&0%j\u0002`'\u0018\u00010$2\u001a\b\u0002\u0010N\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020&0%j\u0002`'\u0018\u00010$H\u0000¢\u0006\u0004\bO\u0010PJ'\u0010R\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020&2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0000¢\u0006\u0004\bR\u0010SJ%\u0010V\u001a\u00020\u00102\u0006\u0010U\u001a\u00020T2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\bV\u0010WJ%\u0010Z\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020X2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\bZ\u0010[R\u001a\u0010\u0007\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010`R\u0014\u0010c\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010dR\u0016\u0010f\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010)R.\u0010L\u001a\u0004\u0018\u00010\u001b2\b\u0010g\u001a\u0004\u0018\u00010\u001b8\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR@\u0010M\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0018\u00010m2\u0014\u0010g\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0%\u0018\u00010m8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0013\u0010n\u001a\u0004\bo\u0010pR@\u0010u\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001b\u0018\u00010q2\u0014\u0010g\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u001b\u0018\u00010q8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b.\u0010r\u001a\u0004\bs\u0010tR\"\u0010z\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010v\u001a\u0004\bw\u0010 \"\u0004\bx\u0010yR7\u0010\u0082\u0001\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020&0%j\u0002`'\u0018\u00010{8\u0000@\u0000X\u0080\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0087\u0001\u001a\u00030\u0083\u00018FX\u0087\u0004¢\u0006\u000f\u0012\u0005\b\u0086\u0001\u0010\u0014\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u008a\u0001\u001a\u00020\u00058@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0014\u0010\u008d\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0013\u0010\u008f\u0001\u001a\u00020/8F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010FR\u0014\u0010\u0092\u0001\u001a\u00020\u001b8F¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0013\u0010\u0094\u0001\u001a\u00020\u00168G¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010 R'\u0010K\u001a\u00020\u001b2\u0006\u0010g\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\b\u0095\u0001\u0010\u0091\u0001\"\u0005\b\u0096\u0001\u0010\u001e¨\u0006\u0097\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/k;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "Landroidx/compose/foundation/text/input/m;", "initialValue", "Landroidx/compose/foundation/text/input/internal/p;", "initialChanges", "originalValue", "Landroidx/compose/foundation/text/input/internal/n4;", "offsetMappingCalculator", "<init>", "(Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/p;Landroidx/compose/foundation/text/input/m;Landroidx/compose/foundation/text/input/internal/n4;)V", "", "replaceStart", "replaceEnd", "newLength", "", "z", "(III)V", "g", "()V", "index", "", "startExclusive", "endExclusive", "F", "(IZZ)V", "Landroidx/compose/ui/text/t4;", "range", "G", "(J)V", "x", "()Z", "i", "start", "end", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/foundation/text/input/PlacedAnnotation;", "annotations", "J", "(IILjava/util/List;)V", "Landroidx/compose/foundation/text/input/t;", "type", "M", "h", "", "text", "C", "(IILjava/lang/CharSequence;)V", "textStart", "textEnd", "D", "(IILjava/lang/CharSequence;II)V", "newText", "P", "(Ljava/lang/CharSequence;)V", "append", "(Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;", "", "char", "(C)Ljava/lang/Appendable;", "f", "(I)C", "", "toString", "()Ljava/lang/String;", "e", "()Ljava/lang/CharSequence;", "H", "B", "(I)V", "A", "selection", "composition", "composingAnnotations", "outputAnnotations", "Q", "(JLandroidx/compose/ui/text/t4;Ljava/util/List;Ljava/util/List;)Landroidx/compose/foundation/text/input/m;", "annotation", "b", "(Landroidx/compose/ui/text/f$a;II)V", "Landroidx/compose/ui/text/z3;", "spanStyle", "d", "(Landroidx/compose/ui/text/z3;II)V", "Landroidx/compose/ui/text/u0;", "paragraphStyle", "c", "(Landroidx/compose/ui/text/u0;II)V", "a", "Landroidx/compose/foundation/text/input/m;", "u", "()Landroidx/compose/foundation/text/input/m;", "Landroidx/compose/foundation/text/input/internal/n4;", "Landroidx/compose/foundation/text/input/internal/q4;", "Landroidx/compose/foundation/text/input/internal/q4;", "buffer", "Landroidx/compose/foundation/text/input/internal/p;", "backingChangeTracker", "selectionInChars", "value", "Landroidx/compose/ui/text/t4;", "p", "()Landroidx/compose/ui/text/t4;", "L", "(Landroidx/compose/ui/text/t4;)V", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/collection/d;", "o", "()Landroidx/compose/runtime/collection/d;", "Lkotlin/Pair;", "Lkotlin/Pair;", "q", "()Lkotlin/Pair;", "highlight", "Z", "k", "I", "(Z)V", "canCallAddStyle", "", "j", "Ljava/util/List;", "v", "()Ljava/util/List;", "N", "(Ljava/util/List;)V", "outputTransformationAnnotations", "Landroidx/compose/foundation/text/input/k$a;", "m", "()Landroidx/compose/foundation/text/input/k$a;", "n", "changes", "l", "()Landroidx/compose/foundation/text/input/internal/p;", "changeTracker", "r", "()I", "length", "t", "originalText", "s", "()J", "originalSelection", "y", "hasSelection", "w", "O", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextFieldBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 6 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBufferKt\n*L\n1#1,776:1\n1#2:777\n1102#3,2:778\n1107#3:780\n1085#3,2:781\n35#4,5:783\n97#5,4:788\n97#5,4:792\n97#5,4:841\n97#5,4:845\n51#5,4:849\n721#6,45:796\n*S KotlinDebug\n*F\n+ 1 TextFieldBuffer.kt\nandroidx/compose/foundation/text/input/TextFieldBuffer\n*L\n170#1:778,2\n222#1:780\n222#1:781,2\n224#1:783,5\n308#1:788,4\n309#1:792,4\n475#1:841,4\n480#1:845,4\n491#1:849,4\n330#1:796,45\n*E\n"})
public final class k implements Appendable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f14606k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m f14607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final n4 f14608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final q4 f14609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.text.input.internal.p f14610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f14611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private t4 f14612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.collection.d<f.e<f.a>> f14613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Pair<t, t4> f14614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private List<f.e<f.a>> f14616j;

    /* JADX INFO: compiled from: TextFieldBuffer.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/k$a;", "", "", "changeIndex", "Landroidx/compose/ui/text/t4;", "c", "(I)J", "b", "a", "()I", "changeCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        int a();

        long b(int i10);

        long c(int i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(@qd.l final m mVar, @qd.m androidx.compose.foundation.text.input.internal.p pVar, @qd.l m mVar2, @qd.m n4 n4Var) {
        this.f14607a = mVar2;
        this.f14608b = n4Var;
        this.f14609c = new q4(mVar);
        androidx.compose.runtime.collection.d<f.e<f.a>> dVar = null;
        this.f14610d = pVar != null ? new androidx.compose.foundation.text.input.internal.p(pVar) : null;
        this.f14611e = mVar.h();
        this.f14612f = mVar.d();
        List<f.e<f.a>> listC = mVar.c();
        if (listC != null && !listC.isEmpty()) {
            int size = mVar.c().size();
            Function1 function1 = new Function1() { // from class: androidx.compose.foundation.text.input.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return k.j(mVar, ((Integer) obj).intValue());
                }
            };
            f.e[] eVarArr = new f.e[size];
            for (int i10 = 0; i10 < size; i10++) {
                eVarArr[i10] = function1.invoke(Integer.valueOf(i10));
            }
            dVar = new androidx.compose.runtime.collection.d<>(eVarArr, size);
        }
        this.f14613g = dVar;
        this.f14615i = this.f14608b != null;
    }

    public static /* synthetic */ void E(k kVar, int i10, int i11, CharSequence charSequence, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        int i15 = i12;
        if ((i14 & 16) != 0) {
            i13 = charSequence.length();
        }
        kVar.D(i10, i11, charSequence, i15, i13);
    }

    private final void F(int i10, boolean z10, boolean z11) {
        boolean z12 = false;
        int i11 = z10 ? 0 : -1;
        int iC = z11 ? this.f14609c.c() : this.f14609c.c() + 1;
        if (i11 <= i10 && i10 < iC) {
            z12 = true;
        }
        if (z12) {
            return;
        }
        StringBuilder sbA = i1.a("Expected ", i10, " to be in [", i11, ", ");
        sbA.append(iC);
        sbA.append(')');
        androidx.compose.foundation.internal.g.g(sbA.toString());
    }

    private final void G(long j10) {
        long jB = u4.b(0, this.f14609c.c());
        if (t4.d(jB, j10)) {
            return;
        }
        androidx.compose.foundation.internal.g.g("Expected " + ((Object) t4.q(j10)) + " to be in " + ((Object) t4.q(jB)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void K(k kVar, int i10, int i11, List list, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            list = null;
        }
        kVar.J(i10, i11, list);
    }

    private final void L(t4 t4Var) {
        if (t4Var != null && !t4.h(t4Var.r())) {
            this.f14612f = t4Var;
            return;
        }
        this.f14612f = null;
        androidx.compose.runtime.collection.d<f.e<f.a>> dVar = this.f14613g;
        if (dVar != null) {
            dVar.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static m R(k kVar, long j10, t4 t4Var, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = kVar.f14611e;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            t4Var = kVar.f14612f;
        }
        t4 t4Var2 = t4Var;
        if ((i10 & 4) != 0) {
            androidx.compose.runtime.collection.d<f.e<f.a>> dVar = kVar.f14613g;
            if (dVar != null) {
                List<f.e<f.a>> listI = dVar.i();
                list = !listI.isEmpty() ? listI : null;
            }
        }
        return kVar.Q(j11, t4Var2, list, (i10 & 8) != 0 ? null : list2);
    }

    private final void g() {
        l().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f.e j(m mVar, int i10) {
        return mVar.c().get(i10);
    }

    @w2
    public static /* synthetic */ void n() {
    }

    private final void z(int i10, int i11, int i12) {
        l().f(i10, i11, i12);
        n4 n4Var = this.f14608b;
        if (n4Var != null) {
            n4Var.e(i10, i11, i12);
        }
        this.f14611e = l.a(this.f14611e, i10, i11, i12);
    }

    public final void A(int i10) {
        F(i10, false, true);
        int i11 = i10 + 1;
        int iC = this.f14609c.c();
        if (i11 > iC) {
            i11 = iC;
        }
        this.f14611e = u4.b(i11, i11);
    }

    public final void B(int i10) {
        F(i10, true, false);
        this.f14611e = u4.b(i10, i10);
    }

    public final void C(int i10, int i11, @qd.l CharSequence charSequence) {
        D(i10, i11, charSequence, 0, charSequence.length());
    }

    public final void D(int i10, int i11, @qd.l CharSequence charSequence, int i12, int i13) {
        if (!(i10 <= i11)) {
            androidx.compose.foundation.internal.g.g("Expected start=" + i10 + " <= end=" + i11);
        }
        if (!(i12 <= i13)) {
            androidx.compose.foundation.internal.g.g("Expected textStart=" + i12 + " <= textEnd=" + i13);
        }
        int I = RangesKt.I(i10, 0, this.f14609c.c());
        int I2 = RangesKt.I(i11, 0, this.f14609c.c());
        int I3 = RangesKt.I(i12, 0, charSequence.length());
        int I4 = RangesKt.I(i13, 0, charSequence.length());
        z(I, I2, I4 - I3);
        this.f14609c.d(I, I2, charSequence, I3, I4);
        L(null);
        this.f14614h = null;
    }

    public final void H() {
        C(0, this.f14609c.c(), this.f14607a.toString());
        O(this.f14607a.h());
        g();
    }

    public final void I(boolean z10) {
        this.f14615i = z10;
    }

    public final void J(int i10, int i11, @qd.m List<f.e<f.a>> list) {
        if (i10 < 0 || i10 > this.f14609c.c()) {
            StringBuilder sbA = o3.a("start (", i10, ") offset is outside of text region ");
            sbA.append(this.f14609c.c());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i11 < 0 || i11 > this.f14609c.c()) {
            StringBuilder sbA2 = o3.a("end (", i11, ") offset is outside of text region ");
            sbA2.append(this.f14609c.c());
            throw new IndexOutOfBoundsException(sbA2.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(j.a("Do not set reversed or empty range: ", i10, " > ", i11));
        }
        L(t4.b(u4.b(i10, i11)));
        androidx.compose.runtime.collection.d<f.e<f.a>> dVar = this.f14613g;
        if (dVar != null) {
            dVar.clear();
        }
        List<f.e<f.a>> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        if (this.f14613g == null) {
            this.f14613g = new androidx.compose.runtime.collection.d<>(new f.e[16], 0);
        }
        int size = list2.size();
        for (int i12 = 0; i12 < size; i12++) {
            f.e<f.a> eVar = list.get(i12);
            androidx.compose.runtime.collection.d<f.e<f.a>> dVar2 = this.f14613g;
            if (dVar2 != null) {
                dVar2.add(f.e.f(eVar, null, eVar.i() + i10, eVar.g() + i10, null, 9, null));
            }
        }
    }

    public final void M(int i10, int i11, int i12) {
        if (i11 >= i12) {
            throw new IllegalArgumentException(j.a("Do not set reversed or empty range: ", i11, " > ", i12));
        }
        this.f14614h = new Pair<>(t.c(i10), t4.b(u4.b(RangesKt.I(i11, 0, this.f14609c.c()), RangesKt.I(i12, 0, this.f14609c.c()))));
    }

    public final void N(@qd.m List<f.e<f.a>> list) {
        this.f14616j = list;
    }

    public final void O(long j10) {
        G(j10);
        this.f14611e = j10;
        this.f14614h = null;
    }

    public final void P(@qd.l CharSequence charSequence) {
        int i10;
        int i11;
        q4 q4Var = this.f14609c;
        int length = q4Var.length();
        int length2 = charSequence.length();
        boolean z10 = false;
        if (q4Var.length() <= 0 || charSequence.length() <= 0) {
            i10 = 0;
            i11 = 0;
        } else {
            int i12 = 0;
            int i13 = 0;
            boolean z11 = false;
            while (true) {
                if (!z10) {
                    if (q4Var.charAt(i12) == charSequence.charAt(i13)) {
                        i12++;
                        i13++;
                    } else {
                        z10 = true;
                    }
                }
                if (!z11) {
                    if (q4Var.charAt(length - 1) == charSequence.charAt(length2 - 1)) {
                        length--;
                        length2--;
                    } else {
                        z11 = true;
                    }
                }
                if (i12 >= length || i13 >= length2 || (z10 && z11)) {
                    break;
                }
            }
            i10 = i12;
            i11 = i13;
        }
        int i14 = length;
        int i15 = length2;
        if (i10 < i14 || i11 < i15) {
            D(i10, i14, charSequence, i11, i15);
        }
    }

    @qd.l
    public final m Q(long j10, @qd.m t4 t4Var, @qd.m List<f.e<f.a>> list, @qd.m List<f.e<f.a>> list2) {
        return new m(this.f14609c.toString(), j10, t4Var, null, list, list2, 8, null);
    }

    @Override // java.lang.Appendable
    @qd.l
    public Appendable append(char c10) {
        z(this.f14609c.c(), this.f14609c.c(), 1);
        q4 q4Var = this.f14609c;
        q4.e(q4Var, q4Var.c(), this.f14609c.c(), String.valueOf(c10), 0, 0, 24, null);
        return this;
    }

    public final void b(@qd.l f.a aVar, int i10, int i11) {
        if (!this.f14615i) {
            androidx.compose.foundation.internal.g.i("You can add styling to a [TextFieldBuffer] only from an [OutputTransformation].");
        }
        if (this.f14616j == null) {
            this.f14616j = new ArrayList();
        }
        List<f.e<f.a>> list = this.f14616j;
        if (list != null) {
            list.add(new f.e<>(aVar, i10, i11));
        }
    }

    public final void c(@qd.l u0 u0Var, int i10, int i11) {
        b(u0Var, i10, i11);
    }

    public final void d(@qd.l z3 z3Var, int i10, int i11) {
        b(z3Var, i10, i11);
    }

    @qd.l
    public final CharSequence e() {
        return this.f14609c;
    }

    public final char f(int i10) {
        return this.f14609c.b(i10);
    }

    public final void h() {
        this.f14614h = null;
    }

    public final void i() {
        L(null);
    }

    public final boolean k() {
        return this.f14615i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final androidx.compose.foundation.text.input.internal.p l() {
        androidx.compose.foundation.text.input.internal.p pVar = this.f14610d;
        if (pVar != null) {
            return pVar;
        }
        androidx.compose.foundation.text.input.internal.p pVar2 = new androidx.compose.foundation.text.input.internal.p(null, 1, 0 == true ? 1 : 0);
        this.f14610d = pVar2;
        return pVar2;
    }

    @qd.l
    public final a m() {
        return l();
    }

    @qd.m
    public final androidx.compose.runtime.collection.d<f.e<f.a>> o() {
        return this.f14613g;
    }

    @qd.m
    public final t4 p() {
        return this.f14612f;
    }

    @qd.m
    public final Pair<t, t4> q() {
        return this.f14614h;
    }

    public final int r() {
        return this.f14609c.c();
    }

    public final long s() {
        return this.f14607a.h();
    }

    @qd.l
    public final CharSequence t() {
        return this.f14607a.i();
    }

    @qd.l
    public String toString() {
        return this.f14609c.toString();
    }

    @qd.l
    public final m u() {
        return this.f14607a;
    }

    @qd.m
    public final List<f.e<f.a>> v() {
        return this.f14616j;
    }

    public final long w() {
        return this.f14611e;
    }

    public final boolean x() {
        return this.f14612f != null;
    }

    @JvmName(name = "hasSelection")
    public final boolean y() {
        return !t4.h(this.f14611e);
    }

    @Override // java.lang.Appendable
    @qd.l
    public Appendable append(@qd.m CharSequence charSequence) {
        if (charSequence != null) {
            z(this.f14609c.c(), this.f14609c.c(), charSequence.length());
            q4 q4Var = this.f14609c;
            q4.e(q4Var, q4Var.c(), this.f14609c.c(), charSequence, 0, 0, 24, null);
        }
        return this;
    }

    public /* synthetic */ k(m mVar, androidx.compose.foundation.text.input.internal.p pVar, m mVar2, n4 n4Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, (i10 & 2) != 0 ? null : pVar, (i10 & 4) != 0 ? mVar : mVar2, (i10 & 8) != 0 ? null : n4Var);
    }

    @Override // java.lang.Appendable
    @qd.l
    public Appendable append(@qd.m CharSequence charSequence, int i10, int i11) {
        if (charSequence != null) {
            z(this.f14609c.c(), this.f14609c.c(), i11 - i10);
            q4 q4Var = this.f14609c;
            q4.e(q4Var, q4Var.c(), this.f14609c.c(), charSequence.subSequence(i10, i11), 0, 0, 24, null);
        }
        return this;
    }
}