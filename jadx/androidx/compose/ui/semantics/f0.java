package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.text.t4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b!\u0010\nR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\b\u001a\u0004\b$\u0010\nR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u0016\u0010\nR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\b\u001a\u0004\b)\u0010\nR\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\b\u001a\u0004\b#\u0010\nR&\u00101\u001a\b\u0012\u0004\u0012\u00020+0\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010\b\u0012\u0004\b0\u0010\u0003\u001a\u0004\b/\u0010\nR\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020+0\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\b\u001a\u0004\b3\u0010\nR\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020+0\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\b\u001a\u0004\b6\u0010\nR&\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010\b\u0012\u0004\b:\u0010\u0003\u001a\u0004\b9\u0010\nR\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\b\u001a\u0004\b(\u0010\nR\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\b\u001a\u0004\b\f\u0010\nR\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\b\u001a\u0004\b \u0010\nR\u001d\u0010F\u001a\b\u0012\u0004\u0012\u00020C0\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\b\u001a\u0004\bE\u0010\nR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020G0\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\b\u001a\u0004\b,\u0010\nR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020G0\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\b\u001a\u0004\bK\u0010\nR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\b\u001a\u0004\bJ\u0010\nR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\b\u001a\u0004\bD\u0010\nR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020P0\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\b\u001a\u0004\bQ\u0010\nR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\b\u001a\u0004\bT\u0010\nR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\bS\u0010\nR#\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0\u00050\u00048\u0006¢\u0006\f\n\u0004\bX\u0010\b\u001a\u0004\bY\u0010\nR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020W0\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b[\u0010\nR\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020+0\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\b\u001a\u0004\bN\u0010\nR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020W0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b5\u0010\nR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020W0\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\b\u001a\u0004\b\u001a\u0010\nR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020a0\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\bb\u0010\nR\u001f\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010a0\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\b\u001a\u0004\be\u0010\nR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020g0\u00048\u0006¢\u0006\f\n\u0004\bh\u0010\b\u001a\u0004\b.\u0010\nR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020+0\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\bd\u0010\nR\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020k0\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\b\u001a\u0004\bl\u0010\nR\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020n0\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\b\u001a\u0004\b8\u0010\nR\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\be\u0010\b\u001a\u0004\b]\u0010\nR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\b\u001a\u0004\b\u001e\u0010\nR)\u0010t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020s0r0\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\b\u001a\u0004\b2\u0010\nR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020+0\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\b\u001a\u0004\bH\u0010\nR\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020s0\u00048\u0006¢\u0006\f\n\u0004\bl\u0010\b\u001a\u0004\bX\u0010\nR\u001d\u0010x\u001a\b\u0012\u0004\u0012\u00020w0\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\b\u001a\u0004\bh\u0010\n¨\u0006y"}, d2 = {"Landroidx/compose/ui/semantics/f0;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/j0;", "", "", "b", "Landroidx/compose/ui/semantics/j0;", "d", "()Landroidx/compose/ui/semantics/j0;", "ContentDescription", "c", "L", "StateDescription", "Landroidx/compose/ui/semantics/m;", "G", "ProgressBarRangeInfo", "e", "E", "PaneTitle", "", "f", "I", "SelectableGroup", "Landroidx/compose/ui/semantics/d;", "g", "a", "CollectionInfo", "Landroidx/compose/ui/semantics/e;", "h", "CollectionItemInfo", "i", "k", "Heading", "j", "P", "TextEntryKey", "Disabled", "Landroidx/compose/ui/semantics/k;", "l", "C", "LiveRegion", "", "m", "Focused", "n", "t", "u", "IsContainer", "o", "A", "IsTraversalGroup", "p", "y", "IsSensitiveData", "q", "r", "s", "InvisibleToUser", "HideFromAccessibility", "Landroidx/compose/ui/autofill/z;", "ContentType", "Landroidx/compose/ui/autofill/x;", "ContentDataType", "Landroidx/compose/ui/autofill/b0;", "FillableData", "", "v", "T", "TraversalIndex", "Landroidx/compose/ui/semantics/p;", "w", "HorizontalScrollAxisRange", "x", "U", "VerticalScrollAxisRange", "IsPopup", "z", "IsDialog", "Landroidx/compose/ui/semantics/n;", "H", "Role", "B", "M", "TestTag", "LinkTestMarker", "Landroidx/compose/ui/text/f;", "D", "N", "Text", "R", "TextSubstitution", "F", "IsShowingTextSubstitution", "InputText", "EditableText", "Landroidx/compose/ui/text/t4;", "Q", "TextSelectionRange", "J", "O", "TextCompositionRange", "Landroidx/compose/ui/text/input/t;", "K", "ImeAction", "Selected", "Lx0/a;", "S", "ToggleableState", "Landroidx/compose/ui/semantics/j;", "InputTextSuggestionState", "Password", "Error", "Lkotlin/Function1;", "", "IndexForKey", "IsEditable", "MaxTextLength", "Landroidx/compose/ui/graphics/j5;", "Shape", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties\n+ 2 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,1714:1\n515#2:1715\n509#2:1716\n509#2:1717\n515#2:1718\n509#2:1719\n509#2:1720\n509#2:1721\n509#2:1722\n509#2:1723\n509#2:1724\n509#2:1725\n509#2:1726\n509#2:1727\n509#2:1728\n509#2:1729\n515#2:1730\n515#2:1731\n515#2:1732\n515#2:1733\n509#2:1734\n509#2:1735\n509#2:1736\n509#2:1737\n509#2:1738\n509#2:1739\n509#2:1740\n509#2:1741\n509#2:1742\n509#2:1743\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties\n*L\n42#1:1715\n50#1:1716\n53#1:1717\n57#1:1718\n67#1:1719\n70#1:1720\n73#1:1721\n76#1:1722\n79#1:1723\n82#1:1724\n85#1:1725\n88#1:1726\n94#1:1727\n162#1:1728\n165#1:1729\n169#1:1730\n181#1:1731\n200#1:1732\n227#1:1733\n241#1:1734\n244#1:1735\n247#1:1736\n250#1:1737\n253#1:1738\n256#1:1739\n259#1:1740\n263#1:1741\n266#1:1742\n269#1:1743\n*E\n"})
public final class f0 {

