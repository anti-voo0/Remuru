package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowLayoutOverflow.kt */
/* JADX INFO: loaded from: classes.dex */
@o2
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0017B\u0089\u0001\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u00120\b\u0002\u0010\u000f\u001a*\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e\u0018\u00010\u0007\u00120\b\u0002\u0010\u0010\u001a*\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J0\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0017\u0010\u0016\u001a\u0013\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e0\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR<\u0010\u000f\u001a*\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR<\u0010\u0010\u001a*\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b\u000e\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e\u0082\u0001\u0004 !\"#¨\u0006$"}, d2 = {"Landroidx/compose/foundation/layout/p4;", "", "Landroidx/compose/foundation/layout/p4$a;", "type", "", "minLinesToShowCollapse", "minCrossAxisSizeToShowCollapse", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/t4;", "Lkotlin/ParameterName;", "name", "state", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "seeMoreGetter", "collapseGetter", "<init>", "(Landroidx/compose/foundation/layout/p4$a;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "b", "()Landroidx/compose/foundation/layout/t4;", "", "list", "a", "(Landroidx/compose/foundation/layout/t4;Ljava/util/List;)V", "Landroidx/compose/foundation/layout/p4$a;", "c", "()Landroidx/compose/foundation/layout/p4$a;", "I", "d", "Lkotlin/jvm/functions/Function1;", "e", "Landroidx/compose/foundation/layout/e1;", "Landroidx/compose/foundation/layout/v1;", "Landroidx/compose/foundation/layout/w3;", "Landroidx/compose/foundation/layout/n5;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@Deprecated(message = "FlowLayout overflow is no longer maintained")
@SourceDebugExtension({"SMAP\nFlowLayoutOverflow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/FlowLayoutOverflow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,851:1\n1#2:852\n*E\n"})
public abstract class p4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10320f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f10321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Function1<t4, Function2<androidx.compose.runtime.h0, Integer, Unit>> f10324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Function1<t4, Function2<androidx.compose.runtime.h0, Integer, Unit>> f10325e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: FlowLayoutOverflow.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/layout/p4$a;", "", "<init>", "(Ljava/lang/String;I)V", "Visible", "Clip", "ExpandIndicator", "ExpandOrCollapseIndicator", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Visible = new a("Visible", 0);
        public static final a Clip = new a("Clip", 1);
        public static final a ExpandIndicator = new a("ExpandIndicator", 2);
        public static final a ExpandOrCollapseIndicator = new a("ExpandOrCollapseIndicator", 3);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = EnumEntriesKt.c(aVarArrA);
        }

        private a(String str, int i10) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{Visible, Clip, ExpandIndicator, ExpandOrCollapseIndicator};
        }

        @qd.l
        public static EnumEntries<a> b() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: FlowLayoutOverflow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10326a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.ExpandIndicator.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ExpandOrCollapseIndicator.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10326a = iArr;
        }
    }

    public /* synthetic */ p4(a aVar, int i10, int i11, Function1 function1, Function1 function12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? null : function1, (i12 & 16) != 0 ? null : function12);
    }

    public final void a(@qd.l t4 t4Var, @qd.l List<Function2<androidx.compose.runtime.h0, Integer, Unit>> list) {
        Function1<t4, Function2<androidx.compose.runtime.h0, Integer, Unit>> function1 = this.f10324d;
        Function2<androidx.compose.runtime.h0, Integer, Unit> function2Invoke = function1 != null ? function1.invoke(t4Var) : null;
        Function1<t4, Function2<androidx.compose.runtime.h0, Integer, Unit>> function12 = this.f10325e;
        Function2<androidx.compose.runtime.h0, Integer, Unit> function2Invoke2 = function12 != null ? function12.invoke(t4Var) : null;
        int i10 = b.f10326a[this.f10321a.ordinal()];
        if (i10 == 1) {
            if (function2Invoke != null) {
                list.add(function2Invoke);
            }
        } else {
            if (i10 != 2) {
                return;
            }
            if (function2Invoke != null) {
                list.add(function2Invoke);
            }
            if (function2Invoke2 != null) {
                list.add(function2Invoke2);
            }
        }
    }

    @qd.l
    public final t4 b() {
        return new t4(this.f10321a, this.f10322b, this.f10323c);
    }

    @qd.l
    public final a c() {
        return this.f10321a;
    }

    public /* synthetic */ p4(a aVar, int i10, int i11, Function1 function1, Function1 function12, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, i10, i11, function1, function12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private p4(a aVar, int i10, int i11, Function1<? super t4, ? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> function1, Function1<? super t4, ? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> function12) {
        this.f10321a = aVar;
        this.f10322b = i10;
        this.f10323c = i11;
        this.f10324d = function1;
        this.f10325e = function12;
    }
}