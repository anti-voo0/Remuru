package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.c3;
import androidx.compose.runtime.composer.gapbuffer.q;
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
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001:\u0002TRB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u0013*\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0011H\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010 \u001a\u00020\u00042\n\u0010\u001f\u001a\u00060\u0004j\u0002`\u001eH\u0082\b¢\u0006\u0004\b \u0010\u0019J\u001c\u0010\"\u001a\u00020\u00042\n\u0010\u001f\u001a\u0006\u0012\u0002\b\u00030!H\u0082\b¢\u0006\u0004\b\"\u0010\u0019J\u001f\u0010%\u001a\u00020\u0013*\u00060#R\u00020\u00002\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u0013*\u0004\u0018\u00010'2\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b(\u0010)J'\u0010,\u001a\u00020\u0013\"\u0004\b\u0000\u0010**\b\u0012\u0004\u0012\u00028\u00000+2\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020.¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\t¢\u0006\u0004\b2\u0010\u0003J\u0017\u00103\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b5\u00104J>\u0010:\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\t06¢\u0006\u0002\b8H\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b<\u00104J\r\u0010=\u001a\u00020\t¢\u0006\u0004\b=\u0010\u0003J\u0015\u0010?\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u0000¢\u0006\u0004\b?\u0010@J-\u0010B\u001a\u00020\t2\u001b\u0010A\u001a\u0017\u0012\b\u0012\u00060#R\u00020\u0000\u0012\u0004\u0012\u00020\t06¢\u0006\u0002\b8H\u0086\b¢\u0006\u0004\bB\u0010CJ-\u0010E\u001a\u00020\t2\u001b\u0010D\u001a\u0017\u0012\b\u0012\u00060#R\u00020\u0000\u0012\u0004\u0012\u00020\t06¢\u0006\u0002\b8H\u0086\b¢\u0006\u0004\bE\u0010CJ3\u0010N\u001a\u00020\t2\n\u0010G\u001a\u0006\u0012\u0002\b\u00030F2\u0006\u0010I\u001a\u00020H2\u0006\u0010K\u001a\u00020J2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0013H\u0017¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\bR\u0010\u001bR\"\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00110S8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\bT\u0010U\u0012\u0004\bV\u0010\u0003R\u0016\u0010Y\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bX\u0010\nR\u0016\u0010]\u001a\u00020Z8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b^\u0010\nR\u001e\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0S8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\bc\u0010\nR\u0016\u0010f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010\nR\u0016\u0010g\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010\nR\u0011\u0010j\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006k"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/m;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/n;", "<init>", "()V", "", "currentSize", "requiredSize", "l", "(II)I", "", "I", "o", "(I)V", "G", "(II)V", "p", "H", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "operation", "", "q", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/e;)Ljava/lang/String;", "r", "paramCount", "j", "(I)I", "x", "(Ljava/lang/String;)Ljava/lang/String;", "A", "()Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "L", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "M", "Landroidx/compose/runtime/composer/gapbuffer/changelist/m$a;", "linePrefix", "k", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m$a;Ljava/lang/String;)Ljava/lang/String;", "", "u", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", "T", "", "J", "(Ljava/lang/Iterable;Ljava/lang/String;)Ljava/lang/String;", "", "y", "()Z", "z", "i", "F", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/e;)V", "D", "Lkotlin/Function1;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;", "Lkotlin/ExtensionFunctionType;", "args", "E", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/e;Lkotlin/jvm/functions/Function1;)V", "n", "B", "other", "C", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)V", "sink", "m", "(Lkotlin/jvm/functions/Function1;)V", "action", "t", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "s", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "toString", "()Ljava/lang/String;", "a", "", "b", "[Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "v", "opCodes", "c", "opCodesSize", "", "d", "[I", "intArgs", "e", "intArgsSize", "f", "[Ljava/lang/Object;", "objectArgs", "g", "objectArgsSize", "h", "pushedIntMask", "pushedObjectMask", "w", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n+ 2 ArrayUtils.android.kt\nandroidx/compose/runtime/collection/ArrayUtils_androidKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,644:1\n145#1,5:645\n158#1,5:650\n255#1:659\n255#1:660\n334#1,7:668\n325#1,16:675\n357#1:691\n357#1:692\n334#1,7:693\n27#2,2:655\n27#2,2:657\n27#2,2:666\n1409#3,4:661\n1#4:665\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n*L\n123#1:645,5\n124#1:650,5\n212#1:659\n213#1:660\n325#1:668,7\n348#1:675,16\n360#1:691\n363#1:692\n578#1:693,7\n141#1:655,2\n166#1:657,2\n295#1:666,2\n211#1:661,4\n*E\n"})
public final class m extends n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f29721j = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public int f29723c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public int f29725e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @JvmField
    public int f29727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f29728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29729i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public e[] f29722b = new e[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public int[] f29724d = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    @JvmField
    public Object[] f29726f = new Object[16];

    /* JADX INFO: compiled from: Operations.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u00072\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/m$a;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/g;", "<init>", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)V", "", "d", "()Z", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "getInt", "(I)I", "T", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "a", "(I)Ljava/lang/Object;", "", "b", "()Ljava/lang/String;", "I", "opIdx", "intIdx", "c", "objIdx", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "()Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "operation", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f29730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f29731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f29732c;

        public a() {
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.g
        public <T> T a(int i10) {
            return (T) m.this.f29726f[this.f29732c + i10];
        }

        @qd.l
        public final String b() {
            return "operation[" + this.f29730a + "] = " + m.this.k(this, "");
        }

        @qd.l
        public final e c() {
            return m.this.f29722b[this.f29730a];
        }

        public final boolean d() {
            if (this.f29730a >= m.this.f29723c) {
                return false;
            }
            e eVarC = c();
            this.f29731b = eVarC.d() + this.f29731b;
            this.f29732c = eVarC.f() + this.f29732c;
            int i10 = this.f29730a + 1;
            this.f29730a = i10;
            return i10 < m.this.f29723c;
        }

        @Override // androidx.compose.runtime.composer.gapbuffer.changelist.g
        public int getInt(int i10) {
            return m.this.f29724d[this.f29731b + i10];
        }
    }

    /* JADX INFO: compiled from: Operations.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\t\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ8\u0010\u0011\u001a\u00020\n2\n\u0010\r\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u000e\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0010\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u0011\u0010\u0012JL\u0010\u0015\u001a\u00020\n2\n\u0010\r\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u000e\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0010\u001a\u00020\u00062\n\u0010\u0013\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0014\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\n\"\u0004\b\u0000\u0010\u00172\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJE\u0010\u001c\u001a\u00020\n\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u001b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000e\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0010\u001a\u00028\u0001¢\u0006\u0004\b\u001c\u0010\u001dJa\u0010\u001f\u001a\u00020\n\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u001b\"\u0004\b\u0002\u0010\u001e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000e\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0010\u001a\u00028\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00020\u00182\u0006\u0010\u0014\u001a\u00028\u0002¢\u0006\u0004\b\u001f\u0010 J}\u0010$\u001a\u00020\n\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u001b\"\u0004\b\u0002\u0010\u001e\"\u0004\b\u0003\u0010!2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000e\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00182\u0006\u0010\u0010\u001a\u00028\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00020\u00182\u0006\u0010\u0014\u001a\u00028\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00030\u00182\u0006\u0010#\u001a\u00028\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0011\u00104\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b2\u00103\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u00065"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/m$b;", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;", "stack", "b", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Landroidx/compose/runtime/composer/gapbuffer/changelist/m;", "", "Landroidx/compose/runtime/composer/gapbuffer/changelist/IntParameter;", "parameter", "value", "", "g", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;II)V", "parameter1", "value1", "parameter2", "value2", "h", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;IIII)V", "parameter3", "value3", "i", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;IIIIII)V", "T", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e$t;", "j", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;)V", "U", "k", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;)V", "V", "l", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V", "W", "parameter4", "value4", "m", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;ILjava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "e", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/m;)Landroidx/compose/runtime/composer/gapbuffer/changelist/e;", "operation", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    @SourceDebugExtension({"SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n+ 2 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n*L\n1#1,644:1\n357#2:645\n360#2:646\n357#2:647\n357#2:648\n357#2:649\n363#2:650\n357#2:651\n357#2:652\n357#2:653\n357#2:654\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n*L\n368#1:645\n379#1:646\n379#1:647\n397#1:648\n421#1:649\n437#1:650\n437#1:651\n455#1:652\n482#1:653\n514#1:654\n*E\n"})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final m f29734a;

        private /* synthetic */ b(m mVar) {
            this.f29734a = mVar;
        }

        public static final /* synthetic */ b a(m mVar) {
            return new b(mVar);
        }

        @qd.l
        public static m b(@qd.l m mVar) {
            return mVar;
        }

        public static boolean c(m mVar, Object obj) {
            return (obj instanceof b) && Intrinsics.g(mVar, ((b) obj).f29734a);
        }

        public static final boolean d(m mVar, m mVar2) {
            return Intrinsics.g(mVar, mVar2);
        }

        @qd.l
        public static final e e(m mVar) {
            return mVar.f29722b[mVar.f29723c - 1];
        }

        public static int f(m mVar) {
            return mVar.hashCode();
        }

        public static final void g(m mVar, int i10, int i11) {
            mVar.f29724d[(mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d()) + i10] = i11;
        }

        public static final void h(m mVar, int i10, int i11, int i12, int i13) {
            int iD = mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d();
            int[] iArr = mVar.f29724d;
            iArr[i10 + iD] = i11;
            iArr[iD + i12] = i13;
        }

        public static final void i(m mVar, int i10, int i11, int i12, int i13, int i14, int i15) {
            int iD = mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d();
            int[] iArr = mVar.f29724d;
            iArr[i10 + iD] = i11;
            iArr[i12 + iD] = i13;
            iArr[iD + i14] = i15;
        }

        public static final <T> void j(m mVar, int i10, T t10) {
            mVar.f29726f[(mVar.f29727g - mVar.f29722b[mVar.f29723c - 1].f()) + i10] = t10;
        }

        public static final <T, U> void k(m mVar, int i10, T t10, int i11, U u10) {
            int iF = mVar.f29727g - mVar.f29722b[mVar.f29723c - 1].f();
            Object[] objArr = mVar.f29726f;
            objArr[i10 + iF] = t10;
            objArr[iF + i11] = u10;
        }

        public static final <T, U, V> void l(m mVar, int i10, T t10, int i11, U u10, int i12, V v10) {
            int iF = mVar.f29727g - mVar.f29722b[mVar.f29723c - 1].f();
            Object[] objArr = mVar.f29726f;
            objArr[i10 + iF] = t10;
            objArr[i11 + iF] = u10;
            objArr[iF + i12] = v10;
        }

        public static final <T, U, V, W> void m(m mVar, int i10, T t10, int i11, U u10, int i12, V v10, int i13, W w10) {
            int iF = mVar.f29727g - mVar.f29722b[mVar.f29723c - 1].f();
            Object[] objArr = mVar.f29726f;
            objArr[i10 + iF] = t10;
            objArr[i11 + iF] = u10;
            objArr[i12 + iF] = v10;
            objArr[iF + i13] = w10;
        }

        public static String n(m mVar) {
            return "WriteScope(stack=" + mVar + ')';
        }

        public boolean equals(Object obj) {
            return c(this.f29734a, obj);
        }

        public int hashCode() {
            return this.f29734a.hashCode();
        }

        public final /* synthetic */ m o() {
            return this.f29734a;
        }

        public String toString() {
            return n(this.f29734a);
        }
    }

    private final e A() {
        return this.f29722b[this.f29723c - 1];
    }

    private final void G(int i10, int i11) {
        int[] iArr = new int[l(i10, i11)];
        ArraysKt.z0(this.f29724d, iArr, 0, 0, i10);
        this.f29724d = iArr;
    }

    private final void H(int i10, int i11) {
        Object[] objArr = new Object[l(i10, i11)];
        System.arraycopy(this.f29726f, 0, objArr, 0, i10);
        this.f29726f = objArr;
    }

    private final void I() {
        int i10 = this.f29723c;
        e[] eVarArr = new e[(i10 <= 1024 ? i10 : 1024) + i10];
        System.arraycopy(this.f29722b, 0, eVarArr, 0, i10);
        this.f29722b = eVarArr;
    }

    private final <T> String J(Iterable<? extends T> iterable, final String str) {
        return CollectionsKt.r3(iterable, ", ", "[", "]", 0, null, new Function1() { // from class: androidx.compose.runtime.composer.gapbuffer.changelist.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m.c(this.f29719a, str, obj);
            }
        }, 24, null);
    }

    private static final CharSequence K(m mVar, String str, Object obj) {
        return mVar.u(obj, str);
    }

    private final int L(int i10) {
        return (this.f29725e - this.f29722b[this.f29723c - 1].d()) + i10;
    }

    private final int M(int i10) {
        return (this.f29727g - this.f29722b[this.f29723c - 1].f()) + i10;
    }

    public static CharSequence c(m mVar, String str, Object obj) {
        return mVar.u(obj, str);
    }

    private final int j(int i10) {
        return (i10 == 0 ? 0 : -1) >>> (32 - i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String k(a aVar, String str) {
        e eVarC = aVar.c();
        if (eVarC.d() == 0 && eVarC.f() == 0) {
            return eVarC.e();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(eVarC.e());
        sb2.append('(');
        String strX = x(str);
        int iD = eVarC.d();
        boolean z10 = true;
        for (int i10 = 0; i10 < iD; i10++) {
            String strG = eVarC.g(i10);
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append('\n');
            sb2.append(strX);
            sb2.append(strG);
            sb2.append(" = ");
            sb2.append(aVar.getInt(i10));
        }
        int iF = eVarC.f();
        for (int i11 = 0; i11 < iF; i11++) {
            String strH = eVarC.h(i11);
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append('\n');
            sb2.append(strX);
            sb2.append(strH);
            sb2.append(" = ");
            sb2.append(u(aVar.a(i11), strX));
        }
        sb2.append('\n');
        sb2.append(str);
        sb2.append(")");
        return sb2.toString();
    }

    private final int l(int i10, int i11) {
        int i12 = i10 + (i10 <= 1024 ? i10 : 1024);
        return i12 < i11 ? i11 : i12;
    }

    private final void o(int i10) {
        int length = this.f29724d.length;
        if (i10 > length) {
            G(length, i10);
        }
    }

    private final void p(int i10) {
        int length = this.f29726f.length;
        if (i10 > length) {
            H(length, i10);
        }
    }

    private final String q(e eVar) {
        return "Cannot push " + eVar + " without arguments because it expects " + eVar.d() + " ints and " + eVar.f() + " objects.";
    }

    private final String r(e eVar) {
        StringBuilder sb2 = new StringBuilder();
        int iD = eVar.d();
        int i10 = 0;
        for (int i11 = 0; i11 < iD; i11++) {
            if (((1 << i11) & this.f29728h) == 0) {
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(eVar.g(i11));
                i10++;
            }
        }
        String string = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        int iF = eVar.f();
        int i12 = 0;
        for (int i13 = 0; i13 < iF; i13++) {
            if (((1 << i13) & this.f29729i) == 0) {
                if (i10 > 0) {
                    sb3.append(", ");
                }
                sb3.append(eVar.h(i13));
                i12++;
            }
        }
        String string2 = sb3.toString();
        StringBuilder sb4 = new StringBuilder("Error while pushing ");
        sb4.append(eVar);
        sb4.append(". Not all arguments were provided. Missing ");
        sb4.append(i10);
        sb4.append(" int arguments (");
        l.a(sb4, string, ") and ", i12, " object arguments (");
        return android.support.v4.media.c.a(sb4, string2, ").");
    }

    private final String u(Object obj, String str) {
        return obj == null ? "null" : obj instanceof Object[] ? J(ArraysKt.K5((Object[]) obj), str) : obj instanceof int[] ? J(ArraysKt.I5((int[]) obj), str) : obj instanceof long[] ? J(ArraysKt.J5((long[]) obj), str) : obj instanceof float[] ? J(ArraysKt.H5((float[]) obj), str) : obj instanceof double[] ? J(ArraysKt.G5((double[]) obj), str) : obj instanceof Iterable ? J((Iterable) obj, str) : obj instanceof n ? ((n) obj).a(str) : obj.toString();
    }

    public static /* synthetic */ void v() {
    }

    private final String x(String str) {
        return androidx.camera.core.k.a(str, "    ");
    }

    public final void B() {
        e[] eVarArr = this.f29722b;
        int i10 = this.f29723c - 1;
        this.f29723c = i10;
        e eVar = eVarArr[i10];
        eVarArr[i10] = null;
        int iF = eVar.f();
        for (int i11 = 0; i11 < iF; i11++) {
            Object[] objArr = this.f29726f;
            int i12 = this.f29727g - 1;
            this.f29727g = i12;
            objArr[i12] = null;
        }
        this.f29725e -= eVar.d();
    }

    public final void C(@qd.l m mVar) {
        e[] eVarArr = this.f29722b;
        int i10 = this.f29723c - 1;
        this.f29723c = i10;
        e eVar = eVarArr[i10];
        eVarArr[i10] = null;
        mVar.F(eVar);
        Object[] objArr = this.f29726f;
        Object[] objArr2 = mVar.f29726f;
        int iF = mVar.f29727g - eVar.f();
        int iF2 = this.f29727g - eVar.f();
        System.arraycopy(objArr, iF2, objArr2, iF, this.f29727g - iF2);
        ArraysKt.M1(this.f29726f, null, this.f29727g - eVar.f(), this.f29727g);
        ArraysKt.z0(this.f29724d, mVar.f29724d, mVar.f29725e - eVar.d(), this.f29725e - eVar.d(), this.f29725e);
        this.f29727g -= eVar.f();
        this.f29725e -= eVar.d();
    }

    public final void D(@qd.l e eVar) {
        F(eVar);
    }

    public final void E(@qd.l e eVar, @qd.l Function1<? super b, Unit> function1) {
        F(eVar);
        function1.invoke(b.a(this));
    }

    @c3
    public final void F(@qd.l e eVar) {
        if (this.f29723c == this.f29722b.length) {
            I();
        }
        int iD = eVar.d() + this.f29725e;
        int length = this.f29724d.length;
        if (iD > length) {
            G(length, iD);
        }
        int iF = eVar.f() + this.f29727g;
        int length2 = this.f29726f.length;
        if (iF > length2) {
            H(length2, iF);
        }
        e[] eVarArr = this.f29722b;
        int i10 = this.f29723c;
        this.f29723c = i10 + 1;
        eVarArr[i10] = eVar;
        this.f29725e = eVar.d() + this.f29725e;
        this.f29727g = eVar.f() + this.f29727g;
    }

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.n
    @qd.l
    public String a(@qd.l String str) {
        StringBuilder sb2 = new StringBuilder();
        if (z()) {
            a aVar = new a();
            int i10 = 0;
            while (true) {
                sb2.append(str);
                int i11 = i10 + 1;
                sb2.append(i10);
                sb2.append(". ");
                sb2.append(k(aVar, str));
                sb2.append('\n');
                if (!aVar.d()) {
                    break;
                }
                i10 = i11;
            }
        }
        return sb2.toString();
    }

    public final void i() {
        this.f29723c = 0;
        this.f29725e = 0;
        ArraysKt.M1(this.f29726f, null, 0, this.f29727g);
        this.f29727g = 0;
    }

    public final void m(@qd.l Function1<? super a, Unit> function1) {
        if (z()) {
            a aVar = new a();
            do {
                function1.invoke(aVar);
            } while (aVar.d());
        }
        i();
    }

    public final void n(@qd.l e eVar) {
        eVar.d();
    }

    public final void s(@qd.l androidx.compose.runtime.h<?> hVar, @qd.l q qVar, @qd.l e0.e eVar, @qd.m h hVar2) {
        if (z()) {
            a aVar = new a();
            while (true) {
                androidx.compose.runtime.h<?> hVar3 = hVar;
                q qVar2 = qVar;
                e0.e eVar2 = eVar;
                h hVar4 = hVar2;
                aVar.c().b(aVar, hVar3, qVar2, eVar2, hVar4);
                if (!aVar.d()) {
                    break;
                }
                hVar = hVar3;
                qVar = qVar2;
                eVar = eVar2;
                hVar2 = hVar4;
            }
        }
        i();
    }

    public final void t(@qd.l Function1<? super a, Unit> function1) {
        if (z()) {
            a aVar = new a();
            do {
                function1.invoke(aVar);
            } while (aVar.d());
        }
    }

    @Deprecated(message = "toString() will return the default implementation from Any. Did you mean to use toDebugString()?", replaceWith = @ReplaceWith(expression = "toDebugString()", imports = {}))
    @qd.l
    public String toString() {
        return super.toString();
    }

    public final int w() {
        return this.f29723c;
    }

    public final boolean y() {
        return this.f29723c == 0;
    }

    public final boolean z() {
        return this.f29723c != 0;
    }
}