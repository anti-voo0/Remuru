package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NavDeepLink.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b%\u0018\u0000 \u0085\u00012\u00020\u0001:\u0004][UYB'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u000e\u0010\b\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J;\u0010!\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J9\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eH\u0002¢\u0006\u0004\b%\u0010&J=\u0010(\u001a\u00020\u00142\n\u0010'\u001a\u00060\u0012j\u0002`\u00132\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eH\u0002¢\u0006\u0004\b(\u0010)JG\u0010.\u001a\u00020\u00142\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020*2\u0006\u0010-\u001a\u00020,2\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eH\u0002¢\u0006\u0004\b.\u0010/J5\u00103\u001a\u00020\u000f2\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c2\u0006\u00100\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u00022\b\u00102\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b3\u00104J7\u00105\u001a\u00020\u00142\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c2\u0006\u00100\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u00022\b\u00102\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000fH\u0002¢\u0006\u0004\b7\u00108J\u001b\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,09H\u0002¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010<H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000fH\u0002¢\u0006\u0004\b?\u00108J\u0013\u0010@\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b@\u0010AJ\u001b\u0010B\u001a\u00020\u00142\n\u0010\b\u001a\u00060\u0012j\u0002`\u0013H\u0000¢\u0006\u0004\bB\u0010\u0016J\u0017\u0010E\u001a\u00020\u00142\u0006\u0010D\u001a\u00020CH\u0000¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020G2\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\bH\u0010IJ9\u0010J\u001a\n\u0018\u00010\u001bj\u0004\u0018\u0001`\u001c2\n\u0010'\u001a\u00060\u0012j\u0002`\u00132\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eH\u0007¢\u0006\u0004\bJ\u0010KJ9\u0010L\u001a\u00060\u001bj\u0002`\u001c2\u000e\u0010'\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00132\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eH\u0000¢\u0006\u0004\bL\u0010KJ\u001f\u0010N\u001a\u00020G2\u000e\u0010M\u001a\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u0013H\u0000¢\u0006\u0004\bN\u0010OJ\u001a\u0010Q\u001a\u00020\u00142\b\u0010P\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020GH\u0016¢\u0006\u0004\bS\u0010TR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bY\u0010V\u001a\u0004\bZ\u0010XR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010XR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010VR\u001d\u0010g\u001a\u0004\u0018\u00010b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001b\u0010k\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010d\u001a\u0004\bi\u0010jR'\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020,098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010d\u001a\u0004\bm\u0010;R\u0016\u0010p\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010@R/\u0010r\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010d\u001a\u0004\bq\u0010>R!\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010d\u001a\u0004\bs\u0010tR\u001d\u0010x\u001a\u0004\u0018\u00010\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010d\u001a\u0004\bw\u0010XR\u001d\u0010{\u001a\u0004\u0018\u00010b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010d\u001a\u0004\bz\u0010fR\u0018\u0010}\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010VR\u001e\u0010\u0080\u0001\u001a\u0004\u0018\u00010b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u0010d\u001a\u0004\b\u007f\u0010fR.\u0010\u0084\u0001\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u00148G@@X\u0086\u000e¢\u0006\u0015\n\u0004\bZ\u0010@\u001a\u0005\b\u0081\u0001\u0010j\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001c\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00020*8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010t¨\u0006\u0087\u0001"}, d2 = {"Landroidx/navigation/q1;", "", "", "uriPattern", "action", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "uri", "(Ljava/lang/String;)V", "", "args", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "uriRegex", "", "j", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/StringBuilder;)V", "Landroid/net/Uri;", "Landroidx/navigation/NavUri;", "", "M", "(Landroid/net/Uri;)Z", "K", "(Ljava/lang/String;)Z", "L", "fragment", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "savedState", "", "Landroidx/navigation/k0;", "arguments", "A", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Map;)V", "Lkotlin/text/MatchResult;", "result", "y", "(Lkotlin/text/MatchResult;Landroid/os/Bundle;Ljava/util/Map;)Z", "deepLink", "z", "(Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/Map;)Z", "", "inputParams", "Landroidx/navigation/q1$d;", "storedParam", "T", "(Ljava/util/List;Landroidx/navigation/q1$d;Landroid/os/Bundle;Ljava/util/Map;)Z", "name", "value", "argument", "Q", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Landroidx/navigation/k0;)V", "R", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Landroidx/navigation/k0;)Z", "V", "()V", "", "W", "()Ljava/util/Map;", "Lkotlin/Pair;", "S", "()Lkotlin/Pair;", "U", "Z", "(Ljava/lang/String;)Ljava/lang/String;", "N", "Landroidx/navigation/y1;", "deepLinkRequest", "O", "(Landroidx/navigation/y1;)Z", "", "C", "(Ljava/lang/String;)I", "v", "(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;", "x", "requestedLink", "k", "(Landroid/net/Uri;)I", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "G", "()Ljava/lang/String;", "b", "p", "c", "B", "d", "Ljava/util/List;", "pathArgs", "e", "pathRegex", "Lkotlin/text/Regex;", "f", "Lkotlin/Lazy;", "E", "()Lkotlin/text/Regex;", "pathPattern", "g", "I", "()Z", "isParameterizedQuery", "h", "F", "queryArgsMap", "i", "isSingleQueryParamValueOnly", "s", "fragArgsAndRegex", "r", "()Ljava/util/List;", "fragArgs", "l", "u", "fragRegex", "m", "t", "fragPattern", "n", "mimeTypeRegex", "o", "D", "mimeTypePattern", "H", "a0", "(Z)V", "isExactDeepLink", "q", "argumentsNames", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 8 SavedState.android.kt\nandroidx/savedstate/SavedStateKt__SavedState_androidKt$savedState$1\n*L\n1#1,835:1\n1368#2:836\n1454#2,5:837\n1567#2:886\n1598#2,3:887\n1601#2:891\n1567#2:892\n1598#2,4:893\n1863#2,2:921\n1863#2:923\n1567#2:925\n1598#2,3:926\n1601#2:930\n1864#2:931\n27#3:842\n46#3:843\n32#3,4:844\n31#3,7:854\n27#3:864\n46#3:865\n32#3,4:866\n31#3,7:876\n27#3:899\n46#3:900\n32#3,4:901\n31#3,7:911\n126#4:848\n153#4,3:849\n126#4:870\n153#4,3:871\n216#4,2:897\n126#4:905\n153#4,3:906\n37#5,2:852\n37#5,2:874\n37#5,2:909\n1#6:861\n1#6:883\n1#6:890\n1#6:918\n1#6:924\n106#7:862\n106#7:884\n106#7:919\n90#7:929\n106#7:932\n106#7:933\n90#7:934\n90#7:935\n46#8:863\n46#8:885\n46#8:920\n*S KotlinDebug\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink\n*L\n84#1:836\n84#1:837,5\n229#1:886\n229#1:887,3\n229#1:891\n246#1:892\n246#1:893,4\n307#1:921,2\n316#1:923\n325#1:925\n325#1:926,3\n325#1:930\n316#1:931\n186#1:842\n186#1:843\n186#1:844,4\n186#1:854,7\n210#1:864\n210#1:865\n210#1:866,4\n210#1:876,7\n305#1:899\n305#1:900\n305#1:901,4\n305#1:911,7\n186#1:848\n186#1:849,3\n210#1:870\n210#1:871,3\n268#1:897,2\n305#1:905\n305#1:906,3\n186#1:852,2\n210#1:874,2\n305#1:909,2\n186#1:861\n210#1:883\n305#1:918\n186#1:862\n210#1:884\n305#1:919\n336#1:929\n352#1:932\n381#1:933\n398#1:934\n196#1:935\n186#1:863\n210#1:885\n305#1:920\n*E\n"})
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final String f59256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f59257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f59258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<String> f59259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private String f59260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Lazy f59261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Lazy f59262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Lazy f59263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f59264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final Lazy f59265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Lazy f59266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Lazy f59267l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final Lazy f59268m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private String f59269n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final Lazy f59270o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f59271p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private static final String f59255x = "([\\s\\S]+?)?";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final b f59248q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final Regex f59249r = new Regex("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final Regex f59250s = new Regex("\\{(.+?)\\}");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private static final Regex f59251t = new Regex("http[s]?://");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final Regex f59252u = new Regex(".*");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final Regex f59253v = new Regex("([^/]*?|)");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private static final Regex f59254w = new Regex("^[^?#]+\\?([^#]*).*");

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001aB\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JC\u0010\u000f\u001a\u00020\u0000\"\n\b\u0000\u0010\b\u0018\u0001*\u00020\u00012\u0006\u0010\t\u001a\u00020\u00042\u001d\b\u0002\u0010\u000e\u001a\u0017\u0012\u0004\u0012\u00020\u000b\u0012\r\u0012\u000b\u0012\u0002\b\u00030\f¢\u0006\u0002\b\r0\nH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010JN\u0010\u0013\u001a\u00020\u0000\"\b\b\u0000\u0010\b*\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u0006\u0010\t\u001a\u00020\u00042\u001d\b\u0002\u0010\u000e\u001a\u0017\u0012\u0004\u0012\u00020\u000b\u0012\r\u0012\u000b\u0012\u0002\b\u00030\f¢\u0006\u0002\b\r0\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0007J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0007J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Landroidx/navigation/q1$a;", "", "<init>", "()V", "", "uriPattern", "g", "(Ljava/lang/String;)Landroidx/navigation/q1$a;", "T", "basePath", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "h", "(Ljava/lang/String;Ljava/util/Map;)Landroidx/navigation/q1$a;", "Lkotlin/reflect/KClass;", "route", "j", "(Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/util/Map;)Landroidx/navigation/q1$a;", "action", "e", "mimeType", "f", "Landroidx/navigation/q1;", "a", "()Landroidx/navigation/q1;", "Ljava/lang/String;", "b", "c", "d", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,835:1\n1#2:836\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final C0487a f59272d = new C0487a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private String f59273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private String f59274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private String f59275c;

        /* JADX INFO: renamed from: androidx.navigation.q1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NavDeepLink.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJC\u0010\u0010\u001a\u00020\u0006\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\u00012\u0006\u0010\n\u001a\u00020\u00042\u001d\b\u0002\u0010\u000f\u001a\u0017\u0012\u0004\u0012\u00020\f\u0012\r\u0012\u000b\u0012\u0002\b\u00030\r¢\u0006\u0002\b\u000e0\u000bH\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"Landroidx/navigation/q1$a$a;", "", "<init>", "()V", "", "uriPattern", "Landroidx/navigation/q1$a;", "c", "(Ljava/lang/String;)Landroidx/navigation/q1$a;", "T", "basePath", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "d", "(Ljava/lang/String;Ljava/util/Map;)Landroidx/navigation/q1$a;", "action", "a", "mimeType", "b", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nNavDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink$Builder$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,835:1\n1#2:836\n*E\n"})
        public static final class C0487a {
            private C0487a() {
            }

            public static a e(C0487a c0487a, String basePath, Map typeMap, int i10, Object obj) {
                if ((i10 & 2) != 0) {
                    typeMap = MapsKt.z();
                }
                Intrinsics.p(basePath, "basePath");
                Intrinsics.p(typeMap, "typeMap");
                Intrinsics.P();
                throw null;
            }

            @JvmStatic
            @qd.l
            public final a a(@qd.l String action) {
                Intrinsics.p(action, "action");
                if (action.length() <= 0) {
                    throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
                }
                a aVar = new a();
                aVar.e(action);
                return aVar;
            }

            @JvmStatic
            @qd.l
            public final a b(@qd.l String mimeType) {
                Intrinsics.p(mimeType, "mimeType");
                a aVar = new a();
                aVar.f(mimeType);
                return aVar;
            }

            @JvmStatic
            @qd.l
            public final a c(@qd.l String uriPattern) {
                Intrinsics.p(uriPattern, "uriPattern");
                a aVar = new a();
                aVar.g(uriPattern);
                return aVar;
            }

            @JvmStatic
            public final <T> a d(String basePath, Map<KType, g3<?>> typeMap) {
                Intrinsics.p(basePath, "basePath");
                Intrinsics.p(typeMap, "typeMap");
                Intrinsics.P();
                throw null;
            }

            public C0487a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public a() {
        }

        @JvmStatic
        @qd.l
        public static final a b(@qd.l String str) {
            return f59272d.a(str);
        }

        @JvmStatic
        @qd.l
        public static final a c(@qd.l String str) {
            return f59272d.b(str);
        }

        @JvmStatic
        @qd.l
        public static final a d(@qd.l String str) {
            return f59272d.c(str);
        }

        public static a k(a aVar, String basePath, Map typeMap, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                typeMap = MapsKt.z();
            }
            Intrinsics.p(basePath, "basePath");
            Intrinsics.p(typeMap, "typeMap");
            Intrinsics.P();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a l(a aVar, KClass kClass, String str, Map map, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                map = MapsKt.z();
            }
            aVar.j(kClass, str, map);
            return aVar;
        }

        @qd.l
        public final q1 a() {
            return new q1(this.f59273a, this.f59274b, this.f59275c);
        }

        @qd.l
        public final a e(@qd.l String action) {
            Intrinsics.p(action, "action");
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.f59274b = action;
            return this;
        }

        @qd.l
        public final a f(@qd.l String mimeType) {
            Intrinsics.p(mimeType, "mimeType");
            this.f59275c = mimeType;
            return this;
        }

        @qd.l
        public final a g(@qd.l String uriPattern) {
            Intrinsics.p(uriPattern, "uriPattern");
            this.f59273a = uriPattern;
            return this;
        }

        public final <T> a h(String basePath, Map<KType, g3<?>> typeMap) {
            Intrinsics.p(basePath, "basePath");
            Intrinsics.p(typeMap, "typeMap");
            Intrinsics.P();
            throw null;
        }

        @JvmOverloads
        @qd.l
        public final <T> a i(@qd.l KClass<T> route, @qd.l String basePath) {
            Intrinsics.p(route, "route");
            Intrinsics.p(basePath, "basePath");
            l(this, route, basePath, null, 4, null);
            return this;
        }

        @JvmOverloads
        @qd.l
        public final <T> a j(@qd.l KClass<T> route, @qd.l String basePath, @qd.l Map<KType, g3<?>> typeMap) {
            Intrinsics.p(route, "route");
            Intrinsics.p(basePath, "basePath");
            Intrinsics.p(typeMap, "typeMap");
            this.f59273a = androidx.navigation.serialization.p.p(kotlinx.serialization.k0.i(route), typeMap, basePath);
            return this;
        }
    }

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/navigation/q1$b;", "", "<init>", "()V", "Lkotlin/text/Regex;", "SCHEME_PATTERN", "Lkotlin/text/Regex;", "FILL_IN_PATTERN", "SCHEME_REGEX", "WILDCARD_REGEX", "PATH_REGEX", "QUERY_PATTERN", "", "ANY_SYMBOLS_IN_THE_TAIL", "Ljava/lang/String;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0005R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u0005¨\u0006\u0012"}, d2 = {"Landroidx/navigation/q1$c;", "", "", "mimeType", "<init>", "(Ljava/lang/String;)V", "other", "", "a", "(Landroidx/navigation/q1$c;)I", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "e", "type", "b", "d", "subType", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink$MimeType\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,835:1\n739#2,9:836\n*S KotlinDebug\n*F\n+ 1 NavDeepLink.kt\nandroidx/navigation/NavDeepLink$MimeType\n*L\n448#1:836,9\n*E\n"})
    private static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private String f59276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private String f59277b;

        public c(@qd.l String mimeType) {
            List listO5;
            Intrinsics.p(mimeType, "mimeType");
            List<String> listS = new Regex("/").s(mimeType, 0);
            if (listS.isEmpty()) {
                listO5 = EmptyList.f107855a;
            } else {
                ListIterator<String> listIterator = listS.listIterator(listS.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listO5 = CollectionsKt.O5(listS, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listO5 = EmptyList.f107855a;
            }
            this.f59276a = (String) listO5.get(0);
            this.f59277b = (String) listO5.get(1);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(@qd.l c other) {
            Intrinsics.p(other, "other");
            int i10 = Intrinsics.g(this.f59276a, other.f59276a) ? 2 : 0;
            return Intrinsics.g(this.f59277b, other.f59277b) ? i10 + 1 : i10;
        }

        @qd.l
        public final String b() {
            return this.f59277b;
        }

        @qd.l
        public final String c() {
            return this.f59276a;
        }

        public final void d(@qd.l String str) {
            Intrinsics.p(str, "<set-?>");
            this.f59277b = str;
        }

        public final void e(@qd.l String str) {
            Intrinsics.p(str, "<set-?>");
            this.f59276a = str;
        }
    }

    /* JADX INFO: compiled from: NavDeepLink.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\bR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00148\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/navigation/q1$d;", "", "<init>", "()V", "", "name", "", "a", "(Ljava/lang/String;)V", "", "index", "b", "(I)Ljava/lang/String;", "f", "()I", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "e", "paramRegex", "", "Ljava/util/List;", "c", "()Ljava/util/List;", "arguments", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private String f59278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<String> f59279b = new ArrayList();

        public final void a(@qd.l String name) {
            Intrinsics.p(name, "name");
            this.f59279b.add(name);
        }

        @qd.l
        public final String b(int i10) {
            return this.f59279b.get(i10);
        }

        @qd.l
        public final List<String> c() {
            return this.f59279b;
        }

        @qd.m
        public final String d() {
            return this.f59278a;
        }

        public final void e(@qd.m String str) {
            this.f59278a = str;
        }

        public final int f() {
            return this.f59279b.size();
        }
    }

    public q1(@qd.m String str, @qd.m String str2, @qd.m String str3) {
        this.f59256a = str;
        this.f59257b = str2;
        this.f59258c = str3;
        this.f59259d = new ArrayList();
        this.f59261f = LazyKt.c(new Function0() { // from class: androidx.navigation.h1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q1.X(this.f59099a);
            }
        });
        this.f59262g = LazyKt.c(new Function0() { // from class: androidx.navigation.i1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(q1.J(this.f59103a));
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f59263h = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: androidx.navigation.j1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q1.a(this.f59206a);
            }
        });
        this.f59265j = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: androidx.navigation.k1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q1.i(this.f59218a);
            }
        });
        this.f59266k = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: androidx.navigation.l1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q1.m(this.f59224a);
            }
        });
        this.f59267l = LazyKt.b(lazyThreadSafetyMode, new Function0() { // from class: androidx.navigation.m1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q1.o(this.f59229a);
            }
        });
        this.f59268m = LazyKt.c(new Function0() { // from class: androidx.navigation.n1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q1.n(this.f59232a);
            }
        });
        this.f59270o = LazyKt.c(new Function0() { // from class: androidx.navigation.o1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return q1.P(this.f59235a);
            }
        });
        V();
        U();
    }

    private final void A(String str, Bundle bundle, Map<String, k0> map) {
        MatchResult matchResultL;
        String strF;
        Regex regexT = t();
        if (regexT == null || (matchResultL = regexT.l(String.valueOf(str))) == null) {
            return;
        }
        List<String> listR = r();
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(listR, 10));
        int i10 = 0;
        for (Object obj : listR) {
            int i11 = i10 + 1;
            String strA = null;
            if (i10 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            String str2 = (String) obj;
            MatchGroup matchGroup = matchResultL.a().get(i11);
            if (matchGroup != null && (strF = matchGroup.f()) != null) {
                strA = j3.f59207a.a(strF);
            }
            if (strA == null) {
                strA = "";
            }
            try {
                Q(bundle, str2, strA, map.get(str2));
                arrayList.add(Unit.f107790a);
                i10 = i11;
            } catch (IllegalArgumentException unused) {
                return;
            }
        }
    }

    private final Regex D() {
        return (Regex) this.f59270o.getValue();
    }

    private final Regex E() {
        return (Regex) this.f59261f.getValue();
    }

    private final Map<String, d> F() {
        return (Map) this.f59263h.getValue();
    }

    private final boolean I() {
        return ((Boolean) this.f59262g.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(q1 q1Var) {
        String str = q1Var.f59256a;
        return str != null && f59254w.m(str);
    }

    private final boolean K(String str) {
        String str2 = this.f59257b;
        if (str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return Intrinsics.g(str2, str);
    }

    private final boolean L(String str) {
        if (this.f59258c == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        Regex regexD = D();
        Intrinsics.m(regexD);
        return regexD.m(str);
    }

    private final boolean M(Uri uri) {
        if (E() == null) {
            return true;
        }
        if (uri == null) {
            return false;
        }
        Regex regexE = E();
        Intrinsics.m(regexE);
        return regexE.m(uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Regex P(q1 q1Var) {
        String str = q1Var.f59269n;
        if (str != null) {
            return new Regex(str);
        }
        return null;
    }

    private final void Q(Bundle source, String str, String str2, k0 k0Var) {
        if (k0Var != null) {
            k0Var.b().g(source, str, str2);
        } else {
            Intrinsics.p(source, "source");
            androidx.savedstate.n.J(source, str, str2);
        }
    }

    private final boolean R(Bundle source, String str, String str2, k0 k0Var) {
        Intrinsics.p(source, "source");
        if (!androidx.savedstate.f.c(source, str)) {
            return true;
        }
        if (k0Var == null) {
            return false;
        }
        g3<Object> g3VarB = k0Var.b();
        g3VarB.h(source, str, str2, g3VarB.b(source, str));
        return false;
    }

    private final Pair<List<String>, String> S() {
        String str = this.f59256a;
        if (str == null) {
            return null;
        }
        j3 j3Var = j3.f59207a;
        if (j3Var.d(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = j3Var.d(this.f59256a).getFragment();
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.m(fragment);
        j(fragment, arrayList, sb2);
        return new Pair<>(arrayList, sb2.toString());
    }

    private final boolean T(List<String> list, d dVar, Bundle source, Map<String, k0> map) {
        Object objValueOf;
        MapsKt.z();
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(new Pair[0], 0));
        Iterator<T> it = dVar.c().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            k0 k0Var = map.get(str);
            g3<Object> g3VarB = k0Var != null ? k0Var.b() : null;
            if ((g3VarB instanceof r) && !k0Var.c()) {
                r rVar = (r) g3VarB;
                rVar.k(bundleB, str, rVar.n());
            }
        }
        for (String str2 : list) {
            String strD = dVar.d();
            MatchResult matchResultL = strD != null ? new Regex(strD).l(str2) : null;
            if (matchResultL == null) {
                return false;
            }
            List<String> listC = dVar.c();
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(listC, 10));
            int i10 = 0;
            for (Object obj : listC) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.b0();
                    throw null;
                }
                String str3 = (String) obj;
                MatchGroup matchGroup = matchResultL.a().get(i11);
                String strF = matchGroup != null ? matchGroup.f() : null;
                if (strF == null) {
                    strF = "";
                }
                k0 k0Var2 = map.get(str3);
                try {
                    if (androidx.savedstate.f.c(bundleB, str3)) {
                        objValueOf = Boolean.valueOf(R(bundleB, str3, strF, k0Var2));
                    } else {
                        Q(bundleB, str3, strF, k0Var2);
                        objValueOf = Unit.f107790a;
                    }
                } catch (IllegalArgumentException unused) {
                    objValueOf = Unit.f107790a;
                }
                arrayList.add(objValueOf);
                i10 = i11;
            }
        }
        Intrinsics.p(source, "source");
        source.putAll(bundleB);
        return true;
    }

    private final void U() {
        if (this.f59258c == null) {
            return;
        }
        if (!new Regex("^[\\s\\S]+/[\\s\\S]+$").m(this.f59258c)) {
            throw new IllegalArgumentException(android.support.v4.media.c.a(new StringBuilder("The given mimeType "), this.f59258c, " does not match to required \"type/subtype\" format").toString());
        }
        c cVar = new c(this.f59258c);
        StringBuilder sb2 = new StringBuilder("^(");
        sb2.append(cVar.c());
        sb2.append("|[*]+)/(");
        this.f59269n = StringsKt.z2(android.support.v4.media.c.a(sb2, cVar.b(), "|[*]+)$"), "*|[*]", "[\\s\\S]", false, 4, null);
    }

    private final void V() {
        if (this.f59256a == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("^");
        if (!f59249r.c(this.f59256a)) {
            sb2.append(f59251t.j());
        }
        boolean z10 = false;
        MatchResult matchResultE = Regex.e(new Regex("(\\?|#|$)"), this.f59256a, 0, 2, null);
        if (matchResultE != null) {
            String strSubstring = this.f59256a.substring(0, matchResultE.d().j());
            Intrinsics.o(strSubstring, "substring(...)");
            j(strSubstring, this.f59259d, sb2);
            if (!f59252u.c(sb2) && !f59253v.c(sb2)) {
                z10 = true;
            }
            this.f59271p = z10;
            sb2.append("($|(\\?(.)*)|(#(.)*))");
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString(...)");
        this.f59260e = Z(string);
    }

    private final Map<String, d> W() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (I()) {
            j3 j3Var = j3.f59207a;
            String str = this.f59256a;
            Intrinsics.m(str);
            Uri uriD = j3Var.d(str);
            for (String str2 : uriD.getQueryParameterNames()) {
                StringBuilder sb2 = new StringBuilder();
                List<String> queryParameters = uriD.getQueryParameters(str2);
                if (queryParameters.size() > 1) {
                    throw new IllegalArgumentException(android.support.v4.media.c.a(androidx.appcompat.view.g.a("Query parameter ", str2, " must only be present once in "), this.f59256a, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
                String str3 = (String) CollectionsKt.L2(queryParameters);
                if (str3 == null) {
                    this.f59264i = true;
                    str3 = str2;
                }
                int iL = 0;
                d dVar = new d();
                for (MatchResult matchResultE = Regex.e(f59250s, str3, 0, 2, null); matchResultE != null; matchResultE = matchResultE.next()) {
                    MatchGroup matchGroup = matchResultE.a().get(1);
                    Intrinsics.m(matchGroup);
                    dVar.a(matchGroup.f());
                    if (matchResultE.d().j() > iL) {
                        String strSubstring = str3.substring(iL, matchResultE.d().j());
                        Intrinsics.o(strSubstring, "substring(...)");
                        sb2.append(Regex.f108761c.c(strSubstring));
                    }
                    sb2.append("([\\s\\S]+?)?");
                    iL = matchResultE.d().l() + 1;
                }
                if (iL < str3.length()) {
                    Regex.Companion companion = Regex.f108761c;
                    String strSubstring2 = str3.substring(iL);
                    Intrinsics.o(strSubstring2, "substring(...)");
                    sb2.append(companion.c(strSubstring2));
                }
                sb2.append("$");
                String string = sb2.toString();
                Intrinsics.o(string, "toString(...)");
                dVar.e(Z(string));
                linkedHashMap.put(str2, dVar);
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Regex X(q1 q1Var) {
        String str = q1Var.f59260e;
        if (str != null) {
            return new Regex(str, RegexOption.IGNORE_CASE);
        }
        return null;
    }

    private static final Map Y(q1 q1Var) {
        return q1Var.W();
    }

    private final String Z(String str) {
        return (StringsKt.n3(str, "\\Q", false, 2, null) && StringsKt.n3(str, "\\E", false, 2, null)) ? StringsKt.z2(str, ".*", "\\E.*\\Q", false, 4, null) : StringsKt.n3(str, "\\.\\*", false, 2, null) ? StringsKt.z2(str, "\\.\\*", ".*", false, 4, null) : str;
    }

    public static Map a(q1 q1Var) {
        return q1Var.W();
    }

    public static Pair i(q1 q1Var) {
        return q1Var.S();
    }

    private final void j(String str, List<String> list, StringBuilder sb2) {
        int iL = 0;
        for (MatchResult matchResultE = Regex.e(f59250s, str, 0, 2, null); matchResultE != null; matchResultE = matchResultE.next()) {
            MatchGroup matchGroup = matchResultE.a().get(1);
            Intrinsics.m(matchGroup);
            list.add(matchGroup.f());
            if (matchResultE.d().j() > iL) {
                Regex.Companion companion = Regex.f108761c;
                String strSubstring = str.substring(iL, matchResultE.d().j());
                Intrinsics.o(strSubstring, "substring(...)");
                sb2.append(companion.c(strSubstring));
            }
            sb2.append(f59253v.j());
            iL = matchResultE.d().l() + 1;
        }
        if (iL < str.length()) {
            Regex.Companion companion2 = Regex.f108761c;
            String strSubstring2 = str.substring(iL);
            Intrinsics.o(strSubstring2, "substring(...)");
            sb2.append(companion2.c(strSubstring2));
        }
    }

    private static final Pair l(q1 q1Var) {
        return q1Var.S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List m(q1 q1Var) {
        List<String> listE;
        Pair<List<String>, String> pairS = q1Var.s();
        return (pairS == null || (listE = pairS.e()) == null) ? new ArrayList() : listE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Regex n(q1 q1Var) {
        String strU = q1Var.u();
        if (strU != null) {
            return new Regex(strU, RegexOption.IGNORE_CASE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(q1 q1Var) {
        Pair<List<String>, String> pairS = q1Var.s();
        if (pairS != null) {
            return pairS.f();
        }
        return null;
    }

    private final List<String> r() {
        return (List) this.f59266k.getValue();
    }

    private final Pair<List<String>, String> s() {
        return (Pair) this.f59265j.getValue();
    }

    private final Regex t() {
        return (Regex) this.f59268m.getValue();
    }

    private final String u() {
        return (String) this.f59267l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(Bundle source, String argName) {
        Intrinsics.p(argName, "argName");
        Intrinsics.p(source, "source");
        return !source.containsKey(argName);
    }

    private final boolean y(MatchResult matchResult, Bundle bundle, Map<String, k0> map) {
        String strF;
        List<String> list = this.f59259d;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            String strA = null;
            if (i10 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            String str = (String) obj;
            MatchGroup matchGroup = matchResult.a().get(i11);
            if (matchGroup != null && (strF = matchGroup.f()) != null) {
                strA = j3.f59207a.a(strF);
            }
            if (strA == null) {
                strA = "";
            }
            try {
                Q(bundle, str, strA, map.get(str));
                arrayList.add(Unit.f107790a);
                i10 = i11;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    private final boolean z(Uri uri, Bundle bundle, Map<String, k0> map) {
        String query;
        for (Map.Entry<String, d> entry : F().entrySet()) {
            String key = entry.getKey();
            d value = entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(key);
            if (this.f59264i && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = CollectionsKt.l(query);
            }
            if (!T(queryParameters, value, bundle, map)) {
                return false;
            }
        }
        return true;
    }

    @qd.m
    public final String B() {
        return this.f59258c;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final int C(@qd.l String mimeType) {
        Intrinsics.p(mimeType, "mimeType");
        if (this.f59258c == null) {
            return -1;
        }
        Regex regexD = D();
        Intrinsics.m(regexD);
        if (regexD.m(mimeType)) {
            return new c(this.f59258c).compareTo(new c(mimeType));
        }
        return -1;
    }

    @qd.m
    public final String G() {
        return this.f59256a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final boolean H() {
        return this.f59271p;
    }

    public final boolean N(@qd.l Uri uri) {
        Intrinsics.p(uri, "uri");
        return O(new y1(uri, null, null));
    }

    public final boolean O(@qd.l y1 deepLinkRequest) {
        Intrinsics.p(deepLinkRequest, "deepLinkRequest");
        return M(deepLinkRequest.c()) && K(deepLinkRequest.a()) && L(deepLinkRequest.b());
    }

    public final void a0(boolean z10) {
        this.f59271p = z10;
    }

    public boolean equals(@qd.m Object obj) {
        if (obj != null && (obj instanceof q1)) {
            q1 q1Var = (q1) obj;
            if (Intrinsics.g(this.f59256a, q1Var.f59256a) && Intrinsics.g(this.f59257b, q1Var.f59257b) && Intrinsics.g(this.f59258c, q1Var.f59258c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f59256a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f59257b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f59258c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final int k(@qd.m Uri uri) {
        if (uri == null || this.f59256a == null) {
            return 0;
        }
        return CollectionsKt.n3(uri.getPathSegments(), j3.f59207a.d(this.f59256a).getPathSegments()).size();
    }

    @qd.m
    public final String p() {
        return this.f59257b;
    }

    @qd.l
    public final List<String> q() {
        List<String> list = this.f59259d;
        Collection<d> collectionValues = F().values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            CollectionsKt.s0(arrayList, ((d) it.next()).c());
        }
        return CollectionsKt.I4(CollectionsKt.I4(list, arrayList), r());
    }

    @qd.m
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final Bundle v(@qd.l Uri deepLink, @qd.l Map<String, k0> arguments) {
        MatchResult matchResultL;
        Intrinsics.p(deepLink, "deepLink");
        Intrinsics.p(arguments, "arguments");
        Regex regexE = E();
        if (regexE == null || (matchResultL = regexE.l(deepLink.toString())) == null) {
            return null;
        }
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        final Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        if (!y(matchResultL, bundleB, arguments)) {
            return null;
        }
        if (I() && !z(deepLink, bundleB, arguments)) {
            return null;
        }
        A(deepLink.getFragment(), bundleB, arguments);
        if (m0.a(arguments, new Function1() { // from class: androidx.navigation.p1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q1.w(bundleB, (String) obj));
            }
        }).isEmpty()) {
            return bundleB;
        }
        return null;
    }

    @qd.l
    public final Bundle x(@qd.m Uri uri, @qd.l Map<String, k0> arguments) {
        Regex regexE;
        MatchResult matchResultL;
        Intrinsics.p(arguments, "arguments");
        MapsKt.z();
        Pair[] pairArr = new Pair[0];
        Bundle bundleB = androidx.core.os.e.b((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        if (uri != null && (regexE = E()) != null && (matchResultL = regexE.l(uri.toString())) != null) {
            y(matchResultL, bundleB, arguments);
            if (I()) {
                z(uri, bundleB, arguments);
            }
        }
        return bundleB;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public q1(@qd.l String uri) {
        this(uri, null, null);
        Intrinsics.p(uri, "uri");
    }
}