package androidx.compose.ui.draganddrop;

import androidx.compose.ui.layout.k0;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s2;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DragAndDropNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a:\u0010\f\u001a\u00020\u00002!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a,\u0010\u0015\u001a\u00020\u00142\u001d\u0010\u0013\u001a\u0019\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\u0002\b\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a8\u0010\u0018\u001a\u00020\u00172!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001a\u001a\u00020\u0011*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001e\u001a\u00020\b*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a1\u0010$\u001a\u00020\u0011\"\b\b\u0000\u0010!*\u00020 *\u00028\u00002\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\"0\u0003H\u0002¢\u0006\u0004\b$\u0010%\u001a6\u0010'\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010!*\u00020 *\u00028\u00002\u0014\b\u0004\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0003H\u0082\b¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Landroidx/compose/ui/draganddrop/e;", "a", "()Landroidx/compose/ui/draganddrop/e;", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/c;", "Lkotlin/ParameterName;", "name", "event", "", "shouldStartDragAndDrop", "Landroidx/compose/ui/draganddrop/j;", "target", "b", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)Landroidx/compose/ui/draganddrop/e;", "Lkotlin/Function2;", "Landroidx/compose/ui/draganddrop/i;", "Lo0/g;", "", "Lkotlin/ExtensionFunctionType;", "onStartTransfer", "Landroidx/compose/ui/draganddrop/h;", "c", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/draganddrop/h;", "Landroidx/compose/ui/draganddrop/k;", "d", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)Landroidx/compose/ui/draganddrop/k;", "i", "(Landroidx/compose/ui/draganddrop/j;Landroidx/compose/ui/draganddrop/c;)V", "Landroidx/compose/ui/draganddrop/f;", "positionInRoot", "h", "(Landroidx/compose/ui/draganddrop/f;J)Z", "Landroidx/compose/ui/node/r2;", "T", "Landroidx/compose/ui/node/r2$a$a;", "block", "k", "(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)V", "predicate", "j", "(Landroidx/compose/ui/node/r2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/r2;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,493:1\n71#2:494\n65#2:495\n73#2:498\n69#2:499\n65#2:505\n69#2:508\n60#3:496\n70#3:500\n85#3:502\n90#3:504\n60#3:506\n70#3:509\n23#4:497\n23#4:507\n54#5:501\n59#5:503\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n*L\n460#1:494\n460#1:495\n460#1:498\n460#1:499\n467#1:505\n467#1:508\n460#1:496\n460#1:500\n464#1:502\n465#1:504\n467#1:506\n467#1:509\n460#1:497\n467#1:507\n464#1:501\n465#1:503\n*E\n"})
public final class g {

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/c;", "event", "Landroidx/compose/ui/draganddrop/j;", "d", "(Landroidx/compose/ui/draganddrop/c;)Landroidx/compose/ui/draganddrop/j;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.draganddrop.c, j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Boolean> f31874b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f31875c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super androidx.compose.ui.draganddrop.c, Boolean> function1, j jVar) {
            super(1);
            this.f31874b = function1;
            this.f31875c = jVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final j invoke(androidx.compose.ui.draganddrop.c cVar) {
            if (this.f31874b.invoke(cVar).booleanValue()) {
                return this.f31875c;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/c;", "event", "Landroidx/compose/ui/draganddrop/j;", "d", "(Landroidx/compose/ui/draganddrop/c;)Landroidx/compose/ui/draganddrop/j;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.draganddrop.c, j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Boolean> f31876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f31877c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super androidx.compose.ui.draganddrop.c, Boolean> function1, j jVar) {
            super(1);
            this.f31876b = function1;
            this.f31877c = jVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final j invoke(androidx.compose.ui.draganddrop.c cVar) {
            if (this.f31876b.invoke(cVar).booleanValue()) {
                return this.f31877c;
            }
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/r2;", "T", "child", "Landroidx/compose/ui/node/r2$a$a;", "d", "(Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt$firstDescendantOrNull$1\n*L\n1#1,493:1\n*E\n"})
    public static final class c<T> extends Lambda implements Function1<T, r2.a.EnumC0258a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<T, Boolean> f31878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<T> f31879c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super T, Boolean> function1, Ref.ObjectRef<T> objectRef) {
            super(1);
            this.f31878b = function1;
            this.f31879c = objectRef;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Landroidx/compose/ui/node/r2$a$a; */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r2.a.EnumC0258a invoke(r2 r2Var) {
            if (!this.f31878b.invoke(r2Var).booleanValue()) {
                return r2.a.EnumC0258a.ContinueTraversal;
            }
            this.f31879c.f108336a = r2Var;
            return r2.a.EnumC0258a.CancelTraversal;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Use DragAndDropSourceModifierNode instead", replaceWith = @ReplaceWith(expression = "DragAndDropSourceModifierNode", imports = {}))
    @qd.l
    public static final e a() {
        return new f(null, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Use DragAndDropTargetModifierNode instead", replaceWith = @ReplaceWith(expression = "DragAndDropTargetModifierNode", imports = {}))
    @qd.l
    public static final e b(@qd.l Function1<? super androidx.compose.ui.draganddrop.c, Boolean> function1, @qd.l j jVar) {
        return new f(null, new a(function1, jVar), 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final h c(@qd.l Function2<? super i, ? super o0.g, Unit> function2) {
        return new f(function2, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final k d(@qd.l Function1<? super androidx.compose.ui.draganddrop.c, Boolean> function1, @qd.l j jVar) {
        return new f(null, new b(function1, jVar), 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(f fVar, long j10) {
        if (!fVar.z().Lb()) {
            return false;
        }
        m1 m1Var = (m1) androidx.compose.ui.node.k.z(fVar).X();
        if (!m1Var.z()) {
            return false;
        }
        long jH = k0.h(m1Var);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
        float fNc = ((int) (fVar.nc() >> 32)) + fIntBitsToFloat;
        float fNc2 = ((int) (fVar.nc() & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
        if (fIntBitsToFloat <= fIntBitsToFloat3 && fIntBitsToFloat3 <= fNc) {
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            if (fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= fNc2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(j jVar, androidx.compose.ui.draganddrop.c cVar) {
        jVar.Y7(cVar);
        jVar.u6(cVar);
    }

    private static final <T extends r2> T j(T t10, Function1<? super T, Boolean> function1) {
        if (!t10.z().Lb()) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        s2.h(t10, new c(function1, objectRef));
        return (T) objectRef.f108336a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends r2> void k(T t10, Function1<? super T, ? extends r2.a.EnumC0258a> function1) {
        if (function1.invoke(t10) != r2.a.EnumC0258a.ContinueTraversal) {
            return;
        }
        s2.h(t10, function1);
    }
}