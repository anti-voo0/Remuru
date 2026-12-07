package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Typography.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b%\b\u0007\u0018\u00002\u00020\u0001Bµ\u0002\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0002\u0012\b\b\u0002\u0010 \u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"B\u009f\u0001\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b!\u0010#J»\u0002\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u0002H\u0000¢\u0006\u0004\b$\u0010%J£\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u00104R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u00102\u001a\u0004\b7\u00104R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00102\u001a\u0004\b9\u00104R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u00102\u001a\u0004\b;\u00104R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u00102\u001a\u0004\b=\u00104R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u00102\u001a\u0004\b?\u00104R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u00102\u001a\u0004\bA\u00104R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u00102\u001a\u0004\bC\u00104R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u00102\u001a\u0004\b:\u00104R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b>\u00104R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bB\u00104R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\bF\u00104R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u00102\u001a\u0004\bH\u00104R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\bI\u00104R\u001a\u0010\u0012\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u00102\u001a\u0004\bE\u00104R\u001a\u0010\u0013\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\bG\u00104R\u001a\u0010\u0014\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u00102\u001a\u0004\bJ\u00104R\u001a\u0010\u0015\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u00102\u001a\u0004\bK\u00104R\u001a\u0010\u0016\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u00102\u001a\u0004\bL\u00104R\u001a\u0010\u0017\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\bM\u00104R\u001a\u0010\u0018\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bM\u00102\u001a\u0004\bN\u00104R\u001a\u0010\u0019\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u00102\u001a\u0004\bO\u00104R\u001a\u0010\u001a\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u00102\u001a\u0004\bQ\u00104R\u001a\u0010\u001b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u00102\u001a\u0004\b<\u00104R\u001a\u0010\u001c\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u00102\u001a\u0004\b@\u00104R\u001a\u0010\u001d\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u00102\u001a\u0004\bD\u00104R\u001a\u0010\u001e\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u00102\u001a\u0004\bP\u00104R\u001a\u0010\u001f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\bR\u00104R\u001a\u0010 \u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bN\u00102\u001a\u0004\bS\u00104¨\u0006T"}, d2 = {"Landroidx/compose/material3/ka0;", "", "Landroidx/compose/ui/text/v4;", "displayLarge", "displayMedium", "displaySmall", "headlineLarge", "headlineMedium", "headlineSmall", "titleLarge", "titleMedium", "titleSmall", "bodyLarge", "bodyMedium", "bodySmall", "labelLarge", "labelMedium", "labelSmall", "displayLargeEmphasized", "displayMediumEmphasized", "displaySmallEmphasized", "headlineLargeEmphasized", "headlineMediumEmphasized", "headlineSmallEmphasized", "titleLargeEmphasized", "titleMediumEmphasized", "titleSmallEmphasized", "bodyLargeEmphasized", "bodyMediumEmphasized", "bodySmallEmphasized", "labelLargeEmphasized", "labelMediumEmphasized", "labelSmallEmphasized", "<init>", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;)V", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;)V", "c", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;)Landroidx/compose/material3/ka0;", "a", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;)Landroidx/compose/material3/ka0;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/v4;", "k", "()Landroidx/compose/ui/text/v4;", "b", "m", "o", "d", "q", "e", "s", "f", "u", "g", "C", "h", "E", "i", "G", "j", "l", "w", "n", "y", "A", "p", "r", "t", "v", "D", "F", "x", "H", "z", "B", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ka0 {
    public static final int E = 0;

    @qd.l
    private final androidx.compose.ui.text.v4 A;

    @qd.l
    private final androidx.compose.ui.text.v4 B;

    @qd.l
    private final androidx.compose.ui.text.v4 C;

    @qd.l
    private final androidx.compose.ui.text.v4 D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24297m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24298n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24299o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24302r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24303s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24304t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24305u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24306v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24307w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24308x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24309y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f24310z;

    public ka0() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, kotlinx.coroutines.internal.f0.f110419j, null);
    }

    public static ka0 d(ka0 ka0Var, androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.v4 v4Var2, androidx.compose.ui.text.v4 v4Var3, androidx.compose.ui.text.v4 v4Var4, androidx.compose.ui.text.v4 v4Var5, androidx.compose.ui.text.v4 v4Var6, androidx.compose.ui.text.v4 v4Var7, androidx.compose.ui.text.v4 v4Var8, androidx.compose.ui.text.v4 v4Var9, androidx.compose.ui.text.v4 v4Var10, androidx.compose.ui.text.v4 v4Var11, androidx.compose.ui.text.v4 v4Var12, androidx.compose.ui.text.v4 v4Var13, androidx.compose.ui.text.v4 v4Var14, androidx.compose.ui.text.v4 v4Var15, androidx.compose.ui.text.v4 v4Var16, androidx.compose.ui.text.v4 v4Var17, androidx.compose.ui.text.v4 v4Var18, androidx.compose.ui.text.v4 v4Var19, androidx.compose.ui.text.v4 v4Var20, androidx.compose.ui.text.v4 v4Var21, androidx.compose.ui.text.v4 v4Var22, androidx.compose.ui.text.v4 v4Var23, androidx.compose.ui.text.v4 v4Var24, androidx.compose.ui.text.v4 v4Var25, androidx.compose.ui.text.v4 v4Var26, androidx.compose.ui.text.v4 v4Var27, androidx.compose.ui.text.v4 v4Var28, androidx.compose.ui.text.v4 v4Var29, androidx.compose.ui.text.v4 v4Var30, int i10, Object obj) {
        androidx.compose.ui.text.v4 v4Var31 = (i10 & 1) != 0 ? ka0Var.f24285a : v4Var;
        androidx.compose.ui.text.v4 v4Var32 = (i10 & 2) != 0 ? ka0Var.f24286b : v4Var2;
        androidx.compose.ui.text.v4 v4Var33 = (i10 & 4) != 0 ? ka0Var.f24287c : v4Var3;
        androidx.compose.ui.text.v4 v4Var34 = (i10 & 8) != 0 ? ka0Var.f24288d : v4Var4;
        androidx.compose.ui.text.v4 v4Var35 = (i10 & 16) != 0 ? ka0Var.f24289e : v4Var5;
        androidx.compose.ui.text.v4 v4Var36 = (i10 & 32) != 0 ? ka0Var.f24290f : v4Var6;
        androidx.compose.ui.text.v4 v4Var37 = (i10 & 64) != 0 ? ka0Var.f24291g : v4Var7;
        androidx.compose.ui.text.v4 v4Var38 = (i10 & 128) != 0 ? ka0Var.f24292h : v4Var8;
        androidx.compose.ui.text.v4 v4Var39 = (i10 & 256) != 0 ? ka0Var.f24293i : v4Var9;
        androidx.compose.ui.text.v4 v4Var40 = (i10 & 512) != 0 ? ka0Var.f24294j : v4Var10;
        androidx.compose.ui.text.v4 v4Var41 = (i10 & 1024) != 0 ? ka0Var.f24295k : v4Var11;
        androidx.compose.ui.text.v4 v4Var42 = (i10 & 2048) != 0 ? ka0Var.f24296l : v4Var12;
        androidx.compose.ui.text.v4 v4Var43 = (i10 & 4096) != 0 ? ka0Var.f24297m : v4Var13;
        androidx.compose.ui.text.v4 v4Var44 = (i10 & 8192) != 0 ? ka0Var.f24298n : v4Var14;
        androidx.compose.ui.text.v4 v4Var45 = v4Var31;
        androidx.compose.ui.text.v4 v4Var46 = (i10 & 16384) != 0 ? ka0Var.f24299o : v4Var15;
        androidx.compose.ui.text.v4 v4Var47 = (i10 & 32768) != 0 ? ka0Var.f24300p : v4Var16;
        androidx.compose.ui.text.v4 v4Var48 = (i10 & 65536) != 0 ? ka0Var.f24301q : v4Var17;
        androidx.compose.ui.text.v4 v4Var49 = (i10 & 131072) != 0 ? ka0Var.f24302r : v4Var18;
        androidx.compose.ui.text.v4 v4Var50 = (i10 & 262144) != 0 ? ka0Var.f24303s : v4Var19;
        androidx.compose.ui.text.v4 v4Var51 = (i10 & 524288) != 0 ? ka0Var.f24304t : v4Var20;
        androidx.compose.ui.text.v4 v4Var52 = (i10 & 1048576) != 0 ? ka0Var.f24305u : v4Var21;
        androidx.compose.ui.text.v4 v4Var53 = (i10 & 2097152) != 0 ? ka0Var.f24306v : v4Var22;
        androidx.compose.ui.text.v4 v4Var54 = (i10 & 4194304) != 0 ? ka0Var.f24307w : v4Var23;
        androidx.compose.ui.text.v4 v4Var55 = (i10 & 8388608) != 0 ? ka0Var.f24308x : v4Var24;
        androidx.compose.ui.text.v4 v4Var56 = (i10 & 16777216) != 0 ? ka0Var.f24309y : v4Var25;
        androidx.compose.ui.text.v4 v4Var57 = (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? ka0Var.f24310z : v4Var26;
        androidx.compose.ui.text.v4 v4Var58 = (i10 & 67108864) != 0 ? ka0Var.A : v4Var27;
        androidx.compose.ui.text.v4 v4Var59 = (i10 & 134217728) != 0 ? ka0Var.B : v4Var28;
        androidx.compose.ui.text.v4 v4Var60 = (i10 & 268435456) != 0 ? ka0Var.C : v4Var29;
        androidx.compose.ui.text.v4 v4Var61 = (i10 & 536870912) != 0 ? ka0Var.D : v4Var30;
        ka0Var.getClass();
        return new ka0(v4Var45, v4Var32, v4Var33, v4Var34, v4Var35, v4Var36, v4Var37, v4Var38, v4Var39, v4Var40, v4Var41, v4Var42, v4Var43, v4Var44, v4Var46, v4Var47, v4Var48, v4Var49, v4Var50, v4Var51, v4Var52, v4Var53, v4Var54, v4Var55, v4Var56, v4Var57, v4Var58, v4Var59, v4Var60, v4Var61);
    }

    @qd.l
    public final androidx.compose.ui.text.v4 A() {
        return this.f24299o;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 B() {
        return this.D;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 C() {
        return this.f24291g;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 D() {
        return this.f24306v;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 E() {
        return this.f24292h;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 F() {
        return this.f24307w;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 G() {
        return this.f24293i;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 H() {
        return this.f24308x;
    }

    @qd.l
    public final ka0 a(@qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.text.v4 v4Var2, @qd.l androidx.compose.ui.text.v4 v4Var3, @qd.l androidx.compose.ui.text.v4 v4Var4, @qd.l androidx.compose.ui.text.v4 v4Var5, @qd.l androidx.compose.ui.text.v4 v4Var6, @qd.l androidx.compose.ui.text.v4 v4Var7, @qd.l androidx.compose.ui.text.v4 v4Var8, @qd.l androidx.compose.ui.text.v4 v4Var9, @qd.l androidx.compose.ui.text.v4 v4Var10, @qd.l androidx.compose.ui.text.v4 v4Var11, @qd.l androidx.compose.ui.text.v4 v4Var12, @qd.l androidx.compose.ui.text.v4 v4Var13, @qd.l androidx.compose.ui.text.v4 v4Var14, @qd.l androidx.compose.ui.text.v4 v4Var15) {
        return new ka0(v4Var, v4Var2, v4Var3, v4Var4, v4Var5, v4Var6, v4Var7, v4Var8, v4Var9, v4Var10, v4Var11, v4Var12, v4Var13, v4Var14, v4Var15, this.f24300p, this.f24301q, this.f24302r, this.f24303s, this.f24304t, this.f24305u, this.f24306v, this.f24307w, this.f24308x, this.f24309y, this.f24310z, this.A, this.B, this.C, this.D);
    }

    @qd.l
    public final ka0 c(@qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.text.v4 v4Var2, @qd.l androidx.compose.ui.text.v4 v4Var3, @qd.l androidx.compose.ui.text.v4 v4Var4, @qd.l androidx.compose.ui.text.v4 v4Var5, @qd.l androidx.compose.ui.text.v4 v4Var6, @qd.l androidx.compose.ui.text.v4 v4Var7, @qd.l androidx.compose.ui.text.v4 v4Var8, @qd.l androidx.compose.ui.text.v4 v4Var9, @qd.l androidx.compose.ui.text.v4 v4Var10, @qd.l androidx.compose.ui.text.v4 v4Var11, @qd.l androidx.compose.ui.text.v4 v4Var12, @qd.l androidx.compose.ui.text.v4 v4Var13, @qd.l androidx.compose.ui.text.v4 v4Var14, @qd.l androidx.compose.ui.text.v4 v4Var15, @qd.l androidx.compose.ui.text.v4 v4Var16, @qd.l androidx.compose.ui.text.v4 v4Var17, @qd.l androidx.compose.ui.text.v4 v4Var18, @qd.l androidx.compose.ui.text.v4 v4Var19, @qd.l androidx.compose.ui.text.v4 v4Var20, @qd.l androidx.compose.ui.text.v4 v4Var21, @qd.l androidx.compose.ui.text.v4 v4Var22, @qd.l androidx.compose.ui.text.v4 v4Var23, @qd.l androidx.compose.ui.text.v4 v4Var24, @qd.l androidx.compose.ui.text.v4 v4Var25, @qd.l androidx.compose.ui.text.v4 v4Var26, @qd.l androidx.compose.ui.text.v4 v4Var27, @qd.l androidx.compose.ui.text.v4 v4Var28, @qd.l androidx.compose.ui.text.v4 v4Var29, @qd.l androidx.compose.ui.text.v4 v4Var30) {
        return new ka0(v4Var, v4Var2, v4Var3, v4Var4, v4Var5, v4Var6, v4Var7, v4Var8, v4Var9, v4Var10, v4Var11, v4Var12, v4Var13, v4Var14, v4Var15, v4Var16, v4Var17, v4Var18, v4Var19, v4Var20, v4Var21, v4Var22, v4Var23, v4Var24, v4Var25, v4Var26, v4Var27, v4Var28, v4Var29, v4Var30);
    }

    @qd.l
    public final androidx.compose.ui.text.v4 e() {
        return this.f24294j;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ka0)) {
            return false;
        }
        ka0 ka0Var = (ka0) obj;
        return Intrinsics.g(this.f24285a, ka0Var.f24285a) && Intrinsics.g(this.f24286b, ka0Var.f24286b) && Intrinsics.g(this.f24287c, ka0Var.f24287c) && Intrinsics.g(this.f24288d, ka0Var.f24288d) && Intrinsics.g(this.f24289e, ka0Var.f24289e) && Intrinsics.g(this.f24290f, ka0Var.f24290f) && Intrinsics.g(this.f24291g, ka0Var.f24291g) && Intrinsics.g(this.f24292h, ka0Var.f24292h) && Intrinsics.g(this.f24293i, ka0Var.f24293i) && Intrinsics.g(this.f24294j, ka0Var.f24294j) && Intrinsics.g(this.f24295k, ka0Var.f24295k) && Intrinsics.g(this.f24296l, ka0Var.f24296l) && Intrinsics.g(this.f24297m, ka0Var.f24297m) && Intrinsics.g(this.f24298n, ka0Var.f24298n) && Intrinsics.g(this.f24299o, ka0Var.f24299o) && Intrinsics.g(this.f24300p, ka0Var.f24300p) && Intrinsics.g(this.f24301q, ka0Var.f24301q) && Intrinsics.g(this.f24302r, ka0Var.f24302r) && Intrinsics.g(this.f24303s, ka0Var.f24303s) && Intrinsics.g(this.f24304t, ka0Var.f24304t) && Intrinsics.g(this.f24305u, ka0Var.f24305u) && Intrinsics.g(this.f24306v, ka0Var.f24306v) && Intrinsics.g(this.f24307w, ka0Var.f24307w) && Intrinsics.g(this.f24308x, ka0Var.f24308x) && Intrinsics.g(this.f24309y, ka0Var.f24309y) && Intrinsics.g(this.f24310z, ka0Var.f24310z) && Intrinsics.g(this.A, ka0Var.A) && Intrinsics.g(this.B, ka0Var.B) && Intrinsics.g(this.C, ka0Var.C) && Intrinsics.g(this.D, ka0Var.D);
    }

    @qd.l
    public final androidx.compose.ui.text.v4 f() {
        return this.f24309y;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 g() {
        return this.f24295k;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 h() {
        return this.f24310z;
    }

    public int hashCode() {
        return this.D.hashCode() + androidx.compose.foundation.text.input.internal.x6.a(this.C, androidx.compose.foundation.text.input.internal.x6.a(this.B, androidx.compose.foundation.text.input.internal.x6.a(this.A, androidx.compose.foundation.text.input.internal.x6.a(this.f24310z, androidx.compose.foundation.text.input.internal.x6.a(this.f24309y, androidx.compose.foundation.text.input.internal.x6.a(this.f24308x, androidx.compose.foundation.text.input.internal.x6.a(this.f24307w, androidx.compose.foundation.text.input.internal.x6.a(this.f24306v, androidx.compose.foundation.text.input.internal.x6.a(this.f24305u, androidx.compose.foundation.text.input.internal.x6.a(this.f24304t, androidx.compose.foundation.text.input.internal.x6.a(this.f24303s, androidx.compose.foundation.text.input.internal.x6.a(this.f24302r, androidx.compose.foundation.text.input.internal.x6.a(this.f24301q, androidx.compose.foundation.text.input.internal.x6.a(this.f24300p, androidx.compose.foundation.text.input.internal.x6.a(this.f24299o, androidx.compose.foundation.text.input.internal.x6.a(this.f24298n, androidx.compose.foundation.text.input.internal.x6.a(this.f24297m, androidx.compose.foundation.text.input.internal.x6.a(this.f24296l, androidx.compose.foundation.text.input.internal.x6.a(this.f24295k, androidx.compose.foundation.text.input.internal.x6.a(this.f24294j, androidx.compose.foundation.text.input.internal.x6.a(this.f24293i, androidx.compose.foundation.text.input.internal.x6.a(this.f24292h, androidx.compose.foundation.text.input.internal.x6.a(this.f24291g, androidx.compose.foundation.text.input.internal.x6.a(this.f24290f, androidx.compose.foundation.text.input.internal.x6.a(this.f24289e, androidx.compose.foundation.text.input.internal.x6.a(this.f24288d, androidx.compose.foundation.text.input.internal.x6.a(this.f24287c, androidx.compose.foundation.text.input.internal.x6.a(this.f24286b, this.f24285a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @qd.l
    public final androidx.compose.ui.text.v4 i() {
        return this.f24296l;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 j() {
        return this.A;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 k() {
        return this.f24285a;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 l() {
        return this.f24300p;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 m() {
        return this.f24286b;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 n() {
        return this.f24301q;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 o() {
        return this.f24287c;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 p() {
        return this.f24302r;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 q() {
        return this.f24288d;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 r() {
        return this.f24303s;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 s() {
        return this.f24289e;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 t() {
        return this.f24304t;
    }

    @qd.l
    public String toString() {
        return "Typography(displayLarge=" + this.f24285a + ", displayMedium=" + this.f24286b + ",displaySmall=" + this.f24287c + ", headlineLarge=" + this.f24288d + ", headlineMedium=" + this.f24289e + ", headlineSmall=" + this.f24290f + ", titleLarge=" + this.f24291g + ", titleMedium=" + this.f24292h + ", titleSmall=" + this.f24293i + ", bodyLarge=" + this.f24294j + ", bodyMedium=" + this.f24295k + ", bodySmall=" + this.f24296l + ", labelLarge=" + this.f24297m + ", labelMedium=" + this.f24298n + ", labelSmall=" + this.f24299o + ", displayLargeEmphasized=" + this.f24300p + ", displayMediumEmphasized=" + this.f24301q + ", displaySmallEmphasized=" + this.f24302r + ", headlineLargeEmphasized=" + this.f24303s + ", headlineMediumEmphasized=" + this.f24304t + ", headlineSmallEmphasized=" + this.f24305u + ", titleLargeEmphasized=" + this.f24306v + ", titleMediumEmphasized=" + this.f24307w + ", titleSmallEmphasized=" + this.f24308x + ", bodyLargeEmphasized=" + this.f24309y + ", bodyMediumEmphasized=" + this.f24310z + ", bodySmallEmphasized=" + this.A + ", labelLargeEmphasized=" + this.B + ", labelMediumEmphasized=" + this.C + ", labelSmallEmphasized=" + this.D + ')';
    }

    @qd.l
    public final androidx.compose.ui.text.v4 u() {
        return this.f24290f;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 v() {
        return this.f24305u;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 w() {
        return this.f24297m;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 x() {
        return this.B;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 y() {
        return this.f24298n;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 z() {
        return this.C;
    }

    public ka0(@qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.text.v4 v4Var2, @qd.l androidx.compose.ui.text.v4 v4Var3, @qd.l androidx.compose.ui.text.v4 v4Var4, @qd.l androidx.compose.ui.text.v4 v4Var5, @qd.l androidx.compose.ui.text.v4 v4Var6, @qd.l androidx.compose.ui.text.v4 v4Var7, @qd.l androidx.compose.ui.text.v4 v4Var8, @qd.l androidx.compose.ui.text.v4 v4Var9, @qd.l androidx.compose.ui.text.v4 v4Var10, @qd.l androidx.compose.ui.text.v4 v4Var11, @qd.l androidx.compose.ui.text.v4 v4Var12, @qd.l androidx.compose.ui.text.v4 v4Var13, @qd.l androidx.compose.ui.text.v4 v4Var14, @qd.l androidx.compose.ui.text.v4 v4Var15, @qd.l androidx.compose.ui.text.v4 v4Var16, @qd.l androidx.compose.ui.text.v4 v4Var17, @qd.l androidx.compose.ui.text.v4 v4Var18, @qd.l androidx.compose.ui.text.v4 v4Var19, @qd.l androidx.compose.ui.text.v4 v4Var20, @qd.l androidx.compose.ui.text.v4 v4Var21, @qd.l androidx.compose.ui.text.v4 v4Var22, @qd.l androidx.compose.ui.text.v4 v4Var23, @qd.l androidx.compose.ui.text.v4 v4Var24, @qd.l androidx.compose.ui.text.v4 v4Var25, @qd.l androidx.compose.ui.text.v4 v4Var26, @qd.l androidx.compose.ui.text.v4 v4Var27, @qd.l androidx.compose.ui.text.v4 v4Var28, @qd.l androidx.compose.ui.text.v4 v4Var29, @qd.l androidx.compose.ui.text.v4 v4Var30) {
        this.f24285a = v4Var;
        this.f24286b = v4Var2;
        this.f24287c = v4Var3;
        this.f24288d = v4Var4;
        this.f24289e = v4Var5;
        this.f24290f = v4Var6;
        this.f24291g = v4Var7;
        this.f24292h = v4Var8;
        this.f24293i = v4Var9;
        this.f24294j = v4Var10;
        this.f24295k = v4Var11;
        this.f24296l = v4Var12;
        this.f24297m = v4Var13;
        this.f24298n = v4Var14;
        this.f24299o = v4Var15;
        this.f24300p = v4Var16;
        this.f24301q = v4Var17;
        this.f24302r = v4Var18;
        this.f24303s = v4Var19;
        this.f24304t = v4Var20;
        this.f24305u = v4Var21;
        this.f24306v = v4Var22;
        this.f24307w = v4Var23;
        this.f24308x = v4Var24;
        this.f24309y = v4Var25;
        this.f24310z = v4Var26;
        this.A = v4Var27;
        this.B = v4Var28;
        this.C = v4Var29;
        this.D = v4Var30;
    }

    public /* synthetic */ ka0(androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.v4 v4Var2, androidx.compose.ui.text.v4 v4Var3, androidx.compose.ui.text.v4 v4Var4, androidx.compose.ui.text.v4 v4Var5, androidx.compose.ui.text.v4 v4Var6, androidx.compose.ui.text.v4 v4Var7, androidx.compose.ui.text.v4 v4Var8, androidx.compose.ui.text.v4 v4Var9, androidx.compose.ui.text.v4 v4Var10, androidx.compose.ui.text.v4 v4Var11, androidx.compose.ui.text.v4 v4Var12, androidx.compose.ui.text.v4 v4Var13, androidx.compose.ui.text.v4 v4Var14, androidx.compose.ui.text.v4 v4Var15, androidx.compose.ui.text.v4 v4Var16, androidx.compose.ui.text.v4 v4Var17, androidx.compose.ui.text.v4 v4Var18, androidx.compose.ui.text.v4 v4Var19, androidx.compose.ui.text.v4 v4Var20, androidx.compose.ui.text.v4 v4Var21, androidx.compose.ui.text.v4 v4Var22, androidx.compose.ui.text.v4 v4Var23, androidx.compose.ui.text.v4 v4Var24, androidx.compose.ui.text.v4 v4Var25, androidx.compose.ui.text.v4 v4Var26, androidx.compose.ui.text.v4 v4Var27, androidx.compose.ui.text.v4 v4Var28, androidx.compose.ui.text.v4 v4Var29, androidx.compose.ui.text.v4 v4Var30, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? c0.g3.f67166a.g() : v4Var, (i10 & 2) != 0 ? c0.g3.f67166a.i() : v4Var2, (i10 & 4) != 0 ? c0.g3.f67166a.k() : v4Var3, (i10 & 8) != 0 ? c0.g3.f67166a.m() : v4Var4, (i10 & 16) != 0 ? c0.g3.f67166a.o() : v4Var5, (i10 & 32) != 0 ? c0.g3.f67166a.q() : v4Var6, (i10 & 64) != 0 ? c0.g3.f67166a.y() : v4Var7, (i10 & 128) != 0 ? c0.g3.f67166a.A() : v4Var8, (i10 & 256) != 0 ? c0.g3.f67166a.C() : v4Var9, (i10 & 512) != 0 ? c0.g3.f67166a.a() : v4Var10, (i10 & 1024) != 0 ? c0.g3.f67166a.c() : v4Var11, (i10 & 2048) != 0 ? c0.g3.f67166a.e() : v4Var12, (i10 & 4096) != 0 ? c0.g3.f67166a.s() : v4Var13, (i10 & 8192) != 0 ? c0.g3.f67166a.u() : v4Var14, (i10 & 16384) != 0 ? c0.g3.f67166a.w() : v4Var15, (i10 & 32768) != 0 ? c0.g3.f67166a.h() : v4Var16, (i10 & 65536) != 0 ? c0.g3.f67166a.j() : v4Var17, (i10 & 131072) != 0 ? c0.g3.f67166a.l() : v4Var18, (i10 & 262144) != 0 ? c0.g3.f67166a.n() : v4Var19, (i10 & 524288) != 0 ? c0.g3.f67166a.p() : v4Var20, (i10 & 1048576) != 0 ? c0.g3.f67166a.r() : v4Var21, (i10 & 2097152) != 0 ? c0.g3.f67166a.z() : v4Var22, (i10 & 4194304) != 0 ? c0.g3.f67166a.B() : v4Var23, (i10 & 8388608) != 0 ? c0.g3.f67166a.D() : v4Var24, (i10 & 16777216) != 0 ? c0.g3.f67166a.b() : v4Var25, (i10 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? c0.g3.f67166a.d() : v4Var26, (i10 & 67108864) != 0 ? c0.g3.f67166a.f() : v4Var27, (i10 & 134217728) != 0 ? c0.g3.f67166a.t() : v4Var28, (i10 & 268435456) != 0 ? c0.g3.f67166a.v() : v4Var29, (i10 & 536870912) != 0 ? c0.g3.f67166a.x() : v4Var30);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ka0(androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.text.v4 v4Var2, androidx.compose.ui.text.v4 v4Var3, androidx.compose.ui.text.v4 v4Var4, androidx.compose.ui.text.v4 v4Var5, androidx.compose.ui.text.v4 v4Var6, androidx.compose.ui.text.v4 v4Var7, androidx.compose.ui.text.v4 v4Var8, androidx.compose.ui.text.v4 v4Var9, androidx.compose.ui.text.v4 v4Var10, androidx.compose.ui.text.v4 v4Var11, androidx.compose.ui.text.v4 v4Var12, androidx.compose.ui.text.v4 v4Var13, androidx.compose.ui.text.v4 v4Var14, androidx.compose.ui.text.v4 v4Var15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        androidx.compose.ui.text.v4 v4VarG = (i10 & 1) != 0 ? c0.g3.f67166a.g() : v4Var;
        androidx.compose.ui.text.v4 v4VarI = (i10 & 2) != 0 ? c0.g3.f67166a.i() : v4Var2;
        androidx.compose.ui.text.v4 v4VarK = (i10 & 4) != 0 ? c0.g3.f67166a.k() : v4Var3;
        androidx.compose.ui.text.v4 v4VarM = (i10 & 8) != 0 ? c0.g3.f67166a.m() : v4Var4;
        androidx.compose.ui.text.v4 v4VarO = (i10 & 16) != 0 ? c0.g3.f67166a.o() : v4Var5;
        androidx.compose.ui.text.v4 v4VarQ = (i10 & 32) != 0 ? c0.g3.f67166a.q() : v4Var6;
        androidx.compose.ui.text.v4 v4VarY = (i10 & 64) != 0 ? c0.g3.f67166a.y() : v4Var7;
        androidx.compose.ui.text.v4 v4VarA = (i10 & 128) != 0 ? c0.g3.f67166a.A() : v4Var8;
        androidx.compose.ui.text.v4 v4VarC = (i10 & 256) != 0 ? c0.g3.f67166a.C() : v4Var9;
        androidx.compose.ui.text.v4 v4VarA2 = (i10 & 512) != 0 ? c0.g3.f67166a.a() : v4Var10;
        androidx.compose.ui.text.v4 v4VarC2 = (i10 & 1024) != 0 ? c0.g3.f67166a.c() : v4Var11;
        androidx.compose.ui.text.v4 v4VarE = (i10 & 2048) != 0 ? c0.g3.f67166a.e() : v4Var12;
        androidx.compose.ui.text.v4 v4VarS = (i10 & 4096) != 0 ? c0.g3.f67166a.s() : v4Var13;
        androidx.compose.ui.text.v4 v4VarU = (i10 & 8192) != 0 ? c0.g3.f67166a.u() : v4Var14;
        androidx.compose.ui.text.v4 v4VarW = (i10 & 16384) != 0 ? c0.g3.f67166a.w() : v4Var15;
        this(v4VarG, v4VarI, v4VarK, v4VarM, v4VarO, v4VarQ, v4VarY, v4VarA, v4VarC, v4VarA2, v4VarC2, v4VarE, v4VarS, v4VarU, v4VarW, v4VarG, v4VarI, v4VarK, v4VarM, v4VarO, v4VarQ, v4VarY, v4VarA, v4VarC, v4VarA2, v4VarC2, v4VarE, v4VarS, v4VarU, v4VarW);
    }

    public ka0(@qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.text.v4 v4Var2, @qd.l androidx.compose.ui.text.v4 v4Var3, @qd.l androidx.compose.ui.text.v4 v4Var4, @qd.l androidx.compose.ui.text.v4 v4Var5, @qd.l androidx.compose.ui.text.v4 v4Var6, @qd.l androidx.compose.ui.text.v4 v4Var7, @qd.l androidx.compose.ui.text.v4 v4Var8, @qd.l androidx.compose.ui.text.v4 v4Var9, @qd.l androidx.compose.ui.text.v4 v4Var10, @qd.l androidx.compose.ui.text.v4 v4Var11, @qd.l androidx.compose.ui.text.v4 v4Var12, @qd.l androidx.compose.ui.text.v4 v4Var13, @qd.l androidx.compose.ui.text.v4 v4Var14, @qd.l androidx.compose.ui.text.v4 v4Var15) {
        this(v4Var, v4Var2, v4Var3, v4Var4, v4Var5, v4Var6, v4Var7, v4Var8, v4Var9, v4Var10, v4Var11, v4Var12, v4Var13, v4Var14, v4Var15, v4Var, v4Var2, v4Var3, v4Var4, v4Var5, v4Var6, v4Var7, v4Var8, v4Var9, v4Var10, v4Var11, v4Var12, v4Var13, v4Var14, v4Var15);
    }
}