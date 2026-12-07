package androidx.compose.foundation.text.input.internal;

import android.content.ClipDescription;
import android.view.DragEvent;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldDragAndDropNode.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÙ\u0002\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u000026\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2%\b\u0002\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0000¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lkotlin/Function0;", "", "Lv/a;", "hintMediaTypes", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/f1;", "Lkotlin/ParameterName;", "name", "clipEntry", "Landroidx/compose/ui/platform/g1;", "clipMetadata", "", "onDrop", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/c;", "", "dragAndDropRequestPermission", "event", "onStarted", "onEntered", "Lo0/g;", "position", "onMoved", "onChanged", "onExited", "onEnded", "Landroidx/compose/ui/draganddrop/k;", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draganddrop/k;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDragAndDropNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDragAndDropNode.android.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDragAndDropNode_androidKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n1761#2,3:79\n*S KotlinDebug\n*F\n+ 1 TextFieldDragAndDropNode.android.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDragAndDropNode_androidKt\n*L\n49#1:79,3\n*E\n"})
public final class p6 {

    /* JADX INFO: compiled from: TextFieldDragAndDropNode.android.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\tJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\t¨\u0006\u000f"}, d2 = {"androidx/compose/foundation/text/input/internal/p6$a", "Landroidx/compose/ui/draganddrop/j;", "Landroidx/compose/ui/draganddrop/c;", "event", "", "m3", "(Landroidx/compose/ui/draganddrop/c;)Z", "", "F0", "(Landroidx/compose/ui/draganddrop/c;)V", "Y7", "u6", "w1", "k2", "g6", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldDragAndDropNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDragAndDropNode.android.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDragAndDropNode_androidKt$textFieldDragAndDropNode$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,78:1\n1#2:79\n30#3:80\n53#4,3:81\n*S KotlinDebug\n*F\n+ 1 TextFieldDragAndDropNode.android.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDragAndDropNode_androidKt$textFieldDragAndDropNode$2\n*L\n68#1:80\n68#1:81,3\n*E\n"})
    public static final class a implements androidx.compose.ui.draganddrop.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Unit> f14152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.platform.f1, androidx.compose.ui.platform.g1, Boolean> f14153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Unit> f14154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Unit> f14155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f14156e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Unit> f14157f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Unit> f14158g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.draganddrop.c, Unit> f14159h;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super androidx.compose.ui.draganddrop.c, Unit> function1, Function2<? super androidx.compose.ui.platform.f1, ? super androidx.compose.ui.platform.g1, Boolean> function2, Function1<? super androidx.compose.ui.draganddrop.c, Unit> function12, Function1<? super androidx.compose.ui.draganddrop.c, Unit> function13, Function1<? super o0.g, Unit> function14, Function1<? super androidx.compose.ui.draganddrop.c, Unit> function15, Function1<? super androidx.compose.ui.draganddrop.c, Unit> function16, Function1<? super androidx.compose.ui.draganddrop.c, Unit> function17) {
            this.f14152a = function1;
            this.f14153b = function2;
            this.f14154c = function12;
            this.f14155d = function13;
            this.f14156e = function14;
            this.f14157f = function15;
            this.f14158g = function16;
            this.f14159h = function17;
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void F0(androidx.compose.ui.draganddrop.c cVar) {
            Function1<androidx.compose.ui.draganddrop.c, Unit> function1 = this.f14154c;
            if (function1 != null) {
                function1.invoke(cVar);
            }
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void Y7(androidx.compose.ui.draganddrop.c cVar) {
            Function1<androidx.compose.ui.draganddrop.c, Unit> function1 = this.f14155d;
            if (function1 != null) {
                function1.invoke(cVar);
            }
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void g6(androidx.compose.ui.draganddrop.c cVar) {
            Function1<androidx.compose.ui.draganddrop.c, Unit> function1 = this.f14159h;
            if (function1 != null) {
                function1.invoke(cVar);
            }
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void k2(androidx.compose.ui.draganddrop.c cVar) {
            Function1<androidx.compose.ui.draganddrop.c, Unit> function1 = this.f14158g;
            if (function1 != null) {
                function1.invoke(cVar);
            }
        }

        @Override // androidx.compose.ui.draganddrop.j
        public boolean m3(androidx.compose.ui.draganddrop.c cVar) {
            this.f14152a.invoke(cVar);
            return this.f14153b.invoke(new androidx.compose.ui.platform.f1(cVar.a().getClipData()), new androidx.compose.ui.platform.g1(cVar.a().getClipDescription())).booleanValue();
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void u6(androidx.compose.ui.draganddrop.c cVar) {
            DragEvent dragEventA = cVar.a();
            Function1<o0.g, Unit> function1 = this.f14156e;
            if (function1 != null) {
                float x10 = dragEventA.getX();
                float y10 = dragEventA.getY();
                function1.invoke(o0.g.d((((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L)));
            }
        }

        @Override // androidx.compose.ui.draganddrop.j
        public void w1(androidx.compose.ui.draganddrop.c cVar) {
            Function1<androidx.compose.ui.draganddrop.c, Unit> function1 = this.f14157f;
            if (function1 != null) {
                function1.invoke(cVar);
            }
        }
    }

    @qd.l
    public static final androidx.compose.ui.draganddrop.k b(@qd.l final Function0<? extends Set<v.a>> function0, @qd.l Function2<? super androidx.compose.ui.platform.f1, ? super androidx.compose.ui.platform.g1, Boolean> function2, @qd.l Function1<? super androidx.compose.ui.draganddrop.c, Unit> function1, @qd.m Function1<? super androidx.compose.ui.draganddrop.c, Unit> function12, @qd.m Function1<? super androidx.compose.ui.draganddrop.c, Unit> function13, @qd.m Function1<? super o0.g, Unit> function14, @qd.m Function1<? super androidx.compose.ui.draganddrop.c, Unit> function15, @qd.m Function1<? super androidx.compose.ui.draganddrop.c, Unit> function16, @qd.m Function1<? super androidx.compose.ui.draganddrop.c, Unit> function17) {
        return androidx.compose.ui.draganddrop.g.d(new Function1() { // from class: androidx.compose.foundation.text.input.internal.o6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(p6.d(function0, (androidx.compose.ui.draganddrop.c) obj));
            }
        }, new a(function1, function2, function12, function13, function14, function16, function15, function17));
    }

    public static /* synthetic */ androidx.compose.ui.draganddrop.k c(Function0 function0, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, Function1 function17, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function12 = null;
        }
        if ((i10 & 16) != 0) {
            function13 = null;
        }
        if ((i10 & 32) != 0) {
            function14 = null;
        }
        if ((i10 & 64) != 0) {
            function15 = null;
        }
        if ((i10 & 128) != 0) {
            function16 = null;
        }
        if ((i10 & 256) != 0) {
            function17 = null;
        }
        return b(function0, function2, function1, function12, function13, function14, function15, function16, function17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(Function0 function0, androidx.compose.ui.draganddrop.c cVar) {
        ClipDescription clipDescription = cVar.a().getClipDescription();
        Iterable<v.a> iterable = (Iterable) function0.invoke();
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return false;
        }
        for (v.a aVar : iterable) {
            v.a.f119167b.getClass();
            if (Intrinsics.g(aVar, v.a.f119173h) || (clipDescription != null && clipDescription.hasMimeType(aVar.f()))) {
                return true;
            }
        }
        return false;
    }
}