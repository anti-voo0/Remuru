package androidx.compose.ui.node;

import androidx.camera.core.impl.r3;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MyersDiff.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u000e8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001c\u001a\u00020\u000e8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0012\u0010\u001e\u001a\u00020\u000e8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0012\u0010 \u001a\u00020\u000e8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0019R\u0012\u0010#\u001a\u00020\u00128Æ\u0002¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010%\u001a\u00020\u000e8Æ\u0002¢\u0006\u0006\u001a\u0004\b$\u0010\u0019R\u0014\u0010'\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\"R\u0014\u0010)\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\"\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006*"}, d2 = {"Landroidx/compose/ui/node/m2;", "", "", "data", "c", "([I)[I", "Landroidx/compose/ui/node/z;", "diagonals", "", "a", "([ILandroidx/compose/ui/node/z;)V", "", "p", "([I)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "[I", "f", "()[I", "l", "([I)I", "startX", "m", "startY", "h", "endX", "i", "endY", "k", "([I)Z", "reverse", "g", "diagonalSize", "j", "hasAdditionOrRemoval", "o", "isAddition", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nMyersDiff.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyersDiff.kt\nandroidx/compose/ui/node/Snake\n+ 2 MyersDiff.kt\nandroidx/compose/ui/node/MyersDiffKt\n*L\n1#1,488:1\n297#1:489\n289#1:490\n301#1:491\n293#1:492\n301#1:493\n293#1,5:494\n289#1:499\n301#1:500\n293#1,5:501\n289#1:506\n289#1:507\n293#1:508\n308#1:509\n297#1:510\n289#1:511\n301#1:512\n293#1:513\n305#1:514\n305#1:516\n297#1:518\n289#1:519\n289#1,17:520\n354#2:515\n354#2:517\n*S KotlinDebug\n*F\n+ 1 MyersDiff.kt\nandroidx/compose/ui/node/Snake\n*L\n308#1:489\n308#1:490\n308#1:491\n308#1:492\n311#1:493\n311#1:494,5\n311#1:499\n314#1:500\n314#1:501,5\n314#1:506\n339#1:507\n340#1:508\n342#1:509\n342#1:510\n342#1:511\n342#1:512\n342#1:513\n343#1:514\n344#1:516\n346#1:518\n346#1:519\n351#1:520,17\n343#1:515\n344#1:517\n*E\n"})
final class m2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final int[] f34726a;

    private /* synthetic */ m2(int[] iArr) {
        this.f34726a = iArr;
    }

    public static final void a(int[] iArr, @qd.l z zVar) {
        int iMin;
        int i10 = iArr[0];
        int i11 = iArr[1];
        if (j(iArr)) {
            iMin = Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
            i10 += ((iArr[4] != 0 ? 1 : 0) | (o(iArr) ? 1 : 0)) ^ 1;
            i11 += ((!o(iArr) ? 1 : 0) | (iArr[4] != 0 ? 1 : 0)) ^ 1;
        } else {
            iMin = iArr[2] - iArr[0];
        }
        zVar.g(i10, i11, iMin);
    }

    public static final /* synthetic */ m2 b(int[] iArr) {
        return new m2(iArr);
    }

    @qd.l
    public static int[] c(@qd.l int[] iArr) {
        return iArr;
    }

    public static boolean d(int[] iArr, Object obj) {
        return (obj instanceof m2) && Intrinsics.g(iArr, ((m2) obj).f34726a);
    }

    public static final boolean e(int[] iArr, int[] iArr2) {
        return Intrinsics.g(iArr, iArr2);
    }

    public static final int g(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    public static final int h(int[] iArr) {
        return iArr[2];
    }

    public static final int i(int[] iArr) {
        return iArr[3];
    }

    private static final boolean j(int[] iArr) {
        return iArr[3] - iArr[1] != iArr[2] - iArr[0];
    }

    public static final boolean k(int[] iArr) {
        return iArr[4] != 0;
    }

    public static final int l(int[] iArr) {
        return iArr[0];
    }

    public static final int m(int[] iArr) {
        return iArr[1];
    }

    public static int n(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    private static final boolean o(int[] iArr) {
        return iArr[3] - iArr[1] > iArr[2] - iArr[0];
    }

    @qd.l
    public static String p(int[] iArr) {
        StringBuilder sb2 = new StringBuilder("Snake(");
        sb2.append(iArr[0]);
        sb2.append(StringUtil.COMMA);
        sb2.append(iArr[1]);
        sb2.append(StringUtil.COMMA);
        sb2.append(iArr[2]);
        sb2.append(StringUtil.COMMA);
        sb2.append(iArr[3]);
        sb2.append(StringUtil.COMMA);
        return r3.a(sb2, iArr[4] != 0, ')');
    }

    public boolean equals(Object obj) {
        return d(this.f34726a, obj);
    }

    @qd.l
    public final int[] f() {
        return this.f34726a;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f34726a);
    }

    public final /* synthetic */ int[] q() {
        return this.f34726a;
    }

    @qd.l
    public String toString() {
        return p(this.f34726a);
    }
}