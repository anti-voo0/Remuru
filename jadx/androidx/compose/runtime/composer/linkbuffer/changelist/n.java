package androidx.compose.runtime.composer.linkbuffer.changelist;

import androidx.compose.runtime.c3;
import androidx.compose.runtime.composer.linkbuffer.w;
import androidx.compose.runtime.internal.y0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Operations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001:\u0002TRB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u0013*\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0011H\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010 \u001a\u00020\u00042\n\u0010\u001f\u001a\u00060\u0004j\u0002`\u001eH\u0082\b¢\u0006\u0004\b \u0010\u0019J\u001c\u0010\"\u001a\u00020\u00042\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030!H\u0082\b¢\u0006\u0004\b\"\u0010\u0019J\u001f\u0010%\u001a\u00020\u0013*\u00060#R\u00020\u00002\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u0013*\u0004\u0018\u00010'2\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010)J'\u0010,\u001a\u00020\u0013\"\u0004\b\u0000\u0010**\b\u0012\u0004\u0012\u00028\u00000+2\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020.¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\t¢\u0006\u0004\b2\u0010\u0003J\u0017\u00103\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b5\u00104J>\u0010:\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\t06¢\u0006\u0002\b8H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b<\u00104J\r\u0010=\u001a\u00020\t¢\u0006\u0004\b=\u0010\u0003J\u0015\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u0000¢\u0006\u0004\b?\u0010@J-\u0010B\u001a\u00020\t2\u001b\u0010A\u001a\u0017\u0012\b\u0012\u00060#R\u00020\u0000\u0012\u0004\u0012\u00020\t06¢\u0006\u0002\b8H\u0086\b¢\u0006\u0004\bB\u0010CJ-\u0010E\u001a\u00020\t2\u001b\u0010D\u001a\u0017\u0012\b\u0012\u00060#R\u00020\u0000\u0012\u0004\u0012\u00020\t06¢\u0006\u0002\b8H\u0086\b¢\u0006\u0004\bE\u0010CJ3\u0010N\u001a\u00020\t2\n\u0010G\u001a\u0006\u0012\u0002\b\u00030F2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0013H\u0017¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\bR\u0010\u001bR$\u0010W\u001a\u00020.2\u0006\u0010S\u001a\u00020.8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u00100R\"\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00110X8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\bY\u0010Z\u0012\u0004\b[\u0010\u0003R\u0016\u0010^\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b]\u0010\rR\u0016\u0010b\u001a\u00020_8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bc\u0010\rR\u001e\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0X8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010i\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bh\u0010\rR\u0016\u0010k\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010\rR\u0016\u0010l\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\rR\u0011\u0010o\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006p"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/n;", "Le0/a;", "<init>", "()V", "", "currentSize", "requiredSize", "m", "(II)I", "", "K", "p", "(I)V", "I", "(II)V", "q", "J", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "operation", "", "r", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)Ljava/lang/String;", "s", "paramCount", "k", "(I)I", "z", "(Ljava/lang/String;)Ljava/lang/String;", "C", "()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "N", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "O", "Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;", "linePrefix", "l", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;Ljava/lang/String;)Ljava/lang/String;", "", "v", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "T", "", "L", "(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;", "", "A", "()Z", "B", "j", "H", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;)V", "F", "Lkotlin/Function1;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/n$b;", "Lkotlin/ExtensionFunctionType;", "args", "G", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/f;Lkotlin/jvm/functions/Function1;)V", "o", "D", "other", "E", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V", "sink", "n", "(Lkotlin/jvm/functions/Function1;)V", "action", "u", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "t", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "toString", "()Ljava/lang/String;", "a", "value", "b", "Z", "x", "requiresApplication", "", "c", "[Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "w", "opCodes", "d", "opCodesSize", "", "e", "[I", "intArgs", "f", "intArgsSize", "g", "[Ljava/lang/Object;", "objectArgs", "h", "objectArgsSize", "i", "pushedIntMask", "pushedObjectMask", "y", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,680:1\n168#1,5:681\n181#1,5:686\n278#1:695\n278#1:696\n357#1,7:704\n348#1,16:711\n380#1:727\n380#1:728\n357#1,7:729\n27#2,2:691\n27#2,2:693\n27#2,2:702\n1409#3,4:697\n1#4:701\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n*L\n144#1:681,5\n145#1:686,5\n235#1:695\n236#1:696\n348#1:704,7\n371#1:711,16\n383#1:727\n386#1:728\n618#1:729,7\n164#1:691,2\n189#1:693,2\n318#1:702,2\n234#1:697,4\n*E\n"})
public final class n extends e0.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f30002k = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30003b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public int f30005d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JvmField
    public int f30007f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @JvmField
    public int f30009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f30010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f30011j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public f[] f30004c = new f[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    @JvmField
    public int[] f30006e = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @JvmField
    public Object[] f30008g = new Object[16];

    /* JADX INFO: compiled from: Operations.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u00072\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/n$a;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/i;", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V", "", "d", "()Z", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "getInt", "(I)I", "T", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "a", "(I)Ljava/lang/Object;", "", "b", "()Ljava/lang/String;", "I", "opIdx", "intIdx", "c", "objIdx", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "()Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "operation", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f30012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f30013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f30014c;

        public a() {
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.i
        public <T> T a(int i10) {
            return (T) n.this.f30008g[this.f30014c + i10];
        }

        @qd.l
        public final String b() {
            return "operation[" + this.f30012a + "] = " + n.this.l(this, "");
        }

        @qd.l
        public final f c() {
            return n.this.f30004c[this.f30012a];
        }

        public final boolean d() {
            if (this.f30012a >= n.this.f30005d) {
                return false;
            }
            f fVarC = c();
            this.f30013b = fVarC.d() + this.f30013b;
            this.f30014c = fVarC.f() + this.f30014c;
            int i10 = this.f30012a + 1;
            this.f30012a = i10;
            return i10 < n.this.f30005d;
        }

        @Override // androidx.compose.runtime.composer.linkbuffer.changelist.i
        public int getInt(int i10) {
            return n.this.f30006e[this.f30013b + i10];
        }
    }

    /* JADX INFO: compiled from: Operations.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0010\u001a\u00020\n2\n\u0010\r\u001a\u00060\u0006j\u0002`\u00072\n\u0010\u000e\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0016\u001a\u00020\n2\n\u0010\u0012\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0013\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0015\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u0016\u0010\u0017JL\u0010\u001a\u001a\u00020\n2\n\u0010\u0012\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0013\u001a\u00020\u00062\n\u0010\u0014\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0015\u001a\u00020\u00062\n\u0010\u0018\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0019\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001e\u001a\u00020\n\"\u0004\b\u0000\u0010\u001c2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001fJE\u0010!\u001a\u00020\n\"\u0004\b\u0000\u0010\u001c\"\u0004\b\u0001\u0010 2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u0013\u001a\u00028\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010\u0015\u001a\u00028\u0001¢\u0006\u0004\b!\u0010\"Ja\u0010$\u001a\u00020\n\"\u0004\b\u0000\u0010\u001c\"\u0004\b\u0001\u0010 \"\u0004\b\u0002\u0010#2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u0013\u001a\u00028\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010\u0015\u001a\u00028\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00020\u001d2\u0006\u0010\u0019\u001a\u00028\u0002¢\u0006\u0004\b$\u0010%J}\u0010)\u001a\u00020\n\"\u0004\b\u0000\u0010\u001c\"\u0004\b\u0001\u0010 \"\u0004\b\u0002\u0010#\"\u0004\b\u0003\u0010&2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u0013\u001a\u00028\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d2\u0006\u0010\u0015\u001a\u00028\u00012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00020\u001d2\u0006\u0010\u0019\u001a\u00028\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00030\u001d2\u0006\u0010(\u001a\u00028\u0003¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\n¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0011\u0010;\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006<"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/n$b;", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/n;", "stack", "b", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)Landroidx/compose/runtime/composer/linkbuffer/changelist/n;", "", "Landroidx/compose/runtime/composer/linkbuffer/changelist/IntParameter;", "parameter", "value", "", "h", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;II)V", "highParameter", "lowParameter", "", "k", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;IIJ)V", "parameter1", "value1", "parameter2", "value2", "i", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;IIII)V", "parameter3", "value3", "j", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;IIIIII)V", "T", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f$s;", "l", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;ILjava/lang/Object;)V", "U", "m", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;ILjava/lang/Object;ILjava/lang/Object;)V", "V", "n", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V", "W", "parameter4", "value4", "o", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V", "g", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/runtime/composer/linkbuffer/changelist/n;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "e", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/n;)Landroidx/compose/runtime/composer/linkbuffer/changelist/f;", "operation", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    @SourceDebugExtension({"SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations$WriteScope\n+ 2 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n*L\n1#1,680:1\n394#1,9:684\n403#1:695\n394#1,9:696\n403#1:707\n380#2:681\n383#2:682\n380#2:683\n383#2:693\n380#2:694\n383#2:705\n380#2:706\n380#2:708\n380#2:709\n386#2:710\n380#2:711\n380#2:712\n380#2:713\n380#2:714\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations$WriteScope\n*L\n406#1:684,9\n406#1:695\n407#1:696,9\n407#1:707\n391#1:681\n402#1:682\n402#1:683\n406#1:693\n406#1:694\n407#1:705\n407#1:706\n425#1:708\n449#1:709\n465#1:710\n465#1:711\n483#1:712\n510#1:713\n542#1:714\n*E\n"})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final n f30016a;

        private /* synthetic */ b(n nVar) {
            this.f30016a = nVar;
        }

        public static final /* synthetic */ b a(n nVar) {
            return new b(nVar);
        }

        @qd.l
        public static n b(@qd.l n nVar) {
            return nVar;
        }

        public static boolean c(n nVar, Object obj) {
            return (obj instanceof b) && Intrinsics.g(nVar, ((b) obj).f30016a);
        }

        public static final boolean d(n nVar, n nVar2) {
            return Intrinsics.g(nVar, nVar2);
        }

        @qd.l
        public static final f e(n nVar) {
            return nVar.f30004c[nVar.f30005d - 1];
        }

        public static int f(n nVar) {
            return nVar.hashCode();
        }

        public static final void g(n nVar) {
            nVar.f30003b = true;
        }

        public static final void h(n nVar, int i10, int i11) {
            nVar.f30006e[(nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()) + i10] = i11;
        }

        public static final void i(n nVar, int i10, int i11, int i12, int i13) {
            int iD = nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d();
            int[] iArr = nVar.f30006e;
            iArr[i10 + iD] = i11;
            iArr[iD + i12] = i13;
        }

        public static final void j(n nVar, int i10, int i11, int i12, int i13, int i14, int i15) {
            int iD = nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d();
            int[] iArr = nVar.f30006e;
            iArr[i10 + iD] = i11;
            iArr[i12 + iD] = i13;
            iArr[iD + i14] = i15;
        }

        public static final void k(n nVar, int i10, int i11, long j10) {
            nVar.f30006e[(nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()) + i10] = (int) (j10 >>> 32);
            nVar.f30006e[(nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()) + i11] = (int) j10;
        }

        public static final <T> void l(n nVar, int i10, T t10) {
            nVar.f30008g[(nVar.f30009h - nVar.f30004c[nVar.f30005d - 1].f()) + i10] = t10;
        }

        public static final <T, U> void m(n nVar, int i10, T t10, int i11, U u10) {
            int iF = nVar.f30009h - nVar.f30004c[nVar.f30005d - 1].f();
            Object[] objArr = nVar.f30008g;
            objArr[i10 + iF] = t10;
            objArr[iF + i11] = u10;
        }

        public static final <T, U, V> void n(n nVar, int i10, T t10, int i11, U u10, int i12, V v10) {
            int iF = nVar.f30009h - nVar.f30004c[nVar.f30005d - 1].f();
            Object[] objArr = nVar.f30008g;
            objArr[i10 + iF] = t10;
            objArr[i11 + iF] = u10;
            objArr[iF + i12] = v10;
        }

        public static final <T, U, V, W> void o(n nVar, int i10, T t10, int i11, U u10, int i12, V v10, int i13, W w10) {
            int iF = nVar.f30009h - nVar.f30004c[nVar.f30005d - 1].f();
            Object[] objArr = nVar.f30008g;
            objArr[i10 + iF] = t10;
            objArr[i11 + iF] = u10;
            objArr[i12 + iF] = v10;
            objArr[iF + i13] = w10;
        }

        public static String p(n nVar) {
            return "WriteScope(stack=" + nVar + ')';
        }

        public boolean equals(Object obj) {
            return c(this.f30016a, obj);
        }

        public int hashCode() {
            return this.f30016a.hashCode();
        }

        public final /* synthetic */ n q() {
            return this.f30016a;
        }

        public String toString() {
            return p(this.f30016a);
        }
    }

    private final f C() {
        return this.f30004c[this.f30005d - 1];
    }

    private final void I(int i10, int i11) {
        int[] iArr = new int[m(i10, i11)];
        ArraysKt.z0(this.f30006e, iArr, 0, 0, i10);
        this.f30006e = iArr;
    }

    private final void J(int i10, int i11) {
        Object[] objArr = new Object[m(i10, i11)];
        System.arraycopy(this.f30008g, 0, objArr, 0, i10);
        this.f30008g = objArr;
    }

    private final void K() {
        int i10 = this.f30005d;
        f[] fVarArr = new f[(i10 <= 1024 ? i10 : 1024) + i10];
        System.arraycopy(this.f30004c, 0, fVarArr, 0, i10);
        this.f30004c = fVarArr;
    }

    private final <T> String L(Iterable<? extends T> iterable, final String str) {
        return CollectionsKt.r3(iterable, ", ", "[", "]", 0, null, new Function1() { // from class: androidx.compose.runtime.composer.linkbuffer.changelist.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n.c(this.f30000a, str, obj);
            }
        }, 24, null);
    }

    private static final CharSequence M(n nVar, String str, Object obj) {
        return nVar.v(obj, str);
    }

    private final int N(int i10) {
        return (this.f30007f - this.f30004c[this.f30005d - 1].d()) + i10;
    }

    private final int O(int i10) {
        return (this.f30009h - this.f30004c[this.f30005d - 1].f()) + i10;
    }

    public static CharSequence c(n nVar, String str, Object obj) {
        return nVar.v(obj, str);
    }

    private final int k(int i10) {
        return (i10 == 0 ? 0 : -1) >>> (32 - i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String l(a aVar, String str) {
        f fVarC = aVar.c();
        if (fVarC.d() == 0 && fVarC.f() == 0) {
            return fVarC.e();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(fVarC.e());
        sb2.append('(');
        String strZ = z(str);
        int iD = fVarC.d();
        boolean z10 = true;
        for (int i10 = 0; i10 < iD; i10++) {
            String strG = fVarC.g(i10);
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append('\n');
            sb2.append(strZ);
            sb2.append(strG);
            sb2.append(" = ");
            sb2.append(aVar.getInt(i10));
        }
        int iF = fVarC.f();
        for (int i11 = 0; i11 < iF; i11++) {
            String strI = fVarC.i(i11);
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append('\n');
            sb2.append(strZ);
            sb2.append(strI);
            sb2.append(" = ");
            sb2.append(v(aVar.a(i11), strZ));
        }
        sb2.append('\n');
        sb2.append(str);
        sb2.append(")");
        return sb2.toString();
    }

    private final int m(int i10, int i11) {
        int i12 = i10 + (i10 <= 1024 ? i10 : 1024);
        return i12 < i11 ? i11 : i12;
    }

    private final void p(int i10) {
        int length = this.f30006e.length;
        if (i10 > length) {
            I(length, i10);
        }
    }

    private final void q(int i10) {
        int length = this.f30008g.length;
        if (i10 > length) {
            J(length, i10);
        }
    }

    private final String r(f fVar) {
        return "Cannot push " + fVar + " without arguments because it expects " + fVar.d() + " ints and " + fVar.f() + " objects.";
    }

    private final String s(f fVar) {
        StringBuilder sb2 = new StringBuilder();
        int iD = fVar.d();
        int i10 = 0;
        for (int i11 = 0; i11 < iD; i11++) {
            if (((1 << i11) & this.f30010i) == 0) {
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(fVar.g(i11));
                i10++;
            }
        }
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        int iF = fVar.f();
        int i12 = 0;
        for (int i13 = 0; i13 < iF; i13++) {
            if (((1 << i13) & this.f30011j) == 0) {
                if (i10 > 0) {
                    sb3.append(", ");
                }
                sb3.append(fVar.i(i13));
                i12++;
            }
        }
        String string2 = sb3.toString();
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(fVar);
        sb4.append(". Not all arguments were provided. Missing ");
        sb4.append(i10);
        sb4.append(" int arguments (");
        androidx.compose.runtime.composer.gapbuffer.changelist.l.a(sb4, string, ") and ", i12, " object arguments (");
        return android.support.v4.media.c.a(sb4, string2, ").");
    }

    private final String v(Object obj, String str) {
        return obj == null ? "null" : obj instanceof Object[] ? L(ArraysKt.K5((Object[]) obj), str) : obj instanceof int[] ? L(ArraysKt.I5((int[]) obj), str) : obj instanceof long[] ? L(ArraysKt.J5((long[]) obj), str) : obj instanceof float[] ? L(ArraysKt.H5((float[]) obj), str) : obj instanceof double[] ? L(ArraysKt.G5((double[]) obj), str) : obj instanceof Iterable ? L((Iterable) obj, str) : obj instanceof e0.a ? ((e0.a) obj).a(str) : obj.toString();
    }

    public static /* synthetic */ void w() {
    }

    private final String z(String str) {
        return androidx.camera.core.k.a(str, "    ");
    }

    public final boolean A() {
        return this.f30005d == 0;
    }

    public final boolean B() {
        return this.f30005d != 0;
    }

    public final void D() {
        f[] fVarArr = this.f30004c;
        int i10 = this.f30005d - 1;
        this.f30005d = i10;
        f fVar = fVarArr[i10];
        fVarArr[i10] = null;
        int iF = fVar.f();
        for (int i11 = 0; i11 < iF; i11++) {
            Object[] objArr = this.f30008g;
            int i12 = this.f30009h - 1;
            this.f30009h = i12;
            objArr[i12] = null;
        }
        this.f30007f -= fVar.d();
    }

    public final void E(@qd.l n nVar) {
        f[] fVarArr = this.f30004c;
        int i10 = this.f30005d - 1;
        this.f30005d = i10;
        f fVar = fVarArr[i10];
        fVarArr[i10] = null;
        nVar.H(fVar);
        Object[] objArr = this.f30008g;
        Object[] objArr2 = nVar.f30008g;
        int iF = nVar.f30009h - fVar.f();
        int iF2 = this.f30009h - fVar.f();
        System.arraycopy(objArr, iF2, objArr2, iF, this.f30009h - iF2);
        ArraysKt.M1(this.f30008g, null, this.f30009h - fVar.f(), this.f30009h);
        ArraysKt.z0(this.f30006e, nVar.f30006e, nVar.f30007f - fVar.d(), this.f30007f - fVar.d(), this.f30007f);
        this.f30009h -= fVar.f();
        this.f30007f -= fVar.d();
    }

    public final void F(@qd.l f fVar) {
        H(fVar);
    }

    public final void G(@qd.l f fVar, @qd.l Function1<? super b, Unit> function1) {
        H(fVar);
        function1.invoke(b.a(this));
    }

    @c3
    public final void H(@qd.l f fVar) {
        if (this.f30005d == this.f30004c.length) {
            K();
        }
        int iD = fVar.d() + this.f30007f;
        int length = this.f30006e.length;
        if (iD > length) {
            I(length, iD);
        }
        int iF = fVar.f() + this.f30009h;
        int length2 = this.f30008g.length;
        if (iF > length2) {
            J(length2, iF);
        }
        f[] fVarArr = this.f30004c;
        int i10 = this.f30005d;
        this.f30005d = i10 + 1;
        fVarArr[i10] = fVar;
        this.f30007f = fVar.d() + this.f30007f;
        this.f30009h = fVar.f() + this.f30009h;
        if (fVar.h()) {
            this.f30003b = true;
        }
    }

    @Override // e0.a
    @qd.l
    public String a(@qd.l String str) {
        StringBuilder sb2 = new StringBuilder();
        if (B()) {
            a aVar = new a();
            int i10 = 0;
            while (true) {
                sb2.append(str);
                int i11 = i10 + 1;
                sb2.append(i10);
                sb2.append(". ");
                sb2.append(l(aVar, str));
                sb2.append('\n');
                if (!aVar.d()) {
                    break;
                }
                i10 = i11;
            }
        }
        return sb2.toString();
    }

    public final void j() {
        this.f30005d = 0;
        this.f30007f = 0;
        ArraysKt.M1(this.f30008g, null, 0, this.f30009h);
        this.f30009h = 0;
        this.f30003b = false;
    }

    public final void n(@qd.l Function1<? super a, Unit> function1) {
        if (B()) {
            a aVar = new a();
            do {
                function1.invoke(aVar);
            } while (aVar.d());
        }
        j();
    }

    public final void o(@qd.l f fVar) {
        fVar.d();
    }

    public final void t(@qd.l androidx.compose.runtime.h<?> hVar, @qd.l w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
        if (B()) {
            a aVar = new a();
            while (true) {
                androidx.compose.runtime.h<?> hVar3 = hVar;
                w wVar2 = wVar;
                e0.e eVar2 = eVar;
                androidx.compose.runtime.composer.gapbuffer.changelist.h hVar4 = hVar2;
                aVar.c().b(aVar, hVar3, wVar2, eVar2, hVar4);
                if (!aVar.d()) {
                    break;
                }
                hVar = hVar3;
                wVar = wVar2;
                eVar = eVar2;
                hVar2 = hVar4;
            }
        }
        j();
    }

    @Deprecated(message = "toString() will return the default implementation from Any. Did you mean to use toDebugString()?", replaceWith = @ReplaceWith(expression = "toDebugString()", imports = {}))
    @qd.l
    public String toString() {
        return super.toString();
    }

    public final void u(@qd.l Function1<? super a, Unit> function1) {
        if (B()) {
            a aVar = new a();
            do {
                function1.invoke(aVar);
            } while (aVar.d());
        }
    }

    public final boolean x() {
        return this.f30003b;
    }

    public final int y() {
        return this.f30005d;
    }
}