package androidx.compose.ui.text.input;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GapBuffer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0005R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/text/input/n0;", "", "", "text", "<init>", "(Ljava/lang/String;)V", "", "start", "end", "", "d", "(IILjava/lang/String;)V", "index", "", "a", "(I)C", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "c", "e", "Landroidx/compose/ui/text/input/q;", "b", "Landroidx/compose/ui/text/input/q;", "buffer", "I", "bufStart", "bufEnd", "()I", "length", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@androidx.compose.ui.text.z
@SourceDebugExtension({"SMAP\nGapBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapBuffer.kt\nandroidx/compose/ui/text/input/PartialGapBuffer\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,318:1\n118#2,4:319\n118#2,4:323\n*S KotlinDebug\n*F\n+ 1 GapBuffer.kt\nandroidx/compose/ui/text/input/PartialGapBuffer\n*L\n242#1:319,4\n245#1:323,4\n*E\n"})
public final class n0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f36728e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36729f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36730g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36731h = 64;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f36732i = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private String f36733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private q f36734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36735c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36736d = -1;

    /* JADX INFO: compiled from: GapBuffer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/input/n0$a;", "", "<init>", "()V", "", "BUF_SIZE", "I", "SURROUNDING_SIZE", "NOWHERE", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public n0(@qd.l String str) {
        this.f36733a = str;
    }

    public final char a(int i10) {
        q qVar = this.f36734b;
        if (qVar == null) {
            return this.f36733a.charAt(i10);
        }
        if (i10 < this.f36735c) {
            return this.f36733a.charAt(i10);
        }
        int iE = qVar.e();
        int i11 = this.f36735c;
        return i10 < iE + i11 ? qVar.d(i10 - i11) : this.f36733a.charAt(i10 - ((iE - this.f36736d) + i11));
    }

    public final int b() {
        q qVar = this.f36734b;
        return qVar == null ? this.f36733a.length() : (this.f36733a.length() - (this.f36736d - this.f36735c)) + qVar.e();
    }

    @qd.l
    public final String c() {
        return this.f36733a;
    }

    public final void d(int i10, int i11, @qd.l String str) {
        if (!(i10 <= i11)) {
            z0.a.e("start index must be less than or equal to end index: " + i10 + " > " + i11);
        }
        if (!(i10 >= 0)) {
            z0.a.e("start must be non-negative, but was " + i10);
        }
        q qVar = this.f36734b;
        if (qVar != null) {
            int i12 = this.f36735c;
            int i13 = i10 - i12;
            int i14 = i11 - i12;
            if (i13 >= 0 && i14 <= qVar.e()) {
                qVar.g(i13, i14, str);
                return;
            }
            this.f36733a = toString();
            this.f36734b = null;
            this.f36735c = -1;
            this.f36736d = -1;
            d(i10, i11, str);
            return;
        }
        int iMax = Math.max(255, str.length() + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i10, 64);
        int iMin2 = Math.min(this.f36733a.length() - i11, 64);
        int i15 = i10 - iMin;
        s.a(this.f36733a, cArr, 0, i15, i10);
        int i16 = iMax - iMin2;
        int i17 = iMin2 + i11;
        s.a(this.f36733a, cArr, i16, i11, i17);
        r.b(str, cArr, iMin);
        this.f36734b = new q(cArr, str.length() + iMin, i16);
        this.f36735c = i15;
        this.f36736d = i17;
    }

    public final void e(@qd.l String str) {
        this.f36733a = str;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @qd.l
    public String toString() {
        q qVar = this.f36734b;
        if (qVar == null) {
            return this.f36733a;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) this.f36733a, 0, this.f36735c);
        qVar.a(sb2);
        String str = this.f36733a;
        sb2.append((CharSequence) str, this.f36736d, str.length());
        return sb2.toString();
    }
}