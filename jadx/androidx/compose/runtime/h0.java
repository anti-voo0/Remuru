package androidx.compose.runtime;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 ´\u00012\u00020\u0001:\u0002´\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00042\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001f\u001a\u00020\u00042\u001a\u0010\u001e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u001c0\u001bH'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H&¢\u0006\u0004\b'\u0010\bJ\u000f\u0010(\u001a\u00020\u0004H'¢\u0006\u0004\b(\u0010\bJ\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H'¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H'¢\u0006\u0004\b-\u0010\bJ\u000f\u0010.\u001a\u00020\u0004H'¢\u0006\u0004\b.\u0010\bJ\u000f\u0010/\u001a\u00020\u0004H'¢\u0006\u0004\b/\u0010\bJ#\u00103\u001a\u00020\u0004\"\u0004\b\u0000\u001002\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u000001H'¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0004H'¢\u0006\u0004\b5\u0010\bJ\u000f\u00106\u001a\u00020\u0004H'¢\u0006\u0004\b6\u0010\bJ!\u00107\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b7\u0010\rJ\u000f\u00108\u001a\u00020\u0004H'¢\u0006\u0004\b8\u0010\bJ\u000f\u00109\u001a\u00020\u0004H'¢\u0006\u0004\b9\u0010\bJ\u000f\u0010:\u001a\u00020\u0004H'¢\u0006\u0004\b:\u0010\bJ\u0017\u0010<\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u0002H'¢\u0006\u0004\b<\u0010\u0006JB\u0010A\u001a\u00020\u0004\"\u0004\b\u0000\u0010=\"\u0004\b\u0001\u001002\u0006\u0010\u0017\u001a\u00028\u00002\u001d\u0010@\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040>¢\u0006\u0002\b?H'¢\u0006\u0004\bA\u0010BJ#\u0010E\u001a\u00020\u00012\b\u0010C\u001a\u0004\u0018\u00010\u00012\b\u0010D\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\bE\u0010FJ\u0011\u0010G\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\bG\u0010HJ\u0019\u0010I\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\bI\u0010JJ\u0019\u0010K\u001a\u00020)2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020)H\u0017¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020OH\u0017¢\u0006\u0004\bP\u0010QJ\u0017\u0010=\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020RH\u0017¢\u0006\u0004\b=\u0010SJ\u0017\u0010U\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020TH\u0017¢\u0006\u0004\bU\u0010VJ\u0017\u00100\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u0002H\u0017¢\u0006\u0004\b0\u0010WJ\u0017\u0010Y\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020XH\u0017¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020[H\u0017¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020^H\u0017¢\u0006\u0004\b_\u0010`J\u0019\u0010a\u001a\u00020)2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0017¢\u0006\u0004\ba\u0010LJ\u0017\u0010d\u001a\u00020\u00042\u0006\u0010c\u001a\u00020bH'¢\u0006\u0004\bd\u0010eJ\u001f\u0010h\u001a\u00020)2\u0006\u0010f\u001a\u00020)2\u0006\u0010g\u001a\u00020\u0002H'¢\u0006\u0004\bh\u0010iJ\u001d\u0010k\u001a\u00020\u00042\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u000401H'¢\u0006\u0004\bk\u00104J#\u0010m\u001a\u00028\u0000\"\u0004\b\u0000\u001002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000lH'¢\u0006\u0004\bm\u0010nJ#\u0010r\u001a\u00020\u00042\u0012\u0010q\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030p0oH'¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0004H'¢\u0006\u0004\bt\u0010\bJ\u001b\u0010u\u001a\u00020\u00042\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030pH'¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\u0004H'¢\u0006\u0004\bw\u0010\bJ\u000f\u0010x\u001a\u00020\u0004H&¢\u0006\u0004\bx\u0010\bJ\u001d\u0010{\u001a\u00020z2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u000401H&¢\u0006\u0004\b{\u0010|J\u000f\u0010~\u001a\u00020}H'¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020\u0004H'¢\u0006\u0005\b\u0080\u0001\u0010\bR#\u0010\u0085\u0001\u001a\u0007\u0012\u0002\b\u00030\u0081\u00018&X§\u0004¢\u0006\u000f\u0012\u0005\b\u0084\u0001\u0010\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001e\u0010\u0089\u0001\u001a\u00020)8&X§\u0004¢\u0006\u000f\u0012\u0005\b\u0088\u0001\u0010\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\u008c\u0001\u001a\u00020)8&X§\u0004¢\u0006\u000f\u0012\u0005\b\u008b\u0001\u0010\b\u001a\u0006\b\u008a\u0001\u0010\u0087\u0001R\u001e\u0010\u008f\u0001\u001a\u00020)8&X§\u0004¢\u0006\u000f\u0012\u0005\b\u008e\u0001\u0010\b\u001a\u0006\b\u008d\u0001\u0010\u0087\u0001R \u0010\u0093\u0001\u001a\u0004\u0018\u00010b8&X§\u0004¢\u0006\u000f\u0012\u0005\b\u0092\u0001\u0010\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00018&X§\u0004¢\u0006\u000e\u0012\u0005\b\u0095\u0001\u0010\b\u001a\u0005\b\u0094\u0001\u0010HR\u001e\u0010\u009a\u0001\u001a\u00020\u00028VX\u0097\u0004¢\u0006\u000f\u0012\u0005\b\u0099\u0001\u0010\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R#\u0010\u009f\u0001\u001a\u00070[j\u0003`\u009b\u00018&X§\u0004¢\u0006\u000f\u0012\u0005\b\u009e\u0001\u0010\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001e\u0010¢\u0001\u001a\u00020\u00028&X§\u0004¢\u0006\u000f\u0012\u0005\b¡\u0001\u0010\b\u001a\u0006\b \u0001\u0010\u0098\u0001R\u001f\u0010§\u0001\u001a\u00030£\u00018'X§\u0004¢\u0006\u000f\u0012\u0005\b¦\u0001\u0010\b\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010«\u0001\u001a\u00030¨\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010¯\u0001\u001a\u00030¬\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010³\u0001\u001a\u00030°\u00018'X¦\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001\u0082\u0001\u0002µ\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006¶\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/h0;", "", "", "key", "", "q0", "(I)V", "F0", "()V", "N", "J", "dataKey", "v0", "(ILjava/lang/Object;)V", "E0", "u0", "i0", "a0", "(I)Landroidx/compose/runtime/h0;", "Landroidx/compose/runtime/o7;", "c0", "()Landroidx/compose/runtime/o7;", "Landroidx/compose/runtime/c4;", "value", "parameter", "k0", "(Landroidx/compose/runtime/c4;Ljava/lang/Object;)V", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/v4;", "references", "o", "(Ljava/util/List;)V", "", "sourceInformation", "D", "(Ljava/lang/String;)V", "G", "(ILjava/lang/String;)V", "L", "E", "", "changed", "m", "(Z)V", "Z", "e0", "A", "T", "Lkotlin/Function0;", "factory", "z0", "(Lkotlin/jvm/functions/Function0;)V", "v", "y", "B", "p0", "x0", "S", "marker", "t", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "p", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "left", "right", "d0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "r0", "()Ljava/lang/Object;", "h0", "(Ljava/lang/Object;)V", "M", "(Ljava/lang/Object;)Z", "P", "(Z)Z", "", "W", "(C)Z", "", "(B)Z", "", "Q", "(S)Z", "(I)Z", "", "R", "(F)Z", "", "U", "(J)Z", "", "X", "(D)Z", "t0", "Landroidx/compose/runtime/k6;", "scope", "I", "(Landroidx/compose/runtime/k6;)V", "parametersChanged", "flags", "r", "(ZI)Z", "effect", "z", "Landroidx/compose/runtime/r0;", "f0", "(Landroidx/compose/runtime/r0;)Ljava/lang/Object;", "", "Landroidx/compose/runtime/h6;", "values", "O", "([Landroidx/compose/runtime/h6;)V", "B0", "y0", "(Landroidx/compose/runtime/h6;)V", "x", "n0", "action", "Landroidx/compose/runtime/m;", "j", "(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;", "Landroidx/compose/runtime/m0;", "K", "()Landroidx/compose/runtime/m0;", "l0", "Landroidx/compose/runtime/h;", "b0", "()Landroidx/compose/runtime/h;", "A0", "applier", "Y", "()Z", "l", "inserting", "n", "C0", "skipping", "H", "F", "defaultsInvalid", "o0", "()Landroidx/compose/runtime/k6;", "w0", "recomposeScope", "C", "w", "recomposeScopeIdentity", "D0", "()I", "j0", "compoundKeyHash", "Landroidx/compose/runtime/CompositeKeyHashCode;", "q", "()J", "m0", "compositeKeyHashCode", "k", "G0", "currentMarker", "Lkotlin/coroutines/CoroutineContext;", "g0", "()Lkotlin/coroutines/CoroutineContext;", "s", "applyCoroutineContext", "Landroidx/compose/runtime/z0;", "u", "()Landroidx/compose/runtime/z0;", "currentCompositionLocalMap", "Landroidx/compose/runtime/tooling/j;", "s0", "()Landroidx/compose/runtime/tooling/j;", "compositionData", "Landroidx/compose/runtime/j1;", "i", "()Landroidx/compose/runtime/j1;", "composition", "a", "Landroidx/compose/runtime/e3;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f30440a = a.f30441a;

    /* JADX INFO: compiled from: Composer.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/h0$a;", "", "<init>", "()V", "Landroidx/compose/runtime/f1;", "tracer", "", "d", "(Landroidx/compose/runtime/f1;)V", "Landroidx/compose/runtime/tooling/f;", "mode", "c", "(I)V", "", "enabled", "b", "(Z)V", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "Empty", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f30441a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final Object f30442b = new C0217a();

        /* JADX INFO: renamed from: androidx.compose.runtime.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Composer.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/runtime/h0$a$a", "", "", "toString", "()Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0217a {
            C0217a() {
            }

            public String toString() {
                return "Empty";
            }
        }

        private a() {
        }

        @qd.l
        public final Object a() {
            return f30442b;
        }

        @a2
        @Deprecated(message = "Use setDiagnosticStackTraceMode instead")
        public final void b(boolean z10) {
            int i10;
            if (z10) {
                androidx.compose.runtime.tooling.f.f31390b.getClass();
                i10 = androidx.compose.runtime.tooling.f.f31393e;
            } else {
                androidx.compose.runtime.tooling.f.f31390b.getClass();
                i10 = androidx.compose.runtime.tooling.f.f31391c;
            }
            j0.L(i10);
        }

        public final void c(int i10) {
            j0.L(i10);
        }

        @d3
        public final void d(@qd.m f1 f1Var) {
            j0.f30783a = f1Var;
        }
    }

    @b0
    static /* synthetic */ void A0() {
    }

    @b0
    static /* synthetic */ void C0() {
    }

    @b0
    static /* synthetic */ void F() {
    }

    @b0
    static /* synthetic */ void G0() {
    }

    @Deprecated(message = "Prefer the higher-precision compositeKeyHashCode instead", replaceWith = @ReplaceWith(expression = "compositeKeyHashCode", imports = {}))
    @c3
    static /* synthetic */ void j0() {
    }

    @b0
    static /* synthetic */ void l() {
    }

    @c3
    static /* synthetic */ void m0() {
    }

    @c3
    static /* synthetic */ void s() {
    }

    @b0
    static /* synthetic */ void w() {
    }

    @c3
    static /* synthetic */ void w0() {
    }

    @b0
    void A();

    @b0
    void B(int i10, @qd.m Object obj);

    @c3
    void B0();

    @qd.m
    Object C();

    void D(@qd.l String str);

    default int D0() {
        return Long.hashCode(q());
    }

    @b0
    void E();

    @b0
    void E0();

    @b0
    void F0();

    void G(int i10, @qd.l String str);

    boolean H();

    @c3
    void I(@qd.l k6 k6Var);

    @b0
    void J();

    @c3
    @qd.l
    m0 K();

    void L();

    @b0
    boolean M(@qd.m Object obj);

    @b0
    void N(int i10);

    @c3
    void O(@qd.l h6<?>[] h6VarArr);

    @b0
    default boolean P(boolean z10) {
        return P(z10);
    }

    @b0
    default boolean Q(short s10) {
        return Q(s10);
    }

    @b0
    default boolean R(float f10) {
        return R(f10);
    }

    @b0
    void S();

    @b0
    default boolean T(int i10) {
        return T(i10);
    }

    @b0
    default boolean U(long j10) {
        return U(j10);
    }

    @b0
    default boolean V(byte b10) {
        return V(b10);
    }

    @b0
    default boolean W(char c10) {
        return W(c10);
    }

    @b0
    default boolean X(double d10) {
        return X(d10);
    }

    boolean Y();

    @b0
    void Z();

    @qd.l
    @b0
    h0 a0(int i10);

    @qd.l
    h<?> b0();

    @qd.m
    @b0
    o7 c0();

    @qd.l
    @b0
    Object d0(@qd.m Object obj, @qd.m Object obj2);

    @b0
    void e0();

    @c3
    <T> T f0(@qd.l r0<T> r0Var);

    @qd.l
    @qd.p
    CoroutineContext g0();

    @b0
    void h0(@qd.m Object obj);

    @qd.l
    @qd.p
    j1 i();

    @b0
    void i0();

    @qd.l
    m j(@qd.l Function0<Unit> function0);

    int k();

    @c3
    void k0(@qd.l c4<?> c4Var, @qd.m Object obj);

    @qd.p
    void l0();

    @b0
    void m(boolean z10);

    boolean n();

    void n0();

    @c3
    void o(@qd.l List<Pair<v4, v4>> list);

    @qd.m
    k6 o0();

    @b0
    <V, T> void p(V v10, @qd.l Function2<? super T, ? super V, Unit> function2);

    @b0
    void p0();

    long q();

    @b0
    void q0(int i10);

    @c3
    boolean r(boolean z10, int i10);

    @qd.m
    @b0
    Object r0();

    @qd.l
    androidx.compose.runtime.tooling.j s0();

    @b0
    void t(int i10);

    @b0
    default boolean t0(@qd.m Object obj) {
        return M(obj);
    }

    @qd.l
    z0 u();

    @b0
    void u0();

    @b0
    void v();

    @b0
    void v0(int i10, @qd.m Object obj);

    @c3
    void x();

    @b0
    void x0();

    @b0
    void y();

    @c3
    void y0(@qd.l h6<?> h6Var);

    @c3
    void z(@qd.l Function0<Unit> function0);

    @b0
    <T> void z0(@qd.l Function0<? extends T> function0);
}