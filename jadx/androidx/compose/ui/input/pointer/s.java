package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.view.MotionEvent;
import androidx.collection.i1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointerEvent.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u001e\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\fR\u0017\u0010!\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b \u0010\fR*\u0010&\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010%R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Landroidx/compose/ui/input/pointer/s;", "", "", "Landroidx/compose/ui/input/pointer/f0;", "changes", "Landroidx/compose/ui/input/pointer/h;", "internalPointerEvent", "<init>", "(Ljava/util/List;Landroidx/compose/ui/input/pointer/h;)V", "(Ljava/util/List;)V", "Landroidx/compose/ui/input/pointer/w;", "a", "()I", "b", "()Ljava/util/List;", "Landroid/view/MotionEvent;", "motionEvent", "c", "(Ljava/util/List;Landroid/view/MotionEvent;)Landroidx/compose/ui/input/pointer/s;", "Ljava/util/List;", "e", "Landroidx/compose/ui/input/pointer/h;", "g", "()Landroidx/compose/ui/input/pointer/h;", "", "I", "f", "classification", "Landroidx/compose/ui/input/pointer/r;", "d", "buttons", "Landroidx/compose/ui/input/pointer/s0;", "h", "keyboardModifiers", "value", "j", "k", "(I)V", "type", "i", "()Landroid/view/MotionEvent;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerEvent.android.kt\nandroidx/compose/ui/input/pointer/PointerEvent\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,311:1\n35#2,5:312\n35#2,5:317\n*S KotlinDebug\n*F\n+ 1 PointerEvent.android.kt\nandroidx/compose/ui/input/pointer/PointerEvent\n*L\n177#1:312,5\n200#1:317,5\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f33956g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<f0> f33957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final h f33958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f33961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f33962f;

    public s(@qd.l List<f0> list, @qd.m h hVar) {
        MotionEvent motionEventI;
        this.f33957a = list;
        this.f33958b = hVar;
        this.f33959c = (Build.VERSION.SDK_INT < 29 || (motionEventI = i()) == null) ? 0 : motionEventI.getClassification();
        MotionEvent motionEventI2 = i();
        this.f33960d = motionEventI2 != null ? motionEventI2.getButtonState() : 0;
        MotionEvent motionEventI3 = i();
        this.f33961e = motionEventI3 != null ? motionEventI3.getMetaState() : 0;
        this.f33962f = a();
    }

    private final int a() {
        MotionEvent motionEventI = i();
        int i10 = 0;
        if (motionEventI == null) {
            List<f0> list = this.f33957a;
            int size = list.size();
            while (i10 < size) {
                f0 f0Var = list.get(i10);
                if (t.e(f0Var)) {
                    w.f33972b.getClass();
                    return w.f33975e;
                }
                if (t.c(f0Var)) {
                    w.f33972b.getClass();
                    return w.f33974d;
                }
                i10++;
            }
            w.f33972b.getClass();
            return w.f33976f;
        }
        int i11 = Build.VERSION.SDK_INT;
        boolean z10 = i11 >= 29 && motionEventI.getClassification() == 3;
        if (i11 >= 29 && motionEventI.getClassification() == 5) {
            i10 = 1;
        }
        int actionMasked = motionEventI.getActionMasked();
        if (actionMasked == 0) {
            if (z10 && androidx.compose.ui.l.f34034k) {
                w.f33972b.getClass();
                return w.f33983m;
            }
            if (i10 == 0 || !androidx.compose.ui.l.f34034k) {
                w.f33972b.getClass();
                return w.f33974d;
            }
            w.f33972b.getClass();
            return w.f33980j;
        }
        if (actionMasked == 1) {
            if (z10 && androidx.compose.ui.l.f34034k) {
                w.f33972b.getClass();
                return w.f33985o;
            }
            if (i10 == 0 || !androidx.compose.ui.l.f34034k) {
                w.f33972b.getClass();
                return w.f33975e;
            }
            w.f33972b.getClass();
            return w.f33982l;
        }
        if (actionMasked != 2) {
            switch (actionMasked) {
                case 5:
                    if (z10 && androidx.compose.ui.l.f34034k) {
                        w.f33972b.getClass();
                        return w.f33983m;
                    }
                    if (i10 == 0 || !androidx.compose.ui.l.f34034k) {
                        w.f33972b.getClass();
                        return w.f33974d;
                    }
                    w.f33972b.getClass();
                    return w.f33981k;
                case 6:
                    if (z10 && androidx.compose.ui.l.f34034k) {
                        w.f33972b.getClass();
                        return w.f33985o;
                    }
                    if (i10 == 0 || !androidx.compose.ui.l.f34034k) {
                        w.f33972b.getClass();
                        return w.f33975e;
                    }
                    w.f33972b.getClass();
                    return w.f33981k;
                case 7:
                    break;
                case 8:
                    w.f33972b.getClass();
                    return w.f33979i;
                case 9:
                    w.f33972b.getClass();
                    return w.f33977g;
                case 10:
                    w.f33972b.getClass();
                    return w.f33978h;
                default:
                    w.f33972b.getClass();
                    return w.f33973c;
            }
        }
        if (z10 && androidx.compose.ui.l.f34034k) {
            w.f33972b.getClass();
            return w.f33984n;
        }
        if (i10 == 0 || !androidx.compose.ui.l.f34034k) {
            w.f33972b.getClass();
            return w.f33976f;
        }
        w.f33972b.getClass();
        return w.f33981k;
    }

    @qd.l
    public final List<f0> b() {
        return this.f33957a;
    }

    @qd.l
    public final s c(@qd.l List<f0> list, @qd.m MotionEvent motionEvent) {
        if (motionEvent == null) {
            return new s(list, null);
        }
        if (motionEvent.equals(i())) {
            return new s(list, this.f33958b);
        }
        i1 i1Var = new i1(list.size());
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            f0 f0Var = list.get(i10);
            i1Var.m(f0Var.u(), f0Var);
            long jU = f0Var.u();
            long jH = f0Var.H();
            long jX = f0Var.x();
            long jX2 = f0Var.x();
            boolean z10 = f0Var.z();
            float fA = f0Var.A();
            int iG = f0Var.G();
            h hVar = this.f33958b;
            int i11 = i10;
            arrayList.add(new i0(jU, jH, jX, jX2, z10, fA, iG, hVar != null && hVar.a(f0Var.u()), null, 0L, f0Var.E(), f0Var.w(), 0L, 4864, null));
            i10 = i11 + 1;
        }
        return new s(list, new h(i1Var, new h0(motionEvent.getEventTime(), arrayList, motionEvent)));
    }

    public final int d() {
        return this.f33960d;
    }

    @qd.l
    public final List<f0> e() {
        return this.f33957a;
    }

    public final int f() {
        return this.f33959c;
    }

    @qd.m
    public final h g() {
        return this.f33958b;
    }

    public final int h() {
        return this.f33961e;
    }

    @qd.m
    public final MotionEvent i() {
        h hVar = this.f33958b;
        if (hVar != null) {
            return hVar.c();
        }
        return null;
    }

    public final int j() {
        return this.f33962f;
    }

    public final void k(int i10) {
        this.f33962f = i10;
    }

    public s(@qd.l List<f0> list) {
        this(list, null);
    }
}