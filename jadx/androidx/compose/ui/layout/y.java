package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import androidx.compose.ui.layout.x2;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000eR\u001f\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u000f\u0010\u0018¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/layout/y;", "Landroidx/compose/ui/layout/x3;", "", "name", "", "rulers", "<init>", "(Ljava/lang/String;[Landroidx/compose/ui/layout/x3;)V", "Landroidx/compose/ui/layout/t2$a;", "scope", "Landroidx/compose/ui/layout/v3;", "c", "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/v3;", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "d", "[Landroidx/compose/ui/layout/x3;", "e", "()[Landroidx/compose/ui/layout/x3;", "Landroidx/compose/ui/layout/x2;", "Landroidx/compose/ui/layout/x2;", "a", "()Landroidx/compose/ui/layout/x2;", "current", "maximum", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.kt\nandroidx/compose/ui/layout/InnermostInsetsRulers\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,361:1\n11228#2:362\n11563#2,3:363\n11228#2:370\n11563#2,3:371\n37#3:366\n36#3,3:367\n37#3:374\n36#3,3:375\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.kt\nandroidx/compose/ui/layout/InnermostInsetsRulers\n*L\n294#1:362\n294#1:363,3\n296#1:370\n296#1:371,3\n294#1:366\n294#1:367,3\n296#1:374\n296#1:375,3\n*E\n"})
final class y implements x3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f34418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final x3[] f34419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final x2 f34420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final x2 f34421e;

    public y(@qd.m String str, @qd.l x3[] x3VarArr) {
        this.f34418b = str;
        this.f34419c = x3VarArr;
        x2.a aVar = x2.f34401a;
        ArrayList arrayList = new ArrayList(x3VarArr.length);
        for (x3 x3Var : x3VarArr) {
            arrayList.add(x3Var.a());
        }
        x2[] x2VarArr = (x2[]) arrayList.toArray(new x2[0]);
        this.f34420d = new w((x2[]) Arrays.copyOf(x2VarArr, x2VarArr.length));
        x2.a aVar2 = x2.f34401a;
        x3[] x3VarArr2 = this.f34419c;
        ArrayList arrayList2 = new ArrayList(x3VarArr2.length);
        for (x3 x3Var2 : x3VarArr2) {
            arrayList2.add(x3Var2.b());
        }
        x2[] x2VarArr2 = (x2[]) arrayList2.toArray(new x2[0]);
        this.f34421e = new w((x2[]) Arrays.copyOf(x2VarArr2, x2VarArr2.length));
    }

    @Override // androidx.compose.ui.layout.x3
    @qd.l
    public x2 a() {
        return this.f34420d;
    }

    @Override // androidx.compose.ui.layout.x3
    @qd.l
    public x2 b() {
        return this.f34421e;
    }

    @Override // androidx.compose.ui.layout.x3
    @qd.l
    public v3 c(@qd.l t2.a aVar) {
        return new x(aVar, this.f34419c);
    }

    @qd.m
    public final String d() {
        return this.f34418b;
    }

    @qd.l
    public final x3[] e() {
        return this.f34419c;
    }

    @qd.l
    public String toString() {
        String str = this.f34418b;
        return str == null ? ArraysKt.Dh(this.f34419c, null, "innermostOf(", ")", 0, null, null, 57, null) : str;
    }
}