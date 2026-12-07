package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DateInput.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\b\u0005*\u0001\u0015\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/material3/pb;", "Landroidx/compose/ui/text/input/j1;", "Landroidx/compose/material3/internal/t1;", "dateInputFormat", "<init>", "(Landroidx/compose/material3/internal/t1;)V", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/input/h1;", "a", "(Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/input/h1;", "b", "Landroidx/compose/material3/internal/t1;", "", "c", "I", "firstDelimiterOffset", "d", "secondDelimiterOffset", "e", "dateFormatLength", "androidx/compose/material3/pb$a", "f", "Landroidx/compose/material3/pb$a;", "dateOffsetTranslator", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDateInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateVisualTransformation\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,446:1\n1188#2,3:447\n*S KotlinDebug\n*F\n+ 1 DateInput.kt\nandroidx/compose/material3/DateVisualTransformation\n*L\n431#1:447,3\n*E\n"})
final class pb implements androidx.compose.ui.text.input.j1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.material3.internal.t1 f25899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f25901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f25902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final a f25903f = new a();

    /* JADX INFO: compiled from: DateInput.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, d2 = {"androidx/compose/material3/pb$a", "Landroidx/compose/ui/text/input/m0;", "", "offset", "b", "(I)I", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.text.input.m0 {
        a() {
        }

        @Override // androidx.compose.ui.text.input.m0
        public int a(int i10) {
            return i10 <= pb.this.f25900c + (-1) ? i10 : i10 <= pb.this.f25901d + (-1) ? i10 - 1 : i10 <= pb.this.f25902e + 1 ? i10 - 2 : pb.this.f25902e;
        }

        @Override // androidx.compose.ui.text.input.m0
        public int b(int i10) {
            return i10 < pb.this.f25900c ? i10 : i10 < pb.this.f25901d ? i10 + 1 : i10 <= pb.this.f25902e ? i10 + 2 : pb.this.f25902e + 2;
        }
    }

    public pb(@qd.l androidx.compose.material3.internal.t1 t1Var) {
        this.f25899b = t1Var;
        this.f25900c = StringsKt.I3(t1Var.f(), t1Var.e(), 0, false, 6, null);
        this.f25901d = StringsKt.X3(t1Var.f(), t1Var.e(), 0, false, 6, null);
        this.f25902e = t1Var.g().length();
    }

    @Override // androidx.compose.ui.text.input.j1
    @qd.l
    public androidx.compose.ui.text.input.h1 a(@qd.l androidx.compose.ui.text.f fVar) {
        int i10 = 0;
        String strH5 = fVar.m().length() > this.f25902e ? StringsKt.H5(fVar.m(), RangesKt.W1(0, this.f25902e)) : fVar.m();
        String string = "";
        int i11 = 0;
        while (i10 < strH5.length()) {
            int i12 = i11 + 1;
            string = string + strH5.charAt(i10);
            if (i12 == this.f25900c || i11 + 2 == this.f25901d) {
                StringBuilder sbA = ob.a(string);
                sbA.append(this.f25899b.e());
                string = sbA.toString();
            }
            i10++;
            i11 = i12;
        }
        return new androidx.compose.ui.text.input.h1(new androidx.compose.ui.text.f(string, null, 2, null), this.f25903f);
    }
}