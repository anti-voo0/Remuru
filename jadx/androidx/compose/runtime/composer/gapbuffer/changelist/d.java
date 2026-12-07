package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.composer.gapbuffer.changelist.e;
import androidx.compose.runtime.composer.gapbuffer.changelist.m;
import androidx.compose.runtime.composer.gapbuffer.q;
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
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J3\u0010\u0012\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001b\u001a\u00020\b2\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u0003J@\u0010$\u001a\u00020\b\"\u0004\b\u0000\u0010\u001e\"\u0004\b\u0001\u0010\u001f2\u0006\u0010 \u001a\u00028\u00002\u001d\u0010#\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0!¢\u0006\u0002\b\"¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,R\u0011\u00101\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/d;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/n;", "<init>", "()V", "", "h", "()Z", "i", "", "c", "Landroidx/compose/runtime/h;", "applier", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "errorContext", "f", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Lkotlin/Function0;", "", "factory", "", "insertIndex", "Landroidx/compose/runtime/composer/gapbuffer/e;", "groupAnchor", "d", "(Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/composer/gapbuffer/e;)V", "e", "V", "T", "value", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "j", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "linePrefix", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;", "b", "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;", "operations", "pendingOperations", "g", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nFixupList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/FixupList\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n+ 4 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertNodeFixup\n+ 5 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n+ 6 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$PostInsertNodeFixup\n+ 7 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateNode\n*L\n1#1,96:1\n1395#2,4:97\n1395#2,4:138\n204#3,2:101\n360#3:114\n357#3:115\n207#3,2:118\n204#3,2:120\n360#3:132\n357#3:133\n207#3,2:136\n204#3,2:142\n207#3,2:146\n703#4:103\n706#4:104\n709#4:117\n371#5,9:105\n380#5:116\n371#5,9:123\n380#5:134\n746#6:122\n749#6:135\n546#7:144\n549#7:145\n*S KotlinDebug\n*F\n+ 1 FixupList.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/FixupList\n*L\n47#1:97,4\n73#1:138,4\n60#1:101,2\n62#1:114\n62#1:115\n60#1:118,2\n66#1:120,2\n67#1:132\n67#1:133\n66#1:136,2\n80#1:142,2\n80#1:146,2\n61#1:103\n62#1:104\n63#1:117\n62#1:105,9\n62#1:116\n67#1:123,9\n67#1:134\n67#1:122\n68#1:135\n81#1:144\n83#1:145\n*E\n"})
public final class d extends n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29631d = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final m f29632b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m f29633c = new m();

    @Override // androidx.compose.runtime.composer.gapbuffer.changelist.n
    @qd.l
    public String a(@qd.l String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FixupList instance containing " + this.f29632b.f29723c + " operations");
        if (sb2.length() > 0) {
            sb2.append(":\n" + this.f29632b.a(str));
        }
        return sb2.toString();
    }

    public final void c() {
        this.f29633c.i();
        this.f29632b.i();
    }

    public final void d(@qd.l Function0<? extends Object> function0, int i10, @qd.l androidx.compose.runtime.composer.gapbuffer.e eVar) {
        m mVar = this.f29632b;
        mVar.F(e.o.f29691d);
        m.b.j(mVar, 0, function0);
        mVar.f29724d[mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d()] = i10;
        m.b.j(mVar, 1, eVar);
        m mVar2 = this.f29633c;
        mVar2.F(e.u.f29702d);
        mVar2.f29724d[mVar2.f29725e - mVar2.f29722b[mVar2.f29723c - 1].d()] = i10;
        m.b.j(mVar2, 0, eVar);
    }

    public final void e() {
        if (!this.f29633c.z()) {
            j0.d("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.f29633c.C(this.f29632b);
    }

    public final void f(@qd.l androidx.compose.runtime.h<?> hVar, @qd.l q qVar, @qd.l e0.e eVar, @qd.m h hVar2) {
        if (!this.f29633c.y()) {
            j0.d("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.f29632b.s(hVar, qVar, eVar, hVar2);
    }

    public final int g() {
        return this.f29632b.f29723c;
    }

    public final boolean h() {
        return this.f29632b.y();
    }

    public final boolean i() {
        return this.f29632b.z();
    }

    public final <V, T> void j(V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        m mVar = this.f29632b;
        mVar.F(e.i0.f29673d);
        m.b.j(mVar, 0, v10);
        Intrinsics.n(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(function2, 2);
        m.b.j(mVar, 1, function2);
    }
}