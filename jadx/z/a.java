package z;

import a0.d;
import a0.g;
import androidx.collection.n2;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: TextContextMenuBuilderScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R&\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013¨\u0006\u0016"}, d2 = {"Lz/a;", "", "<init>", "()V", "La0/d;", "c", "()La0/d;", "Lkotlin/Function1;", "La0/b;", "", "filter", "", "b", "(Lkotlin/jvm/functions/Function1;)V", "component", "a", "(La0/b;)V", "d", "Landroidx/collection/n2;", "Landroidx/collection/n2;", "components", "filters", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextContextMenuBuilderScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuBuilderScope.kt\nandroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n+ 4 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,101:1\n1516#2:102\n1516#2:103\n1516#2:104\n287#3,4:105\n98#3,2:109\n287#3,4:111\n100#3,4:115\n292#3:119\n104#3:120\n292#3:123\n465#3:124\n80#3:125\n80#3:126\n919#4,2:121\n919#4,2:127\n919#4,2:129\n919#4,2:131\n*S KotlinDebug\n*F\n+ 1 TextContextMenuBuilderScope.kt\nandroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope\n*L\n34#1:102\n35#1:103\n45#1:104\n49#1:105,4\n58#1:109,2\n58#1:111,4\n58#1:115,4\n58#1:119\n58#1:120\n49#1:123\n65#1:124\n65#1:125\n67#1:126\n60#1:121,2\n83#1:127,2\n87#1:129,2\n95#1:131,2\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f119864c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final n2<a0.b> f119865a = new n2<>(0, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final n2<Function1<a0.b, Boolean>> f119866b = new n2<>(0, 1, null);

    public final void a(@l a0.b bVar) {
        this.f119865a.a0(bVar);
    }

    public final void b(@l Function1<? super a0.b, Boolean> function1) {
        this.f119866b.a0(function1);
    }

    @l
    public final d c() {
        n2 n2Var = new n2(0, 1, null);
        n2<a0.b> n2Var2 = this.f119865a;
        Object[] objArr = n2Var2.f6297a;
        int i10 = n2Var2.f6298b;
        boolean z10 = true;
        a0.b bVar = null;
        for (int i11 = 0; i11 < i10; i11++) {
            a0.b bVar2 = (a0.b) objArr[i11];
            if (!z10 || bVar2 != g.f26c) {
                if (b.a(bVar2) && b.a(bVar)) {
                    z10 = false;
                    break;
                    break;
                }
                if (!b.a(bVar2)) {
                    n2<Function1<a0.b, Boolean>> n2Var3 = this.f119866b;
                    Object[] objArr2 = n2Var3.f6297a;
                    int i12 = n2Var3.f6298b;
                    for (int i13 = 0; i13 < i12; i13++) {
                        if (!((Boolean) ((Function1) objArr2[i13]).invoke(bVar2)).booleanValue()) {
                            z10 = false;
                            break;
                        }
                    }
                }
                n2Var.a0(bVar2);
                z10 = false;
                bVar = bVar2;
            }
        }
        if (b.a((a0.b) (n2Var.H() ? null : n2Var.f6297a[n2Var.f6298b - 1]))) {
            n2Var.J0(n2Var.f6298b - 1);
        }
        return new d(n2Var.k0());
    }

    public final void d() {
        this.f119865a.a0(g.f26c);
    }
}