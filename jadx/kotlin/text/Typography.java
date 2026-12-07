package kotlin.text;

import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;

/* JADX INFO: compiled from: Typography.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\bT\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u001a\u0010\u001e\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001d\u0010\u0003R\u001a\u0010 \u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b\b\u0010\u0003R\u0014\u0010\"\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0006R\u0014\u0010$\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0006R\u0014\u0010&\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0006R\u0014\u0010(\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0006R\u0014\u0010*\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u0006R\u0014\u0010,\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0006R\u0014\u0010.\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0006R\u0014\u00100\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0006R\u0014\u00102\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0006R\u0014\u00104\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010\u0006R\u0014\u00106\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010\u0006R\u0014\u00108\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u0010\u0006R\u0014\u0010:\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u0010\u0006R\u0014\u0010<\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u0010\u0006R\u0014\u0010=\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0006R\u0014\u0010?\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010\u0006R\u0014\u0010A\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010\u0006R\u0014\u0010C\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010\u0006R\u0014\u0010E\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010\u0006R\u0014\u0010G\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010\u0006R\u0014\u0010I\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010\u0006R\u0014\u0010K\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u0010\u0006R\u0014\u0010M\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u0010\u0006R\u0014\u0010O\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u0010\u0006R\u0014\u0010Q\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u0010\u0006R\u0014\u0010S\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u0010\u0006R\u001a\u0010U\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\bT\u0010\u0006\u0012\u0004\b\u0005\u0010\u0003R\u001a\u0010W\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\bV\u0010\u0006\u0012\u0004\b\n\u0010\u0003¨\u0006X"}, d2 = {"Lkotlin/text/Typography;", "", "<init>", "()V", "", "b", "C", "quote", "c", "dollar", "d", "amp", "e", "less", "f", "greater", "g", "nbsp", "h", "times", "i", "cent", "j", "pound", "k", "section", "l", "copyright", "m", "a", "leftGuillemet", "n", "rightGuillemet", "o", "registered", "p", "degree", "q", "plusMinus", "r", "paragraph", "s", "middleDot", "t", "half", "u", "ndash", "v", "mdash", "w", "leftSingleQuote", "x", "rightSingleQuote", "y", "lowSingleQuote", "z", "leftDoubleQuote", "A", "rightDoubleQuote", "B", "lowDoubleQuote", "dagger", "D", "doubleDagger", "E", "bullet", "F", "ellipsis", "G", "prime", "H", "doublePrime", "I", "euro", "J", "tm", "K", "almostEqual", "L", "notEqual", "M", "lessOrEqual", "N", "greaterOrEqual", "O", "leftGuillemete", "P", "rightGuillemete", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Typography {
    public static final char A = 8221;
    public static final char B = 8222;
    public static final char C = 8224;
    public static final char D = 8225;
    public static final char E = 8226;
    public static final char F = 8230;
    public static final char G = 8242;
    public static final char H = 8243;
    public static final char I = 8364;
    public static final char J = 8482;
    public static final char K = 8776;
    public static final char L = 8800;
    public static final char M = 8804;
    public static final char N = 8805;
    public static final char O = 171;
    public static final char P = 187;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final Typography f108786a = new Typography();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char f108787b = '\"';

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char f108788c = '$';

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char f108789d = '&';

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char f108790e = '<';

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final char f108791f = '>';

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final char f108792g = 160;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final char f108793h = 215;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final char f108794i = 162;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final char f108795j = 163;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final char f108796k = 167;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char f108797l = 169;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final char f108798m = 171;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final char f108799n = 187;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final char f108800o = 174;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final char f108801p = 176;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final char f108802q = 177;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final char f108803r = 182;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final char f108804s = 183;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final char f108805t = 189;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final char f108806u = 8211;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final char f108807v = 8212;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final char f108808w = 8216;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final char f108809x = 8217;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final char f108810y = 8218;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final char f108811z = 8220;

    private Typography() {
    }

    @SinceKotlin(version = "1.6")
    public static /* synthetic */ void a() {
    }

    @Deprecated(message = "This constant has a typo in the name. Use leftGuillemet instead.", replaceWith = @ReplaceWith(expression = "Typography.leftGuillemet", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.6")
    public static /* synthetic */ void b() {
    }

    @SinceKotlin(version = "1.6")
    public static /* synthetic */ void c() {
    }

    @Deprecated(message = "This constant has a typo in the name. Use rightGuillemet instead.", replaceWith = @ReplaceWith(expression = "Typography.rightGuillemet", imports = {}))
    @DeprecatedSinceKotlin(warningSince = "1.6")
    public static /* synthetic */ void d() {
    }
}