    @qd.l
    private static final j0<androidx.compose.ui.text.f> E;

    @qd.l
    private static final j0<Boolean> F;

    @qd.l
    private static final j0<Function1<Object, Integer>> Q;

    @qd.l
    private static final j0<Boolean> R;

    @qd.l
    private static final j0<Integer> S;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final j0<String> f35915e;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final j0<Boolean> f35925o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final j0<Boolean> f35926p;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final j0<Unit> f35935y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f0 f35911a = new f0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final j0<String> f35913c = new j0<>("StateDescription", true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.m> f35914d = new j0<>("ProgressBarRangeInfo", true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final j0<Unit> f35916f = new j0<>("SelectableGroup", true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.d> f35917g = new j0<>("CollectionInfo", true);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.e> f35918h = new j0<>("CollectionItemInfo", true);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final j0<Unit> f35919i = new j0<>("Heading", true);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final j0<Unit> f35920j = new j0<>("TextEntryKey", true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final j0<Unit> f35921k = new j0<>("Disabled", true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.k> f35922l = new j0<>("LiveRegion", true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final j0<Boolean> f35923m = new j0<>("Focused", true);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final j0<Boolean> f35924n = new j0<>("IsContainer", true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final j0<Unit> f35927q = new j0<>("InvisibleToUser", f.f35942b);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final j0<Unit> f35928r = new j0<>("HideFromAccessibility", e.f35941b);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.autofill.z> f35929s = new j0<>("ContentType", c.f35939b);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.autofill.x> f35930t = new j0<>("ContentDataType", a.f35937b);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.autofill.b0> f35931u = new j0<>("FillableData", d.f35940b);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final j0<Float> f35932v = new j0<>("TraversalIndex", o.f35951b);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final j0<p> f35933w = new j0<>("HorizontalScrollAxisRange", true);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final j0<p> f35934x = new j0<>("VerticalScrollAxisRange", true);

    @qd.l
    private static final j0<androidx.compose.ui.text.f> G = new j0<>("InputText", true);

    @qd.l
    private static final j0<androidx.compose.ui.text.f> H = new j0<>("EditableText", true);

    @qd.l
    private static final j0<t4> I = new j0<>("TextSelectionRange", true);

    @qd.l
    private static final j0<t4> J = new j0<>("TextCompositionRange", true);

    @qd.l
    private static final j0<androidx.compose.ui.text.input.t> K = new j0<>("ImeAction", true);

    @qd.l
    private static final j0<Boolean> L = new j0<>("Selected", true);

    @qd.l
    private static final j0<x0.a> M = new j0<>("ToggleableState", true);

    @qd.l
    private static final j0<androidx.compose.ui.semantics.j> N = new j0<>("InputTextSuggestionState", true);

    @qd.l
    private static final j0<Unit> O = new j0<>("Password", true);

    @qd.l
    private static final j0<String> P = new j0<>("Error", true);
    public static final int U = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final j0<List<String>> f35912b = new j0<>("ContentDescription", true, b.f35938b, null, 8, null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final j0<Unit> f35936z = new j0<>("IsDialog", true, g.f35943b, null, 8, null);

    @qd.l
    private static final j0<androidx.compose.ui.semantics.n> A = new j0<>("Role", true, k.f35947b, null, 8, null);

    @qd.l
    private static final j0<String> B = new j0<>("TestTag", false, m.f35949b, null, 8, null);

    @qd.l
    private static final j0<Unit> C = new j0<>("LinkTestMarker", false, i.f35945b, null, 8, null);

    @qd.l
    private static final j0<List<androidx.compose.ui.text.f>> D = new j0<>("Text", true, n.f35950b, null, 8, null);

    @qd.l
    private static final j0<j5> T = new j0<>("Shape", false, l.f35948b, null, 8, null);

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/autofill/x;", "parentValue", "<unused var>", "d", "(Landroidx/compose/ui/autofill/x;Landroidx/compose/ui/autofill/x;)Landroidx/compose/ui/autofill/x;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<androidx.compose.ui.autofill.x, androidx.compose.ui.autofill.x, androidx.compose.ui.autofill.x> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35937b = new a(2);

        a() {
            super(2);
        }

        public final androidx.compose.ui.autofill.x d(androidx.compose.ui.autofill.x xVar, androidx.compose.ui.autofill.x xVar2) {
            return xVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public androidx.compose.ui.autofill.x invoke(androidx.compose.ui.autofill.x xVar, androidx.compose.ui.autofill.x xVar2) {
            return xVar;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "parentValue", "childValue", "d", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties$ContentDescription$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1714:1\n1#2:1715\n*E\n"})
    static final class b extends Lambda implements Function2<List<? extends String>, List<? extends String>, List<? extends String>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35938b = new b(2);

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(List<String> list, List<String> list2) {
            if (list == null) {
                return list2;
            }
            List<String> listD6 = CollectionsKt.d6(list);
            ((ArrayList) listD6).addAll(list2);
            return listD6;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/autofill/z;", "parentValue", "<unused var>", "d", "(Landroidx/compose/ui/autofill/z;Landroidx/compose/ui/autofill/z;)Landroidx/compose/ui/autofill/z;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function2<androidx.compose.ui.autofill.z, androidx.compose.ui.autofill.z, androidx.compose.ui.autofill.z> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f35939b = new c(2);

        c() {
            super(2);
        }

        public final androidx.compose.ui.autofill.z d(androidx.compose.ui.autofill.z zVar, androidx.compose.ui.autofill.z zVar2) {
            return zVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public androidx.compose.ui.autofill.z invoke(androidx.compose.ui.autofill.z zVar, androidx.compose.ui.autofill.z zVar2) {
            return zVar;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/autofill/b0;", "parentValue", "<unused var>", "d", "(Landroidx/compose/ui/autofill/b0;Landroidx/compose/ui/autofill/b0;)Landroidx/compose/ui/autofill/b0;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function2<androidx.compose.ui.autofill.b0, androidx.compose.ui.autofill.b0, androidx.compose.ui.autofill.b0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f35940b = new d(2);

        d() {
            super(2);
        }

        public final androidx.compose.ui.autofill.b0 d(androidx.compose.ui.autofill.b0 b0Var, androidx.compose.ui.autofill.b0 b0Var2) {
            return b0Var;
        }

        @Override // kotlin.jvm.functions.Function2
        public androidx.compose.ui.autofill.b0 invoke(androidx.compose.ui.autofill.b0 b0Var, androidx.compose.ui.autofill.b0 b0Var2) {
            return b0Var;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "d", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f35941b = new e(2);

        e() {
            super(2);
        }

        public final Unit d(Unit unit, Unit unit2) {
            return unit;
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "d", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f35942b = new f(2);

        f() {
            super(2);
        }

        public final Unit d(Unit unit, Unit unit2) {
            return unit;
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "<unused var>", "d", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f35943b = new g(2);

        g() {
            super(2);
        }

        public final Unit d(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Unit unit, Unit unit2) {
            d(unit, unit2);
            throw null;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "<unused var>", "d", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final h f35944b = new h(2);

        h() {
            super(2);
        }

        public final Unit d(Unit unit, Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Unit unit, Unit unit2) {
            d(unit, unit2);
            throw null;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "d", "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function2<Unit, Unit, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i f35945b = new i(2);

        i() {
            super(2);
        }

        public final Unit d(Unit unit, Unit unit2) {
            return unit;
        }

        @Override // kotlin.jvm.functions.Function2
        public Unit invoke(Unit unit, Unit unit2) {
            return unit;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "<unused var>", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final j f35946b = new j(2);

        j() {
            super(2);
        }

        public final String d(String str, String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ String invoke(String str, String str2) {
            d(str, str2);
            throw null;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/semantics/n;", "parentValue", "<unused var>", "d", "(Landroidx/compose/ui/semantics/n;I)Landroidx/compose/ui/semantics/n;"}, k = 3, mv = {2, 1, 0})
    static final class k extends Lambda implements Function2<androidx.compose.ui.semantics.n, androidx.compose.ui.semantics.n, androidx.compose.ui.semantics.n> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final k f35947b = new k(2);

        k() {
            super(2);
        }

        public final androidx.compose.ui.semantics.n d(androidx.compose.ui.semantics.n nVar, int i10) {
            return nVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public androidx.compose.ui.semantics.n invoke(androidx.compose.ui.semantics.n nVar, androidx.compose.ui.semantics.n nVar2) {
            androidx.compose.ui.semantics.n nVar3 = nVar;
            nVar2.p();
            return nVar3;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/j5;", "parentValue", "<unused var>", "d", "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/graphics/j5;"}, k = 3, mv = {2, 1, 0})
    static final class l extends Lambda implements Function2<j5, j5, j5> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f35948b = new l(2);

        l() {
            super(2);
        }

        public final j5 d(j5 j5Var, j5 j5Var2) {
            return j5Var;
        }

        @Override // kotlin.jvm.functions.Function2
        public j5 invoke(j5 j5Var, j5 j5Var2) {
            return j5Var;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
    static final class m extends Lambda implements Function2<String, String, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f35949b = new m(2);

        m() {
            super(2);
        }

        public final String d(String str, String str2) {
            return str;
        }

        @Override // kotlin.jvm.functions.Function2
        public String invoke(String str, String str2) {
            return str;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/text/f;", "parentValue", "childValue", "d", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsProperties$Text$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1714:1\n1#2:1715\n*E\n"})
    static final class n extends Lambda implements Function2<List<? extends androidx.compose.ui.text.f>, List<? extends androidx.compose.ui.text.f>, List<? extends androidx.compose.ui.text.f>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n f35950b = new n(2);

        n() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<androidx.compose.ui.text.f> invoke(List<androidx.compose.ui.text.f> list, List<androidx.compose.ui.text.f> list2) {
            if (list == null) {
                return list2;
            }
            List<androidx.compose.ui.text.f> listD6 = CollectionsKt.d6(list);
            ((ArrayList) listD6).addAll(list2);
            return listD6;
        }
    }

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "parentValue", "<unused var>", "d", "(Ljava/lang/Float;F)Ljava/lang/Float;"}, k = 3, mv = {2, 1, 0})
    static final class o extends Lambda implements Function2<Float, Float, Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final o f35951b = new o(2);

        o() {
            super(2);
        }

        public final Float d(Float f10, float f11) {
            return f10;
        }

        @Override // kotlin.jvm.functions.Function2
        public Float invoke(Float f10, Float f11) {
            Float f12 = f10;
            f11.floatValue();
            return f12;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i10 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z10 = true;
        f35915e = new j0<>("PaneTitle", z10, j.f35946b, 0 == true ? 1 : 0, i10, defaultConstructorMarker);
        int i11 = 2;
        f35925o = new j0<>("IsTraversalGroup", (Function2) null, i11, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        f35926p = new j0<>("IsSensitiveData", (Function2) (0 == true ? 1 : 0), i11, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        f35935y = new j0<>("IsPopup", z10, h.f35944b, 0 == true ? 1 : 0, i10, defaultConstructorMarker);
        int i12 = 2;
        E = new j0<>("TextSubstitution", (Function2) null, i12, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        F = new j0<>("IsShowingTextSubstitution", (Function2) (0 == true ? 1 : 0), i12, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        int i13 = 2;
        Q = new j0<>("IndexForKey", (Function2) (0 == true ? 1 : 0), i13, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        R = new j0<>("IsEditable", (Function2) (0 == true ? 1 : 0), i13, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        S = new j0<>("MaxTextLength", (Function2) (0 == true ? 1 : 0), i13, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    private f0() {
    }

    @Deprecated(message = "Use `hideFromAccessibility` instead.", replaceWith = @ReplaceWith(expression = "HideFromAccessibility", imports = {}))
    public static /* synthetic */ void s() {
    }

    @Deprecated(message = "Use `isTraversalGroup` instead.", replaceWith = @ReplaceWith(expression = "IsTraversalGroup", imports = {}))
    public static /* synthetic */ void u() {
    }

    @qd.l
    public final j0<Boolean> A() {
        return f35925o;
    }

    @qd.l
    public final j0<Unit> B() {
        return C;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.k> C() {
        return f35922l;
    }

    @qd.l
    public final j0<Integer> D() {
        return S;
    }

    @qd.l
    public final j0<String> E() {
        return f35915e;
    }

    @qd.l
    public final j0<Unit> F() {
        return O;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.m> G() {
        return f35914d;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.n> H() {
        return A;
    }

    @qd.l
    public final j0<Unit> I() {
        return f35916f;
    }

    @qd.l
    public final j0<Boolean> J() {
        return L;
    }

    @qd.l
    public final j0<j5> K() {
        return T;
    }

    @qd.l
    public final j0<String> L() {
        return f35913c;
    }

    @qd.l
    public final j0<String> M() {
        return B;
    }

    @qd.l
    public final j0<List<androidx.compose.ui.text.f>> N() {
        return D;
    }

    @qd.l
    public final j0<t4> O() {
        return J;
    }

    @qd.l
    public final j0<Unit> P() {
        return f35920j;
    }

    @qd.l
    public final j0<t4> Q() {
        return I;
    }

    @qd.l
    public final j0<androidx.compose.ui.text.f> R() {
        return E;
    }

    @qd.l
    public final j0<x0.a> S() {
        return M;
    }

    @qd.l
    public final j0<Float> T() {
        return f35932v;
    }

    @qd.l
    public final j0<p> U() {
        return f35934x;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.d> a() {
        return f35917g;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.e> b() {
        return f35918h;
    }

    @qd.l
    public final j0<androidx.compose.ui.autofill.x> c() {
        return f35930t;
    }

    @qd.l
    public final j0<List<String>> d() {
        return f35912b;
    }

    @qd.l
    public final j0<androidx.compose.ui.autofill.z> e() {
        return f35929s;
    }

    @qd.l
    public final j0<Unit> f() {
        return f35921k;
    }

    @qd.l
    public final j0<androidx.compose.ui.text.f> g() {
        return H;
    }

    @qd.l
    public final j0<String> h() {
        return P;
    }

    @qd.l
    public final j0<androidx.compose.ui.autofill.b0> i() {
        return f35931u;
    }

    @qd.l
    public final j0<Boolean> j() {
        return f35923m;
    }

    @qd.l
    public final j0<Unit> k() {
        return f35919i;
    }

    @qd.l
    public final j0<Unit> l() {
        return f35928r;
    }

    @qd.l
    public final j0<p> m() {
        return f35933w;
    }

    @qd.l
    public final j0<androidx.compose.ui.text.input.t> n() {
        return K;
    }

    @qd.l
    public final j0<Function1<Object, Integer>> o() {
        return Q;
    }

    @qd.l
    public final j0<androidx.compose.ui.text.f> p() {
        return G;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.j> q() {
        return N;
    }

    @qd.l
    public final j0<Unit> r() {
        return f35927q;
    }

    @qd.l
    public final j0<Boolean> t() {
        return f35924n;
    }

    @qd.l
    public final j0<Unit> v() {
        return f35936z;
    }

    @qd.l
    public final j0<Boolean> w() {
        return R;
    }

    @qd.l
    public final j0<Unit> x() {
        return f35935y;
    }

    @qd.l
    public final j0<Boolean> y() {
        return f35926p;
    }

    @qd.l
    public final j0<Boolean> z() {
        return F;
    }
}