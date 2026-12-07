package okhttp3;

import androidx.camera.camera2.internal.q2;
import androidx.fragment.app.v0;
import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.h1;

/* JADX INFO: compiled from: HttpUrl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\"\n\u0002\b%\u0018\u0000 :2\u00020\u0001:\u0002E6Bc\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u0004\u0018\u00010\u00002\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u0004\u0018\u00010$2\u0006\u0010!\u001a\u00020\u0002¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b/\u0010 J\u000f\u00100\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b0\u0010 J\u000f\u00101\u001a\u00020\u0010H\u0007¢\u0006\u0004\b1\u0010\u0012J\u000f\u00102\u001a\u00020\u0013H\u0007¢\u0006\u0004\b2\u0010\u0015J\u000f\u00103\u001a\u00020\u0002H\u0007¢\u0006\u0004\b3\u0010 J\u000f\u00104\u001a\u00020\u0002H\u0007¢\u0006\u0004\b4\u0010 J\u000f\u00105\u001a\u00020\u0002H\u0007¢\u0006\u0004\b5\u0010 J\u000f\u00106\u001a\u00020\u0002H\u0007¢\u0006\u0004\b6\u0010 J\u000f\u00107\u001a\u00020\u0002H\u0007¢\u0006\u0004\b7\u0010 J\u000f\u00108\u001a\u00020\u0002H\u0007¢\u0006\u0004\b8\u0010 J\u000f\u00109\u001a\u00020\u0007H\u0007¢\u0006\u0004\b9\u0010.J\u000f\u0010:\u001a\u00020\u0007H\u0007¢\u0006\u0004\b:\u0010.J\u000f\u0010;\u001a\u00020\u0002H\u0007¢\u0006\u0004\b;\u0010 J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0007¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0007¢\u0006\u0004\b>\u0010=J\u0011\u0010?\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b?\u0010 J\u0011\u0010@\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b@\u0010 J\u000f\u0010A\u001a\u00020\u0007H\u0007¢\u0006\u0004\bA\u0010.J\u0015\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00020BH\u0007¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\bE\u0010 J\u0011\u0010F\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\bF\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\bE\u0010G\u001a\u0004\bH\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b6\u0010G\u001a\u0004\bI\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b;\u0010G\u001a\u0004\bJ\u0010 R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b<\u0010G\u001a\u0004\bK\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b?\u0010'\u001a\u0004\bL\u0010.R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0007¢\u0006\f\n\u0004\b4\u0010M\u001a\u0004\bN\u0010=R\u001e\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010MR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b8\u0010G\u001a\u0004\bO\u0010 R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010GR\u0017\u0010R\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b>\u0010\u0014\u001a\u0004\bP\u0010QR\u0011\u0010T\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\bS\u0010 R\u0011\u0010V\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\bU\u0010 R\u0011\u0010X\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\bW\u0010.R\u0011\u0010Z\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\bY\u0010 R\u0017\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00020\t8G¢\u0006\u0006\u001a\u0004\b[\u0010=R\u0013\u0010^\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\b]\u0010 R\u0013\u0010`\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\b_\u0010 R\u0011\u0010b\u001a\u00020\u00078G¢\u0006\u0006\u001a\u0004\ba\u0010.R\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00020B8G¢\u0006\u0006\u001a\u0004\bc\u0010DR\u0013\u0010f\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\be\u0010 ¨\u0006g"}, d2 = {"Lokhttp3/v;", "", "", "scheme", "username", "password", "host", "", "port", "", "pathSegments", "queryNamesAndValues", "fragment", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/net/URL;", "a0", "()Ljava/net/URL;", "Ljava/net/URI;", "Z", "()Ljava/net/URI;", "name", "P", "(Ljava/lang/String;)Ljava/lang/String;", "T", "(Ljava/lang/String;)Ljava/util/List;", "index", "Q", "(I)Ljava/lang/String;", "S", "V", "()Ljava/lang/String;", "link", "W", "(Ljava/lang/String;)Lokhttp3/v;", "Lokhttp3/v$a;", "H", "()Lokhttp3/v$a;", "I", "(Ljava/lang/String;)Lokhttp3/v$a;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Y", "r", "q", "p", "f", "s", "b", "i", "h", "l", "k", "c", "d", "()Ljava/util/List;", "j", "e", "m", "o", "", "n", "()Ljava/util/Set;", "a", "g", "Ljava/lang/String;", "X", "b0", "K", "F", "N", "Ljava/util/List;", "L", "B", "G", "()Z", "isHttps", "A", "encodedUsername", "w", "encodedPassword", "M", "pathSize", "x", "encodedPath", "y", "encodedPathSegments", "z", "encodedQuery", "O", "query", "U", "querySize", "R", "queryParameterNames", "v", "encodedFragment", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f115643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f115644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f115645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f115646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f115647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<String> f115648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final List<String> f115649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final String f115650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final String f115651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f115652j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final String f115635p = "[]";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    public static final String f115636q = " \"'<>#";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    public static final String f115637r = " \"'<>#&=";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    public static final String f115638s = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    public static final String f115639t = "\\^`{|}";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    public static final String f115640u = " \"':;<=>@[]^`{}|/\\?#&!$(),~";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    public static final String f115641v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    public static final String f115642w = " \"#<>\\^`{|}";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final String f115632m = " \"':;<=>@[]^`{}|/\\?#";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    public static final String f115633n = " \"':;<=>@[]^`{}|/\\?#";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    public static final String f115634o = " \"<>^`{}|/\\?#";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    public static final b f115630k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final char[] f115631l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: compiled from: HttpUrl.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\b\n\u0018\u0000 \u00052\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010 J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\b$\u0010 J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b&\u0010 J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0007¢\u0006\u0004\b(\u0010 J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u0007¢\u0006\u0004\b*\u0010 J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0004¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u0007¢\u0006\u0004\b/\u0010 J\u0015\u00100\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b0\u0010 J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u0007¢\u0006\u0004\b2\u0010 J\u0015\u00104\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0007¢\u0006\u0004\b4\u0010 J\u001d\u00106\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0007¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0007¢\u0006\u0004\b8\u00107J\u0015\u00109\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0004¢\u0006\u0004\b9\u0010-J\u0015\u0010;\u001a\u00020\u00002\u0006\u0010:\u001a\u00020\u0007¢\u0006\u0004\b;\u0010 J\u0017\u0010=\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b=\u0010 J\u0017\u0010?\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b?\u0010 J\u001f\u0010B\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00072\b\u0010A\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bB\u0010CJ\u001f\u0010F\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\u00072\b\u0010E\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bF\u0010CJ\u001f\u0010G\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00072\b\u0010A\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bG\u0010CJ\u001f\u0010H\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\u00072\b\u0010E\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bH\u0010CJ\u0015\u0010I\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u0007¢\u0006\u0004\bI\u0010 J\u0015\u0010J\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010 J\u0017\u0010L\u001a\u00020\u00002\b\u0010K\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bL\u0010 J\u0017\u0010N\u001a\u00020\u00002\b\u0010M\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bN\u0010 J\u000f\u0010O\u001a\u00020\u0000H\u0000¢\u0006\u0004\bO\u0010PJ\r\u0010R\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0007H\u0016¢\u0006\u0004\bT\u0010UJ!\u0010W\u001a\u00020\u00002\b\u0010V\u001a\u0004\u0018\u00010Q2\u0006\u0010\u0011\u001a\u00020\u0007H\u0000¢\u0006\u0004\bW\u0010XR$\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010Y\u001a\u0004\bZ\u0010U\"\u0004\b[\u0010\u0010R\"\u0010#\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010Y\u001a\u0004\b\\\u0010U\"\u0004\b]\u0010\u0010R\"\u0010'\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bF\u0010Y\u001a\u0004\b^\u0010U\"\u0004\b_\u0010\u0010R$\u0010)\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010Y\u001a\u0004\b`\u0010U\"\u0004\ba\u0010\u0010R\"\u0010+\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010J\u001a\u0004\bb\u0010\u0006\"\u0004\bc\u0010dR \u00103\u001a\b\u0012\u0004\u0012\u00020\u00070e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010f\u001a\u0004\bg\u0010hR,\u0010l\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bB\u0010f\u001a\u0004\bi\u0010h\"\u0004\bj\u0010kR$\u0010M\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bR\u0010Y\u001a\u0004\bm\u0010U\"\u0004\bn\u0010\u0010¨\u0006o"}, d2 = {"Lokhttp3/v$a;", "", "<init>", "()V", "", "i", "()I", "", "pathSegments", "", "alreadyEncoded", "f", "(Ljava/lang/String;Z)Lokhttp3/v$a;", "canonicalName", "", "H", "(Ljava/lang/String;)V", "input", "startPos", "limit", "L", "(Ljava/lang/String;II)V", "pos", "addTrailingSlash", "E", "(Ljava/lang/String;IIZZ)V", "y", "(Ljava/lang/String;)Z", "z", "C", "scheme", "M", "(Ljava/lang/String;)Lokhttp3/v$a;", "username", "Y", "encodedUsername", "n", "password", "B", "encodedPassword", "k", "host", "x", "port", "D", "(I)Lokhttp3/v$a;", "pathSegment", "d", "e", "encodedPathSegment", "a", "encodedPathSegments", "b", "index", "U", "(ILjava/lang/String;)Lokhttp3/v$a;", "P", "K", "encodedPath", "l", "query", "F", "encodedQuery", "m", "name", "value", "g", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/v$a;", "encodedName", "encodedValue", "c", "W", "R", "J", "I", "fragment", "o", "encodedFragment", "j", "G", "()Lokhttp3/v$a;", "Lokhttp3/v;", "h", "()Lokhttp3/v;", "toString", "()Ljava/lang/String;", "base", "A", "(Lokhttp3/v;Ljava/lang/String;)Lokhttp3/v$a;", "Ljava/lang/String;", "w", "X", "t", "S", "q", "O", "u", "T", "v", "V", "(I)V", "", "Ljava/util/List;", "r", "()Ljava/util/List;", "s", "Q", "(Ljava/util/List;)V", "encodedQueryNamesAndValues", "p", "N", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttpUrl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HttpUrl.kt\nokhttp3/HttpUrl$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1869:1\n1#2:1870\n1549#3:1871\n1620#3,3:1872\n1549#3:1875\n1620#3,3:1876\n*S KotlinDebug\n*F\n+ 1 HttpUrl.kt\nokhttp3/HttpUrl$Builder\n*L\n1180#1:1871\n1180#1:1872,3\n1181#1:1875\n1181#1:1876,3\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private String f115655a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private String f115658d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final List<String> f115660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private List<String> f115661g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private String f115662h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        public static final String f115654j = "Invalid URL host";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        public static final C1274a f115653i = new C1274a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private String f115656b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private String f115657c = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f115659e = -1;

        /* JADX INFO: renamed from: okhttp3.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HttpUrl.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ'\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lokhttp3/v$a$a;", "", "<init>", "()V", "", "input", "", "pos", "limit", "g", "(Ljava/lang/String;II)I", "h", "f", "e", "INVALID_HOST", "Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C1274a {
            private C1274a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int e(String str, int i10, int i11) {
                int i12;
                try {
                    i12 = Integer.parseInt(b.f(v.f115630k, str, i10, i11, "", false, false, false, false, null, 248, null));
                } catch (NumberFormatException unused) {
                }
                if (1 > i12 || i12 >= 65536) {
                    return -1;
                }
                return i12;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int f(String str, int i10, int i11) {
                while (i10 < i11) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt == '[') {
                        do {
                            i10++;
                            if (i10 < i11) {
                            }
                        } while (str.charAt(i10) != ']');
                    } else if (cCharAt == ':') {
                        return i10;
                    }
                    i10++;
                }
                return i11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int g(String str, int i10, int i11) {
                if (i11 - i10 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i10);
                if ((Intrinsics.t(cCharAt, 97) >= 0 && Intrinsics.t(cCharAt, 122) <= 0) || (Intrinsics.t(cCharAt, 65) >= 0 && Intrinsics.t(cCharAt, 90) <= 0)) {
                    while (true) {
                        i10++;
                        if (i10 >= i11) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i10);
                        if ('a' > cCharAt2 || cCharAt2 >= '{') {
                            if ('A' > cCharAt2 || cCharAt2 >= '[') {
                                if ('0' > cCharAt2 || cCharAt2 >= ':') {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return i10;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final int h(String str, int i10, int i11) {
                int i12 = 0;
                while (i10 < i11) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i12++;
                    i10++;
                }
                return i12;
            }

            public C1274a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f115660f = arrayList;
            arrayList.add("");
        }

        private final void C() {
            if (this.f115660f.remove(r0.size() - 1).length() != 0 || this.f115660f.isEmpty()) {
                this.f115660f.add("");
            } else {
                this.f115660f.set(r0.size() - 1, "");
            }
        }

        private final void E(String str, int i10, int i11, boolean z10, boolean z11) {
            String strF = b.f(v.f115630k, str, i10, i11, " \"<>^`{}|/\\?#", z11, false, false, false, null, androidx.media3.extractor.ts.c0.A, null);
            if (y(strF)) {
                return;
            }
            if (z(strF)) {
                C();
                return;
            }
            if (((CharSequence) androidx.appcompat.view.menu.d.a(this.f115660f, 1)).length() == 0) {
                List<String> list = this.f115660f;
                list.set(list.size() - 1, strF);
            } else {
                this.f115660f.add(strF);
            }
            if (z10) {
                this.f115660f.add("");
            }
        }

        private final void H(String str) {
            List<String> list = this.f115661g;
            Intrinsics.m(list);
            int size = list.size() - 2;
            int iC = ProgressionUtilKt.c(size, 0, -2);
            if (iC > size) {
                return;
            }
            while (true) {
                List<String> list2 = this.f115661g;
                Intrinsics.m(list2);
                if (Intrinsics.g(str, list2.get(size))) {
                    List<String> list3 = this.f115661g;
                    Intrinsics.m(list3);
                    list3.remove(size + 1);
                    List<String> list4 = this.f115661g;
                    Intrinsics.m(list4);
                    list4.remove(size);
                    List<String> list5 = this.f115661g;
                    Intrinsics.m(list5);
                    if (list5.isEmpty()) {
                        this.f115661g = null;
                        return;
                    }
                }
                if (size == iC) {
                    return;
                } else {
                    size -= 2;
                }
            }
        }

        private final void L(String str, int i10, int i11) {
            if (i10 == i11) {
                return;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f115660f.clear();
                this.f115660f.add("");
                i10++;
            } else {
                List<String> list = this.f115660f;
                list.set(list.size() - 1, "");
            }
            int i12 = i10;
            while (i12 < i11) {
                int iT = gc.f.t(str, "/\\", i12, i11);
                boolean z10 = iT < i11;
                String str2 = str;
                E(str2, i12, iT, z10, true);
                if (z10) {
                    i12 = iT + 1;
                    str = str2;
                } else {
                    str = str2;
                    i12 = iT;
                }
            }
        }

        private final a f(String str, boolean z10) {
            boolean z11;
            a aVar;
            String str2;
            boolean z12;
            int i10 = 0;
            while (true) {
                int iT = gc.f.t(str, "/\\", i10, str.length());
                if (iT < str.length()) {
                    z11 = true;
                    str2 = str;
                    z12 = z10;
                    aVar = this;
                } else {
                    z11 = false;
                    aVar = this;
                    str2 = str;
                    z12 = z10;
                }
                aVar.E(str2, i10, iT, z11, z12);
                i10 = iT + 1;
                if (i10 > str2.length()) {
                    return aVar;
                }
                str = str2;
                z10 = z12;
            }
        }

        private final int i() {
            int i10 = this.f115659e;
            if (i10 != -1) {
                return i10;
            }
            b bVar = v.f115630k;
            String str = this.f115655a;
            Intrinsics.m(str);
            return bVar.g(str);
        }

        private final boolean y(String str) {
            return Intrinsics.g(str, ".") || StringsKt.c2(str, "%2e", true);
        }

        private final boolean z(String str) {
            return Intrinsics.g(str, "..") || StringsKt.c2(str, "%2e.", true) || StringsKt.c2(str, ".%2e", true) || StringsKt.c2(str, "%2e%2e", true);
        }

        @qd.l
        public final a A(@qd.m v vVar, @qd.l String str) {
            int iT;
            int i10;
            int i11;
            boolean z10;
            int i12;
            int i13;
            char c10;
            int i14;
            String input = str;
            Intrinsics.p(input, "input");
            int iG = gc.f.G(input, 0, 0, 3, null);
            int I = gc.f.I(input, iG, 0, 2, null);
            C1274a c1274a = f115653i;
            int iG2 = c1274a.g(input, iG, I);
            boolean z11 = true;
            byte b10 = -1;
            if (iG2 != -1) {
                if (StringsKt.G2(input, "https:", iG, true)) {
                    this.f115655a = "https";
                    iG += 6;
                } else {
                    if (!StringsKt.G2(input, "http:", iG, true)) {
                        StringBuilder sb2 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input.substring(0, iG2);
                        Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb2.append(strSubstring);
                        sb2.append('\'');
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.f115655a = "http";
                    iG += 5;
                }
            } else {
                if (vVar == null) {
                    throw new IllegalArgumentException(q2.a("Expected URL scheme 'http' or 'https' but no scheme was found for ", input.length() > 6 ? StringsKt.A9(input, 6).concat("...") : input));
                }
                this.f115655a = vVar.X();
            }
            int iH = c1274a.h(input, iG, I);
            byte b11 = h1.f115764a;
            byte b12 = 35;
            if (iH >= 2 || vVar == null || !Intrinsics.g(vVar.X(), this.f115655a)) {
                int i15 = iG + iH;
                boolean z12 = false;
                boolean z13 = false;
                while (true) {
                    iT = gc.f.t(input, "@/\\?#", i15, I);
                    byte bCharAt = iT != I ? input.charAt(iT) : b10;
                    if (bCharAt == b10 || bCharAt == b12 || bCharAt == 47 || bCharAt == 92 || bCharAt == b11) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z12) {
                            i11 = I;
                            z10 = z11;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f115657c);
                            sb3.append("%40");
                            input = str;
                            i12 = iT;
                            sb3.append(b.f(v.f115630k, input, i15, iT, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, androidx.media3.extractor.ts.c0.A, null));
                            this.f115657c = sb3.toString();
                        } else {
                            int iS = gc.f.s(input, ':', i15, iT);
                            b bVar = v.f115630k;
                            i11 = I;
                            z10 = z11;
                            String strF = b.f(bVar, input, i15, iS, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, androidx.media3.extractor.ts.c0.A, null);
                            if (z13) {
                                strF = v0.a(new StringBuilder(), this.f115656b, "%40", strF);
                            }
                            this.f115656b = strF;
                            if (iS != iT) {
                                i13 = iT;
                                this.f115657c = b.f(bVar, str, iS + 1, i13, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, androidx.media3.extractor.ts.c0.A, null);
                                z12 = z10;
                            } else {
                                i13 = iT;
                            }
                            input = str;
                            i12 = i13;
                            z13 = z10;
                        }
                        i15 = i12 + 1;
                        I = i11;
                        z11 = z10;
                        b11 = h1.f115764a;
                        b10 = -1;
                        b12 = 35;
                    }
                }
                i10 = I;
                C1274a c1274a2 = f115653i;
                int iF = c1274a2.f(input, i15, iT);
                int i16 = iF + 1;
                if (i16 < iT) {
                    this.f115658d = gc.a.e(b.n(v.f115630k, input, i15, iF, false, 4, null));
                    int iE = c1274a2.e(input, i16, iT);
                    this.f115659e = iE;
                    if (iE == -1) {
                        StringBuilder sb4 = new StringBuilder("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i16, iT);
                        Intrinsics.o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb4.append(strSubstring2);
                        sb4.append('\"');
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                } else {
                    b bVar2 = v.f115630k;
                    this.f115658d = gc.a.e(b.n(bVar2, input, i15, iF, false, 4, null));
                    String str2 = this.f115655a;
                    Intrinsics.m(str2);
                    this.f115659e = bVar2.g(str2);
                }
                if (this.f115658d == null) {
                    StringBuilder sb5 = new StringBuilder("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i15, iF);
                    Intrinsics.o(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb5.append(strSubstring3);
                    sb5.append('\"');
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                iG = iT;
            } else {
                this.f115656b = vVar.A();
                this.f115657c = vVar.w();
                this.f115658d = vVar.F();
                this.f115659e = vVar.N();
                this.f115660f.clear();
                this.f115660f.addAll(vVar.y());
                if (iG == I || input.charAt(iG) == '#') {
                    m(vVar.z());
                }
                i10 = I;
            }
            int i17 = i10;
            int iT2 = gc.f.t(input, "?#", iG, i17);
            L(input, iG, iT2);
            if (iT2 >= i17 || input.charAt(iT2) != '?') {
                c10 = '#';
                i14 = iT2;
            } else {
                c10 = '#';
                int iS2 = gc.f.s(input, '#', iT2, i17);
                b bVar3 = v.f115630k;
                this.f115661g = bVar3.p(b.f(bVar3, input, iT2 + 1, iS2, " \"'<>#", true, false, true, false, null, 208, null));
                i14 = iS2;
            }
            if (i14 < i17 && input.charAt(i14) == c10) {
                this.f115662h = b.f(v.f115630k, input, i14 + 1, i17, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        @qd.l
        public final a B(@qd.l String password) {
            Intrinsics.p(password, "password");
            this.f115657c = b.f(v.f115630k, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        @qd.l
        public final a D(int i10) {
            if (1 > i10 || i10 >= 65536) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("unexpected port: ", i10).toString());
            }
            this.f115659e = i10;
            return this;
        }

        @qd.l
        public final a F(@qd.m String str) {
            List<String> listP;
            if (str != null) {
                b bVar = v.f115630k;
                listP = bVar.p(b.f(bVar, str, 0, 0, " \"'<>#", false, false, true, false, null, 219, null));
            } else {
                listP = null;
            }
            this.f115661g = listP;
            return this;
        }

        @qd.l
        public final a G() {
            String str = this.f115658d;
            this.f115658d = str != null ? new Regex("[\"<>^`{|}]").p(str, "") : null;
            int size = this.f115660f.size();
            for (int i10 = 0; i10 < size; i10++) {
                List<String> list = this.f115660f;
                list.set(i10, b.f(v.f115630k, list.get(i10), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List<String> list2 = this.f115661g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    String str2 = list2.get(i11);
                    list2.set(i11, str2 != null ? b.f(v.f115630k, str2, 0, 0, "\\^`{|}", true, true, true, false, null, org.objectweb.asm.w.D3, null) : null);
                }
            }
            String str3 = this.f115662h;
            this.f115662h = str3 != null ? b.f(v.f115630k, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, org.objectweb.asm.w.X2, null) : null;
            return this;
        }

        @qd.l
        public final a I(@qd.l String encodedName) {
            Intrinsics.p(encodedName, "encodedName");
            if (this.f115661g == null) {
                return this;
            }
            H(b.f(v.f115630k, encodedName, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            return this;
        }

        @qd.l
        public final a J(@qd.l String name) {
            Intrinsics.p(name, "name");
            if (this.f115661g == null) {
                return this;
            }
            H(b.f(v.f115630k, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            return this;
        }

        @qd.l
        public final a K(int i10) {
            this.f115660f.remove(i10);
            if (this.f115660f.isEmpty()) {
                this.f115660f.add("");
            }
            return this;
        }

        @qd.l
        public final a M(@qd.l String scheme) {
            Intrinsics.p(scheme, "scheme");
            if (StringsKt.c2(scheme, "http", true)) {
                this.f115655a = "http";
                return this;
            }
            if (!StringsKt.c2(scheme, "https", true)) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(scheme));
            }
            this.f115655a = "https";
            return this;
        }

        public final void N(@qd.m String str) {
            this.f115662h = str;
        }

        public final void O(@qd.l String str) {
            Intrinsics.p(str, "<set-?>");
            this.f115657c = str;
        }

        @qd.l
        public final a P(int i10, @qd.l String encodedPathSegment) {
            Intrinsics.p(encodedPathSegment, "encodedPathSegment");
            String strF = b.f(v.f115630k, encodedPathSegment, 0, 0, " \"<>^`{}|/\\?#", true, false, false, false, null, 243, null);
            this.f115660f.set(i10, strF);
            if (y(strF) || z(strF)) {
                throw new IllegalArgumentException("unexpected path segment: ".concat(encodedPathSegment).toString());
            }
            return this;
        }

        public final void Q(@qd.m List<String> list) {
            this.f115661g = list;
        }

        @qd.l
        public final a R(@qd.l String encodedName, @qd.m String str) {
            Intrinsics.p(encodedName, "encodedName");
            I(encodedName);
            c(encodedName, str);
            return this;
        }

        public final void S(@qd.l String str) {
            Intrinsics.p(str, "<set-?>");
            this.f115656b = str;
        }

        public final void T(@qd.m String str) {
            this.f115658d = str;
        }

        @qd.l
        public final a U(int i10, @qd.l String pathSegment) {
            Intrinsics.p(pathSegment, "pathSegment");
            String strF = b.f(v.f115630k, pathSegment, 0, 0, " \"<>^`{}|/\\?#", false, false, false, false, null, 251, null);
            if (y(strF) || z(strF)) {
                throw new IllegalArgumentException("unexpected path segment: ".concat(pathSegment).toString());
            }
            this.f115660f.set(i10, strF);
            return this;
        }

        public final void V(int i10) {
            this.f115659e = i10;
        }

        @qd.l
        public final a W(@qd.l String name, @qd.m String str) {
            Intrinsics.p(name, "name");
            J(name);
            g(name, str);
            return this;
        }

        public final void X(@qd.m String str) {
            this.f115655a = str;
        }

        @qd.l
        public final a Y(@qd.l String username) {
            Intrinsics.p(username, "username");
            this.f115656b = b.f(v.f115630k, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        @qd.l
        public final a a(@qd.l String encodedPathSegment) {
            Intrinsics.p(encodedPathSegment, "encodedPathSegment");
            E(encodedPathSegment, 0, encodedPathSegment.length(), false, true);
            return this;
        }

        @qd.l
        public final a b(@qd.l String encodedPathSegments) {
            Intrinsics.p(encodedPathSegments, "encodedPathSegments");
            f(encodedPathSegments, true);
            return this;
        }

        @qd.l
        public final a c(@qd.l String encodedName, @qd.m String str) {
            Intrinsics.p(encodedName, "encodedName");
            if (this.f115661g == null) {
                this.f115661g = new ArrayList();
            }
            List<String> list = this.f115661g;
            Intrinsics.m(list);
            b bVar = v.f115630k;
            list.add(b.f(bVar, encodedName, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List<String> list2 = this.f115661g;
            Intrinsics.m(list2);
            list2.add(str != null ? b.f(bVar, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null) : null);
            return this;
        }

        @qd.l
        public final a d(@qd.l String pathSegment) {
            Intrinsics.p(pathSegment, "pathSegment");
            E(pathSegment, 0, pathSegment.length(), false, false);
            return this;
        }

        @qd.l
        public final a e(@qd.l String pathSegments) {
            Intrinsics.p(pathSegments, "pathSegments");
            f(pathSegments, false);
            return this;
        }

        @qd.l
        public final a g(@qd.l String name, @qd.m String str) {
            Intrinsics.p(name, "name");
            if (this.f115661g == null) {
                this.f115661g = new ArrayList();
            }
            List<String> list = this.f115661g;
            Intrinsics.m(list);
            b bVar = v.f115630k;
            list.add(b.f(bVar, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List<String> list2 = this.f115661g;
            Intrinsics.m(list2);
            list2.add(str != null ? b.f(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }

        @qd.l
        public final v h() {
            ArrayList arrayList;
            String str = this.f115655a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = v.f115630k;
            String strN = b.n(bVar, this.f115656b, 0, 0, false, 7, null);
            String strN2 = b.n(bVar, this.f115657c, 0, 0, false, 7, null);
            String str2 = this.f115658d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int i10 = i();
            List<String> list = this.f115660f;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.n(v.f115630k, (String) it.next(), 0, 0, false, 7, null));
            }
            List<String> list2 = this.f115661g;
            if (list2 != null) {
                List<String> list3 = list2;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.d0(list3, 10));
                for (String str3 : list3) {
                    arrayList3.add(str3 != null ? b.n(v.f115630k, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.f115662h;
            return new v(str, strN, strN2, str2, i10, arrayList2, arrayList, str4 != null ? b.n(v.f115630k, str4, 0, 0, false, 7, null) : null, toString());
        }

        @qd.l
        public final a j(@qd.m String str) {
            this.f115662h = str != null ? b.f(v.f115630k, str, 0, 0, "", true, false, false, true, null, org.objectweb.asm.w.f117706n3, null) : null;
            return this;
        }

        @qd.l
        public final a k(@qd.l String encodedPassword) {
            Intrinsics.p(encodedPassword, "encodedPassword");
            this.f115657c = b.f(v.f115630k, encodedPassword, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
            return this;
        }

        @qd.l
        public final a l(@qd.l String encodedPath) {
            Intrinsics.p(encodedPath, "encodedPath");
            if (!StringsKt.J2(encodedPath, "/", false, 2, null)) {
                throw new IllegalArgumentException("unexpected encodedPath: ".concat(encodedPath).toString());
            }
            L(encodedPath, 0, encodedPath.length());
            return this;
        }

        @qd.l
        public final a m(@qd.m String str) {
            List<String> listP;
            if (str != null) {
                b bVar = v.f115630k;
                listP = bVar.p(b.f(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null));
            } else {
                listP = null;
            }
            this.f115661g = listP;
            return this;
        }

        @qd.l
        public final a n(@qd.l String encodedUsername) {
            Intrinsics.p(encodedUsername, "encodedUsername");
            this.f115656b = b.f(v.f115630k, encodedUsername, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
            return this;
        }

        @qd.l
        public final a o(@qd.m String str) {
            this.f115662h = str != null ? b.f(v.f115630k, str, 0, 0, "", false, false, false, true, null, org.objectweb.asm.w.f117746v3, null) : null;
            return this;
        }

        @qd.m
        public final String p() {
            return this.f115662h;
        }

        @qd.l
        public final String q() {
            return this.f115657c;
        }

        @qd.l
        public final List<String> r() {
            return this.f115660f;
        }

        @qd.m
        public final List<String> s() {
            return this.f115661g;
        }

        @qd.l
        public final String t() {
            return this.f115656b;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
        @qd.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = this.f115655a;
            if (str != null) {
                sb2.append(str);
                sb2.append("://");
            } else {
                sb2.append("//");
            }
            if (this.f115656b.length() > 0 || this.f115657c.length() > 0) {
                sb2.append(this.f115656b);
                if (this.f115657c.length() > 0) {
                    sb2.append(':');
                    sb2.append(this.f115657c);
                }
                sb2.append('@');
            }
            String str2 = this.f115658d;
            if (str2 != null) {
                Intrinsics.m(str2);
                if (StringsKt.m3(str2, ':', false, 2, null)) {
                    sb2.append('[');
                    sb2.append(this.f115658d);
                    sb2.append(']');
                } else {
                    sb2.append(this.f115658d);
                }
            }
            if (this.f115659e != -1 || this.f115655a != null) {
                int i10 = i();
                String str3 = this.f115655a;
                if (str3 != null) {
                    b bVar = v.f115630k;
                    Intrinsics.m(str3);
                    if (i10 != bVar.g(str3)) {
                        sb2.append(':');
                        sb2.append(i10);
                    }
                }
            }
            b bVar2 = v.f115630k;
            bVar2.o(this.f115660f, sb2);
            if (this.f115661g != null) {
                sb2.append('?');
                List<String> list = this.f115661g;
                Intrinsics.m(list);
                bVar2.q(list, sb2);
            }
            if (this.f115662h != null) {
                sb2.append('#');
                sb2.append(this.f115662h);
            }
            String string = sb2.toString();
            Intrinsics.o(string, "StringBuilder().apply(builderAction).toString()");
            return string;
        }

        @qd.m
        public final String u() {
            return this.f115658d;
        }

        public final int v() {
            return this.f115659e;
        }

        @qd.m
        public final String w() {
            return this.f115655a;
        }

        @qd.l
        public final a x(@qd.l String host) {
            Intrinsics.p(host, "host");
            String strE = gc.a.e(b.n(v.f115630k, host, 0, 0, false, 7, null));
            if (strE == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(host));
            }
            this.f115658d = strE;
            return this;
        }
    }

    /* JADX INFO: compiled from: HttpUrl.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0019\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\n*\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J]\u0010\u0018\u001a\u00020\f*\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010!\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00050\u001d2\n\u0010 \u001a\u00060\u001ej\u0002`\u001fH\u0000¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\f*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u001d2\n\u0010 \u001a\u00060\u001ej\u0002`\u001fH\u0000¢\u0006\u0004\b#\u0010\"J\u001b\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050$*\u00020\u0005H\u0000¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020'*\u00020\u0005H\u0007¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u0004\u0018\u00010'*\u00020\u0005H\u0007¢\u0006\u0004\b*\u0010)J\u0015\u0010,\u001a\u0004\u0018\u00010'*\u00020+H\u0007¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u0004\u0018\u00010'*\u00020.H\u0007¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020'2\u0006\u00101\u001a\u00020\u0005H\u0007¢\u0006\u0004\b2\u0010)J\u0019\u00103\u001a\u0004\u0018\u00010'2\u0006\u00101\u001a\u00020\u0005H\u0007¢\u0006\u0004\b3\u0010)J\u0019\u00104\u001a\u0004\u0018\u00010'2\u0006\u00101\u001a\u00020+H\u0007¢\u0006\u0004\b4\u0010-J\u0019\u00106\u001a\u0004\u0018\u00010'2\u0006\u00105\u001a\u00020.H\u0007¢\u0006\u0004\b6\u00100J1\u00107\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b7\u00108Jc\u00109\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b=\u0010<R\u0014\u0010>\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\bB\u0010<R\u0014\u0010C\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\bC\u0010<R\u0014\u0010D\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\bD\u0010<R\u0014\u0010E\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\bE\u0010<R\u0014\u0010F\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\bF\u0010<R\u0014\u0010G\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\bG\u0010<R\u0014\u0010H\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\bH\u0010<R\u0014\u0010I\u001a\u00020\u00058\u0000X\u0080T¢\u0006\u0006\n\u0004\bI\u0010<¨\u0006J"}, d2 = {"Lokhttp3/v$b;", "", "<init>", "()V", "Lokio/l;", "", "encoded", "", "pos", "limit", "", "plusIsSpace", "", "s", "(Lokio/l;Ljava/lang/String;IIZ)V", "k", "(Ljava/lang/String;II)Z", "input", "encodeSet", "alreadyEncoded", "strict", "unicodeAllowed", "Ljava/nio/charset/Charset;", "charset", "r", "(Lokio/l;Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)V", "scheme", "g", "(Ljava/lang/String;)I", "", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "out", "o", "(Ljava/util/List;Ljava/lang/StringBuilder;)V", "q", "", "p", "(Ljava/lang/String;)Ljava/util/List;", "Lokhttp3/v;", "h", "(Ljava/lang/String;)Lokhttp3/v;", "l", "Ljava/net/URL;", "j", "(Ljava/net/URL;)Lokhttp3/v;", "Ljava/net/URI;", "i", "(Ljava/net/URI;)Lokhttp3/v;", "url", "a", "d", "c", "uri", "b", "m", "(Ljava/lang/String;IIZ)Ljava/lang/String;", "e", "(Ljava/lang/String;IILjava/lang/String;ZZZZLjava/nio/charset/Charset;)Ljava/lang/String;", "FORM_ENCODE_SET", "Ljava/lang/String;", "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "", "HEX_DIGITS", "[C", "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "QUERY_COMPONENT_REENCODE_SET", "QUERY_ENCODE_SET", "USERNAME_ENCODE_SET", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public static /* synthetic */ String f(b bVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 8) != 0) {
                z10 = false;
            }
            if ((i12 & 16) != 0) {
                z11 = false;
            }
            if ((i12 & 32) != 0) {
                z12 = false;
            }
            if ((i12 & 64) != 0) {
                z13 = false;
            }
            if ((i12 & 128) != 0) {
                charset = null;
            }
            return bVar.e(str, i10, i11, str2, z10, z11, z12, z13, charset);
        }

        private final boolean k(String str, int i10, int i11) {
            int i12 = i10 + 2;
            return i12 < i11 && str.charAt(i10) == '%' && gc.f.R(str.charAt(i10 + 1)) != -1 && gc.f.R(str.charAt(i12)) != -1;
        }

        public static /* synthetic */ String n(b bVar, String str, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 4) != 0) {
                z10 = false;
            }
            return bVar.m(str, i10, i11, z10);
        }

        private final void r(okio.l lVar, String str, int i10, int i11, String str2, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset) throws EOFException {
            int iCharCount = i10;
            okio.l lVar2 = null;
            while (iCharCount < i11) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z10 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z12) {
                        lVar.h1(z10 ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z13)) {
                            if (!StringsKt.m3(str2, (char) iCodePointAt, false, 2, null) && (iCodePointAt != 37 || (z10 && (!z11 || k(str, iCharCount, i11))))) {
                                lVar.r1(iCodePointAt);
                            }
                        }
                        if (lVar2 == null) {
                            lVar2 = new okio.l();
                        }
                        if (charset == null || charset.equals(StandardCharsets.UTF_8)) {
                            lVar2.r1(iCodePointAt);
                        } else {
                            lVar2.R0(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!lVar2.c4()) {
                            byte b10 = lVar2.readByte();
                            lVar.p0(37);
                            lVar.p0(v.f115631l[((b10 & 255) >> 4) & 15]);
                            lVar.p0(v.f115631l[b10 & com.google.common.base.c.f81826q]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        private final void s(okio.l lVar, String str, int i10, int i11, boolean z10) {
            int i12;
            while (i10 < i11) {
                int iCodePointAt = str.codePointAt(i10);
                if (iCodePointAt == 37 && (i12 = i10 + 2) < i11) {
                    int iR = gc.f.R(str.charAt(i10 + 1));
                    int iR2 = gc.f.R(str.charAt(i12));
                    if (iR == -1 || iR2 == -1) {
                        lVar.r1(iCodePointAt);
                        i10 += Character.charCount(iCodePointAt);
                    } else {
                        lVar.p0((iR << 4) + iR2);
                        i10 = Character.charCount(iCodePointAt) + i12;
                    }
                } else if (iCodePointAt == 43 && z10) {
                    lVar.p0(32);
                    i10++;
                } else {
                    lVar.r1(iCodePointAt);
                    i10 += Character.charCount(iCodePointAt);
                }
            }
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrl()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrl"}))
        @qd.l
        @JvmName(name = "-deprecated_get")
        public final v a(@qd.l String url) {
            Intrinsics.p(url, "url");
            return h(url);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "uri.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @qd.m
        @JvmName(name = "-deprecated_get")
        public final v b(@qd.l URI uri) {
            Intrinsics.p(uri, "uri");
            return i(uri);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @qd.m
        @JvmName(name = "-deprecated_get")
        public final v c(@qd.l URL url) {
            Intrinsics.p(url, "url");
            return j(url);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @qd.m
        @JvmName(name = "-deprecated_parse")
        public final v d(@qd.l String url) {
            Intrinsics.p(url, "url");
            return l(url);
        }

        @qd.l
        public final String e(@qd.l String str, int i10, int i11, @qd.l String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, @qd.m Charset charset) throws EOFException {
            Intrinsics.p(str, "<this>");
            Intrinsics.p(encodeSet, "encodeSet");
            int iCharCount = i10;
            while (iCharCount < i11) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z13) || StringsKt.m3(encodeSet, (char) iCodePointAt, false, 2, null) || ((iCodePointAt == 37 && (!z10 || (z11 && !k(str, iCharCount, i11)))) || (iCodePointAt == 43 && z12)))) {
                    okio.l lVar = new okio.l();
                    lVar.m1(str, i10, iCharCount);
                    r(lVar, str, iCharCount, i11, encodeSet, z10, z11, z12, z13, charset);
                    return lVar.r2();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = str.substring(i10, i11);
            Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        @JvmStatic
        public final int g(@qd.l String scheme) {
            Intrinsics.p(scheme, "scheme");
            if (scheme.equals("http")) {
                return 80;
            }
            return scheme.equals("https") ? 443 : -1;
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        public final v h(@qd.l String str) {
            Intrinsics.p(str, "<this>");
            a aVar = new a();
            aVar.A(null, str);
            return aVar.h();
        }

        @JvmStatic
        @qd.m
        @JvmName(name = "get")
        public final v i(@qd.l URI uri) {
            Intrinsics.p(uri, "<this>");
            String string = uri.toString();
            Intrinsics.o(string, "toString()");
            return l(string);
        }

        @JvmStatic
        @qd.m
        @JvmName(name = "get")
        public final v j(@qd.l URL url) {
            Intrinsics.p(url, "<this>");
            String string = url.toString();
            Intrinsics.o(string, "toString()");
            return l(string);
        }

        @JvmStatic
        @qd.m
        @JvmName(name = "parse")
        public final v l(@qd.l String str) {
            Intrinsics.p(str, "<this>");
            try {
                return h(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        @qd.l
        public final String m(@qd.l String str, int i10, int i11, boolean z10) {
            Intrinsics.p(str, "<this>");
            for (int i12 = i10; i12 < i11; i12++) {
                char cCharAt = str.charAt(i12);
                if (cCharAt == '%' || (cCharAt == '+' && z10)) {
                    okio.l lVar = new okio.l();
                    lVar.m1(str, i10, i12);
                    s(lVar, str, i12, i11, z10);
                    return lVar.r2();
                }
            }
            String strSubstring = str.substring(i10, i11);
            Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }

        public final void o(@qd.l List<String> list, @qd.l StringBuilder out) {
            Intrinsics.p(list, "<this>");
            Intrinsics.p(out, "out");
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                out.append('/');
                out.append(list.get(i10));
            }
        }

        @qd.l
        public final List<String> p(@qd.l String str) {
            Intrinsics.p(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                String str2 = str;
                int iI3 = StringsKt.I3(str2, Typography.f108789d, i10, false, 4, null);
                if (iI3 == -1) {
                    iI3 = str2.length();
                }
                int iI32 = StringsKt.I3(str2, org.objectweb.asm.signature.b.f117579d, i10, false, 4, null);
                if (iI32 == -1 || iI32 > iI3) {
                    String strSubstring = str2.substring(i10, iI3);
                    Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str2.substring(i10, iI32);
                    Intrinsics.o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str2.substring(iI32 + 1, iI3);
                    Intrinsics.o(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i10 = iI3 + 1;
                str = str2;
            }
            return arrayList;
        }

        public final void q(@qd.l List<String> list, @qd.l StringBuilder out) {
            Intrinsics.p(list, "<this>");
            Intrinsics.p(out, "out");
            IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, list.size()), 2);
            int iJ = intProgressionB1.j();
            int iL = intProgressionB1.l();
            int iM = intProgressionB1.m();
            if ((iM <= 0 || iJ > iL) && (iM >= 0 || iL > iJ)) {
                return;
            }
            while (true) {
                String str = list.get(iJ);
                String str2 = list.get(iJ + 1);
                if (iJ > 0) {
                    out.append(Typography.f108789d);
                }
                out.append(str);
                if (str2 != null) {
                    out.append(org.objectweb.asm.signature.b.f117579d);
                    out.append(str2);
                }
                if (iJ == iL) {
                    return;
                } else {
                    iJ += iM;
                }
            }
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public v(@qd.l String scheme, @qd.l String username, @qd.l String password, @qd.l String host, int i10, @qd.l List<String> pathSegments, @qd.m List<String> list, @qd.m String str, @qd.l String url) {
        Intrinsics.p(scheme, "scheme");
        Intrinsics.p(username, "username");
        Intrinsics.p(password, "password");
        Intrinsics.p(host, "host");
        Intrinsics.p(pathSegments, "pathSegments");
        Intrinsics.p(url, "url");
        this.f115643a = scheme;
        this.f115644b = username;
        this.f115645c = password;
        this.f115646d = host;
        this.f115647e = i10;
        this.f115648f = pathSegments;
        this.f115649g = list;
        this.f115650h = str;
        this.f115651i = url;
        this.f115652j = Intrinsics.g(scheme, "https");
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    public static final v C(@qd.l String str) {
        return f115630k.h(str);
    }

    @JvmStatic
    @qd.m
    @JvmName(name = "get")
    public static final v D(@qd.l URI uri) {
        return f115630k.i(uri);
    }

    @JvmStatic
    @qd.m
    @JvmName(name = "get")
    public static final v E(@qd.l URL url) {
        return f115630k.j(url);
    }

    @JvmStatic
    @qd.m
    @JvmName(name = "parse")
    public static final v J(@qd.l String str) {
        return f115630k.l(str);
    }

    @JvmStatic
    public static final int u(@qd.l String str) {
        return f115630k.g(str);
    }

    @qd.l
    @JvmName(name = "encodedUsername")
    public final String A() {
        if (this.f115644b.length() == 0) {
            return "";
        }
        int length = this.f115643a.length() + 3;
        String str = this.f115651i;
        String strSubstring = this.f115651i.substring(length, gc.f.t(str, ":@", length, str.length()));
        Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @qd.m
    @JvmName(name = "fragment")
    public final String B() {
        return this.f115650h;
    }

    @qd.l
    @JvmName(name = "host")
    public final String F() {
        return this.f115646d;
    }

    public final boolean G() {
        return this.f115652j;
    }

    @qd.l
    public final a H() {
        a aVar = new a();
        aVar.X(this.f115643a);
        aVar.S(A());
        aVar.O(w());
        aVar.T(this.f115646d);
        aVar.V(this.f115647e != f115630k.g(this.f115643a) ? this.f115647e : -1);
        aVar.r().clear();
        aVar.r().addAll(y());
        aVar.m(z());
        aVar.N(v());
        return aVar;
    }

    @qd.m
    public final a I(@qd.l String link) {
        Intrinsics.p(link, "link");
        try {
            a aVar = new a();
            aVar.A(this, link);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @qd.l
    @JvmName(name = "password")
    public final String K() {
        return this.f115645c;
    }

    @qd.l
    @JvmName(name = "pathSegments")
    public final List<String> L() {
        return this.f115648f;
    }

    @JvmName(name = "pathSize")
    public final int M() {
        return this.f115648f.size();
    }

    @JvmName(name = "port")
    public final int N() {
        return this.f115647e;
    }

    @qd.m
    @JvmName(name = "query")
    public final String O() {
        if (this.f115649g == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        f115630k.q(this.f115649g, sb2);
        return sb2.toString();
    }

    @qd.m
    public final String P(@qd.l String name) {
        Intrinsics.p(name, "name");
        List<String> list = this.f115649g;
        if (list == null) {
            return null;
        }
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, list.size()), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (!name.equals(this.f115649g.get(iJ))) {
                if (iJ != iL) {
                    iJ += iM;
                }
            }
            return this.f115649g.get(iJ + 1);
        }
        return null;
    }

    @qd.l
    public final String Q(int i10) {
        List<String> list = this.f115649g;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        String str = list.get(i10 * 2);
        Intrinsics.m(str);
        return str;
    }

    @qd.l
    @JvmName(name = "queryParameterNames")
    public final Set<String> R() {
        if (this.f115649g == null) {
            return EmptySet.f107857a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f115649g.size()), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (true) {
                String str = this.f115649g.get(iJ);
                Intrinsics.m(str);
                linkedHashSet.add(str);
                if (iJ == iL) {
                    break;
                }
                iJ += iM;
            }
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        Intrinsics.o(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    @qd.m
    public final String S(int i10) {
        List<String> list = this.f115649g;
        if (list != null) {
            return list.get((i10 * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @qd.l
    public final List<String> T(@qd.l String name) {
        Intrinsics.p(name, "name");
        if (this.f115649g == null) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        IntProgression intProgressionB1 = RangesKt.B1(RangesKt.W1(0, this.f115649g.size()), 2);
        int iJ = intProgressionB1.j();
        int iL = intProgressionB1.l();
        int iM = intProgressionB1.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            while (true) {
                if (name.equals(this.f115649g.get(iJ))) {
                    arrayList.add(this.f115649g.get(iJ + 1));
                }
                if (iJ == iL) {
                    break;
                }
                iJ += iM;
            }
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        Intrinsics.o(listUnmodifiableList, "unmodifiableList(result)");
        return listUnmodifiableList;
    }

    @JvmName(name = "querySize")
    public final int U() {
        List<String> list = this.f115649g;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    @qd.l
    public final String V() {
        a aVarI = I("/...");
        Intrinsics.m(aVarI);
        aVarI.Y("");
        aVarI.B("");
        return aVarI.h().f115651i;
    }

    @qd.m
    public final v W(@qd.l String link) {
        Intrinsics.p(link, "link");
        a aVarI = I(link);
        if (aVarI != null) {
            return aVarI.h();
        }
        return null;
    }

    @qd.l
    @JvmName(name = "scheme")
    public final String X() {
        return this.f115643a;
    }

    @qd.m
    public final String Y() {
        if (gc.f.k(this.f115646d)) {
            return null;
        }
        PublicSuffixDatabase.f115437e.getClass();
        return PublicSuffixDatabase.f115442j.c(this.f115646d);
    }

    @qd.l
    @JvmName(name = "uri")
    public final URI Z() {
        a aVarH = H();
        aVarH.G();
        String string = aVarH.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e10) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").p(string, ""));
                Intrinsics.o(uriCreate, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedFragment", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_encodedFragment")
    public final String a() {
        return v();
    }

    @qd.l
    @JvmName(name = "url")
    public final URL a0() {
        try {
            return new URL(this.f115651i);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPassword", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_encodedPassword")
    public final String b() {
        return w();
    }

    @qd.l
    @JvmName(name = "username")
    public final String b0() {
        return this.f115644b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPath", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_encodedPath")
    public final String c() {
        return x();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPathSegments", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_encodedPathSegments")
    public final List<String> d() {
        return y();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedQuery", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_encodedQuery")
    public final String e() {
        return z();
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof v) && Intrinsics.g(((v) obj).f115651i, this.f115651i);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedUsername", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_encodedUsername")
    public final String f() {
        return A();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "fragment", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_fragment")
    public final String g() {
        return this.f115650h;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "host", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_host")
    public final String h() {
        return this.f115646d;
    }

    public int hashCode() {
        return this.f115651i.hashCode();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "password", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_password")
    public final String i() {
        return this.f115645c;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "pathSegments", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_pathSegments")
    public final List<String> j() {
        return this.f115648f;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "pathSize", imports = {}))
    @JvmName(name = "-deprecated_pathSize")
    public final int k() {
        return this.f115648f.size();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "port", imports = {}))
    @JvmName(name = "-deprecated_port")
    public final int l() {
        return this.f115647e;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "query", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_query")
    public final String m() {
        return O();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "queryParameterNames", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_queryParameterNames")
    public final Set<String> n() {
        return R();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "querySize", imports = {}))
    @JvmName(name = "-deprecated_querySize")
    public final int o() {
        return U();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "scheme", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_scheme")
    public final String p() {
        return this.f115643a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to toUri()", replaceWith = @ReplaceWith(expression = "toUri()", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_uri")
    public final URI q() {
        return Z();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to toUrl()", replaceWith = @ReplaceWith(expression = "toUrl()", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_url")
    public final URL r() {
        return a0();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "username", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_username")
    public final String s() {
        return this.f115644b;
    }

    @qd.l
    public String toString() {
        return this.f115651i;
    }

    @qd.m
    @JvmName(name = "encodedFragment")
    public final String v() {
        if (this.f115650h == null) {
            return null;
        }
        String strSubstring = this.f115651i.substring(StringsKt.I3(this.f115651i, '#', 0, false, 6, null) + 1);
        Intrinsics.o(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    @qd.l
    @JvmName(name = "encodedPassword")
    public final String w() {
        if (this.f115645c.length() == 0) {
            return "";
        }
        String strSubstring = this.f115651i.substring(StringsKt.I3(this.f115651i, ':', this.f115643a.length() + 3, false, 4, null) + 1, StringsKt.I3(this.f115651i, '@', 0, false, 6, null));
        Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @qd.l
    @JvmName(name = "encodedPath")
    public final String x() {
        int iI3 = StringsKt.I3(this.f115651i, '/', this.f115643a.length() + 3, false, 4, null);
        String str = this.f115651i;
        String strSubstring = this.f115651i.substring(iI3, gc.f.t(str, "?#", iI3, str.length()));
        Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    @qd.l
    @JvmName(name = "encodedPathSegments")
    public final List<String> y() {
        int iI3 = StringsKt.I3(this.f115651i, '/', this.f115643a.length() + 3, false, 4, null);
        String str = this.f115651i;
        int iT = gc.f.t(str, "?#", iI3, str.length());
        ArrayList arrayList = new ArrayList();
        while (iI3 < iT) {
            int i10 = iI3 + 1;
            int iS = gc.f.s(this.f115651i, '/', i10, iT);
            String strSubstring = this.f115651i.substring(i10, iS);
            Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iI3 = iS;
        }
        return arrayList;
    }

    @qd.m
    @JvmName(name = "encodedQuery")
    public final String z() {
        if (this.f115649g == null) {
            return null;
        }
        int iI3 = StringsKt.I3(this.f115651i, '?', 0, false, 6, null) + 1;
        String str = this.f115651i;
        String strSubstring = this.f115651i.substring(iI3, gc.f.s(str, '#', iI3, str.length()));
        Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}