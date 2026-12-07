package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;

/* JADX INFO: compiled from: LayoutCompat.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b?\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\b\u0012\b\u0005]\n\f\u000e\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0006R\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0006R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0006R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0006R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0006R\u0014\u0010)\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0006R\u0014\u0010+\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u0006R\u0014\u0010-\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u0006R\u0014\u0010/\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u0006R\u0014\u00101\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u0006R\u0014\u00103\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010\u0006R\u0014\u00105\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010\u0006R\u0014\u00107\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u0010\u0006R\u0014\u00109\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010\u0006R\u0014\u0010;\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u0010\u0006R\u0014\u0010=\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010\u0006R\u0014\u0010?\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\u0006R\u0014\u0010A\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\u0006R\u0014\u0010C\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\bB\u0010\u0006R\u0014\u0010F\u001a\u00020D8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010BR\u0014\u0010H\u001a\u00020D8\u0000X\u0080T¢\u0006\u0006\n\u0004\bG\u0010BR\u0014\u0010K\u001a\u00020I8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0006\u0010JR\u0014\u0010M\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\bL\u0010\u0006R\u0014\u0010O\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\bN\u0010\u0006R\u0014\u0010Q\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\bP\u0010\u0006R\u0014\u0010S\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\bR\u0010\u0006R\u0014\u0010U\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\bT\u0010\u0006R\u0014\u0010W\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u0010\u0006R\u0014\u0010Y\u001a\u00020I8\u0000X\u0080T¢\u0006\u0006\n\u0004\bX\u0010JR\u001a\u0010_\u001a\u00020Z8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001a\u0010d\u001a\u00020`8\u0000X\u0080\u0004¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\b\u0005\u0010c¨\u0006e"}, d2 = {"Landroidx/compose/ui/text/android/h0;", "", "<init>", "()V", "", "b", "I", "ALIGN_NORMAL", "c", "ALIGN_OPPOSITE", "d", "ALIGN_CENTER", "e", "ALIGN_LEFT", "f", "ALIGN_RIGHT", "g", "JUSTIFICATION_MODE_NONE", "h", "JUSTIFICATION_MODE_INTER_WORD", "i", "HYPHENATION_FREQUENCY_NONE", "j", "HYPHENATION_FREQUENCY_NORMAL", "k", "HYPHENATION_FREQUENCY_NORMAL_FAST", "l", "HYPHENATION_FREQUENCY_FULL", "m", "HYPHENATION_FREQUENCY_FULL_FAST", "n", "BREAK_STRATEGY_SIMPLE", "o", "BREAK_STRATEGY_HIGH_QUALITY", "p", "BREAK_STRATEGY_BALANCED", "q", "LINE_BREAK_STYLE_NONE", "r", "LINE_BREAK_STYLE_LOOSE", "s", "LINE_BREAK_STYLE_NORMAL", "t", "LINE_BREAK_STYLE_STRICT", "u", "LINE_BREAK_WORD_STYLE_NONE", "v", "LINE_BREAK_WORD_STYLE_PHRASE", "w", "TEXT_DIRECTION_LTR", "x", "TEXT_DIRECTION_RTL", "y", "TEXT_DIRECTION_FIRST_STRONG_LTR", "z", "TEXT_DIRECTION_FIRST_STRONG_RTL", "A", "TEXT_DIRECTION_ANY_RTL_LTR", "B", "TEXT_DIRECTION_LOCALE", "C", "TEXT_GRANULARITY_CHARACTER", "D", "TEXT_GRANULARITY_WORD", "E", "DEFAULT_ALIGNMENT", "F", "DEFAULT_TEXT_DIRECTION", "", "G", "DEFAULT_LINESPACING_MULTIPLIER", "H", "DEFAULT_LINESPACING_EXTRA", "", "Z", "DEFAULT_INCLUDE_PADDING", "J", "DEFAULT_MAX_LINES", "K", "DEFAULT_BREAK_STRATEGY", "L", "DEFAULT_LINE_BREAK_STYLE", "M", "DEFAULT_LINE_BREAK_WORD_STYLE", "N", "DEFAULT_HYPHENATION_FREQUENCY", "O", "DEFAULT_JUSTIFICATION_MODE", "P", "DEFAULT_FALLBACK_LINE_SPACING", "Landroid/text/Layout$Alignment;", "Q", "Landroid/text/Layout$Alignment;", "a", "()Landroid/text/Layout$Alignment;", "DEFAULT_LAYOUT_ALIGNMENT", "Landroid/text/TextDirectionHeuristic;", "R", "Landroid/text/TextDirectionHeuristic;", "()Landroid/text/TextDirectionHeuristic;", "DEFAULT_TEXT_DIRECTION_HEURISTIC", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h0 {
    public static final int A = 4;
    public static final int B = 5;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 0;
    public static final int F = 2;
    public static final float G = 1.0f;
    public static final float H = 0.0f;
    public static final boolean I = false;
    public static final int J = Integer.MAX_VALUE;
    public static final int K = 0;
    public static final int L = 0;
    public static final int M = 0;
    public static final int N = 0;
    public static final int O = 0;
    public static final boolean P = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36165b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36166c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36167d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f36168e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36169f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36170g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36171h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f36172i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f36173j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f36174k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f36175l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f36176m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f36177n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f36178o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f36179p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f36180q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f36181r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f36182s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f36183t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f36184u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f36185v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f36186w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f36187x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f36188y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f36189z = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final h0 f36164a = new h0();

    @qd.l
    private static final Layout.Alignment Q = Layout.Alignment.ALIGN_NORMAL;

    @qd.l
    private static final TextDirectionHeuristic R = TextDirectionHeuristics.FIRSTSTRONG_LTR;
    public static final int S = 8;

    /* JADX INFO: compiled from: LayoutCompat.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/android/h0$a;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: LayoutCompat.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/android/h0$b;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: LayoutCompat.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/android/h0$c;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: LayoutCompat.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/android/h0$d;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: LayoutCompat.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/android/h0$e;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface e {
    }

    /* JADX INFO: compiled from: LayoutCompat.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/android/h0$f;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface f {
    }

    /* JADX INFO: compiled from: LayoutCompat.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/android/h0$g;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface g {
    }

    /* JADX INFO: compiled from: LayoutCompat.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/text/android/h0$h;", "", "<init>", "()V", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface h {
    }

    private h0() {
    }

    @qd.l
    public final Layout.Alignment a() {
        return Q;
    }

    @qd.l
    public final TextDirectionHeuristic b() {
        return R;
    }
}