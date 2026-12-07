package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.composer.linkbuffer.w;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.m7;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a/\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b*\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/w;", "Le0/e;", "rememberManager", "", "g", "(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V", "e", "", "child", "", "group", "", "Landroidx/compose/runtime/tooling/d;", "c", "(Landroidx/compose/runtime/composer/linkbuffer/w;Ljava/lang/Object;I)Ljava/util/List;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTableEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableEditor.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableEditorKt\n+ 2 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n*L\n1#1,825:1\n178#2:826\n*S KotlinDebug\n*F\n+ 1 SlotTableEditor.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableEditorKt\n*L\n788#1:826\n*E\n"})
public final class z {
    public static /* synthetic */ boolean b(e0.e eVar, int i10, int i11, Object obj) {
        h(eVar, i10, i11, obj);
        return false;
    }

    @qd.l
    public static final List<androidx.compose.runtime.tooling.d> c(@qd.l w wVar, @qd.m Object obj, int i10) {
        return (wVar.x() || wVar.y()) ? EmptyList.f107855a : s.h(wVar.s().q0(), i10, obj, new e(wVar));
    }

    public static /* synthetic */ List d(w wVar, Object obj, int i10, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        if ((i11 & 2) != 0) {
            i10 = wVar.m();
        }
        return c(wVar, obj, i10);
    }

    public static final void e(@qd.l final w wVar, @qd.l final e0.e eVar) {
        wVar.f0(wVar.m(), new w.a() { // from class: androidx.compose.runtime.composer.linkbuffer.x
            @Override // androidx.compose.runtime.composer.linkbuffer.w.a
            public final boolean a(int i10, int i11, Object obj) {
                return z.f(wVar, eVar, i10, i11, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(w wVar, e0.e eVar, int i10, int i11, Object obj) {
        if (obj instanceof androidx.compose.runtime.c0) {
            wVar.i(i10);
            if (i11 != 0) {
                return false;
            }
            eVar.b((androidx.compose.runtime.c0) obj);
            return false;
        }
        if (obj instanceof m7) {
            return false;
        }
        if (obj instanceof g7) {
            eVar.d((g7) obj);
            return true;
        }
        if (!(obj instanceof m6)) {
            return false;
        }
        ((m6) obj).E();
        return true;
    }

    public static final void g(@qd.l w wVar, @qd.l final e0.e eVar) {
        wVar.f0(wVar.m(), new w.a() { // from class: androidx.compose.runtime.composer.linkbuffer.y
            @Override // androidx.compose.runtime.composer.linkbuffer.w.a
            public final boolean a(int i10, int i11, Object obj) {
                z.b(eVar, i10, i11, obj);
                return false;
            }
        });
        w.R(wVar, false, 1, null);
    }

    private static final boolean h(e0.e eVar, int i10, int i11, Object obj) {
        if (obj instanceof androidx.compose.runtime.c0) {
            eVar.f((androidx.compose.runtime.c0) obj);
        }
        if (obj instanceof g7) {
            eVar.d((g7) obj);
        }
        if (!(obj instanceof m6)) {
            return false;
        }
        ((m6) obj).E();
        return false;
    }
}