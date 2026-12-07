package androidx.compose.runtime.composer.linkbuffer.changelist;

import androidx.compose.runtime.composer.linkbuffer.changelist.f;
import androidx.compose.runtime.composer.linkbuffer.changelist.n;
import androidx.compose.runtime.composer.linkbuffer.w;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: FixupList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u0012\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u001c\u001a\u00020\b2\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010 \u001a\u00020\b2\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\b¢\u0006\u0004\b\"\u0010\u0003J@\u0010)\u001a\u00020\b\"\u0004\b\u0000\u0010#\"\u0004\b\u0001\u0010$2\u0006\u0010%\u001a\u00028\u00002\u001d\u0010(\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0&¢\u0006\u0002\b'¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020+2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101R\u0011\u00106\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/e;", "Le0/a;", "<init>", "()V", "", "i", "()Z", "j", "", "c", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "g", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function0;", "", "factory", "", "insertIndex", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "groupHandle", "d", "(Lkotlin/jvm/functions/Function0;IJ)V", "Landroidx/compose/runtime/composer/linkbuffer/k;", "anchor", "e", "(Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/composer/linkbuffer/k;)V", "f", "V", "T", "value", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "k", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "linePrefix", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/n;", "b", "Landroidx/compose/runtime/composer/linkbuffer/changelist/n;", "operations", "pendingOperations", "h", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFixupList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/FixupList\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n+ 4 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertNodeFixup\n+ 5 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations$WriteScope\n+ 6 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$PostInsertNodeFixup\n+ 7 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertNodeFixupByAnchor\n+ 8 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$PostInsertNodeFixupByAnchor\n+ 9 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateNode\n*L\n1#1,116:1\n1395#2,4:117\n1395#2,4:199\n227#3,2:121\n383#3:134\n380#3:135\n230#3,2:141\n227#3,2:143\n383#3:155\n380#3:156\n230#3,2:160\n227#3,2:162\n383#3:175\n380#3:176\n230#3,2:179\n227#3,2:181\n383#3:193\n380#3:194\n230#3,2:197\n227#3,2:203\n230#3,2:207\n776#4:123\n779#4:124\n782#4,4:137\n394#5,9:125\n403#5:136\n394#5,9:146\n403#5:157\n394#5,9:166\n403#5:177\n394#5,9:184\n403#5:195\n863#6:145\n866#6:158\n869#6:159\n823#7:164\n826#7:165\n829#7:178\n899#8:183\n902#8:196\n609#9:205\n612#9:206\n*S KotlinDebug\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/FixupList\n*L\n53#1:117,4\n96#1:199,4\n66#1:121,2\n68#1:134\n68#1:135\n66#1:141,2\n72#1:143,2\n73#1:155\n73#1:156\n72#1:160,2\n83#1:162,2\n85#1:175\n85#1:176\n83#1:179,2\n89#1:181,2\n90#1:193\n90#1:194\n89#1:197,2\n103#1:203,2\n103#1:207,2\n67#1:123\n68#1:124\n69#1:137,4\n68#1:125,9\n68#1:136\n73#1:146,9\n73#1:157\n85#1:166,9\n85#1:177\n90#1:184,9\n90#1:195\n73#1:145\n75#1:158\n76#1:159\n84#1:164\n85#1:165\n86#1:178\n90#1:183\n91#1:196\n104#1:205\n105#1:206\n*E\n"})
public final class e extends e0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29900d = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final n f29901b = new n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n f29902c = new n();

    @Override // e0.a
    @qd.l
    public String a(@qd.l String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FixupList instance containing " + this.f29901b.f30005d + " operations");
        if (sb2.length() > 0) {
            sb2.append(":\n" + this.f29901b.a(str));
        }
        return sb2.toString();
    }

    public final void c() {
        this.f29902c.j();
        this.f29901b.j();
    }

    public final void d(@qd.l Function0<? extends Object> function0, int i10, long j10) {
        n nVar = this.f29901b;
        nVar.H(f.m.f29957e);
        n.b.l(nVar, 0, function0);
        nVar.f30006e[nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()] = i10;
        n.b.k(nVar, 1, 2, j10);
        n nVar2 = this.f29902c;
        nVar2.H(f.t.f29978e);
        nVar2.f30006e[nVar2.f30007f - nVar2.f30004c[nVar2.f30005d - 1].d()] = i10;
        n.b.k(nVar2, 1, 2, j10);
    }

    public final void e(@qd.l Function0<? extends Object> function0, int i10, @qd.l androidx.compose.runtime.composer.linkbuffer.k kVar) {
        n nVar = this.f29901b;
        nVar.H(f.n.f29961e);
        n.b.l(nVar, 0, function0);
        nVar.f30006e[nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()] = i10;
        n.b.l(nVar, 1, kVar);
        n nVar2 = this.f29902c;
        nVar2.H(f.u.f29980e);
        nVar2.f30006e[nVar2.f30007f - nVar2.f30004c[nVar2.f30005d - 1].d()] = i10;
        n.b.l(nVar2, 0, kVar);
    }

    public final void f() {
        if (!this.f29902c.B()) {
            j0.d("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.f29902c.E(this.f29901b);
    }

    public final void g(@qd.l androidx.compose.runtime.h<?> hVar, @qd.l w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
        if (!this.f29902c.A()) {
            j0.d("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.f29901b.t(hVar, wVar, eVar, hVar2);
    }

    public final int h() {
        return this.f29901b.f30005d;
    }

    public final boolean i() {
        return this.f29901b.A();
    }

    public final boolean j() {
        return this.f29901b.B();
    }

    public final <V, T> void k(V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        n nVar = this.f29901b;
        nVar.H(f.k0.f29951e);
        n.b.l(nVar, 0, v10);
        Intrinsics.n(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(function2, 2);
        n.b.l(nVar, 1, function2);
    }
}