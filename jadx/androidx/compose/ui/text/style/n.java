package androidx.compose.ui.text.style;

import androidx.compose.foundation.layout.bc;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextDecoration.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0014B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/style/n;", "", "", "mask", "<init>", "(I)V", "decoration", "f", "(Landroidx/compose/ui/text/style/n;)Landroidx/compose/ui/text/style/n;", "other", "", "d", "(Landroidx/compose/ui/text/style/n;)Z", "", "toString", "()Ljava/lang/String;", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "e", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37057c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37056b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final n f37058d = new n(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final n f37059e = new n(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final n f37060f = new n(2);

    /* JADX INFO: compiled from: TextDecoration.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR \u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0013\u0010\u0010R \u0010\u0015\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/style/n$a;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/style/n;", "decorations", "a", "(Ljava/util/List;)Landroidx/compose/ui/text/style/n;", "", "mask", "h", "(I)Landroidx/compose/ui/text/style/n;", "None", "Landroidx/compose/ui/text/style/n;", "d", "()Landroidx/compose/ui/text/style/n;", "e", "Underline", "f", "g", "LineThrough", "b", "c", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDecoration.kt\nandroidx/compose/ui/text/style/TextDecoration$Companion\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,130:1\n270#2,2:131\n35#2,5:133\n272#2:138\n118#3,4:139\n*S KotlinDebug\n*F\n+ 1 TextDecoration.kt\nandroidx/compose/ui/text/style/TextDecoration$Companion\n*L\n56#1:131,2\n56#1:133,5\n56#1:138\n71#1:139,4\n*E\n"})
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void c() {
        }

        @a9
        public static /* synthetic */ void e() {
        }

        @a9
        public static /* synthetic */ void g() {
        }

        @qd.l
        public final n a(@qd.l List<n> list) {
            Integer numValueOf = 0;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                numValueOf = Integer.valueOf(numValueOf.intValue() | list.get(i10).e());
            }
            return new n(numValueOf.intValue());
        }

        @qd.l
        public final n b() {
            return n.f37060f;
        }

        @qd.l
        public final n d() {
            return n.f37058d;
        }

        @qd.l
        public final n f() {
            return n.f37059e;
        }

        @qd.l
        public final n h(int i10) {
            if (!((i10 | 3) == 3)) {
                z0.a.e("The given mask=" + i10 + " is not recognized by TextDecoration.");
            }
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? new n(i10) : n.f37060f : n.f37059e : n.f37058d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public n(int i10) {
        this.f37061a = i10;
    }

    public final boolean d(@qd.l n nVar) {
        int i10 = this.f37061a;
        return (nVar.f37061a | i10) == i10;
    }

    public final int e() {
        return this.f37061a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n) && this.f37061a == ((n) obj).f37061a;
    }

    @qd.l
    public final n f(@qd.l n nVar) {
        return new n(nVar.f37061a | this.f37061a);
    }

    public int hashCode() {
        return this.f37061a;
    }

    @qd.l
    public String toString() {
        if (this.f37061a == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.f37061a & f37059e.f37061a) != 0) {
            arrayList.add("Underline");
        }
        if ((this.f37061a & f37060f.f37061a) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() != 1) {
            return bc.a(new StringBuilder("TextDecoration["), androidx.compose.ui.util.e.r(arrayList, ", ", null, null, 0, null, null, 62, null), ']');
        }
        return "TextDecoration." + ((String) arrayList.get(0));
    }
}