package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.semantics.h0;
import androidx.compose.ui.text.m4;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R5\u0010\u000e\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR)\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR)\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rRS\u0010\u001d\u001a>\u0012:\u00128\u00124\u00122\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u00160\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001b\u0010\rRH\u0010#\u001a3\u0012/\u0012-\b\u0001\u0012\u0013\u0012\u00110\u001e¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0 \u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00160\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u000b\u001a\u0004\b\"\u0010\rR/\u0010'\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b&\u0010\rR8\u0010,\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010\u000b\u0012\u0004\b+\u0010\u0003\u001a\u0004\b*\u0010\rR/\u0010/\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b.\u0010\rR>\u00103\u001a)\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u000b\u001a\u0004\b2\u0010\rR;\u00106\u001a&\u0012\"\u0012 \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t040\u00050\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b5\u0010\rR/\u00108\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u000b\u001a\u0004\b7\u0010\rR/\u0010:\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b9\u0010\rR/\u0010<\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u000b\u001a\u0004\b;\u0010\rR)\u0010?\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u000b\u001a\u0004\b>\u0010\rR/\u0010@\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b1\u0010\rR)\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u000b\u001a\u0004\b=\u0010\rR2\u0010F\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bC\u0010\u000b\u0012\u0004\bE\u0010\u0003\u001a\u0004\bD\u0010\rR)\u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u000b\u001a\u0004\b\u0010\u0010\rR)\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u000b\u001a\u0004\b\u001c\u0010\rR)\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u000b\u001a\u0004\bK\u0010\rR)\u0010M\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u000b\u001a\u0004\b%\u0010\rR)\u0010N\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\u000b\u001a\u0004\b\n\u0010\rR)\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b!\u0010\rR)\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001a\u0010\rR#\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0Q0\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u000b\u001a\u0004\b\u0013\u0010\rR)\u0010T\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\bI\u0010\rR)\u0010U\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u000b\u001a\u0004\bC\u0010\rR)\u0010V\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u000b\u001a\u0004\bA\u0010\rR)\u0010W\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u000b\u001a\u0004\bG\u0010\rR5\u0010X\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0007\u0012\u0004\u0012\u00020\t0\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u000b\u001a\u0004\b)\u0010\r¨\u0006Y"}, d2 = {"Landroidx/compose/ui/semantics/r;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/j0;", "Landroidx/compose/ui/semantics/a;", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/m4;", "", "b", "Landroidx/compose/ui/semantics/j0;", "i", "()Landroidx/compose/ui/semantics/j0;", "GetTextLayoutResult", "Lkotlin/Function0;", "c", "m", "OnClick", "d", "p", "OnLongClick", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "x", "y", "e", "ScrollBy", "Lo0/g;", "offset", "Lkotlin/coroutines/Continuation;", "f", "z", "ScrollByOffset", "", "g", "A", "ScrollToIndex", "Landroidx/compose/ui/text/f;", "h", "k", "l", "OnAutofillText", "Landroidx/compose/ui/autofill/b0;", "n", "OnFillData", "progress", "j", "B", "SetProgress", "Lkotlin/Function3;", "C", "SetSelection", "D", "SetText", "E", "SetTextSubstitution", "F", "ShowTextSubstitution", "o", "a", "ClearTextSubstitution", "InsertTextAtCursor", "q", "OnImeAction", "r", "v", "w", "PerformImeAction", "s", "CopyText", "t", "CutText", "u", "PasteText", "Expand", "Collapse", "Dismiss", "RequestFocus", "", "Landroidx/compose/ui/semantics/g;", "CustomActions", "PageUp", "PageLeft", "PageDown", "PageRight", "GetScrollViewportLength", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsActions\n+ 2 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsPropertiesKt\n*L\n1#1,1714:1\n554#2:1715\n553#2:1716\n515#2:1717\n561#2:1718\n554#2:1719\n553#2:1720\n515#2:1721\n561#2:1722\n554#2:1723\n553#2:1724\n515#2:1725\n561#2:1726\n554#2:1727\n553#2:1728\n515#2:1729\n561#2:1730\n554#2:1731\n553#2:1732\n515#2:1733\n561#2:1734\n554#2:1735\n553#2:1736\n515#2:1737\n561#2:1738\n554#2:1739\n553#2:1740\n515#2:1741\n561#2:1742\n554#2:1743\n553#2:1744\n515#2:1745\n561#2:1746\n554#2:1747\n553#2:1748\n515#2:1749\n561#2:1750\n554#2:1751\n553#2:1752\n515#2:1753\n561#2:1754\n554#2:1755\n553#2:1756\n515#2:1757\n561#2:1758\n554#2:1759\n553#2:1760\n515#2:1761\n561#2:1762\n554#2:1763\n553#2:1764\n515#2:1765\n561#2:1766\n554#2:1767\n553#2:1768\n515#2:1769\n561#2:1770\n554#2:1771\n553#2:1772\n515#2:1773\n561#2:1774\n554#2:1775\n553#2:1776\n515#2:1777\n561#2:1778\n554#2:1779\n553#2:1780\n515#2:1781\n561#2:1782\n554#2:1783\n553#2:1784\n515#2:1785\n561#2:1786\n554#2:1787\n553#2:1788\n515#2:1789\n561#2:1790\n554#2:1791\n553#2:1792\n515#2:1793\n561#2:1794\n554#2:1795\n553#2:1796\n515#2:1797\n561#2:1798\n554#2:1799\n553#2:1800\n515#2:1801\n561#2:1802\n554#2:1803\n553#2:1804\n515#2:1805\n561#2:1806\n515#2:1807\n554#2:1808\n553#2:1809\n515#2:1810\n561#2:1811\n554#2:1812\n553#2:1813\n515#2:1814\n561#2:1815\n554#2:1816\n553#2:1817\n515#2:1818\n561#2:1819\n554#2:1820\n553#2:1821\n515#2:1822\n561#2:1823\n554#2:1824\n553#2:1825\n515#2:1826\n561#2:1827\n*S KotlinDebug\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/SemanticsActions\n*L\n303#1:1715\n303#1:1716\n303#1:1717\n303#1:1718\n306#1:1719\n306#1:1720\n306#1:1721\n306#1:1722\n309#1:1723\n309#1:1724\n309#1:1725\n309#1:1726\n312#1:1727\n312#1:1728\n312#1:1729\n312#1:1730\n318#1:1731\n318#1:1732\n318#1:1733\n318#1:1734\n327#1:1735\n327#1:1736\n327#1:1737\n327#1:1738\n330#1:1739\n330#1:1740\n330#1:1741\n330#1:1742\n333#1:1743\n333#1:1744\n333#1:1745\n333#1:1746\n336#1:1747\n336#1:1748\n336#1:1749\n336#1:1750\n339#1:1751\n339#1:1752\n339#1:1753\n339#1:1754\n342#1:1755\n342#1:1756\n342#1:1757\n342#1:1758\n345#1:1759\n345#1:1760\n345#1:1761\n345#1:1762\n348#1:1763\n348#1:1764\n348#1:1765\n348#1:1766\n351#1:1767\n351#1:1768\n351#1:1769\n351#1:1770\n354#1:1771\n354#1:1772\n354#1:1773\n354#1:1774\n367#1:1775\n367#1:1776\n367#1:1777\n367#1:1778\n370#1:1779\n370#1:1780\n370#1:1781\n370#1:1782\n373#1:1783\n373#1:1784\n373#1:1785\n373#1:1786\n376#1:1787\n376#1:1788\n376#1:1789\n376#1:1790\n379#1:1791\n379#1:1792\n379#1:1793\n379#1:1794\n382#1:1795\n382#1:1796\n382#1:1797\n382#1:1798\n385#1:1799\n385#1:1800\n385#1:1801\n385#1:1802\n388#1:1803\n388#1:1804\n388#1:1805\n388#1:1806\n392#1:1807\n398#1:1808\n398#1:1809\n398#1:1810\n398#1:1811\n401#1:1812\n401#1:1813\n401#1:1814\n401#1:1815\n404#1:1816\n404#1:1817\n404#1:1818\n404#1:1819\n407#1:1820\n407#1:1821\n407#1:1822\n407#1:1823\n411#1:1824\n411#1:1825\n411#1:1826\n411#1:1827\n*E\n"})
public final class r {

    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> A;

    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> B;

    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> C;

    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> D;

    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<List<Float>, Boolean>>> E;
    public static final int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final r f36017a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<List<m4>, Boolean>>> f36018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function2<Float, Float, Boolean>>> f36021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final j0<Function2<o0.g, Continuation<? super o0.g>, Object>> f36022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<Integer, Boolean>>> f36023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.text.f, Boolean>>> f36024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.autofill.b0, Boolean>>> f36025i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<Float, Boolean>>> f36026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function3<Integer, Integer, Boolean, Boolean>>> f36027k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.text.f, Boolean>>> f36028l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.text.f, Boolean>>> f36029m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<Boolean, Boolean>>> f36030n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36031o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.text.f, Boolean>>> f36032p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36033q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36034r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36035s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36036t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36037u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36038v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36039w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36040x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private static final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f36041y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final j0<List<g>> f36042z;

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/compose/ui/semantics/g;", "parentValue", "childValue", "d", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<List<? extends g>, List<? extends g>, List<? extends g>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f36043b = new a(2);

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<g> invoke(List<g> list, List<g> list2) {
            if (list == null) {
                list = EmptyList.f107855a;
            }
            return CollectionsKt.I4(list, list2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        h0.a aVar = h0.a.f35964b;
        int i10 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z10 = true;
        String str = null;
        f36018b = new j0<>("GetTextLayoutResult", z10, aVar, str, i10, defaultConstructorMarker);
        f36019c = new j0<>("OnClick", z10, aVar, str, i10, defaultConstructorMarker);
        f36020d = new j0<>("OnLongClick", z10, aVar, str, i10, defaultConstructorMarker);
        f36021e = new j0<>("ScrollBy", z10, aVar, str, i10, defaultConstructorMarker);
        f36022f = new j0<>("ScrollByOffset", (Function2) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        boolean z11 = true;
        f36023g = new j0<>("ScrollToIndex", z11, aVar, str, i10, defaultConstructorMarker);
        f36024h = new j0<>("OnAutofillText", z11, aVar, str, i10, defaultConstructorMarker);
        f36025i = new j0<>("OnFillData", z11, aVar, str, i10, defaultConstructorMarker);
        f36026j = new j0<>("SetProgress", z11, aVar, str, i10, defaultConstructorMarker);
        f36027k = new j0<>("SetSelection", z11, aVar, str, i10, defaultConstructorMarker);
        f36028l = new j0<>("SetText", z11, aVar, str, i10, defaultConstructorMarker);
        f36029m = new j0<>("SetTextSubstitution", z11, aVar, str, i10, defaultConstructorMarker);
        f36030n = new j0<>("ShowTextSubstitution", z11, aVar, str, i10, defaultConstructorMarker);
        f36031o = new j0<>("ClearTextSubstitution", z11, aVar, str, i10, defaultConstructorMarker);
        f36032p = new j0<>("InsertTextAtCursor", z11, aVar, str, i10, defaultConstructorMarker);
        f36033q = new j0<>("PerformImeAction", z11, aVar, str, i10, defaultConstructorMarker);
        f36034r = new j0<>("PerformImeAction", z11, aVar, str, i10, defaultConstructorMarker);
        f36035s = new j0<>("CopyText", z11, aVar, str, i10, defaultConstructorMarker);
        f36036t = new j0<>("CutText", z11, aVar, str, i10, defaultConstructorMarker);
        f36037u = new j0<>("PasteText", z11, aVar, str, i10, defaultConstructorMarker);
        f36038v = new j0<>("Expand", z11, aVar, str, i10, defaultConstructorMarker);
        f36039w = new j0<>("Collapse", z11, aVar, str, i10, defaultConstructorMarker);
        f36040x = new j0<>("Dismiss", z11, aVar, str, i10, defaultConstructorMarker);
        f36041y = new j0<>("RequestFocus", z11, aVar, str, i10, defaultConstructorMarker);
        f36042z = new j0<>("CustomActions", true, a.f36043b, null, 8, null);
        int i11 = 8;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        String str2 = null;
        A = new j0<>("PageUp", z11, aVar, str2, i11, defaultConstructorMarker2);
        B = new j0<>("PageLeft", z11, aVar, str2, i11, defaultConstructorMarker2);
        C = new j0<>("PageDown", z11, aVar, str2, i11, defaultConstructorMarker2);
        D = new j0<>("PageRight", z11, aVar, str2, i11, defaultConstructorMarker2);
        E = new j0<>("GetScrollViewportLength", z11, aVar, str2, i11, defaultConstructorMarker2);
        F = 8;
    }

    private r() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use `SemanticsActions.OnFillData` instead.", replaceWith = @ReplaceWith(expression = "OnFillData", imports = {"androidx.compose.ui.semantics.SemanticsActions.OnFillData"}))
    public static /* synthetic */ void l() {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "Use `SemanticsActions.OnImeAction` instead.", replaceWith = @ReplaceWith(expression = "OnImeAction", imports = {"androidx.compose.ui.semantics.SemanticsActions.OnImeAction"}))
    public static /* synthetic */ void w() {
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<Integer, Boolean>>> A() {
        return f36023g;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<Float, Boolean>>> B() {
        return f36026j;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function3<Integer, Integer, Boolean, Boolean>>> C() {
        return f36027k;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.text.f, Boolean>>> D() {
        return f36028l;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.text.f, Boolean>>> E() {
        return f36029m;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<Boolean, Boolean>>> F() {
        return f36030n;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> a() {
        return f36031o;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> b() {
        return f36039w;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> c() {
        return f36035s;
    }

    @qd.l
    public final j0<List<g>> d() {
        return f36042z;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> e() {
        return f36036t;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> f() {
        return f36040x;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> g() {
        return f36038v;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<List<Float>, Boolean>>> h() {
        return E;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<List<m4>, Boolean>>> i() {
        return f36018b;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.text.f, Boolean>>> j() {
        return f36032p;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.text.f, Boolean>>> k() {
        return f36024h;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> m() {
        return f36019c;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function1<androidx.compose.ui.autofill.b0, Boolean>>> n() {
        return f36025i;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> o() {
        return f36033q;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> p() {
        return f36020d;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> q() {
        return C;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> r() {
        return B;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> s() {
        return D;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> t() {
        return A;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> u() {
        return f36037u;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> v() {
        return f36034r;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function0<Boolean>>> x() {
        return f36041y;
    }

    @qd.l
    public final j0<androidx.compose.ui.semantics.a<Function2<Float, Float, Boolean>>> y() {
        return f36021e;
    }

    @qd.l
    public final j0<Function2<o0.g, Continuation<? super o0.g>, Object>> z() {
        return f36022f;
    }
}